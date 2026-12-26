package com.benben.room.pop;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;

import com.alibaba.android.arouter.launcher.ARouter;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.bean.RoomFriendApplyBean;
import com.benben.room.databinding.PopFriendApplyBinding;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.core.CenterPopupView;

public class FriendApplyPop extends CenterPopupView {

    private final RoomFriendApplyBean bean;
    private com.benben.room.databinding.PopFriendApplyBinding mBinding;

    public FriendApplyPop(@NonNull Context context, RoomFriendApplyBean bean) {
        super(context);
        this.bean = bean;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_friend_apply;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopFriendApplyBinding.bind(getPopupImplView());
        mBinding.tvCancel.setOnClickListener(v -> {
            bestAudit(2);
        });
        mBinding.tvConfirm.setOnClickListener(v -> bestAudit(1));
        mBinding.ivAvatar.setOnClickListener(v -> {
            if (bean != null) {
                Bundle bundle = new Bundle();
                bundle.putString("userId", bean.getUserId());
                ARouter.getInstance().build(RoutePathCommon.ACTIVITY_USER_DETAILS)
                        .with(bundle)
                        .navigation();
            }
        });
        if (bean != null) {
            String userAvatar = bean.getUserAvatar();
            String userName = bean.getUserName();
            mBinding.tvName.setText(userName);
            ImageLoader.loadNetImage(getContext(), userAvatar, mBinding.ivAvatar);
            String goodsImage = bean.getGoodsImage();
            ImageLoader.loadNetImage(getContext(), goodsImage, mBinding.ivGift);
            String goodsName = bean.getGoodsName();
            mBinding.tvGiftName.setText(goodsName);
            String relationName = bean.getRelationName();
            mBinding.tvRelaName.setText(String.format("邀请您成为%s", relationName));
        }
    }

    /**
     * 审核
     *
     * @param status
     */
    private void bestAudit(int status) {
        ProRequest.get(getActivity())
                .addParam("bestFriendId", bean.getBestFriendId())
                .addParam("status", status)
                .setUrl(BaseRequestApi.URL_BEST_FRIEND_AUDIT)
                .build()
                .getAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort(status == 2 ? "已拒绝" : "已同意");
                        dismiss();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }
}
