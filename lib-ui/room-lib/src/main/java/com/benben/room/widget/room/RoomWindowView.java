
package com.benben.room.widget.room;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.benben.basecommon.bean.MessageEvent;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.bean.CloseLiveBean;
import com.benben.room.bean.RoomDetailsBean;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.bumptech.glide.Glide;
import com.makeramen.roundedimageview.RoundedImageView;

import org.greenrobot.eventbus.EventBus;

import java.util.HashMap;
import java.util.Map;

public class RoomWindowView extends FrameLayout {
    private final Handler uiHandler = new Handler(Looper.getMainLooper());
    private boolean isHiding = false;
    private View inflate;
    private boolean isDragging = false;
    private float lastX;
    private float lastY;
    private float downX;
    private float downY;
    private int touchSlop;

    public RoomWindowView(@NonNull Context context) {
        super(context);
        initView(context);
    }

    public RoomWindowView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        initView(context);
    }

    public RoomWindowView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initView(context);
    }

    public RoomWindowView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        initView(context);
    }

    private void initView(Context context) {
        setLayoutParams(new LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT));
        inflate = LayoutInflater.from(context).inflate(R.layout.layout_chat_room_window, this);

        // 初始化 TouchSlop
        touchSlop = ViewConfiguration.get(context).getScaledTouchSlop();

        //关闭悬浮窗
        inflate.findViewById(R.id.iv_close_window).setOnClickListener(v -> {
            RoomDetailsBean details = RoomDataManager.getInstance().getRoomDetails();
            if (details == null) {
                RoomWindowManager.getInstance(v.getContext()).hide(true);
                return;
            }
            AppDialogUtils.showTwoBTDialog("提示",
                    details.getUserIdentity() == 0 ? "是否结束当前房间" : "是否退出当前房间？",
                    "取消", "确认", () -> RoomWindowManager.getInstance(v.getContext()).hide(true));
        });
        View clContent = inflate.findViewById(R.id.cl_content);

        clContent.setOnTouchListener(new OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        downX = event.getRawX();
                        downY = event.getRawY();
                        lastX = event.getRawX();
                        lastY = event.getRawY();
                        isDragging = false;
                        // 按下时取消自动隐藏
                        uiHandler.removeCallbacksAndMessages(null);
                        return true; // ACTION_DOWN 必须返回 true，否则后续事件不会传递

                    case MotionEvent.ACTION_MOVE:
                        float moveX = event.getRawX();
                        float moveY = event.getRawY();
                        float diffX = Math.abs(moveX - downX);
                        float diffY = Math.abs(moveY - downY);

                        // 判断是否达到拖动阈值
                        if (!isDragging && (diffX > touchSlop || diffY > touchSlop)) {
                            isDragging = true;
                        }

                        if (isDragging) {
                            float deltaX = moveX - lastX;
                            float deltaY = moveY - lastY;

                            // 移动视图
                            setX(getX() + deltaX);
                            setY(getY() + deltaY);

                            lastX = moveX;
                            lastY = moveY;

                            // 拖动时不执行隐藏动画
                            uiHandler.removeCallbacksAndMessages(null);
                        }
                        return true; // 始终消费 MOVE 事件

                    case MotionEvent.ACTION_UP:
                        if (isDragging) {
                            // 拖动结束后检查边界
                            checkBoundary();
                            isDragging = false;
                            // 延迟后重新开始自动隐藏
                            startHideAnimation();
                        } else {
                            // 未拖动，视为点击
                            if (isHiding) {
                                // 如果处于隐藏状态，取消隐藏
                                resetHideTimer();
                            } else {
                                // 正常状态下，进入房间
                                RoomDetailsBean details = RoomDataManager.getInstance().getRoomDetails();
                                if (details == null || ObjectUtils.isEmpty(details.getId())) {
                                    return true;
                                }
                                String id = details.getId();
                                Map<String, String> params = new HashMap<>();
                                params.put("directId", id);
                                EventBus.getDefault().post(new MessageEvent<>(MessageEvent.GO_ROOM, params));
                            }
                        }
                        return true; // 始终消费 UP 事件，阻止点击事件传递

                    case MotionEvent.ACTION_CANCEL:
                        isDragging = false;
                        startHideAnimation();
                        return true;
                }
                return true;
            }
        });


        refreshUI();
        setupAutoHide();

    }

    /**
     * 检查并确保视图在屏幕边界内
     */
    private void checkBoundary() {
        if (getParent() instanceof ViewGroup) {
            ViewGroup parent = (ViewGroup) getParent();
            float minX = 0;
            float minY = 0;
            float maxX = parent.getWidth() - getWidth();
            float maxY = parent.getHeight() - getHeight();

            float currentX = getX();
            float currentY = getY();

            // 限制在父容器范围内
            if (currentX < minX) {
                setX(minX);
            } else if (currentX > maxX) {
                setX(maxX);
            }

            if (currentY < minY) {
                setY(minY);
            } else if (currentY > maxY) {
                setY(maxY);
            }
        }
    }

    public void setupAutoHide() {
        post(this::startHideAnimation);
    }

    private void startHideAnimation() {
        if (!isDragging) { // 避免在拖动过程中执行隐藏动画
            uiHandler.postDelayed(() -> {
                animate()
                        .alpha(0.5f)
                        .translationX(getWidth() - SizeUtils.dp2px(25))
                        .setDuration(500)
                        .start();
                isHiding = true;
            }, 3000);
        }
    }

    private void resetHideTimer() {
        uiHandler.removeCallbacksAndMessages(null);
        animate()
                .alpha(1f)
                .translationX(0)
                .setDuration(300)
                .withEndAction(() -> {
                    isHiding = false;
                    startHideAnimation();
                })
                .start();
    }

    public void removeFromParent() {
        if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
        }
    }

    public void refreshUI() {
        RoomDetailsBean roomDetails = RoomDataManager.getInstance().getRoomDetails();
        if (roomDetails == null) {
            return;
        }
        if (ObjectUtils.isNotEmpty(roomDetails.getImage())) {
            RoundedImageView ivCover = inflate.findViewById(R.id.iv_cover);
            String image = roomDetails.getImage();
            Glide.with(ivCover.getContext())
                    .load(image)
                    .error(R.mipmap.banner_default)
                    .into(ivCover);
        }
    }

    /**
     * 主播关闭语聊房
     *
     * @param directSeedingId 房间 id
     */
    public void closeLive(String directSeedingId) {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ROOM_CLOSE))
                .addParam("directSeedingId", directSeedingId)
                .build().postAsync(new ICallback<CloseLiveBean>() {
                    @Override
                    public void onSuccess(CloseLiveBean response) {

                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });

    }

    /**
     * 退出房间
     *
     * @param id
     */
    public void exitLive(String id) {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ROOM_EXIT))
                .addParam("directSeedingId", id)
                .build().postAsync(new ICallback<CloseLiveBean>() {
                    @Override
                    public void onSuccess(CloseLiveBean response) {
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });
    }
}