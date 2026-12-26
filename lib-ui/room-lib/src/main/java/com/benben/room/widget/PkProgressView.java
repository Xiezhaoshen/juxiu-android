package com.benben.room.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.room.R;
import com.benben.room.bean.PkInfoBean;
import com.benben.room.bean.RoomDetailsBean;
import com.benben.room.databinding.LayoutPkProgressBinding;
import com.benben.room.widget.room.RoomDataManager;
import com.blankj.utilcode.util.ObjectUtils;

import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;

/**
 * PK进度条
 */
public class PkProgressView extends FrameLayout {
    private ValueAnimator redAnimator, blueAnimator;
    private LayoutPkProgressBinding mBinding;
    private double totalScore = 1;
    private boolean expandedMode;
    private Handler mHandler = new Handler(Looper.getMainLooper());
    private OnAnchorClickListener anchorClickListener;
    /** 当前展示的左右两侧主播，供点击查看资料使用 */
    private PkInfoBean.DirectPkUserListDTO leftAnchor;
    private PkInfoBean.DirectPkUserListDTO rightAnchor;

    /**
     * 点击 PK 主播头像的回调。
     */
    public interface OnAnchorClickListener {
        /**
         * @param pkUser 被点击的主播，可能为 null
         * @param isRight true=右侧（对方主播），false=左侧（本方主播）
         */
        void onAnchorClick(PkInfoBean.DirectPkUserListDTO pkUser, boolean isRight);
    }

    public void setOnAnchorClickListener(OnAnchorClickListener listener) {
        this.anchorClickListener = listener;
    }

    public PkProgressView(@NonNull Context context) {
        super(context);
        initView(context);
    }

    public PkProgressView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        initView(context);
    }

    public PkProgressView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initView(context);
    }

    public PkProgressView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        initView(context);
    }

    private void initView(Context context) {
        mBinding = LayoutPkProgressBinding.inflate(LayoutInflater.from(context), this, true);
        // 点击主播头像可查看资料 / 进入对方直播间
        mBinding.ivPkLeftAvatar.setOnClickListener(v ->
                dispatchAnchorClick(mBinding.ivPkLeftAvatar, false));
        mBinding.ivPkRightAvatar.setOnClickListener(v ->
                dispatchAnchorClick(mBinding.ivPkRightAvatar, true));
    }

    private void dispatchAnchorClick(View avatarView, boolean isRight) {
        if (anchorClickListener == null) {
            return;
        }
        PkInfoBean.DirectPkUserListDTO target = isRight ? rightAnchor : leftAnchor;
        anchorClickListener.onAnchorClick(target, isRight);
    }

    public void setExpandedMode(boolean expandedMode) {
        this.expandedMode = expandedMode;
        int visibility = expandedMode ? VISIBLE : GONE;
        mBinding.ivPkLeftAvatar.setVisibility(visibility);
        mBinding.ivPkRightAvatar.setVisibility(visibility);
        mBinding.ivPkVs.setVisibility(visibility);
        mBinding.tvPkLeftName.setVisibility(visibility);
        mBinding.tvPkRightName.setVisibility(visibility);
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    /**
     * 更新分数进度
     */
    public void updateProgress() {
        PkInfoBean pkInfoBean = RoomDataManager.getInstance().getPkInfoBean();
        if (pkInfoBean == null) {
            return;
        }
        BigDecimal redScore = parseScore(pkInfoBean.getRedTeamValue());
        BigDecimal blueScore = parseScore(pkInfoBean.getBlueTeamValue());
        int myTeam = findMyTeam(pkInfoBean);
        BigDecimal leftScore = myTeam == 0 ? redScore : blueScore;
        BigDecimal rightScore = myTeam == 0 ? blueScore : redScore;
        totalScore = leftScore.add(rightScore).doubleValue();
        setViewPercent(mBinding.redView, leftScore);
        setViewPercent(mBinding.blueView, rightScore);
        mBinding.tvRedFraction.setText(formatScore(leftScore));
        mBinding.tvBlueFraction.setText(formatScore(rightScore));
        if (expandedMode) {
            renderAnchors(pkInfoBean, myTeam);
        }

        // PK 结束前（0等待邀请 1准备中 2-PK中）不显示胜负印章，否则一开打就显示"胜利/失败"
        int pkStatus = pkInfoBean.getPkStatus();
        int pkResult = pkInfoBean.getPkResult();
        boolean pkSettled = pkStatus >= 3 && pkResult >= 0;
        mBinding.ivBluePkStatus.setVisibility(pkSettled && pkResult < 2 ? VISIBLE : GONE);
        mBinding.ivRedPkStatus.setVisibility(pkSettled && pkResult < 2 ? VISIBLE : GONE);
        mBinding.ivDraw.setVisibility(pkSettled && pkResult == 2 ? VISIBLE : GONE);
        boolean leftWon = (pkResult == 0 && myTeam == 0) || (pkResult == 1 && myTeam == 1);
        if (pkSettled && pkResult < 2) {
            if (leftWon) {
                mBinding.ivRedPkStatus.setImageResource(R.mipmap.img_pk_room_win);
                mBinding.ivBluePkStatus.setImageResource(R.mipmap.img_pk_room_fail);
            } else {
                mBinding.ivRedPkStatus.setImageResource(R.mipmap.img_pk_room_fail);
                mBinding.ivBluePkStatus.setImageResource(R.mipmap.img_pk_room_win);
            }
        }
    }

    private int findMyTeam(PkInfoBean pkInfoBean) {
        List<PkInfoBean.DirectPkUserListDTO> pkUsers = pkInfoBean.getDirectPkUserList();
        if (ObjectUtils.isEmpty(pkUsers)) {
            return 0;
        }
        RoomDetailsBean roomDetails = RoomDataManager.getInstance().getRoomDetails();
        String roomId = roomDetails.getId();
        if (ObjectUtils.isNotEmpty(roomId)) {
            for (PkInfoBean.DirectPkUserListDTO pkUser : pkUsers) {
                if (roomId.equals(pkUser.getDirectId())) {
                    return pkUser.getTeamSign() == 1 ? 1 : 0;
                }
            }
        }
        String userId = roomDetails.getUserId();
        if (ObjectUtils.isNotEmpty(userId)) {
            for (PkInfoBean.DirectPkUserListDTO pkUser : pkUsers) {
                if (userId.equals(pkUser.getUserId())) {
                    return pkUser.getTeamSign() == 1 ? 1 : 0;
                }
            }
        }
        return 0;
    }

    private void renderAnchors(PkInfoBean pkInfoBean, int myTeam) {
        List<PkInfoBean.DirectPkUserListDTO> pkUsers = pkInfoBean.getDirectPkUserList();
        if (ObjectUtils.isEmpty(pkUsers)) {
            return;
        }
        RoomDetailsBean roomDetails = RoomDataManager.getInstance().getRoomDetails();
        String roomId = roomDetails.getId();
        PkInfoBean.DirectPkUserListDTO left = null;
        PkInfoBean.DirectPkUserListDTO right = null;
        for (PkInfoBean.DirectPkUserListDTO pkUser : pkUsers) {
            if (left == null && ObjectUtils.isNotEmpty(roomId)
                    && roomId.equals(pkUser.getDirectId())) {
                left = pkUser;
            }
        }
        if (left == null) {
            for (PkInfoBean.DirectPkUserListDTO pkUser : pkUsers) {
                if (pkUser.getTeamSign() == myTeam) {
                    left = pkUser;
                    break;
                }
            }
        }
        for (PkInfoBean.DirectPkUserListDTO pkUser : pkUsers) {
            if (pkUser != left && pkUser.getTeamSign() != myTeam) {
                right = pkUser;
                break;
            }
        }
        bindAnchor(mBinding.ivPkLeftAvatar, mBinding.tvPkLeftName, left,
                "\u672c\u65b9\u4e3b\u64ad");
        bindAnchor(mBinding.ivPkRightAvatar, mBinding.tvPkRightName, right,
                "\u5bf9\u65b9\u4e3b\u64ad");
        leftAnchor = left;
        rightAnchor = right;
    }

    private void bindAnchor(android.widget.ImageView avatarView,
                            android.widget.TextView nameView,
                            PkInfoBean.DirectPkUserListDTO pkUser,
                            String defaultName) {
        if (pkUser == null) {
            nameView.setText(defaultName);
            avatarView.setImageResource(R.mipmap.ava_default);
            return;
        }
        String avatar = pkUser.getUserAvatar();
        if (ObjectUtils.isNotEmpty(avatar)) {
            ImageLoader.loadNetImage(getContext(), avatar, R.mipmap.ava_default, avatarView);
        } else {
            avatarView.setImageResource(R.mipmap.ava_default);
        }
        String name = pkUser.getUserName();
        nameView.setText(ObjectUtils.isEmpty(name) ? defaultName : name);
    }

    private BigDecimal parseScore(String value) {
        if (ObjectUtils.isEmpty(value)) {
            return BigDecimal.ZERO;
        }
        try {
            return new BigDecimal(value.trim());
        } catch (NumberFormatException error) {
            return BigDecimal.ZERO;
        }
    }

    private String formatScore(BigDecimal value) {
        if (value == null || value.compareTo(BigDecimal.ZERO) == 0) {
            return "0";
        }
        return value.stripTrailingZeros().toPlainString();
    }

    private void setViewPercent(View view, BigDecimal score) {
        ConstraintLayout.LayoutParams params = (ConstraintLayout.LayoutParams) view.getLayoutParams();
        float progress;
        if (totalScore == 0) {
            progress = 0.5f;
        } else {
            progress = (float) (score.doubleValue() / totalScore);
        }
        if (progress < 0.05f) {
            progress = 0.05f;
        } else if (progress == 1) {
            progress = 0.95f;
        }
        params.matchConstraintPercentWidth = progress;
        view.setLayoutParams(params);
    }

//    private void setViewPercent(View view, int score) {
//        ConstraintLayout.LayoutParams currentParams = (ConstraintLayout.LayoutParams) view.getLayoutParams();
//        float startPercent = currentParams.matchConstraintPercentWidth;
//        float progress;
//        if (totalScore == 0) {
//            progress = 0.5f;
//        } else {
//            progress = score / (float) totalScore;
//        }
//        if (progress < 0.05f) {
//            progress = 0.05f;
//        } else if (progress == 1) {
//            progress = 0.95f;
//        }
//        // 启动动画
//        if (view.getId() == R.id.red_view) {
//            startAnimator(redAnimator, view, startPercent, progress);
//        } else {
//            startAnimator(blueAnimator, view, startPercent, progress);
//        }
//    }

    private void startAnimator(ValueAnimator animator, View view,
                               float start, float end) {
        // 取消前一个动画
        if (animator != null && animator.isRunning()) {
            animator.cancel();
        }

        ValueAnimator newAnimator = ValueAnimator.ofFloat(start, end);
        newAnimator.setDuration(500);
        newAnimator.setInterpolator(new FastOutSlowInInterpolator());

        newAnimator.addUpdateListener(animation -> {
            float value = (float) animation.getAnimatedValue();
            ConstraintLayout.LayoutParams params =
                    (ConstraintLayout.LayoutParams) view.getLayoutParams();
            params.matchConstraintPercentWidth = value;
            view.setLayoutParams(params);
        });

        newAnimator.start();

        // 保存动画引用
        if (view.getId() == R.id.red_view) {
            redAnimator = newAnimator;
        } else {
            blueAnimator = newAnimator;
        }
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        mHandler.removeCallbacksAndMessages(null);
        // 释放动画资源
        if (redAnimator != null) redAnimator.cancel();
        if (blueAnimator != null) blueAnimator.cancel();
    }

    public void setPkInfo() {
        PkInfoBean pkInfoBean = RoomDataManager.getInstance().getPkInfoBean();
        mHandler.removeCallbacksAndMessages(null);
        if (pkInfoBean != null) {
            updateProgress();
            int pkStatus = pkInfoBean.getPkStatus();
            if (pkStatus == 4) {
                mBinding.tvPkTime.setText("PK已结束");
            } else {
                long countDown = pkInfoBean.getCountDown();
                String formattedDuration = getFormattedDuration(countDown);
                mBinding.tvPkTime.setText(buildPkTimeText(pkStatus, formattedDuration));
                mHandler.postDelayed(runnable, 1000);
            }
        } else {
            mBinding.tvPkTime.setText("PK已结束");
        }
    }

    private final Runnable runnable = new Runnable() {
        @Override
        public void run() {
            PkInfoBean pkInfoBean = RoomDataManager.getInstance().getPkInfoBean();
            if (pkInfoBean == null) {
                mHandler.removeCallbacksAndMessages(null);
                return;
            }
            int pkStatus = pkInfoBean.getPkStatus();
            long countDown = pkInfoBean.tick();
            if (countDown >= 0) {
                String formattedDuration = getFormattedDuration(countDown);
                mBinding.tvPkTime.setText(buildPkTimeText(pkStatus, formattedDuration));
                mHandler.postDelayed(runnable, 1000);
            } else {
                mHandler.removeCallbacksAndMessages(null);
                if (pkStatus == 4) {
                    mBinding.tvPkTime.setText("PK已结束");
                } else {
                    mBinding.tvPkTime.setText(buildPkTimeText(pkStatus, "00:00"));
                }
            }
        }
    };

    private String buildPkTimeText(int pkStatus, String duration) {
        if (expandedMode) {
            return duration;
        }
        if (false && expandedMode) {
            return "\u6392\u4f4d\u8d5b " + duration;
        }
        return String.format("%s%s", pkStatus == 2 ? "\u56e2\u6218\u4e2d\uff1a"
                : "\u60e9\u7f5a\u4e2d\uff1a", duration);
    }

    private String getFormattedDuration(long duration) {
        try {
            long minutes = (duration % 3600) / 60;
            long seconds = duration % 60;
            return String.format("%02d:%02d", minutes, seconds);
        } catch (NumberFormatException e) {
            return "00:00"; // 异常处理返回默认值
        }
    }
}
