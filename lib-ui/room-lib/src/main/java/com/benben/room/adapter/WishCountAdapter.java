package com.benben.room.adapter;

import androidx.annotation.NonNull;

import com.benben.room.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import java.util.List;

public class WishCountAdapter extends BaseQuickAdapter<String, BaseViewHolder> {
    private int select = 0;

    public WishCountAdapter() {
        super(R.layout.item_wish_count);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, String s) {
        viewHolder.setText(R.id.tv_count, s);
        viewHolder.getView(R.id.tv_count).setSelected(select == getItemPosition(s));
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, String item, @NonNull List<?> payloads) {
        if (payloads.isEmpty()) {
            super.convert(holder, item, payloads);
        } else {
            holder.getView(R.id.tv_count).setSelected(select == getItemPosition(item));
        }
    }

    public void setSelect(int select) {
        if (this.select == select) {
            return;
        }
        if (select == -1) {
            this.select = -1;
            notifyDataSetChanged();
            return;
        }
        this.select = select;
        notifyDataSetChanged();
    }

    public String getSelect() {
        if (select == -1) {
            return "";
        }
        return getData().get(select);
    }
}
