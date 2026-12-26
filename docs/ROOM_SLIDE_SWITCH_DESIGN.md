# 语聊房上下滑动切换房间设计方案

## 一、项目背景与现状分析

### 1.1 当前架构

| 层级 | 关键类 | 职责 |
|---|---|---|
| **Activity 入口** | `ChatRoomActivity` | 单房间容器，接收 `RoomDetailsBean` 后初始化 |
| **UI 层** | `BaseRoomView` | 房间主界面（麦位、聊天、礼物、弹窗等） |
| **数据层** | `RoomDataManager` | 强单例，维护 TRTC/IM 连接、房间状态、麦位、聊天等 |
| **音视频层** | `TRTCCloudUtils` / `IMUtils` | 通过 `RoomDataManager` 统一进房/退房 |
| **悬浮窗** | `RoomWindowManager` | 监听 Activity 生命周期，显示最小化悬浮窗 |

### 1.2 关键瓶颈

| 瓶颈点 | 说明 | 影响 |
|---|---|---|
| `RoomDataManager` 强单例 | `clearData(true)` 会执行 `instance = null`，全局只能维护一个活跃房间 | 多房间共存时单例被销毁，导致状态丢失 |
| `BaseRoomView` 生命周期强耦合 | `onDetachedFromWindow` 中直接调用 `unRegister()` 并移除 IM 监听 | 不适合 ViewPager2/RecyclerView 复用场景 |
| 入口为单房间模式 | `ChatRoomActivity` 只接收单个 `RoomDetailsBean`，没有房间列表上下文 | 无法实现列表间无缝滑动切换 |
| 悬浮窗逻辑耦合 | `RoomWindowManager` 与 `ChatRoomActivity` 生命周期强绑定 | 切房时容易误触发悬浮窗显示/隐藏 |

---

## 二、方案总览

| 方案 | 核心思路 | 工作量 | 体验 | 推荐度 |
|---|---|---|---|---|
| **方案一（推荐）** | `ViewPager2` + `Fragment` 预加载，单活跃房间模式 | 中 | 优（接近抖音直播间） | ⭐⭐⭐ |
| 方案二 | `RecyclerView` + `PagerSnapHelper` | 较小 | 良 | ⭐⭐ |
| 方案三 | 手势识别 + `finish/start Activity` 模拟切换 | 最小 | 一般（有闪白） | ⭐ |

---

## 三、推荐方案：ViewPager2 + 单活跃房间模式

### 3.1 核心思路

- **UI 层预加载 3 个房间视图**（`ViewPager2.offscreenPageLimit = 1`），每个页面是一个 `RoomSlideFragment`。
- **数据/音视频层永远只维护当前活跃房间**，滑动到新页面时：退出旧房 → 进入新房。
- 未进入的房间只显示**封面预览层**（房间封面、标题、在线人数），进入后才加载 `BaseRoomView`。

### 3.2 架构图

```
ChatRoomActivity (入口容器)
└── ViewPager2 (纵向 orientation=VERTICAL, offscreenPageLimit=1)
    └── RoomSlideFragment × N
        ├── 封面预览层 (默认显示：封面、标题、在线人数)
        └── BaseRoomView (进房后显示，懒加载)
```

### 3.3 涉及文件清单

| 操作 | 文件路径 | 说明 |
|---|---|---|
| **新建** | `lib-ui/room-lib/.../fragment/RoomSlideFragment.java` | ViewPager2 的 Fragment 项，管理单个房间的懒加载 |
| **新建** | `lib-ui/room-lib/.../adapter/RoomSlideAdapter.java` | `FragmentStateAdapter`，绑定房间列表 |
| **修改** | `lib-ui/room-lib/.../activity/ChatRoomActivity.java` | 改为 ViewPager2 容器，管理房间列表和滑动切换逻辑 |
| **修改** | `lib-ui/room-lib/.../widget/room/BaseRoomView.java` | 增加 `enterRoom()` / `exitRoom()` / `onDestroyView()` 显式生命周期方法，解耦自动注销 |
| **修改** | `lib-ui/room-lib/.../widget/room/RoomDataManager.java` | 调整 `clearData()`，支持 Activity 内切房不销毁单例 |
| **修改** | `app/.../activity/MainActivity.java` | `GO_ROOM` 事件支持传入房间列表 + 当前索引 |
| **修改** | `app/.../fragment/RoomListFragment.java` | 点击房间时，把当前页列表数据传给 MainActivity |
| **修改** | `lib-ui/room-lib/.../res/layout/activity_live_room.xml` | 根布局改为 `ViewPager2` |

---

## 四、详细改造说明

### 4.1 ChatRoomActivity 改造为 ViewPager2 容器

#### 4.1.1 布局改造

```xml
<!-- lib-ui/room-lib/src/main/res/layout/activity_live_room.xml -->
<?xml version="1.0" encoding="utf-8"?>
<layout>
    <androidx.viewpager2.widget.ViewPager2
        android:id="@+id/viewPager"
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:orientation="vertical" />
</layout>
```

#### 4.1.2 启动参数扩展

```java
public class ChatRoomActivity extends BaseMVPActivity<ActivityLiveRoomBinding> {

    private static final String EXTRA_ROOM_LIST = "room_list";
    private static final String EXTRA_CURRENT_INDEX = "current_index";

    /**
     * 从房间列表进入
     */
    public static void start(Context context, List<RoomDetailsBean> roomList, int currentIndex) {
        Intent starter = new Intent(context, ChatRoomActivity.class);
        starter.putExtra(EXTRA_ROOM_LIST, new ArrayList<>(roomList));
        starter.putExtra(EXTRA_CURRENT_INDEX, currentIndex);
        starter.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        context.startActivity(starter);
    }

    /**
     * 单房间进入（保持兼容）
     */
    public static void start(Context context, RoomDetailsBean response) {
        List<RoomDetailsBean> list = new ArrayList<>();
        list.add(response);
        start(context, list, 0);
    }
}
```

#### 4.1.3 核心切房逻辑

```java
private int currentPosition = 0;
private List<RoomDetailsBean> roomList;

@Override
protected void onInitView() {
    roomList = (List<RoomDetailsBean>) getIntent().getSerializableExtra(EXTRA_ROOM_LIST);
    currentPosition = getIntent().getIntExtra(EXTRA_CURRENT_INDEX, 0);

    RoomSlideAdapter adapter = new RoomSlideAdapter(this, roomList);
    mBinding.viewPager.setAdapter(adapter);
    mBinding.viewPager.setOrientation(ViewPager2.ORIENTATION_VERTICAL);
    mBinding.viewPager.setOffscreenPageLimit(1);
    mBinding.viewPager.setCurrentItem(currentPosition, false);

    mBinding.viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
        @Override
        public void onPageSelected(int position) {
            switchToRoom(position);
        }
    });
}

/**
 * 切换到指定房间
 */
private void switchToRoom(int position) {
    RoomSlideFragment oldFragment = getFragment(currentPosition);
    RoomSlideFragment newFragment = getFragment(position);

    if (oldFragment != null) {
        oldFragment.exitRoom();
    }
    if (newFragment != null) {
        newFragment.enterRoom();
    }
    currentPosition = position;

    // 边界预加载更多房间
    if (position >= roomList.size() - 2) {
        loadMoreRooms();
    }
}

private RoomSlideFragment getFragment(int position) {
    return (RoomSlideFragment) getSupportFragmentManager()
            .findFragmentByTag("f" + position);
}

/**
 * 加载更多房间（复用 RoomListFragment 的分页逻辑）
 */
private void loadMoreRooms() {
    // TODO: 根据当前分类/标签，请求下一页房间列表
    // 请求成功后 roomList.addAll(newList);
    // adapter.notifyItemRangeInserted(...);
}
```

---

### 4.2 新建 RoomSlideFragment（懒加载核心）

每个 Fragment 维护两种状态：**封面预览态** vs **已进房态**。

```java
public class RoomSlideFragment extends Fragment {

    private ChatRoomListBean previewBean;   // 列表传入的基础数据
    private RoomDetailsBean roomDetails;    // 进房后的完整数据
    private boolean isEntered = false;
    private FragmentRoomSlideBinding binding;
    private BaseRoomView baseRoomView;

    public static RoomSlideFragment newInstance(ChatRoomListBean bean) {
        RoomSlideFragment fragment = new RoomSlideFragment();
        Bundle args = new Bundle();
        args.putSerializable("preview", bean);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentRoomSlideBinding.inflate(inflater, container, false);
        previewBean = (ChatRoomListBean) getArguments().getSerializable("preview");
        initPreview();
        return binding.getRoot();
    }

    /**
     * 初始化封面预览层
     */
    private void initPreview() {
        if (previewBean != null) {
            ImageLoader.loadNetImage(binding.ivCover.getContext(),
                    previewBean.getImage(), binding.ivCover);
            binding.tvTitle.setText(previewBean.getTitle());
            binding.tvOnlineNum.setText(previewBean.getPopularityNumStr());
        }
    }

    /**
     * 进入房间：请求详情 -> 进房 -> 显示 BaseRoomView
     */
    public void enterRoom() {
        if (isEntered || previewBean == null) return;

        // 请求房间详情
        ProRequest.get(requireActivity())
                .addParam("directSeedingId", previewBean.getId())
                .setUrl(BaseRequestApi.URL_CHAT_ROOM_DETAILS)
                .build()
                .postAsync(new ICallback<RoomDetailsBean>() {
                    @Override
                    public void onSuccess(RoomDetailsBean details) {
                        roomDetails = details;
                        isEntered = true;
                        showRoomContent(details);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        ToastUtils.showShort("进房失败：" + errorMsg);
                    }
                });
    }

    private void showRoomContent(RoomDetailsBean details) {
        // 隐藏封面，显示房间内容
        binding.layoutPreview.setVisibility(View.GONE);
        binding.layoutRoom.setVisibility(View.VISIBLE);

        // 初始化 BaseRoomView
        if (baseRoomView == null) {
            baseRoomView = new BaseRoomView(requireContext());
            binding.layoutRoom.addView(baseRoomView,
                    new FrameLayout.LayoutParams(MATCH_PARENT, MATCH_PARENT));
        }

        // 初始化 RoomDataManager（只清理旧房数据，不销毁单例）
        RoomDataManager.getInstance().switchRoom(); // 新增方法
        RoomDataManager.getInstance().initRoom(details);

        // 触发 Activity 层业务初始化
        if (getActivity() instanceof ChatRoomActivity) {
            ((ChatRoomActivity) getActivity()).onRoomDataReady(details);
        }
    }

    /**
     * 退出房间：只清理音视频与数据监听，保留 UI 封面层
     */
    public void exitRoom() {
        if (!isEntered) return;

        if (baseRoomView != null) {
            baseRoomView.onDestroyView(); // 显式销毁
        }

        RoomDataManager.getInstance().switchRoom(); // 退房但不销毁单例

        binding.layoutRoom.setVisibility(View.GONE);
        binding.layoutPreview.setVisibility(View.VISIBLE);
        isEntered = false;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        exitRoom();
        binding = null;
    }
}
```

#### Fragment 布局（`fragment_room_slide.xml`）

```xml
<FrameLayout
    android:layout_width="match_parent"
    android:layout_height="match_parent">

    <!-- 封面预览层 -->
    <LinearLayout
        android:id="@+id/layoutPreview"
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:orientation="vertical"
        android:gravity="center">

        <ImageView
            android:id="@+id/ivCover"
            android:layout_width="match_parent"
            android:layout_height="match_parent"
            android:scaleType="centerCrop" />

        <TextView
            android:id="@+id/tvTitle"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:textColor="@android:color/white"
            android:textSize="18sp" />

        <TextView
            android:id="@+id/tvOnlineNum"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:textColor="@android:color/white"
            android:textSize="14sp" />
    </LinearLayout>

    <!-- 房间内容层 -->
    <FrameLayout
        android:id="@+id/layoutRoom"
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:visibility="gone" />
</FrameLayout>
```

---

### 4.3 新建 RoomSlideAdapter

```java
public class RoomSlideAdapter extends FragmentStateAdapter {

    private final List<RoomDetailsBean> roomList;

    public RoomSlideAdapter(@NonNull FragmentActivity fragmentActivity,
                            List<RoomDetailsBean> roomList) {
        super(fragmentActivity);
        this.roomList = roomList;
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        return RoomSlideFragment.newInstance(roomList.get(position));
    }

    @Override
    public int getItemCount() {
        return roomList.size();
    }
}
```

---

### 4.4 BaseRoomView 关键改造

当前 `BaseRoomView` 在 `onDetachedFromWindow` 中强制注销所有监听，不适合 ViewPager2 复用场景。

#### 4.4.1 移除/改造自动注销逻辑

```java
@Override
protected void onDetachedFromWindow() {
    super.onDetachedFromWindow();
    // 原逻辑：直接注销所有监听（不适合复用）
    // onDestroyView(); // <-- 删除此行

    // 改为只发送生命周期事件，由外部显式控制注销
    mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
    mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
    mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
}

/**
 * 显式销毁方法：由 RoomSlideFragment / ChatRoomActivity 控制调用
 */
public void onDestroyView() {
    RoomDataManager.getInstance().unRegister();
    V2TIMManager.getConversationManager().removeConversationListener(unreadListener);
    // 清理弹窗引用，防止泄漏
    if (roomUserCardPop != null) {
        roomUserCardPop.dismiss();
        roomUserCardPop = null;
    }
    // 停止动画
    rotationAnimator.pauseRotate();
}
```

---

### 4.5 RoomDataManager 关键改造

当前 `clearData(true)` 会把 `instance = null`，在 ViewPager2 复用 Fragment 中会导致：

- 新 Fragment 调用 `getInstance()` 拿到新实例（可以工作）。
- 但旧 Fragment 中如果还有异步回调引用旧的 `dataListener`，会 NPE。

#### 4.5.1 新增方法

```java
/**
 * 切换房间时调用：清理旧房间数据，退出 TRTC/IM，但保留单例。
 * 用于 ViewPager2 上下滑动切换房间场景。
 */
public void switchRoom() {
    // 退出当前房间的音视频和 IM
    exitTrtc(true);

    // 清理房间相关数据（但不销毁单例）
    chatMsgBeans.clear();
    roomDetails = null;
    onlineUsers.clear();
    roomSeatBeans.clear();
    gameSeatBeans.clear();
    redPackets.clear();
    wishListBeans.clear();
    shortcuts.clear();
    pkInfoBean = null;
    isPKMode = false;
    isApplyWheat = false;
    musicBean = null;

    // 清空所有监听（防止旧 Fragment 收到回调）
    dataListener = null;
    roomListener = null;
    chatMsgListener = null;
    musicListener = null;
    musicRefreshListener = null;
    gameListener = null;
}

/**
 * 完全退出应用/Activity 销毁时调用
 */
public void clearData(boolean isExit) {
    exitTrtc(isExit);
    if (isExit) {
        chatMsgBeans.clear();
        roomDetails = null;
        instance = null; // 仅在完全退出时销毁单例
    }
}
```

---

### 4.6 MainActivity 入口适配

当前 `MainActivity` 收到 `GO_ROOM` 后只拿单个 `directId`。需要支持两种情况：

1. **从房间列表进入**：传递房间列表 + 索引。
2. **从其他位置进入（如弹幕、分享）**：只传单个 `directId`，`ChatRoomActivity` 自动构建单房间列表。

#### 4.6.1 GO_ROOM 事件处理修改

```java
if (event.getType() == GO_ROOM) {
    if (!mAntiRepeatClickHelper.isNotFastClick()) {
        return;
    }

    Map<String, String> data = (Map<String, String>) event.getData();
    String directId = data.get("directId");
    String userId = ObjectUtils.isNotEmpty(data.get("userId")) ? data.get("userId") : "";

    // 获取列表上下文（各列表页传入）
    Object extraList = event.getExtra("room_list");
    int index = event.getExtra("index", 0);

    if (extraList instanceof List && !((List<?>) extraList).isEmpty()) {
        // 批量进入模式
        List<RoomDetailsBean> detailsList = convertPreviewToDetails((List<ChatRoomListBean>) extraList);
        ChatRoomActivity.start(mActivity, detailsList, index);
    } else {
        // 单房间进入模式（保持原有逻辑）
        getChatRoom(userId, directId, 0);
    }
}
```

#### 4.6.2 列表页面适配（RoomListFragment）

```java
homeRoomAdapter.setOnItemClickListener((adapter, view, position) -> {
    List<ChatRoomListBean> data = homeRoomAdapter.getData();
    Map<String, Object> params = new HashMap<>();
    params.put("directId", data.get(position).getId());

    // 新增：携带列表上下文
    MessageEvent event = new MessageEvent<>(MessageEvent.GO_ROOM, params);
    event.putExtra("room_list", data);
    event.putExtra("index", position);
    EventBus.getDefault().post(event);
});
```

---

## 五、简化方案

### 5.1 方案二：RecyclerView + PagerSnapHelper

如果不想引入 Fragment 改造，可以直接在 `ChatRoomActivity` 中用纵向 `RecyclerView`：

```java
RecyclerView recyclerView = findViewById(R.id.recyclerView);
recyclerView.setLayoutManager(new LinearLayoutManager(this));
new PagerSnapHelper().attachToRecyclerView(recyclerView);
```

- **Adapter** 每个 item 就是一个全屏的 `BaseRoomView` 包装器。
- `SnapHelper` 保证每次滑动只停在一个房间。
- 通过 `RecyclerView.OnScrollListener` + `LayoutManager.findFirstCompletelyVisibleItemPosition()` 判断当前房间。

| 优点 | 缺点 |
|---|---|
| 改动最小，不拆 Fragment | View 复用可能导致 `BaseRoomView` 生命周期混乱 |
| 无需担心 Fragment 事务 | 需精细控制 `BaseRoomView` 的 enter/exit |

### 5.2 方案三：手势识别 + Activity 重启（工作量最小）

在 `BaseRoomView` 中监听上下滑手势：

```java
gestureDetector = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() {
    @Override
    public boolean onFling(MotionEvent e1, MotionEvent e2, float vx, float vy) {
        if (Math.abs(vy) > Math.abs(vx) && Math.abs(vy) > 1000) {
            if (getActivity() instanceof ChatRoomActivity) {
                ((ChatRoomActivity) getActivity()).switchToAdjacentRoom(vy < 0 ? 1 : -1);
            }
            return true;
        }
        return false;
    }
});
```

`ChatRoomActivity` 收到指令后，带目标房间参数重新 `start()` 自身并 `finish()`，配合转场动画模拟滑动效果。

| 优点 | 缺点 |
|---|---|
| 几乎不改架构，1-2 天可完成 | 不是无缝切换，Activity 重启有闪白 |
| 兼容现有所有逻辑 | 无法预加载，每次切换都有网络等待 |

---

## 六、风险与建议

| 风险点 | 影响 | 建议 |
|---|---|---|
| `RoomDataManager` 单例被重置 | 新房间状态混乱 | 切房时调用 `switchRoom()`，不要 `instance = null` |
| TRTC 退房/进房耗时 | 切换卡顿、黑屏 | 滑动期间先显示封面层，等 `enterRoom` 成功后再显示 `BaseRoomView` |
| 快速连续滑动 | 频繁进退房 | `ViewPager2` 自带滑动拦截，再配 `onPageSelected` 防抖（如 500ms 内只切一次） |
| 悬浮窗冲突 | 切房时误触发最小化 | `ChatRoomActivity` 内切房不走 `RoomWindowManager.hide()`，直接 Activity 内管理 |
| 内存泄漏 | `BaseRoomView` 中 XPopup、Glide、动画未清理 | 在 `onDestroyView()` 中显式清理所有弹窗和动画 |
| 边界房间不足 | 滑到底部无法继续 | `onPageSelected` 中判断 `position >= size - 2` 时自动请求下一页 |

---

## 七、推荐实施步骤

| 步骤 | 内容 | 预估时间 |
|---|---|---|
| 1 | 改造 `RoomDataManager`：新增 `switchRoom()`，区分 "切房清理" 与 "完全退出" | 0.5 天 |
| 2 | 改造 `BaseRoomView`：增加显式 `onDestroyView()`，移除 `onDetachedFromWindow` 的强制注销 | 0.5 天 |
| 3 | 新建 `RoomSlideFragment` + `RoomSlideAdapter` | 1 天 |
| 4 | 改造 `ChatRoomActivity` 为 `ViewPager2` 容器，实现纵向滑动与切房逻辑 | 1 天 |
| 5 | 修改 `MainActivity` 和 `RoomListFragment` 入口，支持传入列表 | 0.5 天 |
| 6 | 边界加载更多 + 联调测试 + 性能优化 | 1 天 |

**总计约 4-5 天可完成推荐方案的核心功能。**

---

## 八、附录

### 8.1 当前关键文件路径速查

```
lib-ui/room-lib/src/main/java/com/benben/room/activity/ChatRoomActivity.java
lib-ui/room-lib/src/main/java/com/benben/room/widget/room/BaseRoomView.java
lib-ui/room-lib/src/main/java/com/benben/room/widget/room/RoomDataManager.java
lib-ui/room-lib/src/main/java/com/benben/room/widget/room/RoomWindowManager.java
lib-ui/room-lib/src/main/res/layout/activity_live_room.xml
app/src/main/java/com/benben/frame/ui/MainActivity.java
app/src/main/java/com/benben/frame/ui/home/fragment/RoomListFragment.java
widget/src/main/java/com/benben/bean/ChatRoomListBean.java
```

### 8.2 当前房间类型对照

| roomType | 含义 |
|---|---|
| 0 | 娱乐房 |
| 1 | 陪伴房 |
| 2 | 开黑房 |
| 3 | 娱乐厅 |
| 4 | 电台 |
| 5 | 派单厅 |
| 6 | 扩列厅 |
| 7 | 相亲厅 |
| 8 | 星球房 |
| 9 | 点唱厅-普通 |
| 98 | 点唱厅-老板 |
| 99 | 结婚厅 |
| 100 | 拍拍房 |
