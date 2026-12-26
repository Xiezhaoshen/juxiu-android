package com.benben.room.pop;

import android.content.Context;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.basecommon.common.BigDecimalUtils;
import com.benben.dialog.CommonDialog;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.WishListAdapter;
import com.benben.room.bean.WishListBean;
import com.benben.room.databinding.PopWishListBinding;
import com.benben.room.widget.room.RoomDataManager;
import com.benben.utils.AppDialogUtils;
import com.benben.widget.EqualSpacingItemDecoration;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.BottomPopupView;

import java.util.ArrayList;
import java.util.List;

/**
 * 心愿单-主播端
 */
public class WishPop extends BottomPopupView implements AddWishPop.OnAddWishListener {
    private com.benben.room.databinding.PopWishListBinding mBinding;
    private WishListAdapter wishListAdapter;
    private String directId;

    public WishPop(@NonNull Context context) {
        super(context);
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_wish_list;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopWishListBinding.bind(getPopupImplView());
        directId = RoomDataManager.getInstance().getRoomDetails().getId();
        initAdapter();
        initClick();
        getWishList();
    }

    private void initClick() {
        //关闭心愿单
        mBinding.tvClose.setOnClickListener(v -> dismiss());
        //提交
        mBinding.tvSubmit.setOnClickListener(v -> {
//            List<WishListBean> data = wishListAdapter.getData();
//            boolean isWish = false;
//            for (WishListBean datum : data) {
//                if (!"-1".equals(datum.getId())) {
//                    isWish = true;
//                    break;
//                }
//            }
//            if (!isWish) {
//                AppDialogUtils.showOneBTDialog("提示", "请添加心愿单礼物", "确认", new CommonDialog.OnClickListener() {
//                    @Override
//                    public void leftOnClick() {
//
//                    }
//
//                    @Override
//                    public void rightOnClick() {
//
//                    }
//                });
//                return;
//            }
            dismiss();
        });
    }

    private void initAdapter() {
        mBinding.recyclerView.addItemDecoration(new EqualSpacingItemDecoration(3, 16, true));
        wishListAdapter = new WishListAdapter();
        mBinding.recyclerView.setAdapter(wishListAdapter);
        List<WishListBean> directWishList = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            WishListBean wishListBean = new WishListBean();
            wishListBean.setId("-1");
            directWishList.add(wishListBean);
        }
        wishListAdapter.setNewInstance(directWishList);
        wishListAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            WishListBean item = wishListAdapter.getItem(position);
            if (view.getId() == R.id.cl_content) {
                if ("-1".equals(item.getId())) {
                    AddWishPop addWishPop = new AddWishPop(getContext(), position, directId);
                    addWishPop.setOnAddWishListener(WishPop.this);
                    new XPopup.Builder(getContext()).enableDrag(false).autoFocusEditText(false).asCustom(addWishPop).show();
                }
            } else if (view.getId() == R.id.fl_delete_wish) {
                AppDialogUtils.showTwoBTDialog("提示", "确定删除该心愿单？", "取消", "确认", new CommonDialog.OnClickListener() {
                    @Override
                    public void leftOnClick() {

                    }

                    @Override
                    public void rightOnClick() {
                        deleteWish(item, position);
                    }
                });
            }
        });
    }

    public void getWishList() {

        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ROOM_WISH_LIST))
                .addParam("directSeedingId", directId)
                .build().postAsync(new ICallback<ListBean<WishListBean>>() {
                    @Override
                    public void onSuccess(ListBean<WishListBean> response) {
                        List<WishListBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        String totalPrice = "0";
                        for (int i = 0; i < rows.size(); i++) {
                            WishListBean wishListDTO = rows.get(i);
                            String goodsNum = wishListDTO.getWishNum();
                            String goodsPrice = wishListDTO.getPrice();
                            totalPrice = BigDecimalUtils.add(totalPrice, BigDecimalUtils.mul(goodsNum, goodsPrice).toString()).toString();
                            wishListAdapter.setData(i, wishListDTO);
                        }
                        if (!"0".equals(totalPrice)) {
                            mBinding.tvTotalAmount.setText(String.format("总价值%s星币", totalPrice));
                            mBinding.tvTotalAmount.setVisibility(VISIBLE);
                        } else {
                            mBinding.tvTotalAmount.setVisibility(INVISIBLE);
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }

    private void deleteWish(WishListBean item, int position) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("wishId", item.getId())
                .addParam("directSeedingId", directId)
                .setUrl(BaseRequestApi.URL_ROOM_WISH_DELETE).build().postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("删除成功");
                        WishListBean directWishListDTO = new WishListBean();
                        directWishListDTO.setId("-1");
                        wishListAdapter.setData(position, directWishListDTO);
                        List<WishListBean> data = wishListAdapter.getData();
                        String totalPrice = "0";
                        for (WishListBean wishListDTO : data) {
                            String id = wishListDTO.getId();
                            if (!"-1".equals(id)) {
                                String goodsNum = directWishListDTO.getWishNum();
                                String goodsPrice = directWishListDTO.getPrice();
                                totalPrice = BigDecimalUtils.add(totalPrice, BigDecimalUtils.mul(goodsNum, goodsPrice).toString()).toString();
                            }
                        }
                        if (!"0".equals(totalPrice)) {
                            mBinding.tvTotalAmount.setText(String.format("总价值%s星币", totalPrice));
                            mBinding.tvTotalAmount.setVisibility(VISIBLE);
                        } else {
                            mBinding.tvTotalAmount.setVisibility(GONE);
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }


    @Override
    public void onAddWish() {
        getWishList();
    }
}
