package com.benben.frame.base.gift;

import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.frame.base.R;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;

import java.util.ArrayList;
import java.util.List;

public class GiftListAdapter extends RecyclerView.Adapter<GiftListAdapter.GiftViewHolder> {
    private List<GiftCategory.GiftItem> data = new ArrayList<>();
    private int lastSelectedPosition = -1;

    @NonNull
    @Override
    public GiftViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new GiftViewHolder(View.inflate(parent.getContext(), R.layout.item_room_gift_new, null));
    }

    @Override
    public void onBindViewHolder(@NonNull GiftViewHolder holder, int position) {
        holder.bindData(data.get(position));
    }

    @Override
    public void onBindViewHolder(@NonNull GiftViewHolder holder, int position, @NonNull List<Object> payloads) {
        if (!payloads.isEmpty()) {
            if (payloads.contains("select")) {
                GiftCategory.GiftItem giftItem = data.get(position);
                holder.updateSelectionUI(giftItem.isSelect(), giftItem);
            }
        } else {
            onBindViewHolder(holder, position);
        }
    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    static class GiftViewHolder extends RecyclerView.ViewHolder {
        private final View itemView;
        private final ImageView ivGiftCover;
        private final TextView tvGiftTips;
        private final TextView tvGiftNum;
        private final TextView tvGiftName;
        private final TextView tvGiftPrice;
        private final ImageView ivGiftWeekStarter;
        private final ImageView ivGiftLock;//是否不能赠送

        public GiftViewHolder(View itemView) {
            super(itemView);
            this.itemView = itemView;
            ivGiftCover = itemView.findViewById(R.id.iv_gift_cover);
            tvGiftTips = itemView.findViewById(R.id.tv_gift_tips);
            ivGiftWeekStarter = itemView.findViewById(R.id.iv_gift_week_starter);
            tvGiftNum = itemView.findViewById(R.id.tv_gift_num);
            tvGiftName = itemView.findViewById(R.id.tv_gift_name);
            tvGiftPrice = itemView.findViewById(R.id.tv_gift_price);
            ivGiftLock = itemView.findViewById(R.id.iv_gift_lock);
        }

        void bind(GiftCategory.GiftItem item) {
            GiftCategory.GiftItem selectedItem = SelectionManager.getInstance().getSelectedItem();
            boolean isSelect = selectedItem != null
                    && selectedItem.getId().equals(item.getId()) && selectedItem.isBackPack() == item.isBackPack();
            updateSelectionUI(isSelect, item);
            itemView.setOnClickListener(v -> {
                if (item.getIsBb() == 0) {
                    if (item.getIsSend() == 0) {
                        ToastUtils.showShort("您还未达到相应等级，暂不能赠送该礼物");
                        return;
                    }
                }
                if (isSelect) {
                    SelectionManager.getInstance().setSelectedItem(null);
                } else {
                    SelectionManager.getInstance().setSelectedItem(item);
                }
            });
        }

        void bindData(GiftCategory.GiftItem item) {
            int isCycle = item.getIsCycle();
            int isBb = item.getIsBb();
            if (isBb == 1) {
                ivGiftWeekStarter.setImageResource(R.mipmap.ic_gift_loucky);
                ivGiftWeekStarter.setVisibility(View.VISIBLE);
            } else if (isCycle == 1) {
                ivGiftWeekStarter.setImageResource(R.mipmap.ic_gift_week_starter);
                ivGiftWeekStarter.setVisibility(View.VISIBLE);
            } else {
                ivGiftWeekStarter.setVisibility(View.GONE);
            }
            ImageLoader.loadNetImage(itemView.getContext(), item.getImage(), R.mipmap.banner_default, ivGiftCover);
            tvGiftName.setText(item.getName());
            tvGiftPrice.setText(item.getPrice());
            if (ObjectUtils.isNotEmpty(item.getNamingName())) {
                tvGiftTips.setVisibility(View.VISIBLE);
                tvGiftTips.setText(item.getNamingName());
            } else {
                tvGiftTips.setVisibility(View.GONE);
            }
            int isSend = item.getIsSend();
            if (isBb == 0) {
                ivGiftLock.setVisibility(isSend == 0 ? View.VISIBLE : View.GONE);
            } else {
                ivGiftLock.setVisibility(View.GONE);
            }
            bind(item);
        }

        private void updateSelectionUI(boolean isSelected, GiftCategory.GiftItem item) {
            itemView.setBackgroundResource(isSelected ?
                    R.drawable.shape_cp_gift_yes
                    : Color.TRANSPARENT);
            tvGiftPrice.setTextColor(ColorUtils.getColor(R.color.color_FFF689));
            if (isSelected) {
                tvGiftNum.setVisibility(ObjectUtils.isNotEmpty(item.isBackPack() ? item.getGoodsNum() : item.getCount()) ? View.VISIBLE : View.GONE);
                tvGiftNum.setText(item.isBackPack() ? item.getGoodsNum() : item.getCount());
            } else {
                if (item.isBackPack()) {
                    tvGiftNum.setVisibility(View.VISIBLE);
                    tvGiftNum.setText(item.getGoodsNum());
                } else {
                    tvGiftNum.setVisibility(View.GONE);
                }
            }
        }
    }

    public void setData(List<GiftCategory.GiftItem> data) {
        this.data = data;
        notifyDataSetChanged();
    }

    public GiftCategory.GiftItem getItem(int position) {
        return data.get(position);
    }

    public void clearSelection() {
        if (lastSelectedPosition != -1) {
            data.get(lastSelectedPosition).setSelect(false);
            notifyItemChanged(lastSelectedPosition);
            lastSelectedPosition = -1;
        }
    }

    public GiftCategory.GiftItem getSelectedItem() {
        return (lastSelectedPosition != -1) ?
                data.get(lastSelectedPosition) : null;
    }

    public void setSelectedPosition(int position) {
        if (position < 0 || position >= data.size()) return;
        if (lastSelectedPosition != -1) {
            data.get(lastSelectedPosition).setSelect(false);
            notifyItemChanged(lastSelectedPosition);
        }
        data.get(position).setSelect(true);
        lastSelectedPosition = position;
        notifyItemChanged(position);
    }

    public int getDataPosition(String id) {
        for (int i = 0; i < data.size(); i++) {
            if (data.get(i).getId().equals(id)) {
                return i;
            }
        }
        return -1;
    }
}
