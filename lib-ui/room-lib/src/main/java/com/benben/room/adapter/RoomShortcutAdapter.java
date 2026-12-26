package com.benben.room.adapter;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.room.R;
import com.benben.room.bean.RoomStockListBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.lxj.xpopup.XPopup;

/**
 * 快捷回复语
 */
public class RoomShortcutAdapter extends BaseQuickAdapter<RoomStockListBean, BaseViewHolder> {
    private OnItemLongClickListener onTipsClickListener;

    public RoomShortcutAdapter() {
        super(R.layout.item_room_shortcut);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, RoomStockListBean data) {
        TextView tvContent = viewHolder.getView(R.id.tv_content);
        tvContent.setText(data.getWord());

        final XPopup.Builder builder = new XPopup.Builder(getContext()).watchView(viewHolder.itemView);
        tvContent.setOnLongClickListener(v -> {
            onTipsClickListener.onTipsClick(data, builder, viewHolder.itemView);
            return true;
        });
    }

    /**
     * 更新快捷语
     * @param item
     */
    public void update(RoomStockListBean item) {
        for (int i = 0; i < getData().size(); i++) {
            if (item.getId().equals(getData().get(i).getId())) {
                getData().set(i, item);
                notifyItemChanged(i);
                break;
            }
        }
    }

    public void setOnTipsClickListener(OnItemLongClickListener onTipsClickListener) {
        this.onTipsClickListener = onTipsClickListener;
    }

    public interface OnItemLongClickListener {
        void onTipsClick(RoomStockListBean data, XPopup.Builder builder, View view);
    }
}
