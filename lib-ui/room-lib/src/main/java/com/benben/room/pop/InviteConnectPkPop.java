package com.benben.room.pop;

import android.content.Context;

import androidx.annotation.NonNull;

import com.benben.basecommon.bean.MessageEvent;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.bean.InviteRoomPkBean;
import com.benben.room.databinding.PopInviteConnectWheatBinding;
import com.benben.room.widget.room.RoomDataManager;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.core.CenterPopupView;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class InviteConnectPkPop extends CenterPopupView {

    private final InviteRoomPkBean inviteRoomPkBean;
    private PopInviteConnectWheatBinding mBinding;

    public InviteConnectPkPop(@NonNull Context context, InviteRoomPkBean inviteRoomPkBean) {
        super(context);
        this.inviteRoomPkBean = inviteRoomPkBean;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_invite_connect_wheat;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        EventBus.getDefault().register(this);
        mBinding = PopInviteConnectWheatBinding.bind(getPopupImplView());
        mBinding.tvTips.setText("发起PK邀请");
        mBinding.tvCancel.setOnClickListener(view -> {
            if (inviteRoomPkBean != null) {
                auditRoomPK(inviteRoomPkBean.getDirectId(), 2);
            }
            dismiss();
        });
        mBinding.tvConfirm.setOnClickListener(view -> {
            if (inviteRoomPkBean != null) {
                auditRoomPK(inviteRoomPkBean.getDirectId(), 1);
            }
            dismiss();
        });
        if (inviteRoomPkBean != null) {
            // 主播昵称/头像优先，房间封面不能替代主播头像
            mBinding.tvName.setText(ObjectUtils.isEmpty(inviteRoomPkBean.getUserName())
                    ? inviteRoomPkBean.getDirectTitle() : inviteRoomPkBean.getUserName());
            if (ObjectUtils.isEmpty(inviteRoomPkBean.getUserAvatar())) {
                mBinding.rivHeader.setImageResource(R.mipmap.ava_default);
            } else {
                ImageLoader.loadNetImage(getContext(), inviteRoomPkBean.getUserAvatar(), mBinding.rivHeader);
            }
        }
    }

    /**
     * 邀请PK
     *
     * @param toDirectId
     * @param status     状态（1.同意 2.拒绝）
     */
    private void auditRoomPK(String toDirectId, int status) {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_INVITE_PK_AUDIT))
                .addParam("directId", toDirectId)
                .addParam("invitedDirectId", RoomDataManager.getInstance().getRoomDetails().getId())
                .addParam("status", status)
                .build().postAsync(new ICallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        ToastUtils.showShort(status == 1 ? "已同意邀请,请等待对方开始PK" : "已拒绝邀请");
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMessage(MessageEvent message) {
        int type = message.getType();
        if (type == MessageEvent.CANCEL_INVITE_PK) {
            dismiss();
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }
}
