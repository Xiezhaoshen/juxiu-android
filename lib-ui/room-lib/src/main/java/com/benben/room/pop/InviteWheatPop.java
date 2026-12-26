package com.benben.room.pop;

import android.content.Context;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.bean.InviteUpWheatBean;
import com.benben.room.bean.UserApplyWheatListBean;
import com.benben.room.databinding.PopInviteConnectWheatBinding;
import com.benben.room.widget.room.RoomDataManager;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.core.CenterPopupView;

import java.util.Map;

/**
 * 邀请上麦
 */
public class InviteWheatPop extends CenterPopupView {

    private InviteUpWheatBean inviteUpWheatBean;
    private UserApplyWheatListBean userApplyWheatListBean;
    private com.benben.room.databinding.PopInviteConnectWheatBinding mBinding;

    public InviteWheatPop(@NonNull Context context, InviteUpWheatBean inviteUpWheatBean) {
        super(context);
        this.inviteUpWheatBean = inviteUpWheatBean;
    }

    public InviteWheatPop(@NonNull Context context, UserApplyWheatListBean userApplyWheatListBean) {
        super(context);
        this.userApplyWheatListBean = userApplyWheatListBean;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_invite_connect_wheat;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopInviteConnectWheatBinding.bind(getPopupImplView());
        initView();
    }

    private void initView() {
        mBinding.tvCancel.setOnClickListener(v -> {
            if (inviteUpWheatBean != null) {
                userSeatAudit(inviteUpWheatBean.getMackId(), 2);
            } else if (userApplyWheatListBean != null) {
                userSeatAudit(userApplyWheatListBean.getMackId(), 2);
            }
            dismiss();
        });
        mBinding.tvConfirm.setOnClickListener(v -> {
            if (inviteUpWheatBean != null) {
//                if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 4) {
//                    int barleyNum = inviteUpWheatBean.getBarleyNum();
//                    String wheatId = inviteUpWheatBean.getWheatId();
//                    getRadio(barleyNum, wheatId);
//                } else {
                    userSeatAudit(inviteUpWheatBean.getMackId(), 1);
//                }
            } else if (userApplyWheatListBean != null) {
                userSeatAudit(userApplyWheatListBean.getMackId(), 1);
            }
            dismiss();
        });
        if (inviteUpWheatBean != null) {
            mBinding.tvName.setText(inviteUpWheatBean.getUser_name());
            ImageLoader.loadNetImage(getContext(), inviteUpWheatBean.getAvatar(), R.mipmap.ava_default, mBinding.rivHeader);
        } else if (userApplyWheatListBean != null) {
            mBinding.tvTips.setText("申请连麦");
            mBinding.tvName.setText(userApplyWheatListBean.getUserName());
            ImageLoader.loadNetImage(getContext(), userApplyWheatListBean.getUserAvatar(), R.mipmap.ava_default, mBinding.rivHeader);
        }
    }

    /**
     * 审核上麦
     *
     * @param auditStatus 1 通过 2 拒绝
     * @param mackId
     */
    private void userSeatAudit(String mackId, int auditStatus) {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ROOM_APPLY_SEAT_AUDIT_USER))
                .addParam("auditStatus", auditStatus)
                .addParam("mackId", mackId)
                .build().postAsync(new ICallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        ToastUtils.showShort(auditStatus == 1 ? "已同意邀请" : "已拒绝邀请");
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    private void getRadio(int barleyNum, String wheatId) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("barleyNum", barleyNum)
                .addParam("wheatId", wheatId)
                .setUrl(BaseRequestApi.URL_USER_RADIO_INFO)
                .build()
                .postAsync(new ICallback<Map<String, String>>() {
                    @Override
                    public void onSuccess(Map<String, String> response) {
                        if (response != null) {
                            String wheatDuration = response.get("wheatDuration");//购买时长
                            String wheatPrice = response.get("wheatPrice");//价格
                            String wheatName = "";
                            if (barleyNum == 1) {
                                wheatName = "星钻麦位";
                            } else if (barleyNum == 2) {
                                wheatName = "黄金麦位";
                            } else if (barleyNum == 3) {
                                wheatName = "白银麦位";
                            } else if (barleyNum == 4) {
                                wheatName = "黄铜麦位";
                            } else {
                                wheatName = String.format("%s号麦", barleyNum);
                            }
                            String tips = "是否支付" + wheatPrice + "星币购买" + wheatDuration + "天" + wheatName + "？";
                            AppDialogUtils.showTwoBTDialog("", tips, "取消", "确定", () -> userSeatAudit(inviteUpWheatBean.getMackId(), 1));
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });
    }
}
