package com.benben.room.widget.pk;

import android.app.Activity;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.frame.base.utils.permission.PermissionInterceptor;
import com.benben.picture.selectgvimage.picture.ImageLoaderUtils;
import com.benben.room.R;
import com.benben.room.bean.PkInfoBean;
import com.benben.room.bean.RoomDetailsBean;
import com.benben.room.databinding.ItemPkUserNewBinding;
import com.benben.room.utils.IMUtils;
import com.benben.room.widget.room.RoomDataManager;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.Utils;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.XXPermissions;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.trtc.TRTCCloud;
import com.tencent.trtc.TRTCCloudDef;
import com.yanzhenjie.permission.runtime.Permission;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * pk布局，2到6人pk
 */
public class PKVideoLayout extends ViewGroup {
    private static final String TAG = "PKLayout";
    private int mSpacing = 0; // 间距
    private PkInfoBean videoPkRoomBean;
    private HashMap<String, ItemPkUserNewBinding> pkUserList;
    private OnPkVideoListener onPkVideoListener;
    private PkInfoBean.DirectPkUserListDTO roomPkSeatBean;

    public PKVideoLayout(Context context) {
        super(context);
        init();
    }

    public PKVideoLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public void setData(TRTCCloud mCloud, RoomDetailsBean mRoomDetailsBean, PkInfoBean videoPkRoomBean) {
        this.videoPkRoomBean = videoPkRoomBean;
        List<PkInfoBean.DirectPkUserListDTO> directPkUserList = videoPkRoomBean.getDirectPkUserList();
        String mRoomId = mRoomDetailsBean.getId();
        int isManager = mRoomDetailsBean.getUserIdentity();
        if (isManager == 0) {
            mCloud.switchRole(TRTCCloudDef.TRTCRoleAnchor);
            for (PkInfoBean.DirectPkUserListDTO roomPkSeatBean : directPkUserList) {
                String userId = roomPkSeatBean.getUserId();
                String directId11 = roomPkSeatBean.getDirectId();
                if (!mRoomId.equals(directId11)) {
                    JSONObject jsonObj = new JSONObject();
                    try {
                        jsonObj.put("strRoomId", IMUtils.groupIM + directId11);
                        jsonObj.put("userId", userId);
                    } catch (JSONException e) {
                        LogUtils.e(TAG, e.getLocalizedMessage());
                    }
                    mCloud.ConnectOtherRoom(jsonObj.toString());
                } else {
                    this.roomPkSeatBean = roomPkSeatBean;
                }
            }
        }
    }


    private void init() {
        mSpacing = (int) TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP, mSpacing, getResources().getDisplayMetrics());
        pkUserList = new HashMap<>();

    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int width = MeasureSpec.getSize(widthMeasureSpec);
        int height = MeasureSpec.getSize(heightMeasureSpec);
        int count = getChildCount();

        if (count == 0 || count == 1) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            return;
        }
        switch (count) {
            case 2:
                measureTwoChildren(width, height);
                break;
            case 3:
                measureThreeChildren(width, height);
                break;
            case 4:
                measureFourChildren(width, height);
                break;
            case 5:
                measureFiveChildren(width, height);
                break;
            case 6:
                measureSixChildren(width, height);
                break;
        }
        setMeasuredDimension(width, height);
    }

    private void measureTwoChildren(int parentWidth, int parentHeight) {
        int childWidth = (parentWidth - mSpacing) / 2;
        for (int i = 0; i < 2; i++) {
            View child = getChildAt(i);
            measureChild(child, MeasureSpec.makeMeasureSpec(childWidth, MeasureSpec.EXACTLY),
                    MeasureSpec.makeMeasureSpec(parentHeight, MeasureSpec.EXACTLY));
        }
    }

    private void measureThreeChildren(int parentWidth, int parentHeight) {
        View mainView = getChildAt(0);
        int mainWidth = (int) (parentWidth * 0.67);
        measureChild(mainView, MeasureSpec.makeMeasureSpec(mainWidth, MeasureSpec.EXACTLY),
                MeasureSpec.makeMeasureSpec(parentHeight, MeasureSpec.EXACTLY));

        int remainingWidth = parentWidth - mainWidth - mSpacing;
        int itemHeight = (parentHeight - mSpacing) / 2;
        for (int i = 1; i < 3; i++) {
            View child = getChildAt(i);
            measureChild(child, MeasureSpec.makeMeasureSpec(remainingWidth, MeasureSpec.EXACTLY),
                    MeasureSpec.makeMeasureSpec(itemHeight, MeasureSpec.EXACTLY));
        }
    }

    @Override
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
        int count = getChildCount();
        switch (count) {
            case 2:
                layoutTwoChildren();
                break;
            case 3:
                layoutThreeChildren();
                break;
            case 4:
                layoutFourChildren();
                break;
            case 5:
                layoutFiveChildren();
                break;
            case 6:
                layoutSixChildren();
                break;
        }
    }

    private void layoutTwoChildren() {
        int width = getWidth();
        int height = getHeight();
        int childWidth = (width - mSpacing) / 2;

        View child1 = getChildAt(0);
        child1.layout(0, 0, childWidth, height);

        View child2 = getChildAt(1);
        child2.layout(childWidth + mSpacing, 0, width, height);
    }

    private void layoutThreeChildren() {
        int width = getWidth();
        int height = getHeight();

        View mainView = getChildAt(0);
        int mainWidth = (int) (width * 0.67);
        mainView.layout(0, 0, mainWidth, height);

        int remainingWidth = width - mainWidth;
        int itemHeight = (height - mSpacing) / 2;

        View rightTop = getChildAt(1);
        rightTop.layout(mainWidth + mSpacing, 0, width, itemHeight);

        View rightBottom = getChildAt(2);
        rightBottom.layout(mainWidth + mSpacing, itemHeight + mSpacing, width, height);
    }

    private void measureFourChildren(int parentWidth, int parentHeight) {
        // 主视图测量
        View mainView = getChildAt(0);
        int mainWidth = (int) (parentWidth * 0.67);
        measureChild(mainView,
                MeasureSpec.makeMeasureSpec(mainWidth, MeasureSpec.EXACTLY),
                MeasureSpec.makeMeasureSpec(parentHeight, MeasureSpec.EXACTLY));

        // 右侧三个视图测量
        int remainingWidth = parentWidth - mainWidth - mSpacing;
        int itemHeight = (parentHeight - 2 * mSpacing) / 3; // 三个间距项

        for (int i = 1; i < 4; i++) {
            View child = getChildAt(i);
            measureChild(child,
                    MeasureSpec.makeMeasureSpec(remainingWidth, MeasureSpec.EXACTLY),
                    MeasureSpec.makeMeasureSpec(itemHeight, MeasureSpec.EXACTLY));
        }
    }

    // 布局逻辑
    private void layoutFourChildren() {
        final int width = getWidth();
        final int height = getHeight();

        // 主视图布局
        View mainView = getChildAt(0);
        int mainWidth = (int) (width * 0.67);
        mainView.layout(0, 0, mainWidth, height);

        // 右侧三个视图布局
        int remainingWidth = width - mainWidth;
        int itemHeight = (height - 2 * mSpacing) / 3; // 计算实际显示高度

        for (int i = 1; i < 4; i++) {
            View child = getChildAt(i);
            int top = (i - 1) * (itemHeight + mSpacing);
            int bottom = top + itemHeight;

            // 边界保护
            bottom = Math.min(bottom, height);

            child.layout(
                    mainWidth + mSpacing,    // left
                    top,                    // top
                    width,                  // right
                    bottom                  // bottom
            );
        }
    }

    // 5人布局测量
    private void measureFiveChildren(int parentWidth, int parentHeight) {
        // 主视图测量（45%宽度）
        View mainView = getChildAt(0);
        int mainWidth = (int) (parentWidth * 0.45);
        measureChild(mainView,
                MeasureSpec.makeMeasureSpec(mainWidth, MeasureSpec.EXACTLY),
                MeasureSpec.makeMeasureSpec(parentHeight, MeasureSpec.EXACTLY));

        // 右侧四个视图测量（2x2网格）
        int remainingWidth = parentWidth - mainWidth - mSpacing;
        int cellWidth = (remainingWidth - mSpacing) / 2; // 两列间距
        int cellHeight = (parentHeight - mSpacing) / 2;  // 两行间距

        for (int i = 1; i < 5; i++) {
            View child = getChildAt(i);
            measureChild(child,
                    MeasureSpec.makeMeasureSpec(cellWidth, MeasureSpec.EXACTLY),
                    MeasureSpec.makeMeasureSpec(cellHeight, MeasureSpec.EXACTLY));
        }
    }

    // 5人布局定位
    private void layoutFiveChildren() {
        final int width = getWidth();
        final int height = getHeight();

        // 主视图布局
        View mainView = getChildAt(0);
        int mainWidth = (int) (width * 0.45);
        mainView.layout(0, 0, mainWidth, height);

        // 右侧网格布局
        int startX = mainWidth + mSpacing;
        int cellWidth = (width - mainWidth - 2 * mSpacing) / 2;
        int cellHeight = (height - mSpacing) / 2;

        int[][] positions = {
                {startX, 0},                     // 位置1 (列0, 行0)
                {startX + cellWidth + mSpacing, 0}, // 位置2 (列1, 行0)
                {startX, cellHeight + mSpacing},    // 位置3 (列0, 行1)
                {startX + cellWidth + mSpacing, cellHeight + mSpacing} // 位置4 (列1, 行1)
        };

        for (int i = 1; i < 5; i++) {
            View child = getChildAt(i);
            int col = (i - 1) % 2;
            int row = (i - 1) / 2;

            int left = startX + col * (cellWidth + mSpacing);
            int top = row * (cellHeight + mSpacing);
            int right = left + cellWidth;
            int bottom = top + cellHeight;

            child.layout(left, top, right, bottom);
        }
    }

    // 6人布局测量
    private void measureSixChildren(int parentWidth, int parentHeight) {
        // 主视图测量（宽2/3，高2/3）
        View mainView = getChildAt(0);
        int mainWidth = (int) (parentWidth * 0.67);
        int mainHeight = (int) (parentHeight * 0.67);
        measureChild(mainView,
                MeasureSpec.makeMeasureSpec(mainWidth, MeasureSpec.EXACTLY),
                MeasureSpec.makeMeasureSpec(mainHeight, MeasureSpec.EXACTLY));

        // 右侧两视图测量
        int rightWidth = parentWidth - mainWidth - mSpacing;
        int rightHeight = mainHeight / 2 - mSpacing / 2;
        for (int i = 1; i < 3; i++) {
            View child = getChildAt(i);
            measureChild(child,
                    MeasureSpec.makeMeasureSpec(rightWidth, MeasureSpec.EXACTLY),
                    MeasureSpec.makeMeasureSpec(rightHeight, MeasureSpec.EXACTLY));
        }

        // 底部三视图测量
        int bottomWidth = (parentWidth - 2 * mSpacing) / 3;
        int bottomHeight = parentHeight - mainHeight - mSpacing;
        for (int i = 3; i < 6; i++) {
            View child = getChildAt(i);
            measureChild(child,
                    MeasureSpec.makeMeasureSpec(bottomWidth, MeasureSpec.EXACTLY),
                    MeasureSpec.makeMeasureSpec(bottomHeight, MeasureSpec.EXACTLY));
        }
    }

    // 6人布局定位
    private void layoutSixChildren() {
        final int width = getWidth();
        final int height = getHeight();

        // 主视图布局
        View mainView = getChildAt(0);
        int mainWidth = (int) (width * 0.67);
        int mainHeight = (int) (height * 0.67);
        mainView.layout(0, 0, mainWidth, mainHeight);

        // 右侧垂直两视图
        int rightWidth = width - mainWidth - mSpacing;
        int rightItemHeight = (mainHeight - mSpacing) / 2;

        // 右侧第一个视图
        View rightTop = getChildAt(1);
        rightTop.layout(
                mainWidth + mSpacing,
                0,
                width,
                rightItemHeight
        );

        // 右侧第二个视图
        View rightBottom = getChildAt(2);
        rightBottom.layout(
                mainWidth + mSpacing,
                rightItemHeight + mSpacing,
                width,
                mainHeight
        );

        // 底部三视图
        int bottomStartY = mainHeight + mSpacing;
        int bottomItemWidth = (width - 2 * mSpacing) / 3;

        for (int i = 3; i < 6; i++) {
            int index = i - 3;
            int left = index * (bottomItemWidth + mSpacing);
            View child = getChildAt(i);
            child.layout(
                    left,
                    bottomStartY,
                    left + bottomItemWidth,
                    height
            );
        }
    }


    /**
     * 移除用户
     */
    public void removePkUser(PkInfoBean videoPkRoomBean) {
        List<PkInfoBean.DirectPkUserListDTO> directPkUserList = videoPkRoomBean.getDirectPkUserList();
        List<PkInfoBean.DirectPkUserListDTO> directPkUserList1 = this.videoPkRoomBean.getDirectPkUserList();
        Set<String> roomPkSeatBeans = pkUserList.keySet();
        List<String> directIdList = new ArrayList<>();
        SpannableStringBuilder stringBuilder = SpannableStringBuilder.valueOf("");
        for (String bean : roomPkSeatBeans) {
            boolean isExit = false;
            for (PkInfoBean.DirectPkUserListDTO roomPkSeatBean : directPkUserList) {
                String directId1 = roomPkSeatBean.getDirectId();
                if (directId1.equals(bean)) {
                    isExit = true;
                    break;
                }
            }
            if (!isExit) {
                directIdList.add(bean);
            }
        }
        if (ObjectUtils.isNotEmpty(directIdList)) {
            for (String directId : directIdList) {
                ItemPkUserNewBinding itemPkUserNewBinding = pkUserList.get(directId);
                if (itemPkUserNewBinding != null) {
                    removeView(itemPkUserNewBinding.getRoot());
                    pkUserList.remove(directId);
                }
                for (PkInfoBean.DirectPkUserListDTO roomPkSeatBean : directPkUserList1) {
                    if (roomPkSeatBean.getDirectId().equals(directId)) {
                        stringBuilder.append("“").append(roomPkSeatBean.getUserName()).append("”");
                        break;
                    }
                }
                if (stringBuilder.length() > 0) {
                    stringBuilder.append("已经退出PK");
                }
                ToastUtils.showShort(stringBuilder);
            }
            requestLayout();
        }
        this.videoPkRoomBean = videoPkRoomBean;
    }

    /**
     * 惩罚开始
     *
     * @param punishRoomBean
     */
    public void startPunish(PkInfoBean punishRoomBean) {
        ArrayList<String> objects = getWinRoom(punishRoomBean);
        for (Map.Entry<String, ItemPkUserNewBinding> map : pkUserList.entrySet()) {
            String key = map.getKey();
            ItemPkUserNewBinding view = map.getValue();
            view.ivResultRight.setImageResource(objects.contains(key) ? R.mipmap.img_pk_room_win : R.mipmap.img_pk_room_fail);
            view.ivResultRight.setVisibility(VISIBLE);
        }
        this.videoPkRoomBean = punishRoomBean;
    }

    @NonNull
    private static ArrayList<String> getWinRoom(PkInfoBean punishRoomBean) {
        int result = punishRoomBean.getPkResult();
        List<PkInfoBean.DirectPkUserListDTO> directPkUserList = punishRoomBean.getDirectPkUserList();
        ArrayList<String> objects = new ArrayList<>();
        for (PkInfoBean.DirectPkUserListDTO directPkUserListDTO : directPkUserList) {
            int teamSign = directPkUserListDTO.getTeamSign();
            if (teamSign == 0 && result == 0) {
                objects.add(directPkUserListDTO.getDirectId());
            } else if (teamSign == 1 && result == 1) {
                objects.add(directPkUserListDTO.getDirectId());
            }
        }
        return objects;
    }

    /**
     * 惩罚结束
     */
    public void endPunish(PkInfoBean videoPkRoomBean) {
        for (Map.Entry<String, ItemPkUserNewBinding> map : pkUserList.entrySet()) {
            ItemPkUserNewBinding view = map.getValue();
            view.ivResultRight.setVisibility(GONE);
        }
        this.videoPkRoomBean = videoPkRoomBean;
    }

    private void setPkUserList(List<PkInfoBean.DirectPkUserListDTO> roomPkSeatBeans) {
        removeAllViews();
        for (PkInfoBean.DirectPkUserListDTO pkSeatBean : roomPkSeatBeans) {
            addView(createVideoView(pkSeatBean));
        }
        requestLayout();
    }

    /**
     * 增加用户
     */
    public void addPkUser(PkInfoBean videoPkRoomBean) {
        List<PkInfoBean.DirectPkUserListDTO> directPkUserList = videoPkRoomBean.getDirectPkUserList();
        Set<String> strings = pkUserList.keySet();
        List<PkInfoBean.DirectPkUserListDTO> directIdList = new ArrayList<>();
        for (String string : strings) {
            boolean isExit = false;
            PkInfoBean.DirectPkUserListDTO roomPkSeatBean1 = null;
            for (PkInfoBean.DirectPkUserListDTO roomPkSeatBean : directPkUserList) {
                String directId1 = roomPkSeatBean.getDirectId();
                if (directId1.equals(string)) {
                    isExit = true;
                    continue;
                }
                roomPkSeatBean1 = roomPkSeatBean;
            }
            if (!isExit) {
                directIdList.add(roomPkSeatBean1);
            }
        }
        if (ObjectUtils.isNotEmpty(directIdList)) {
            for (PkInfoBean.DirectPkUserListDTO pkSeatBean : directIdList) {
                addView(createVideoView(pkSeatBean));
            }
            requestLayout();
        }
    }

    /**
     * 创建pk视频布局
     *
     * @param roomPkSeatBean
     * @return
     */
    private View createVideoView(PkInfoBean.DirectPkUserListDTO roomPkSeatBean) {
        ItemPkUserNewBinding itemPkUserNewBinding = ItemPkUserNewBinding.inflate(LayoutInflater.from(getContext()), null, false);
        String directId1 = roomPkSeatBean.getDirectId();
        String userId = roomPkSeatBean.getUserId();
        itemPkUserNewBinding.llRight.setLayoutParams(new LayoutParams(
                LayoutParams.MATCH_PARENT,
                LayoutParams.MATCH_PARENT));
        ImageLoader.loadNetImage(getContext(), roomPkSeatBean.getUserAvatar(), itemPkUserNewBinding.ivHeaderRight);
        itemPkUserNewBinding.tvNameRight.setText(roomPkSeatBean.getUserName());
        itemPkUserNewBinding.ivMicRight.setOnClickListener(v -> {
            if (onPkVideoListener != null) {
                onPkVideoListener.onMicClick(roomPkSeatBean);
            }
        });
        itemPkUserNewBinding.ivMicRight.setVisibility(GONE);
        itemPkUserNewBinding.llRight.setOnClickListener(v -> {
            if (onPkVideoListener == null) {
                return;
            }
            RoomDetailsBean currentRoom = RoomDataManager.getInstance().getRoomDetails();
            String currentRoomId = currentRoom == null ? "" : currentRoom.getId();
            boolean isOtherRoom = ObjectUtils.isNotEmpty(currentRoomId) && !currentRoomId.equals(directId1);
            if (isOtherRoom) {
                //PK 对方视图：打开对方名片，名片内可进入其直播间
                onPkVideoListener.onPkUserCardClick(roomPkSeatBean);
            } else if (RoomDataManager.getInstance().getMyPkUser() == null) {
                onPkVideoListener.toOtherRoom(roomPkSeatBean);
            }
        });
        itemPkUserNewBinding.getRoot().post(() -> {
            // 宫格已拆除 / PK 已结束：禁止晚到的订流把本地预览绑到已 detach 的 View
            if (!isAttachedToWindow() || !RoomDataManager.getInstance().isLocalPreviewInPk()) {
                return;
            }
            RoomDetailsBean mRoomDetailsBean = RoomDataManager.getInstance().getRoomDetails();
            TRTCCloud cloud = RoomDataManager.getInstance().getCloud();
            if (cloud == null || mRoomDetailsBean == null) {
                return;
            }
            if (mRoomDetailsBean.getUserIdentity() == 0) {
                if (mRoomDetailsBean.getId().equals(directId1)) {
                    boolean openCamera = RoomDataManager.getInstance().isOpenCamera();
                    if (openCamera) {
                        cloud.startLocalPreview(mRoomDetailsBean.isFrontCamera(), itemPkUserNewBinding.txCloudVideoView);
                    } else {
                        cloud.stopLocalPreview();
                    }
                } else {
                    cloud.startRemoteView(roomPkSeatBean.getUserId(), TRTCCloudDef.TRTC_VIDEO_STREAM_TYPE_BIG, itemPkUserNewBinding.txCloudVideoView);
//                    if ("1".equals(microphone)){
//                        mCloud.muteRemoteAudio(roomPkSeatBean.getUserId(), "1".equals(roomPkSeatBean.getCloseMicStatus()));
//                    }
                }
            } else {
                cloud.startRemoteView(roomPkSeatBean.getUserId(), TRTCCloudDef.TRTC_VIDEO_STREAM_TYPE_BIG, itemPkUserNewBinding.txCloudVideoView);
//                if (!mRoomDetailsBean.getId().equals(directId1)) {
//                    if ("1".equals(microphone)){
//                        mCloud.muteRemoteAudio(roomPkSeatBean.getUserId(), "1".equals(roomPkSeatBean.getCloseMicStatus()));
//                    }
//                }
            }
        });

        pkUserList.put(directId1, itemPkUserNewBinding);
        return itemPkUserNewBinding.getRoot();
    }

    /**
     * 更新布局数据
     *
     * @param videoPkRoomBean
     */
    public void updatePkUserData(PkInfoBean videoPkRoomBean) {
        RoomDetailsBean mRoomDetailsBean = RoomDataManager.getInstance().getRoomDetails();
        List<PkInfoBean.DirectPkUserListDTO> directIdList = new ArrayList<>();
        List<PkInfoBean.DirectPkUserListDTO> directPkUserList = videoPkRoomBean.getDirectPkUserList();
        for (PkInfoBean.DirectPkUserListDTO roomPkSeatBean : directPkUserList) {
            String directId1 = roomPkSeatBean.getDirectId();
            ItemPkUserNewBinding itemPkUserNewBinding = pkUserList.get(directId1);
            if (itemPkUserNewBinding == null) {
                directIdList.add(roomPkSeatBean);
            }
        }
        //如果本地pk用户列表小于远程用户列表，则根据数据删除本地用户列表中多余的用户
        List<PkInfoBean.DirectPkUserListDTO> userList = this.videoPkRoomBean.getDirectPkUserList();
        if (directPkUserList.size() < userList.size()) {
            removePkUser(videoPkRoomBean);
        } else {
            if (ObjectUtils.isNotEmpty(directIdList)) {
                for (PkInfoBean.DirectPkUserListDTO roomPkSeatBean : directIdList) {
                    String directId1 = roomPkSeatBean.getDirectId();
                    LogUtils.e("updatePkUserData:" + roomPkSeatBean.getUserName());
                    if (directId1.equals(mRoomDetailsBean.getId())) {
                        TRTCCloud cloud = RoomDataManager.getInstance().getCloud();
                        if (cloud == null) {
                            break;
                        }
                        this.roomPkSeatBean = roomPkSeatBean;
                        if (RoomDataManager.getInstance().getRoomDetails().getUserIdentity() == 0) {
                            for (PkInfoBean.DirectPkUserListDTO roomPkSeatBean1 : directPkUserList) {
                                String userId = roomPkSeatBean1.getUserId();
                                String directId11 = roomPkSeatBean1.getDirectId();
                                if (!roomPkSeatBean.getDirectId().equals(directId11)) {
                                    JSONObject jsonObj = new JSONObject();
                                    try {
                                        jsonObj.put("strRoomId", IMUtils.groupIM + directId11);
                                        jsonObj.put("userId", userId);
                                    } catch (JSONException e) {
                                        LogUtils.e(TAG, e.getLocalizedMessage());
                                    }
                                    cloud.ConnectOtherRoom(jsonObj.toString());
                                } else {
                                    this.roomPkSeatBean = roomPkSeatBean;
                                }
                            }
                        }
                    }
                    addView(createVideoView(roomPkSeatBean));
                }
                requestLayout();
            }
        }
        this.videoPkRoomBean = videoPkRoomBean;
        updateGiftUser();
    }

    public void updateGiftUser() {
        List<PkInfoBean.DirectPkUserListDTO> directPkUserList = videoPkRoomBean.getDirectPkUserList();
        List<PkInfoBean.PkSendUser> redSendUser = videoPkRoomBean.getRedSendUser();
        if (redSendUser == null) {
            redSendUser = new ArrayList<>();
        }
        List<PkInfoBean.PkSendUser> blueSendUser = videoPkRoomBean.getBlueSendUser();
        if (blueSendUser == null) {
            blueSendUser = new ArrayList<>();
        }
        for (PkInfoBean.DirectPkUserListDTO roomPkSeatBean : directPkUserList) {
            String directId1 = roomPkSeatBean.getDirectId();
            int teamSign = roomPkSeatBean.getTeamSign();
            ItemPkUserNewBinding itemPkUserNewBinding = pkUserList.get(directId1);
            if (itemPkUserNewBinding != null) {
                if (teamSign == 0) {//红方

                } else if (teamSign == 1) {

                }
//                String microphone = roomPkSeatBean.getMicrophone();
//                itemPkUserNewBinding.ivMicRight.setImageResource("1".equals(microphone) ? R.mipmap.ic_mic_open : R.mipmap.ic_mic_close);
//
                pkUserList.put(directId1, itemPkUserNewBinding);
            }
        }
    }

    //设置观众数据
    public void setGiftData(List<PkInfoBean.PkSendUser> userList, RoundedImageView rivHeader1Red, RoundedImageView rivHeader2Red, RoundedImageView rivHeader3Red) {
        if (userList == null) {
            userList = new ArrayList<>();
        }
        if (userList.size() < 3) {
            rivHeader1Red.setVisibility(GONE);
            rivHeader2Red.setVisibility(GONE);
            rivHeader3Red.setVisibility(GONE);
        }
        for (int i = 0; i < userList.size(); i++) {
            switch (i) {
                case 0:
                    rivHeader1Red.setVisibility(VISIBLE);
                    ImageLoaderUtils.display(ActivityUtils.getTopActivity(), rivHeader1Red, userList.get(i).getAvatar());
                    break;
                case 1:
                    rivHeader2Red.setVisibility(VISIBLE);
                    ImageLoaderUtils.display(ActivityUtils.getTopActivity(), rivHeader2Red, userList.get(i).getAvatar());
                    break;
                case 2:
                    rivHeader3Red.setVisibility(VISIBLE);
                    ImageLoaderUtils.display(ActivityUtils.getTopActivity(), rivHeader3Red, userList.get(i).getAvatar());
                    break;
            }
        }
    }

    public void setOnPkVideoListener(OnPkVideoListener onPkVideoListener) {
        this.onPkVideoListener = onPkVideoListener;
    }

    @Override
    protected void onDetachedFromWindow() {
        pkUserList.clear();
        TRTCCloud.sharedInstance(Utils.getApp()).DisconnectOtherRoom();
        super.onDetachedFromWindow();
    }


    /**
     * 更新PK用户的摄像头状态（本房间处理本地摄像头，跨房处理远端摄像头）
     *
     * @param isOpenCamera 1-开启摄像头，其他-关闭摄像头
     * @param userId       目标用户ID
     */
    public void updatePkUserCameraStatus(int isOpenCamera, String userId) {
        TRTCCloud cloud = RoomDataManager.getInstance().getCloud();
        if (cloud == null || videoPkRoomBean == null || !isAttachedToWindow()) {
            return;
        }

        RoomDetailsBean roomDetails = RoomDataManager.getInstance().getRoomDetails();
        if (roomDetails == null) {
            return;
        }

        String myRoomId = roomDetails.getId();
        List<PkInfoBean.DirectPkUserListDTO> directPkUserList = videoPkRoomBean.getDirectPkUserList();
        if (directPkUserList == null) {
            return;
        }

        for (PkInfoBean.DirectPkUserListDTO pkUser : directPkUserList) {
            if (!userId.equals(pkUser.getUserId())) {
                continue;
            }

            boolean isLocalRoom = myRoomId.equals(pkUser.getDirectId()) && userId.equals(roomDetails.getUserId());
            ItemPkUserNewBinding binding = pkUserList.get(pkUser.getDirectId());
            if (binding == null) {
                break;
            }

            if (isLocalRoom) {
                // 本房间用户：处理本地摄像头
                if (isOpenCamera == 1) {
                    Activity activity = ActivityUtils.getTopActivity();
                    if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
                        break;
                    }
                    XXPermissions.with(activity)
                            .interceptor(new PermissionInterceptor())
                            .permission(Permission.RECORD_AUDIO, Permission.CAMERA)
                            .request(new OnPermissionCallback() {
                                @Override
                                public void onGranted(List<String> permissions, boolean allGranted) {
                                    if (allGranted && isAttachedToWindow()
                                            && RoomDataManager.getInstance().isLocalPreviewInPk()) {
                                        cloud.startLocalPreview(roomDetails.isFrontCamera(), binding.txCloudVideoView);
                                    }
                                }

                                @Override
                                public void onDenied(List<String> permissions, boolean doNotAskAgain) {
                                    // 权限被拒绝，不开启摄像头
                                }
                            });
                } else {
                    cloud.stopLocalPreview();
                }
            } else {
                // 跨房用户：处理远端摄像头
                if (isOpenCamera == 1) {
                    cloud.startRemoteView(userId, TRTCCloudDef.TRTC_VIDEO_STREAM_TYPE_BIG, binding.txCloudVideoView);
                } else {
                    cloud.stopRemoteView(userId, TRTCCloudDef.TRTC_VIDEO_STREAM_TYPE_BIG);
                }
            }
            break;
        }
    }

    /**
     * 更新PK用户的音频状态（本房间处理本地音频，跨房处理远端音频）
     *
     * @param isOpenMic 1-开启麦克风，其他-关闭麦克风
     * @param userId    目标用户ID
     */
    public void updatePkUserAudioStatus(int isOpenMic, String userId) {
        TRTCCloud cloud = RoomDataManager.getInstance().getCloud();
        if (cloud == null || videoPkRoomBean == null) {
            return;
        }

        RoomDetailsBean roomDetails = RoomDataManager.getInstance().getRoomDetails();
        if (roomDetails == null) {
            return;
        }

        String myRoomId = roomDetails.getId();
        List<PkInfoBean.DirectPkUserListDTO> directPkUserList = videoPkRoomBean.getDirectPkUserList();
        if (directPkUserList == null) {
            return;
        }

        for (PkInfoBean.DirectPkUserListDTO pkUser : directPkUserList) {
            if (!userId.equals(pkUser.getUserId())) {
                continue;
            }

            boolean isLocalRoom = myRoomId.equals(pkUser.getDirectId()) && userId.equals(roomDetails.getUserId());
            ItemPkUserNewBinding binding = pkUserList.get(pkUser.getDirectId());
            if (binding == null) {
                break;
            }

            // 同步更新麦克风图标状态
            binding.ivMicRight.setImageResource(isOpenMic == 1 ? R.mipmap.ic_mic_open : R.mipmap.ic_mic_close);

            if (isLocalRoom) {
                // 本房间用户：处理本地音频
                cloud.muteLocalAudio(isOpenMic != 1);
            } else {
                // 跨房用户：处理远端音频
                cloud.muteRemoteAudio(userId, isOpenMic != 1);
            }
            break;
        }
    }
}
