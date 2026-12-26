# 语聊房 MVVM + LiveData 架构改造方案

## 1. 现状痛点

当前语聊房模块基于 `RoomDataManager` 单例 + 多 `Listener` 回调驱动 UI，存在以下问题：

1. **状态分散**：房间状态、麦位、消息、礼物等数据分散在多个单例和静态变量中，难以追踪。
2. **回调地狱**：`BaseRoomView` 及其子类实现 6 套以上 `Listener` 接口，逻辑耦合严重，内存泄漏风险高。
3. **生命周期不感知**：Service、悬浮窗、弹窗等组件无法自动跟随页面生命周期，需手动注册/反注册。
4. **数据不一致**：同一状态多入口修改，UI 刷新时机不可控，易出现脏数据。
5. **测试困难**：高度耦合的静态依赖导致单元测试几乎无法开展。

---

## 2. 目标架构

引入 **MVVM + LiveData** 架构，核心原则：

- **单一真相源（Single Source of Truth）**：所有房间状态收敛到 `RoomRepository`。
- **生命周期感知（Lifecycle-Aware）**：所有 UI 组件通过 `LiveData` 自动订阅状态，无需手动解绑。
- **不可变状态（Immutable State）**：UI 状态通过不可变对象整体驱动，避免局部更新导致的脏数据。
- **单向数据流（Unidirectional Data Flow）**：用户操作 -> ViewModel -> Repository -> 状态更新 -> UI 自动刷新。

### 2.1 架构分层图

```
┌─────────────────────────────────────────────────────────────┐
│                        UI Layer                             │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐      │
│  │ BaseRoomView │  │RoomWindowMgr │  │   Activity   │      │
│  │   (observe)  │  │ (Lifecycle)  │  │  (observe)   │      │
│  └──────┬───────┘  └──────┬───────┘  └──────┬───────┘      │
└─────────┼─────────────────┼─────────────────┼──────────────┘
          │                 │                 │
          ▼                 ▼                 ▼
┌─────────────────────────────────────────────────────────────┐
│                    ViewModel Layer                          │
│                  RoomViewModel (Activity Scope)             │
│              (MediatorLiveData聚合RoomUiState)              │
└────────────────────────────┬────────────────────────────────┘
                             │
                             ▼
┌─────────────────────────────────────────────────────────────┐
│                   Repository Layer                          │
│               RoomRepository (Application Scope)            │
│    ┌─────────┐ ┌─────────┐ ┌─────────┐ ┌─────────┐        │
│    │ roomInfo│ │ seatList│ │ msgList │ │giftQueue│ ...    │
│    │ LiveData│ │ LiveData│ │ LiveData│ │ LiveData│        │
│    └─────────┘ └─────────┘ └─────────┘ └─────────┘        │
│                                                             │
│    ┌─────────────────────────────────────────────────┐     │
│    │          ForegroundServiceManager                │     │
│    │     (自动驱动Service, 无需业务层感知)            │     │
│    └─────────────────────────────────────────────────┘     │
└─────────────────────────────────────────────────────────────┘
```

---

## 3. 核心组件职责

| 组件 | 作用域 | 职责 |
|------|--------|------|
| `RoomRepository` | Application | 唯一真相源，持有所有房间相关的 `MutableLiveData`，封装进出房、麦位操作、消息发送等所有业务 API。 |
| `RoomViewModel` | Activity | 通过 `MediatorLiveData` 聚合 `RoomRepository` 的多个数据源，映射为统一的 `RoomUiState`，供 UI 观察。 |
| `RoomUiState` | 不可变数据类 | 房间 UI 的完整快照，包含房间信息、麦位列表、消息列表、礼物队列、加载状态、错误状态等。 |
| `SingleLiveEvent` | 事件包装类 | 解决 `LiveData` 粘性导致的一次性事件（如 Toast、导航、弹窗）重复消费问题。 |
| `ForegroundServiceManager` | 全局管理 | 桥接层，根据 `RoomRepository` 的 `isInRoom` 状态自动启动/停止前台服务，业务层零感知。 |
| `RoomWindowManager` | 全局管理 | 实现 `LifecycleOwner`，观察 `RoomRepository` 的 `isMinimized` 自动管理悬浮窗生命周期。 |
| `BaseRoomView` | View 层级 | 移除所有 Listener，通过 `bindViewModel()` 观察 `RoomViewModel`，抽象 `render(RoomUiState)` 方法。 |

---

## 4. 关键数据结构

### 4.1 RoomUiState（不可变状态类）

```java
public final class RoomUiState {
    public final RoomInfoBean roomInfo;           // 房间基本信息
    public final List<SeatInfoBean> seatList;     // 麦位列表（不可变）
    public final List<ChatMsgBean> msgList;       // 消息列表（不可变）
    public final List<GiftMsgBean> giftQueue;     // 礼物播放队列
    public final boolean isInRoom;                // 是否在房中
    public final boolean isMinimized;             // 是否小窗模式
    public final boolean isLoading;               // 是否加载中
    public final String errorMsg;                 // 错误提示（一次性事件）
    public final SingleLiveEvent<Void> exitEvent; // 退出房间事件

    private RoomUiState(Builder builder) { /* ... */ }

    public static class Builder {
        // Builder 模式，支持 withXxx() 生成新实例
        public Builder withRoomInfo(RoomInfoBean info) { ... }
        public Builder withSeatList(List<SeatInfoBean> list) { ... }
        public RoomUiState build() { return new RoomUiState(this); }
    }
}
```

### 4.2 SingleLiveEvent（一次性事件）

```java
public class SingleLiveEvent<T> extends MutableLiveData<T> {
    private final AtomicBoolean mPending = new AtomicBoolean(false);

    @Override
    public void observe(LifecycleOwner owner, Observer<? super T> observer) {
        super.observe(owner, t -> {
            if (mPending.compareAndSet(true, false)) {
                observer.onChanged(t);
            }
        });
    }

    @Override
    public void setValue(T value) {
        mPending.set(true);
        super.setValue(value);
    }

    public void call() { setValue(null); }
}
```

---

## 5. 核心类改造详情

### 5.1 RoomRepository（应用级单例）

```java
public class RoomRepository {
    private static volatile RoomRepository instance;

    // ===== MutableLiveData（内部可写）=====
    private final MutableLiveData<RoomInfoBean> _roomInfo = new MutableLiveData<>();
    private final MutableLiveData<List<SeatInfoBean>> _seatList = new MutableLiveData<>();
    private final MutableLiveData<List<ChatMsgBean>> _msgList = new MutableLiveData<>();
    private final MutableLiveData<List<GiftMsgBean>> _giftQueue = new MutableLiveData<>();
    private final MutableLiveData<Boolean> _isInRoom = new MutableLiveData<>(false);
    private final MutableLiveData<Boolean> _isMinimized = new MutableLiveData<>(false);
    private final MutableLiveData<Boolean> _isLoading = new MutableLiveData<>(false);
    private final SingleLiveEvent<String> _errorEvent = new SingleLiveEvent<>();
    private final SingleLiveEvent<Void> _exitEvent = new SingleLiveEvent<>();

    // ===== 对外暴露只读 LiveData =====
    public LiveData<RoomInfoBean> getRoomInfo() { return _roomInfo; }
    public LiveData<List<SeatInfoBean>> getSeatList() { return _seatList; }
    public LiveData<List<ChatMsgBean>> getMsgList() { return _msgList; }
    public LiveData<List<GiftMsgBean>> getGiftQueue() { return _giftQueue; }
    public LiveData<Boolean> getIsInRoom() { return _isInRoom; }
    public LiveData<Boolean> getIsMinimized() { return _isMinimized; }
    public LiveData<Boolean> getIsLoading() { return _isLoading; }
    public SingleLiveEvent<String> getErrorEvent() { return _errorEvent; }
    public SingleLiveEvent<Void> getExitEvent() { return _exitEvent; }

    // ===== 业务 API =====
    public void enterRoom(int roomId) {
        _isLoading.setValue(true);
        RoomApi.enterRoom(roomId, new Callback<RoomInfoBean>() {
            @Override public void onSuccess(RoomInfoBean data) {
                _roomInfo.setValue(data);
                _seatList.setValue(data.getSeatList());
                _isInRoom.setValue(true);
                _isMinimized.setValue(false);
                _isLoading.setValue(false);
            }
            @Override public void onError(String msg) {
                _errorEvent.setValue(msg);
                _isLoading.setValue(false);
            }
        });
    }

    public void exitRoom() {
        RoomApi.exitRoom(() -> {
            _isInRoom.setValue(false);
            _isMinimized.setValue(false);
            _roomInfo.setValue(null);
            _seatList.setValue(Collections.emptyList());
            _msgList.setValue(Collections.emptyList());
            _giftQueue.setValue(Collections.emptyList());
            _exitEvent.call();
        });
    }

    public void minimizeRoom() {
        if (Boolean.TRUE.equals(_isInRoom.getValue())) {
            _isMinimized.setValue(true);
        }
    }

    public void restoreRoom() {
        _isMinimized.setValue(false);
    }

    public void updateSeatList(List<SeatInfoBean> list) {
        _seatList.setValue(Collections.unmodifiableList(new ArrayList<>(list)));
    }

    public void addMessage(ChatMsgBean msg) {
        List<ChatMsgBean> current = _msgList.getValue();
        if (current == null) current = new ArrayList<>();
        current.add(msg);
        _msgList.setValue(Collections.unmodifiableList(new ArrayList<>(current)));
    }

    // 单例获取
    public static RoomRepository getInstance() {
        if (instance == null) {
            synchronized (RoomRepository.class) {
                if (instance == null) {
                    instance = new RoomRepository();
                }
            }
        }
        return instance;
    }
}
```

### 5.2 RoomViewModel（Activity 作用域）

```java
public class RoomViewModel extends ViewModel {
    private final RoomRepository repository = RoomRepository.getInstance();
    private final MediatorLiveData<RoomUiState> _uiState = new MediatorLiveData<>();
    public final LiveData<RoomUiState> uiState = _uiState;

    public RoomViewModel() {
        // 初始状态
        _uiState.setValue(new RoomUiState.Builder().build());

        // 聚合所有数据源
        _uiState.addSource(repository.getRoomInfo(), info -> emit(s -> s.withRoomInfo(info)));
        _uiState.addSource(repository.getSeatList(), list -> emit(s -> s.withSeatList(list)));
        _uiState.addSource(repository.getMsgList(), list -> emit(s -> s.withMsgList(list)));
        _uiState.addSource(repository.getGiftQueue(), list -> emit(s -> s.withGiftQueue(list)));
        _uiState.addSource(repository.getIsInRoom(), in -> emit(s -> s.withIsInRoom(in)));
        _uiState.addSource(repository.getIsMinimized(), min -> emit(s -> s.withIsMinimized(min)));
        _uiState.addSource(repository.getIsLoading(), load -> emit(s -> s.withIsLoading(load)));
    }

    private void emit(Function<RoomUiState.Builder, RoomUiState.Builder> mapper) {
        RoomUiState current = _uiState.getValue();
        RoomUiState.Builder builder = current != null ? current.toBuilder() : new RoomUiState.Builder();
        _uiState.setValue(mapper.apply(builder).build());
    }

    // 业务动作委托给 Repository
    public void enterRoom(int roomId) { repository.enterRoom(roomId); }
    public void exitRoom() { repository.exitRoom(); }
    public void minimizeRoom() { repository.minimizeRoom(); }
    public void restoreRoom() { repository.restoreRoom(); }
    public void sendMessage(String content) { repository.sendMessage(content); }

    // 一次性事件透传
    public SingleLiveEvent<String> getErrorEvent() { return repository.getErrorEvent(); }
    public SingleLiveEvent<Void> getExitEvent() { return repository.getExitEvent(); }
}
```

### 5.3 ForegroundServiceManager（前台服务自动管理）

```java
public class ForegroundServiceManager {
    private static final String TAG = "FgServiceMgr";

    public static void init(Application application) {
        RoomRepository repo = RoomRepository.getInstance();

        repo.getIsInRoom().observeForever(inRoom -> {
            if (Boolean.TRUE.equals(inRoom)) {
                startService(application);
            } else {
                stopService(application);
            }
        });

        repo.getRoomInfo().observeForever(info -> {
            if (info != null) {
                updateNotification(application, info);
            }
        });
    }

    private static void startService(Context context) {
        Intent intent = new Intent(context, IForegroundService.class);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            context.startForegroundService(intent);
        } else {
            context.startService(intent);
        }
    }

    private static void stopService(Context context) {
        Intent intent = new Intent(context, IForegroundService.class);
        context.stopService(intent);
    }

    private static void updateNotification(Context context, RoomInfoBean info) {
        Intent intent = new Intent(context, IForegroundService.class);
        intent.setAction(IForegroundService.ACTION_UPDATE_NOTIFICATION);
        intent.putExtra("room_name", info.getRoomName());
        intent.putExtra("room_id", info.getRoomId());
        context.startService(intent);
    }
}
```

### 5.4 IForegroundService 改造目标

```java
public class IForegroundService extends Service {
    public static final String ACTION_UPDATE_NOTIFICATION = "action_update_notification";

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (intent != null && ACTION_UPDATE_NOTIFICATION.equals(intent.getAction())) {
            String roomName = intent.getStringExtra("room_name");
            int roomId = intent.getIntExtra("room_id", 0);
            updateNotification(roomName, roomId);
        } else {
            startForeground(NOTIFICATION_ID, buildDefaultNotification());
        }
        return START_STICKY;
    }

    private Notification buildDefaultNotification() { /* 基础通知 */ }
    private void updateNotification(String roomName, int roomId) { /* 动态更新 */ }
}
```

### 5.5 RoomWindowManager 改造目标（LifecycleOwner）

```java
public class RoomWindowManager implements LifecycleOwner {
    private final LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
    private final RoomRepository repository = RoomRepository.getInstance();

    public void init(Application application) {
        lifecycleRegistry.setCurrentState(Lifecycle.State.CREATED);

        repository.getIsInRoom().observe(this, inRoom -> {
            if (!Boolean.TRUE.equals(inRoom)) {
                removeFloatWindow();
            }
        });

        repository.getIsMinimized().observe(this, minimized -> {
            if (Boolean.TRUE.equals(minimized) && Boolean.TRUE.equals(repository.getIsInRoom().getValue())) {
                showFloatWindow();
            } else {
                hideFloatWindow();
            }
        });

        repository.getRoomInfo().observe(this, info -> {
            if (info != null) updateFloatWindowInfo(info);
        });

        repository.getSeatList().observe(this, seats -> {
            if (seats != null) updateFloatWindowSeats(seats);
        });
    }

    @NonNull @Override public Lifecycle getLifecycle() { return lifecycleRegistry; }

    private void showFloatWindow() { lifecycleRegistry.setCurrentState(Lifecycle.State.RESUMED); }
    private void hideFloatWindow() { lifecycleRegistry.setCurrentState(Lifecycle.State.STARTED); }
    private void removeFloatWindow() { lifecycleRegistry.setCurrentState(Lifecycle.State.DESTROYED); }
}
```

### 5.6 BaseRoomView 改造目标

```java
public abstract class BaseRoomView extends FrameLayout implements LifecycleObserver {
    protected RoomViewModel viewModel;

    public BaseRoomView(@NonNull Context context) { super(context); }

    public void bindViewModel(RoomViewModel vm, LifecycleOwner owner) {
        this.viewModel = vm;
        vm.uiState.observe(owner, this::render);
        vm.getErrorEvent().observe(owner, this::onError);
        vm.getExitEvent().observe(owner, v -> onRoomExit());
    }

    protected abstract void render(RoomUiState state);
    protected abstract void onError(String msg);
    protected abstract void onRoomExit();
}
```

---

## 6. 迁移路线图

### 阶段一：基础设施搭建（2 天）

- [ ] 创建 `RoomUiState`、`SingleLiveEvent` 基础类。
- [ ] 创建 `RoomRepository`，迁移 `RoomDataManager` 核心数据持有逻辑。
- [ ] 创建 `RoomViewModel`，实现多数据源聚合。
- [ ] `RoomRepository` 与现有 API 层对接，保证双轨运行（旧接口兼容）。

### 阶段二：Service & 悬浮窗改造（2 天）

- [ ] 实现 `ForegroundServiceManager`，替换所有手动启停 `IForegroundService` 的代码。
- [ ] 改造 `IForegroundService` 为纯通知驱动，移除业务逻辑。
- [ ] 改造 `RoomWindowManager` 实现 `LifecycleOwner`，通过观察 `RoomRepository` 自动管理悬浮窗。
- [ ] 验证后台保活、小窗恢复、通知点击回房等场景。

### 阶段三：RoomView 层迁移（5 天）

- [ ] 改造 `BaseRoomView`，移除所有 Listener，新增 `bindViewModel()` 和 `render()`。
- [ ] 逐个迁移子类（`ChatView`, `SeatView`, `GiftView`, `ToolView` 等），每个半天。
- [ ] 处理一次性事件（Toast、弹窗、页面跳转）通过 `SingleLiveEvent` 触发。
- [ ] 处理列表增量更新（DiffUtil 或 ListAdapter）。

### 阶段四：清理与验收（3 天）

- [ ] 删除 `RoomDataManager` 及所有 `*Listener.java` 文件。
- [ ] 全链路回归测试：进房、退房、切后台、小窗、礼物、麦位、消息。
- [ ] 性能测试：内存泄漏检测、LiveData 订阅数量、UI 刷新频率。
- [ ] 编写架构约束文档，Code Review 规范。

---

## 7. 状态流转图

```
                    ┌─────────────┐
                    │   IDLE      │
                    │  (未在房间)  │
                    └──────┬──────┘
                           │ enterRoom()
                           ▼
                    ┌─────────────┐
                    │  LOADING    │
                    │  (进房中)    │
                    └──────┬──────┘
                           │ onSuccess
                           ▼
     ┌─────────────────────────────────────────┐
     │              IN_ROOM                    │
     │  (房间主界面，可进一步分为：)            │
     │  ┌──────────┐      ┌──────────┐        │
     │  │  NORMAL  │◄────►│ MINIMIZED│        │
     │  │ (正常展示)│      │ (小窗悬浮)│        │
     │  └────┬─────┘      └────┬─────┘        │
     └───────┼─────────────────┼──────────────┘
             │                 │
             │ exitRoom()      │ exitRoom()
             ▼                 ▼
                    ┌─────────────┐
                    │   EXITED    │
                    │  (已退房)    │
                    └─────────────┘
```

---

## 8. 文件变更清单

| 操作 | 文件路径 | 说明 |
|------|----------|------|
| **新建** | `RoomRepository.java` | 应用级数据仓库，唯一真相源 |
| **新建** | `RoomViewModel.java` | Activity 作用域，聚合状态 |
| **新建** | `RoomUiState.java` | 不可变房间 UI 状态 |
| **新建** | `SingleLiveEvent.java` | 一次性事件包装 |
| **新建** | `ForegroundServiceManager.java` | 前台服务自动管理 |
| **改造** | `IForegroundService.java` | 纯通知驱动，移除状态判断 |
| **改造** | `RoomWindowManager.java` | 实现 LifecycleOwner，观察 Repository |
| **改造** | `BaseRoomView.java` | 移除 Listener，改为观察 ViewModel |
| **改造** | `*RoomView.java` | 各子类实现 `render(RoomUiState)` |
| **删除** | `RoomDataManager.java` | 旧单例，1661 行 |
| **删除** | `*Listener.java` | 所有回调接口 |

---

## 9. 验收标准

1. **功能无损**：所有现有语聊房功能（进退房、麦位、消息、礼物、小窗、通知）保持正常。
2. **内存安全**：通过 LeakCanary 全场景检测，无 Activity/Fragment/View 内存泄漏。
3. **生命周期安全**：后台切前台、配置变更（旋转屏）、进程存活等场景状态正确恢复。
4. **性能指标**：
   - 进房首屏渲染时间 <= 原有水平。
   - 消息滚动 60fps，无卡顿。
   - LiveData 活跃观察者数量可控（<= 20 个）。
5. **代码规范**：
   - 无直接调用 `RoomDataManager` 的代码残留。
   - 所有 UI 更新必须通过 `RoomUiState` 驱动。
   - 单元测试覆盖 `RoomViewModel` 核心逻辑。

---

## 10. 风险与应对

| 风险 | 影响 | 应对措施 |
|------|------|----------|
| 迁移期间双轨运行代码膨胀 | 中 | 阶段一、二保持旧代码兼容，阶段四统一删除。 |
| LiveData 粘性导致事件重复 | 高 | 所有一次性事件必须使用 `SingleLiveEvent`。 |
| 悬浮窗生命周期异常 | 高 | `RoomWindowManager` 全面覆盖 onCreate/onDestroy 模拟。 |
| 不可变对象频繁创建 GC 压力 | 低 | `RoomUiState` 内部使用 Builder 复用，必要时引入数据类 diff。 |
| 多人协作冲突 | 中 | 按阶段拆分子任务，每阶段独立 Code Review 合并。 |

---

**预估工期**：4 阶段共 **12 人日**
**建议排期**：2 周（含测试与回归）
