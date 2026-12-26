package com.benben.room.pop;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.benben.adapter.ListBean;
import com.benben.bean.FriendListBean;
import com.benben.dialog.GiveCpGiftPop;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.UserInfo;
import com.benben.frame.base.manager.AccountManger;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.WishCountAdapter;
import com.benben.room.adapter.WishGiftListAdapter;
import com.benben.room.bean.GiftListBean;
import com.benben.widget.EqualSpacingItemDecoration;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.BottomPopupView;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AddWishPop extends BottomPopupView {

    private final int position;
    private int selectPosition;
    private final String directId;
    private com.benben.room.databinding.PopAddWishBinding mBinding;
    private WishCountAdapter wishCountAdapter;
    private WishGiftListAdapter wishGiftListAdapter;
    private OnAddWishListener onAddWishListener;

    public AddWishPop(@NonNull Context context, int position, String directId) {
        super(context);
        this.position = position;
        this.directId = directId;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_add_wish;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = DataBindingUtil.bind(getPopupImplView());
        mBinding.ivClose.setOnClickListener(v -> dismissOrHideSoftInput());
        mBinding.tvSubmit.setOnClickListener(v -> addWish());
        initAdapter();
        getGiftList();
    }

    private void initAdapter() {
        mBinding.recyclerView1.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        List<String> counts = Arrays.asList("10", "50", "100");
        wishCountAdapter = new WishCountAdapter();
        mBinding.recyclerView1.setAdapter(wishCountAdapter);
        wishCountAdapter.setList(counts);
        wishCountAdapter.setOnItemClickListener((adapter, view, position) -> {
            AddWishPop.this.selectPosition = position;
            mBinding.edInputNum.setText("");
        });

        mBinding.recyclerView.addItemDecoration(new EqualSpacingItemDecoration(4, SizeUtils.dp2px(7), true));
        wishGiftListAdapter = new WishGiftListAdapter();
        mBinding.recyclerView.setAdapter(wishGiftListAdapter);
        wishGiftListAdapter.setOnItemClickListener((adapter, view, position) -> {
            GiftListBean item = wishGiftListAdapter.getItem(position);
            String wishMaxNum = item.getWishMaxNum();
            mBinding.tv2.setText("礼物数量应在1-" + wishMaxNum + "之间");
            wishGiftListAdapter.setSelect(position);
        });
        mBinding.edInputNum.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                if (ObjectUtils.isNotEmpty(s)) {
                    try {
                        int input = Integer.parseInt(s.toString());
                        if (input > 10000) {
                            mBinding.edInputNum.setText("10000");
                            mBinding.edInputNum.setSelection(mBinding.edInputNum.getText().length());
                        } else if (input == 0) {
                            mBinding.edInputNum.setText("1");
                            mBinding.edInputNum.setSelection(mBinding.edInputNum.getText().length());
                        }
                        wishCountAdapter.setSelect(-1);
                    } catch (NumberFormatException e) {
                        mBinding.edInputNum.setText("");
                    }
                } else {
                    wishCountAdapter.setSelect(selectPosition);
                }
            }
        });
    }


    /**
     * 礼物列表
     */
    private void getGiftList() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("pageNum", 1)
                .addParam("pageSize", 99)
                .setUrl(BaseRequestApi.URL_ROOM_GIFT_LIST)
                .build()
                .getAsync(new ICallback<ListBean<GiftListBean>>() {
                    @Override
                    public void onSuccess(ListBean<GiftListBean> response) {
                        List<GiftListBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        wishGiftListAdapter.setNewInstance(rows);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    private void addWish() {
        GiftListBean selectItem = wishGiftListAdapter.getSelectItem();
        if (selectItem == null) {
            ToastUtils.showShort("请选择心愿礼物");
            return;
        }
        String count;
        CharSequence charSequence = mBinding.edInputNum.getText();
        if (ObjectUtils.isEmpty(charSequence)) {
            String select = wishCountAdapter.getSelect();
            if (ObjectUtils.isNotEmpty(select)) {
                count = select;
            } else {
                count = "10";
            }
        } else {
            count = charSequence.toString();
        }
        if (ObjectUtils.isEmpty(count) || "0".equals(count)) {
            ToastUtils.showShort("请输入正确的心愿单礼物数量");
            return;
        }
        String id = selectItem.getId();
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("directSeedingId", directId)
                .addParam("goodsId", id)
                .addParam("wishNum", count)
                .setUrl(BaseRequestApi.URL_ROOM_WISH_ADD).build().postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("添加成功");
                        if (onAddWishListener != null) {
                            onAddWishListener.onAddWish();
                        }
                        dismiss();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    public void setOnAddWishListener(OnAddWishListener onAddWishListener) {
        this.onAddWishListener = onAddWishListener;
    }

    public interface OnAddWishListener {
        void onAddWish();
    }
}
