package com.benben.dialog;

import android.content.Context;

import androidx.annotation.NonNull;

import com.benben.adapter.CpGiftAdapter;
import com.benben.adapter.FriendLabelAdapter;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.FriendListBean;
import com.benben.bean.GiftListBean;
import com.benben.bean.RelationListBean;
import com.benben.widget.EqualSpacingItemDecoration;
import com.benben.widget.R;
import com.benben.widget.databinding.PopGiveFriendGiftBinding;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.core.BottomPopupView;

import java.util.List;

/**
 * 赠送挚友礼物
 */
public class GiveFriendPop extends BottomPopupView {

    private com.benben.widget.databinding.PopGiveFriendGiftBinding mBinding;
    private List<GiftListBean> rows;
    private List<RelationListBean> response;
    private CpGiftAdapter cpGiftAdapter;
    private OnGiftClickListener listener;
    private FriendLabelAdapter friendLabelAdapter;
    private FriendListBean item;

    public GiveFriendPop(@NonNull Context context, List<GiftListBean> rows,
                         List<RelationListBean> response, FriendListBean item, OnGiftClickListener listener) {
        super(context);
        this.rows = rows;
        this.response = response;
        this.item = item;
        this.listener = listener;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_give_friend_gift;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopGiveFriendGiftBinding.bind(getPopupImplView());
        initAdapter();
        if (item != null) {
            String avatar = item.getAvatar();
            ImageLoader.loadNetImage(getContext(), avatar, mBinding.ivHeader);
            mBinding.tvFriendName.setText(item.getNickname());
        }
        mBinding.tvGiveGift.setOnClickListener(v -> {
            if (listener != null) {
                RelationListBean selectItem = friendLabelAdapter.getSelectItem();
                if (selectItem == null) {
                    ToastUtils.showShort("请选择关系");
                    return;
                }
                GiftListBean selectItem1 = cpGiftAdapter.getSelectGift();
                if (selectItem1 == null) {
                    ToastUtils.showShort("请选择礼物");
                    return;
                }
                listener.onGiftFriendClick(selectItem, selectItem1);
            }
        });
        setItem(0);
    }

    private void initAdapter() {
        friendLabelAdapter = new FriendLabelAdapter();
        mBinding.rvLabels.setAdapter(friendLabelAdapter);
        friendLabelAdapter.setList(response);
        mBinding.rvLabels.addItemDecoration(new EqualSpacingItemDecoration(4, 16, false));

        mBinding.recyclerView.addItemDecoration(new EqualSpacingItemDecoration(4, 16, false));
        cpGiftAdapter = new CpGiftAdapter();
        mBinding.recyclerView.setAdapter(cpGiftAdapter);
        cpGiftAdapter.setNewInstance(rows);

        cpGiftAdapter.setOnItemClickListener((adapter, view, position) -> cpGiftAdapter.setSelected(position));
        friendLabelAdapter.setOnItemClickListener((adapter, view, position) -> {
            setItem(position);
        });
    }

    private void setItem(int position) {
        RelationListBean item1 = friendLabelAdapter.getItem(position);
        String name = item1.getName();
        mBinding.tvFriendLevel.setText(String.format("Lv.1%s", name));
        friendLabelAdapter.setSelect(position);
    }

    public interface OnGiftClickListener {
        void onGiftFriendClick(RelationListBean relationListBean, GiftListBean giftListBean);
    }
}
