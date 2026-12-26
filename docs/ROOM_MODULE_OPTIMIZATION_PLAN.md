# 房间模块（room-lib）优化方案

> 基于 `BaseRoomView`（1969行）、`RoomDataManager`（1666行）、`LiveVideoPresenter`（1666行）、`ChatRoomActivity`（766行）的代码梳理与架构分析。

---

## 一、架构层优化（高优先级）

### 1. RoomDataManager 单例职责拆分

**现状问题**：`RoomDataManager` 是一个 1666 行的"上帝类"，同时承担以下职责：
- 数据存储（房间详情、麦位、在线用户、聊天记录等）
- TRTC 音视频管理（进房/退房/音频路由）
- IM 自定义消息接收与分发
- 业务逻辑计算（上麦/下麦/送礼/PK 等）
- UI 更新通知调度

**拆分方案**：

```
RoomDataManager          → 保留为纯数据仓库（房间详情、麦位、在线用户等状态数据）
├── RoomStateHolder        // 房间状态机（PK/拍卖/游戏中等互斥状态管理）
├── RoomTRTCManager        // TRTC 进房/退房/音频路由（从当前混合逻辑中剥离）
├── RoomIMDispatcher       // IM 自定义消息分类路由（替代内部巨型 switch/if-else）
├── RoomBusinessProcessor  // 业务逻辑（上麦/下麦/送礼物/红包等流程编排）
└── RoomUIEventBus         // UI 事件总线（替代现有的 N 个 Listener 接口）
```

**预期收益**：单一职责化，每个类可控在 300~500 行以内，降低维护成本与引入 Bug 的概率。

---

### 2. BaseRoomView 组件化解耦

**现状问题**：`BaseRoomView` 是一个 1969 行的巨型 View，内部包含：
- 聊天区、麦位区（9人/视频/拍卖模式切换）
- 底部功能栏、弹幕、PK 区
- 游戏区、礼物动效、红包弹窗、Banner 轮播等

所有逻辑耦合在一个类中，导致内存占用大、绘制层级深、难以单元测试。

**拆分方案**（按职责拆分为独立组件，通过接口与 `RoomDataManager` 通信）：

```
BaseRoomView
├── ChatComponent          // 聊天消息列表 + 快捷语输入
├── SeatComponent          // 麦位区域（9人/视频/拍卖等模式切换）
├── BottomBarComponent     // 底部功能栏（麦/相机/礼物/更多）
├── GiftEffectComponent    // 礼物动效（SVGA/大礼物全屏）
├── PkComponent            // PK 区域视图
└── GameBannerComponent    // 顶部游戏横幅
```

每个组件独立维护自身 UI 状态，通过 `RoomStateHolder` 订阅所需数据子集，避免全量刷新。

---

### 3. Presenter → MVVM + Repository 迁移

**现状问题**：
- `LiveVideoPresenter` 1666 行，混合网络请求、业务逻辑、View 回调
- `BaseMVPActivity` 未提供 Presenter 生命周期自动绑定（`attachView`/`detachView`）
- 网络请求直接使用 `ProRequest.get(ActivityUtils.getTopActivity())`，隐式依赖当前栈顶 Activity

**迁移方案**：

| 层级 | 职责 | 说明 |
|------|------|------|
| **Repository** | 封装网络请求 | `RoomRepository` 统一管理 `ProRequest`、缓存、错误重试，持有 Application Context |
| **ViewModel** | 管理 UI 状态 | 使用 `ViewModel` + `LiveData/StateFlow`，生命周期自动感知 |
| **UI 层** | 纯渲染 | `BaseRoomView` 各组件通过 `LifecycleOwner` 绑定 ViewModel 数据流 |

**短期过渡**：若无法整体迁移，先统一 Presenter 生命周期（`attachView`/`detachView` 在 Activity/Fragment 中强制自动调用）。

---

## 二、数据流与状态管理优化

### 4. 统一状态管理（替代分散的 boolean + Listener）

**现状问题**：`RoomDataManager` 内有大量独立 boolean 标志：

```java
private boolean isPKMode;
private boolean isApplyWheat;
private boolean isShowDanMu;
private boolean isOpenGiftEffect;
private boolean isOpenMic;
private boolean isOpenMute;
// ... 等 10+ 个标志位
```

配合 7+ 个 Listener 接口，状态变化时通知混乱，极易出现状态不一致。

**方案**：引入房间统一状态对象（不可变状态快照）：

```java
class RoomState {
    RoomMode mode;               // 普通/9麦/视频/PK 等
    SeatState seatState;         // 麦位状态
    boolean isMicOpen;
    boolean isMuted;
    boolean isPkMode;
    // ...
}
```

`RoomStateHolder` 维护单一 `StateFlow<RoomState>`，各组件按需订阅字段变化，消除 N 个 Listener 回调。

---

### 5. 消息队列与节流机制升级

**现状问题**：
- `UpdateThrottler` 使用 `HashMap<String, Runnable>` 做合并，主线程循环执行多个 Runnable 仍有卡顿风险
- 高频 IM 消息（在线人数更新、礼物消息、心跳消息）可能触发过多 UI 刷新

**优化方案**：
- **按消息类型分级**：即时消息（聊天）立即刷新；聚合消息（在线人数/礼物贡献榜）1~2 秒合并刷新一次
- **IM 消息队列化**：`RoomIMDispatcher` 内引入 `Channel/队列`，区分 UI 关键路径与非关键路径
- **聊天列表优化**：`RoomChatMessageAdapter` 若未使用 `ListAdapter` + `DiffUtil`，建议替换以提升长列表性能

---

## 三、生命周期与内存优化

### 6. Presenter / EventBus / 弹窗 生命周期统一托管

**现状问题**：
- `InvitePkWaitPop`、`AddAuctionPop` 等多个 Popup 内自行 `EventBus.register`，泄漏风险高
- `LiveVideoPresenter` 内无 `detachView`，Activity 销毁后仍可能持有 View 引用
- TRTC/IM 资源释放与 Activity 生命周期耦合在多处

**方案**：

- **建立 `RoomLifecycleCoordinator`**：在 `ChatRoomActivity.onDestroy` / `RoomWindowManager.hide(true)` 时统一释放所有资源
- **Popup 抽象基类 `BaseRoomPop`**：内部自动处理 EventBus 注册/反注册，绑定 Activity 生命周期
- **资源释放解耦**：最小化时保留 TRTC/IM 连接；完全退出时由 `RoomLifecycleCoordinator` 统一销毁

---

### 7. 图片与动效资源优化

**现状问题**：
- `BaseRoomView` 中 Glide 加载背景图、Banner、头像等，多张大图同时驻留内存
- 大礼物 SVGA 动效、转盘动画等持续消耗内存，无上限控制

**方案**：
- **背景图按房间类型缓存**：使用 `LruCache`，切换房间时优先复用缓存
- **SVGA 动效播放队列**：引入内存上限（同时最多 2 个大礼物动效），退出房间时清空待播放队列
- **浮窗模式降级**：`RoomWindowView` 浮窗中暂停背景图加载，仅保留主播头像和基本音频状态指示

---

## 四、最小化浮窗场景专项优化

### 8. 浮窗与主房间状态同步机制重构

**现状问题**：
- `RoomWindowManager` 通过 `ActivityLifecycleCallbacks` 在每个 Activity 上 attach/detach View
- 房间状态（如 PK 结果、礼物飘屏）在浮窗模式下可能不同步或过度刷新

**方案**：

- **`RoomWindowView` 订阅精简状态**：不再直接读取 `RoomDataManager` 全量数据，改为订阅 `RoomMiniState`（仅头像/昵称/音频状态/PK 状态）
- **浮窗模式消息降级**：非关键消息（聊天/小礼物）降级为不处理，仅保留：进出房/下麦/PK 结束/房间关闭等关键事件
- **状态全量同步**：提供 `RoomWindowManager.suspend()` / `RoomWindowManager.resume()`，在回到 `ChatRoomActivity` 时做一次状态全量同步，避免浮窗期间漏掉 UI 更新

---

## 五、代码质量与可测试性

### 9. 接口回调标准化

**现状问题**：模块内存在大量自定义 Listener 接口（`DataStateListener`、`RoomMusicListener`、`GameListener` 等共 7+ 个），且多为匿名内部类，极易持有外部 Activity/View 引用。

**短期方案**：全部改为 `WeakReference` 持有 + 空安全检查，已在内存泄漏优化中部分实施。
**长期方案**：迁移为 `LiveData/Flow` 或统一事件总线，彻底消除回调接口持有链。

---

### 10. 网络层统一封装

**现状问题**：
- 网络请求直接在 Presenter 中写 `ProRequest.get(ActivityUtils.getTopActivity())...`
- 错误处理分散，每个接口自行处理
- 隐式依赖当前栈顶 Activity，最小化/后台时易出问题

**方案**：
- **统一 `RoomRepository`**：内部持有 Application 级 Context，不依赖 `ActivityUtils.getTopActivity()`
- **错误码统一拦截**：如房间已关闭、被踢出房、Token 失效等，在 Repository 层统一处理，通过统一状态通知 UI
- **请求生命周期绑定**：请求与 `LifecycleOwner` 绑定，页面销毁时自动取消

---

## 六、推荐实施优先级

| 优先级 | 优化项 | 预期收益 |
|--------|--------|----------|
| **P0** | `RoomDataManager` 职责拆分 | 降低单类复杂度，解决状态管理混乱 |
| **P0** | `BaseRoomView` 组件化 | 提升 UI 可维护性，降低内存泄漏面 |
| **P1** | 统一生命周期协调器 | 彻底解决最小化/退出场景资源释放问题 |
| **P1** | 消息队列分级 + 节流升级 | 减少主线程卡顿，提升房间流畅度 |
| **P2** | Presenter→MVVM 过渡 | 长期架构健康，提升可测试性 |
| **P2** | 图片/动效资源管控 | 降低 OOM 概率，优化低端机表现 |

---

## 附录：当前模块核心类规模

| 类名 | 代码行数 | 职责 |
|------|----------|------|
| `BaseRoomView.java` | 1969 | 房间主视图（聊天/麦位/礼物/PK/游戏等） |
| `RoomDataManager.java` | 1666 | 数据/IM/TRTC/业务逻辑/UI通知 |
| `LiveVideoPresenter.java` | 1666 | 网络请求/业务逻辑/View回调 |
| `ChatRoomActivity.java` | 766 | Activity 生命周期/弹窗管理/事件分发 |

---

*文档生成日期：2026-05-20*
