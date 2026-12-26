package com.benben.room.pop;

import android.content.Context;
import android.widget.ImageView;

import androidx.annotation.NonNull;

import com.benben.basecommon.bean.MessageEvent;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.manager.AccountManger;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.bean.InviteRoomPkBean;
import com.benben.room.bean.RoomDetailsBean;
import com.benben.room.databinding.PopWaitInviteBinding;
import com.benben.room.widget.room.RoomDataManager;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.core.BottomPopupView;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class InvitePkWaitPop extends BottomPopupView {
    private onCancelUserSeat listener;
    private InviteRoomPkBean roomDetailsBean;
    private int type = 0;//0pk,1上麦

    public InvitePkWaitPop(@NonNull Context context, InviteRoomPkBean roomDetailsBean, int type) {
        super(context);
        this.roomDetailsBean = roomDetailsBean;
        this.type = type;
    }

    public InvitePkWaitPop(@NonNull Context context, int type, onCancelUserSeat listener) {
        super(context);
        this.type = type;
        this.listener = listener;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_wait_invite;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        EventBus.getDefault().register(this);
        PopWaitInviteBinding mBinding = PopWaitInviteBinding.bind(getPopupImplView());
        mBinding.tvCancelInvite.setOnClickListener(view -> {
            if (type == 0) {
                if (roomDetailsBean != null) {
                    cancelInvite();
                }
            } else {
                //取消申请
                cancelUserSeat();
            }
        });
        if (roomDetailsBean != null && type == 0) {
            RoomDetailsBean currentRoom = RoomDataManager.getInstance().getRoomDetails();
            String currentRoomAvatar = currentRoom == null ? "" : currentRoom.getUserAvatar();
            String currentRoomName = currentRoom == null ? "" : currentRoom.getUserName();
            loadAvatar(mBinding.ivLeftAvatar, roomDetailsBean.getUserAvatar(),
                    roomDetailsBean.getAvatar(), currentRoomAvatar);
            loadAvatar(mBinding.ivRightAvatar, roomDetailsBean.getInviteUserAvatar());
            mBinding.tvLeftName.setText(firstNotEmpty(roomDetailsBean.getUserName(),
                    currentRoomName, "主播"));
            mBinding.tvRightName.setText(firstNotEmpty(roomDetailsBean.getInviteUserName(), "主播"));
        } else {
            String userAvatar = RoomDataManager.getInstance().getRoomDetails().getUserAvatar();
            String userName = RoomDataManager.getInstance().getRoomDetails().getUserName();
            loadAvatar(mBinding.ivLeftAvatar, userAvatar);
            loadAvatar(mBinding.ivRightAvatar, AccountManger.getInstance().getUserInfo().getAvatar());
            mBinding.tvLeftName.setText(firstNotEmpty(userName, "主播"));
            mBinding.tvRightName.setText(firstNotEmpty(
                    AccountManger.getInstance().getUserInfo().getNickname(), "我"));
        }
        if (type == 0) {
            mBinding.tvTitle.setText("等待PK");
        } else {
            mBinding.tvTitle.setText("等待连麦");
        }
    }

    private void loadAvatar(ImageView imageView, String... urls) {
        for (String url : urls) {
            if (!ObjectUtils.isEmpty(url)) {
                ImageLoader.loadNetImage(imageView.getContext(), url, imageView);
                return;
            }
        }
        imageView.setImageResource(R.mipmap.ava_default);
    }

    private String firstNotEmpty(String... values) {
        for (String value : values) {
            if (!ObjectUtils.isEmpty(value)) {
                return value;
            }
        }
        return "";
    }

    @Override
    public void onDestroy() {
        EventBus.getDefault().unregister(this);
        super.onDestroy();

    }

    private void cancelInvite() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .addParam("invitedDirectId", roomDetailsBean.getInviteDirectId())
                .setUrl(BaseRequestApi.URL_PK_CANCEL_INVITE)
                .build()
                .postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("已取消邀请");
                        dismiss();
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

    private void cancelUserSeat() {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.URL_CANCEL_USER_SEAT)
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .build().postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("已取消申请");
                        if (listener != null) {
                            listener.onCancel();
                        }
                        dismiss();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }

    public interface onCancelUserSeat {
        void onCancel();
    }
}
