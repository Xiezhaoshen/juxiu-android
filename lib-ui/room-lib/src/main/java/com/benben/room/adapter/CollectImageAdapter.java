package com.benben.room.adapter;


import android.view.View;
import android.widget.ImageView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.room.R;
import com.benben.bean.RoomMenuListBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import java.util.ArrayList;
import java.util.List;

public class CollectImageAdapter extends BaseQuickAdapter<RoomMenuListBean, BaseViewHolder> {
    private boolean isEdit;//是否编辑

    public CollectImageAdapter() {
        super(R.layout.item_collect_emoji);
        addChildClickViewIds(R.id.iv_select);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, RoomMenuListBean chatFace) {
        ImageView image = viewHolder.getView(R.id.image);
        if (!"-1".equals(chatFace.getId())) {
            ImageLoader.loadNetImage(image.getContext(), chatFace.getImage(), image);
            viewHolder.getView(R.id.iv_select).setVisibility(isEdit ? View.VISIBLE : View.GONE);
        } else {
            image.setImageResource(chatFace.getImageRes());
            viewHolder.getView(R.id.iv_select).setVisibility(View.GONE);
        }
        viewHolder.getView(R.id.iv_select).setSelected(chatFace.isSelect());
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, RoomMenuListBean item, @NonNull List<?> payloads) {
        super.convert(holder, item, payloads);
        if (payloads.contains("edit")) {
            if (!"-1".equals(item.getId())) {
                holder.getView(R.id.iv_select).setVisibility(isEdit ? View.VISIBLE : View.GONE);
            } else {
                holder.getView(R.id.iv_select).setVisibility(View.GONE);
            }
        } else {
            holder.getView(R.id.iv_select).setSelected(item.isSelect());
        }
    }

    public void setEditStatus(boolean isEdit) {
        this.isEdit = isEdit;
        notifyItemRangeChanged(0, getData().size(), "edit");
    }

    public void setSelectItem(int position) {
        RoomMenuListBean chatFace = getData().get(position);
        chatFace.setSelect(!chatFace.isSelect());
        notifyItemChanged(position, "select");
    }

    public List<RoomMenuListBean> getSelectItem() {
        List<RoomMenuListBean> selectItem = new ArrayList<>();
        for (RoomMenuListBean chatFace : getData()) {
            if (chatFace.isSelect()&&  !"-1".equals(chatFace.getId())) {
                selectItem.add(chatFace);
            }
        }
        return selectItem;
    }

    public void setAllItem(boolean isAll) {
        for (RoomMenuListBean chatFace : getData()) {
            chatFace.setSelect(isAll);
        }
        notifyItemRangeChanged(0, getData().size(), "select");
    }
}
