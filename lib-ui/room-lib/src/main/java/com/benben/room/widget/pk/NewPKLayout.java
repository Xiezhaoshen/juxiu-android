package com.benben.room.widget.pk;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.benben.room.R;
import com.benben.room.bean.PkInfoBean;
import com.benben.room.bean.RoomDetailsBean;
import com.benben.room.utils.TimerUtil;
import com.benben.room.widget.room.RoomDataManager;
import com.benben.room.widget.room.adapter.PkSendGiftUserAdapter;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.tencent.trtc.TRTCCloud;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.List;

public class NewPKLayout extends FrameLayout {

    private com.benben.room.databinding.LayoutPkNewBinding mBinding;
    private RoomDetailsBean mRoomDetailsBean;
    private PkInfoBean videoPkRoomBean;
    private TimerUtil pktimerUtil;
    private OnPkVideoListener listener;
    private int leftSeatBeanTeamSign;
    private PkSendGiftUserAdapter redUserAdapter;
    private PkSendGiftUserAdapter blueUserAdapter;

    public NewPKLayout(Context context) {
        super(context);
        initView(context);
    }

    public NewPKLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        initView(context);
    }

    public NewPKLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initView(context);
    }

    public NewPKLayout(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        initView(context);
    }

    private void initView(Context context) {
        mBinding = DataBindingUtil.inflate(LayoutInflater.from(context), R.layout.layout_pk_new, this, true);
        redUserAdapter = new PkSendGiftUserAdapter();
        mBinding.rvRedUser.setAdapter(redUserAdapter);
        blueUserAdapter = new PkSendGiftUserAdapter();
        LinearLayoutManager blueLayoutManager = new LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false);
        blueLayoutManager.setStackFromEnd(true);
        mBinding.rvBlueUser.setLayoutManager(blueLayoutManager);
        mBinding.rvBlueUser.setAdapter(blueUserAdapter);
    }

    /**
     * 设置数据
     *
     * @param mCloud
     * @param mRoomDetailsBean
     * @param pkInfoBean
     */
    public void setData(TRTCCloud mCloud, RoomDetailsBean mRoomDetailsBean, PkInfoBean pkInfoBean, OnPkVideoListener listener) {
        this.mRoomDetailsBean = mRoomDetailsBean;
        this.listener = listener;
        mBinding.pkVideoLayout.setData(mCloud, mRoomDetailsBean, pkInfoBean);
        mBinding.pkVideoLayout.setOnPkVideoListener(listener);
        updatePkStatus(pkInfoBean);
        this.videoPkRoomBean = pkInfoBean;
    }

    /**
     * 惩罚开始
     *
     * @param punishRoomBean
     */
    private void startPunish(PkInfoBean punishRoomBean) {
        mBinding.clProgress.setVisibility(VISIBLE);
        setPkTime(punishRoomBean.getCountDown(), mBinding.tvPkTime, "2");
        if (punishRoomBean.getPkResult() == 2) {
            mBinding.ivResult.setVisibility(VISIBLE);
            return;
        }
        mBinding.pkVideoLayout.startPunish(punishRoomBean);
    }

    private void updatePkData(PkInfoBean syncPkRoomBean) {
        mBinding.pkVideoLayout.updatePkUserData(syncPkRoomBean);
        if (listener != null) {
            listener.onRefreshUserList(syncPkRoomBean.getDirectPkUserList());
        }
        this.videoPkRoomBean = syncPkRoomBean;
    }

    /**
     * 用户退出pk
     *
     * @param syncPkRoomBean
     */
    public void quitUserPk(PkInfoBean syncPkRoomBean) {
        mBinding.pkVideoLayout.removePkUser(syncPkRoomBean);
        if (syncPkRoomBean.getPkStatus() == 1) {
            mBinding.tvPkTime.setText("连线中");
        }
        List<PkInfoBean.DirectPkUserListDTO> directPkUserList = syncPkRoomBean.getDirectPkUserList();
        if (directPkUserList.size() == 2 && syncPkRoomBean.getPkStatus() == 2) {
            PkInfoBean.DirectPkUserListDTO leftSeatBean;
            PkInfoBean.DirectPkUserListDTO rightSeatBean;
            PkInfoBean.DirectPkUserListDTO roomPkSeatBean = directPkUserList.get(0);
            PkInfoBean.DirectPkUserListDTO roomPkSeatBean1 = directPkUserList.get(1);
            if (roomPkSeatBean.getDirectId().equals(mRoomDetailsBean.getId())) {
                leftSeatBean = roomPkSeatBean;
                rightSeatBean = roomPkSeatBean1;
            } else {
                leftSeatBean = roomPkSeatBean1;
                rightSeatBean = roomPkSeatBean;
            }
            leftSeatBeanTeamSign = leftSeatBean.getTeamSign();
            mBinding.clProgress.setVisibility(VISIBLE);
            mBinding.tvGiftRedNum.setText(String.format("我方  礼物%s", leftSeatBean.getGiftValue()));
            mBinding.tvGiftBlueNum.setText(String.format("对方  礼物%s", rightSeatBean.getGiftValue()));
            updateViewPercent();
        } else {
            mBinding.clProgress.setVisibility(INVISIBLE);
        }
        this.videoPkRoomBean = syncPkRoomBean;
    }

    private void setPkTime(long time, TextView timeView, String type) {
        if (pktimerUtil != null) {
            pktimerUtil.onDestroy();
            pktimerUtil = null;
        }
        pktimerUtil = new TimerUtil(time * 1000, timeView, type);
        pktimerUtil.setOnTimeFinishCallback(() -> pktimerUtil = null);
        pktimerUtil.halfHourTimers();
    }

    /**
     * 更新pk状态
     */
    public void updatePkStatus(PkInfoBean videoPkRoomBean) {
        sortUser(videoPkRoomBean);
        int pkStatus = videoPkRoomBean.getPkStatus();
        if (pkStatus == 1) {//连线中
            mBinding.tvPkTime.setText("主播连线中");
        } else if (pkStatus == 3) {//开始惩罚
            if (this.videoPkRoomBean == null || this.videoPkRoomBean.getPkStatus() != 3) {
                ToastUtils.showShort("惩罚开始");
            }
            startPunish(videoPkRoomBean);
        } else if (pkStatus == 2) {//pk中
            if (ObjectUtils.isEmpty(videoPkRoomBean.getDirectPkUserList())) {
                return;
            }
            if (this.videoPkRoomBean == null || this.videoPkRoomBean.getPkStatus() != 2) {
                ToastUtils.showShort("开始PK");
            }
            int currentTeamSign = 0;
            for (PkInfoBean.DirectPkUserListDTO pkUser : videoPkRoomBean.getDirectPkUserList()) {
                if (mRoomDetailsBean.getId().equals(pkUser.getDirectId())) {
                    currentTeamSign = pkUser.getTeamSign();
                    break;
                }
            }
            int oppositeTeamSign = currentTeamSign == 0 ? 1 : 0;
            mBinding.clProgress.setVisibility(VISIBLE);
            leftSeatBeanTeamSign = currentTeamSign;
            mBinding.viewRed.setBackgroundResource(currentTeamSign == 0 ? R.drawable.shape_pk_red : R.drawable.shape_pk_blue);
            mBinding.viewBlue.setBackgroundResource(oppositeTeamSign == 0 ? R.drawable.shape_pk_red : R.drawable.shape_pk_blue);
            updateViewPercent();
            setPkTime(videoPkRoomBean.getCountDown(), mBinding.tvPkTime, "1");
        } else if (pkStatus == 4) {//惩罚结束
            mBinding.clProgress.setVisibility(INVISIBLE);
            mBinding.ivResult.setVisibility(GONE);
            mBinding.pkVideoLayout.endPunish(videoPkRoomBean);
            if (pktimerUtil != null) {
                pktimerUtil.onDestroy();
                pktimerUtil = null;
            }
            mBinding.tvPkTime.setText("主播连线中");
        }
        updatePkData(videoPkRoomBean);
        this.videoPkRoomBean = videoPkRoomBean;
    }

    private void sortUser(PkInfoBean videoPkRoomBean) {
        List<PkInfoBean.DirectPkUserListDTO> directPkUserList = videoPkRoomBean.getDirectPkUserList();
        String currentId = mRoomDetailsBean.getId();
        Collections.sort(directPkUserList, (o1, o2) -> {
            boolean isO1Current = o1.getDirectId().equals(currentId);
            boolean isO2Current = o2.getDirectId().equals(currentId);
            if (isO1Current && !isO2Current) {
                return -1; // o1在前
            } else if (!isO1Current && isO2Current) {
                return 1;  // o2在前，o1在后
            }
            return 0; // 其他情况保持原顺序
        });
    }

    // 定义常量
    private static final float MAX_RED_PERCENT = 0.75f;
    private static final float MIN_RED_PERCENT = 0.25f;
    private static final float START_PERCENT = 0.5f;

    public void updateViewPercent() {
        PkInfoBean pkInfoBean = RoomDataManager.getInstance().getPkInfoBean();
        if (pkInfoBean == null) {
            return;
        }
        mBinding.tvGiftRedNum.setText(String.format("我方  礼物 %s", leftSeatBeanTeamSign == 0 ? pkInfoBean.getRedTeamValue() : pkInfoBean.getBlueTeamValue()));
        mBinding.tvGiftBlueNum.setText(String.format("对方  礼物 %s", leftSeatBeanTeamSign == 0 ? pkInfoBean.getBlueTeamValue() : pkInfoBean.getRedTeamValue()));
        String redValueStr;
        String blueValueStr;
        if (leftSeatBeanTeamSign == 1) {
            redValueStr = pkInfoBean.getBlueTeamValue();
            blueValueStr = pkInfoBean.getRedTeamValue();
        } else {
            redValueStr = pkInfoBean.getRedTeamValue();
            blueValueStr = pkInfoBean.getBlueTeamValue();
        }
        int redValue = Integer.parseInt(redValueStr);
        int blueValue = Integer.parseInt(blueValueStr);
        int allValue = redValue + blueValue;
        if (pkInfoBean.getPkStatus() == 2) {
            List<PkInfoBean.PkSendUser> blueSendUser = pkInfoBean.getBlueSendUser();
            List<PkInfoBean.PkSendUser> redSendUser = pkInfoBean.getRedSendUser();
            // rv_red_user 固定在左、rv_blue_user 固定在右；进度色/文案已按 leftSeatBeanTeamSign 对调，
            // 送礼人头像也必须跟着对调，否则「我方蓝队」送礼会显示到右边。
            if (leftSeatBeanTeamSign == 0) {
                redUserAdapter.setList(redSendUser);
                blueUserAdapter.setList(blueSendUser);
            } else {
                redUserAdapter.setList(blueSendUser);
                blueUserAdapter.setList(redSendUser);
            }
        } else {
            redUserAdapter.setList(new ArrayDeque<>());
            blueUserAdapter.setList(new ArrayDeque<>());
        }

        // 处理除零异常
        if (allValue == 0) {
            Log.w("ViewPercent", "All value is zero, setting default percent values.");
            float redPercent = START_PERCENT;
            float bluePercent = 1 - START_PERCENT;
            updateConstraints(redPercent, bluePercent);
            return;
        }

        // 计算 redPercent 并限制范围
        float redPercent = (float) redValue / allValue;
        if (redPercent > MAX_RED_PERCENT) {
            redPercent = MAX_RED_PERCENT;
        } else if (redPercent < MIN_RED_PERCENT) {
            redPercent = MIN_RED_PERCENT;
        }

        // 计算 bluePercent
        float bluePercent = 1 - redPercent;

        // 更新约束
        updateConstraints(redPercent, bluePercent);
    }

    private void updateConstraints(float redPercent, float bluePercent) {
        ConstraintLayout llPk = mBinding.clProgress;

        // 创建一个新的 ConstraintSet
        ConstraintSet constraintSet = new ConstraintSet();
        // 克隆当前的约束布局
        constraintSet.clone(llPk);

        // 设置目标视图的宽度百分比
        setPercentWidth(constraintSet, R.id.view_red, redPercent, ConstraintSet.START, ConstraintSet.PARENT_ID, ConstraintSet.START);
        setPercentWidth(constraintSet, R.id.view_blue, bluePercent, ConstraintSet.END, ConstraintSet.PARENT_ID, ConstraintSet.END);

        Log.e("ywh", "Red Percent: " + redPercent + ", Blue Percent: " + bluePercent + "   " + (redPercent == 0.75f || redPercent == 0.25f));
//        if (redPercent > 0.5f) {
//            setPercentBias(constraintSet, R.id.iv_against, redPercent + 0.01f, ConstraintSet.START, ConstraintSet.PARENT_ID, ConstraintSet.START);
//        } else {
//            setPercentBias(constraintSet, R.id.iv_against, redPercent - 0.01f, ConstraintSet.START, ConstraintSet.PARENT_ID, ConstraintSet.START);
//        }
        constraintSet.applyTo(llPk);
    }

    private void setPercentWidth(ConstraintSet constraintSet, int viewId, float percent, int anchorSide, int parentId, int parentAnchor) {
        View view = findViewById(viewId);
        if (view != null) {
            constraintSet.constrainPercentWidth(viewId, percent);
            constraintSet.connect(viewId, anchorSide, parentId, parentAnchor);
        } else {
            Log.e("ViewPercent", "View with id " + viewId + " not found in llPk");
        }
    }

    private void setPercentBias(ConstraintSet constraintSet, int viewId, float percent, int anchorSide, int parentId, int parentAnchor) {
        View view = findViewById(viewId);
        if (view != null) {
            constraintSet.setHorizontalBias(viewId, percent);
            constraintSet.connect(viewId, anchorSide, parentId, parentAnchor);
        } else {
            Log.e("ywh", "View with id " + viewId + " not found in llPk");
        }
    }

    public PkInfoBean getVideoPkRoomBean() {
        return videoPkRoomBean;
    }

    @Override
    protected void onDetachedFromWindow() {
        if (pktimerUtil != null) {
            pktimerUtil.onDestroy();
            pktimerUtil = null;
        }

        super.onDetachedFromWindow();
    }

    /**
     * 更新礼物前三
     */
    public void updateGiftUser() {
        updateViewPercent();
        mBinding.pkVideoLayout.updateGiftUser();
    }

    public void setCameraStatus(int isOpenCamera, String userId) {
        if (mBinding != null) {
            mBinding.pkVideoLayout.updatePkUserCameraStatus(isOpenCamera, userId);
        }
    }
}
