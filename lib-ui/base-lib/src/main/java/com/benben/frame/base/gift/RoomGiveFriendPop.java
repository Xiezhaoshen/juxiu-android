package com.benben.frame.base.gift;

import android.content.Context;

import androidx.annotation.NonNull;

import com.benben.adapter.FriendLabelAdapter;
import com.benben.basecommon.common.BigDecimalUtils;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.RelationListBean;
import com.benben.bean.RoomFriendStatusBean;
import com.benben.bean.RoomSeatBean;
import com.benben.dialog.CommonDialog;
import com.benben.frame.base.R;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.databinding.PopRoomFriendGiftBinding;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.utils.AppDialogUtils;
import com.benben.widget.EqualSpacingItemDecoration;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.core.BottomPopupView;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 送挚友礼物
 */
public class RoomGiveFriendPop extends BottomPopupView {

    private final GiftCategory.GiftItem giftItem;
    private final RoomSeatBean roomSeatBean;
    private final List<RelationListBean> response;
    private final String directId;
    private String giftNum = "1";
    private PopRoomFriendGiftBinding mBinding;
    private FriendLabelAdapter friendLabelAdapter;

    public RoomGiveFriendPop(@NonNull Context context,
                             GiftCategory.GiftItem giftItem,
                             RoomSeatBean roomSeatBean,
                             List<RelationListBean> response,
                             String giftNum, String directId) {
        super(context);
        this.giftItem = giftItem;
        this.roomSeatBean = roomSeatBean;
        this.response = response;
        this.giftNum = giftNum;
        this.directId = directId;
    }

    @Override
    protected int getImplLayoutId() {
        return com.benben.frame.base.R.layout.pop_room_friend_gift;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopRoomFriendGiftBinding.bind(getPopupImplView());
        if (giftItem != null) {
            mBinding.tvGiftTips.setText("你将送出[" + giftItem.getName() + "]发起申请");
            ImageLoader.loadNetImage(mBinding.ivGift.getContext(), giftItem.getImage(), mBinding.ivGift);
            String price = giftItem.getPrice();
            String totalPrice = BigDecimalUtils.mul(price, giftNum).toString();
            mBinding.tvGiftPrice.setText(totalPrice + "星币");
        }
        if (roomSeatBean != null) {
            mBinding.tvFriendName.setText(roomSeatBean.getNickname());
            ImageLoader.loadNetImage(mBinding.ivFriendHeader.getContext(), roomSeatBean.getAvatar(), mBinding.ivFriendHeader);
            mBinding.ivSex.setImageResource(roomSeatBean.getSex() == 1 ? R.mipmap.ic_sex_man : R.mipmap.ic_sex_woman);
        }
        friendLabelAdapter = new FriendLabelAdapter();
        mBinding.rvLabels.setAdapter(friendLabelAdapter);
        friendLabelAdapter.setList(response);
        mBinding.rvLabels.addItemDecoration(new EqualSpacingItemDecoration(4, 16, false));
        friendLabelAdapter.setOnItemClickListener((adapter, view, position) -> {
            friendLabelAdapter.setSelect(position);
            RelationListBean selectItem = friendLabelAdapter.getSelectItem();
            String name = selectItem.getName();
            mBinding.tvLevel.setText(name);
        });
        mBinding.tvGiveGift.setOnClickListener(view -> {
            if (roomSeatBean != null && giftItem != null) {
                RelationListBean selectItem = friendLabelAdapter.getSelectItem();
                if (selectItem == null) {
                    ToastUtils.showShort("请选择关系");
                    return;
                }
                giveBestGift(giftItem.getId(), giftNum, roomSeatBean.getUserId());
            }
        });
    }

    /**
     * 申请关系
     */
    private void bestApply(String toUserIds, String relationIds, String giftId) {
        Map<String, Object> params = new HashMap<>();
        params.put("goodsId", giftId);
        params.put("goodsNum", giftNum);
        params.put("relationId", relationIds);
        params.put("toUserId", toUserIds);
        params.put("type", 2);
        params.put("directId", directId);

        ProRequest.get(ActivityUtils.getTopActivity())
                .addParams(params)
                .setUrl(BaseRequestApi.URL_BEST_FRIEND_APPLY)
                .build()
                .getAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        dismiss();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    private void giveBestGift(String giftId, String giftNum, String othUserIds) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.URL_GIVE_GIFT_BEST)
                .addParam("goodsId", giftId)
                .addParam("goodsNum", giftNum)
                .addParam("othUserIds", othUserIds)
                .build()
                .getAsync(new ICallback<List<RoomFriendStatusBean>>() {
                    @Override
                    public void onSuccess(List<RoomFriendStatusBean> response) {
                        if (ObjectUtils.isNotEmpty(response)) {
                            RoomFriendStatusBean roomFriendStatusBean = response.get(0);
                            int applyStatus = roomFriendStatusBean.getApplyStatus();
                            if (applyStatus == 1) {
                                String relationName = roomFriendStatusBean.getRelationName();
                                AppDialogUtils.showTwoBTDialog("温馨提示", "您当前和该用户有“" + relationName + "”关系,是否继续赠送？", "取消", "确定", new CommonDialog.OnClickListener() {
                                    @Override
                                    public void rightOnClick() {
                                        bestApply(roomSeatBean.getUserId(), othUserIds, giftItem.getId());
                                    }
                                });
                            }
                        } else {
                            bestApply(roomSeatBean.getUserId(), othUserIds, giftItem.getId());
                        }

                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });

    }
}
