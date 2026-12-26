package com.benben.room.pop;

import android.content.Context;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.bean.RoomGiftListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.UserWishAdapter;
import com.benben.room.bean.WishListBean;
import com.benben.room.databinding.PopUserWishBinding;
import com.benben.room.widget.room.RoomDataManager;
import com.benben.widget.EqualSpacingItemDecoration;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.core.BottomPopupView;

import java.util.ArrayList;
import java.util.List;

/**
 * 用户端-心愿单
 */
public class UserWishPop extends BottomPopupView {

    private com.benben.room.databinding.PopUserWishBinding mBinding;
    private UserWishAdapter userWishAdapter;

    public UserWishPop(@NonNull Context context) {
        super(context);
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_user_wish;
    }

    @Override
    protected void onShow() {
        super.onShow();
        getWishList();
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopUserWishBinding.bind(getPopupImplView());
        mBinding.ivClose.setOnClickListener(v -> dismiss());
        initAdapter();
//        mBinding.getRoot().postDelayed(() -> getWishList(), 500);
    }

    private void initAdapter() {
        mBinding.recyclerView.addItemDecoration(new EqualSpacingItemDecoration(3, 10, true));
        userWishAdapter = new UserWishAdapter();
        mBinding.recyclerView.setAdapter(userWishAdapter);
        userWishAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            if (view.getId() == R.id.tv_send) {
                String directId = RoomDataManager.getInstance().getRoomDetails().getId();
                String toUserId = RoomDataManager.getInstance().getRoomDetails().getUserId();
                sendRoomGiftRequest(userWishAdapter.getItem(position), directId, "1", toUserId);
            }
        });
    }

    public void getWishList() {
        String directId = RoomDataManager.getInstance().getRoomDetails().getId();
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ROOM_WISH_LIST))
                .addParam("directSeedingId", directId)
                .build().postAsync(new ICallback<ListBean<WishListBean>>() {
                    @Override
                    public void onSuccess(ListBean<WishListBean> response) {
                        List<WishListBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        userWishAdapter.setList(rows);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }

    public void sendRoomGiftRequest(WishListBean item, String mRoomId, String number, String mUserSelectId) {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ROOM_GIFT_BUY))
                .addParam("goodsId", item.getGoodsId())
                .addParam("goodsNum", number)
                .addParam("othUserIds", mUserSelectId)
                .addParam("directId", mRoomId)
                .build().getAsync(new ICallback<RoomGiftListBean>() {
                    @Override
                    public void onSuccess(RoomGiftListBean response) {
                        ToastUtils.showShort("赠送成功");
                        dismiss();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }
}
