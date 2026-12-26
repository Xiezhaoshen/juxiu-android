package com.benben.dialog;

import android.content.Context;

import androidx.annotation.NonNull;

import com.benben.adapter.CpGiftAdapter;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.FriendListBean;
import com.benben.bean.GiftListBean;
import com.benben.widget.EqualSpacingItemDecoration;
import com.benben.widget.R;
import com.benben.widget.databinding.PopGiveCpGiftBinding;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.core.BottomPopupView;

import java.util.List;

/**
 * 赠送CP礼物
 */
public class GiveCpGiftPop extends BottomPopupView {

    private final List<GiftListBean> rows;
    private final FriendListBean item;
    private final String leftAvatar;
    private final String nickName;
    private PopGiveCpGiftBinding mBinding;
    private CpGiftAdapter cpGiftAdapter;
    private final OnGiftClickListener listener;

    public GiveCpGiftPop(String avatar, String nickName, @NonNull Context context, List<GiftListBean> rows, FriendListBean item, OnGiftClickListener listener) {
        super(context);
        this.leftAvatar = avatar;
        this.nickName = nickName;
        this.rows = rows;
        this.item = item;
        this.listener = listener;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_give_cp_gift;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopGiveCpGiftBinding.bind(getPopupImplView());
        initAdapter();
        if (item != null) {
            String avatar = item.getAvatar();
            ImageLoader.loadNetImage(getContext(), avatar, mBinding.ivRightAvatar);
            mBinding.tvRightName.setText(item.getNickname());
        }
        mBinding.tvLeftName.setText(nickName);
        ImageLoader.loadNetImage(getContext(), leftAvatar, mBinding.ivLeftAvatar);
        mBinding.tvGiveGift.setOnClickListener(v -> {
            if (listener != null) {
                GiftListBean selectGift = cpGiftAdapter.getSelectGift();
                if (cpGiftAdapter == null) {
                    ToastUtils.showShort("请选择礼物");
                    return;
                }
                listener.onGiftCpClick(selectGift);
            }
        });
    }

    private void initAdapter() {
        cpGiftAdapter = new CpGiftAdapter();
        mBinding.recyclerView.setAdapter(cpGiftAdapter);
        mBinding.recyclerView.addItemDecoration(new EqualSpacingItemDecoration(4, 16, false));
        cpGiftAdapter.setOnItemClickListener((adapter, view, position) -> cpGiftAdapter.setSelected(position));
        cpGiftAdapter.setList(rows);
    }

    public interface OnGiftClickListener {
        void onGiftCpClick(GiftListBean giftListBean);
    }
}
