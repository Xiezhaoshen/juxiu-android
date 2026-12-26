package com.benben.room.adapter;

import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.room.R;
import com.benben.room.bean.RoomTypeBean;
import com.benben.room.bean.SelectRoomTypeBean;
import com.benben.widget.EqualSpacingItemDecoration;
import com.blankj.utilcode.util.ObjectUtils;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import java.util.List;

public class SelectRoomTypeAdapter extends BaseMultiItemQuickAdapter<SelectRoomTypeBean, BaseViewHolder> {
    private OnSelectItemListener listener;

    public SelectRoomTypeAdapter() {
        addItemType(SelectRoomTypeBean.TYPE_TITLE, R.layout.item_room_type_title);
        addItemType(SelectRoomTypeBean.TYPE_CONTENT, R.layout.layout_content);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, SelectRoomTypeBean selectRoomTypeBean) {
        int itemViewType = getItemViewType(viewHolder.getLayoutPosition());
        switch (itemViewType) {
            case SelectRoomTypeBean.TYPE_TITLE:
                TextView tvHotTitle = viewHolder.getView(R.id.tv_title);
                tvHotTitle.setText(selectRoomTypeBean.getTitle());
                break;
            case SelectRoomTypeBean.TYPE_CONTENT:
                List<RoomTypeBean.DirectTypeListDTO> contents = selectRoomTypeBean.getContents();
                RecyclerView recyclerView = viewHolder.getView(R.id.recyclerView);
                SelectRoomTypeContentAdapter mAdapter;
                if (recyclerView.getAdapter() == null) {
                    recyclerView.addItemDecoration(new EqualSpacingItemDecoration(3, 14, false));
                    recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));
                    mAdapter = new SelectRoomTypeContentAdapter();
                    mAdapter.setOnItemClickListener((adapter, view, position) -> {
                        resetItem();
                        setSelectItem(position, mAdapter);
                    });
                    recyclerView.setAdapter(mAdapter);
                } else {
                    mAdapter = (SelectRoomTypeContentAdapter) recyclerView.getAdapter();
                }
                mAdapter.setNewInstance(contents);
                break;
        }
    }

    public void resetItem() {
        for (int a = 0; a < getData().size(); a++) {
            SelectRoomTypeBean selectRoomTypeBean = getData().get(a);
            int itemType = getData().get(a).getItemType();
            if (itemType == SelectRoomTypeBean.TYPE_CONTENT) {
                List<RoomTypeBean.DirectTypeListDTO> contents = selectRoomTypeBean.getContents();
                for (RoomTypeBean.DirectTypeListDTO content : contents) {
                    content.setSelected(false);
                }
                RecyclerView recyclerView = (RecyclerView) getViewByPosition(a, R.id.recyclerView);
                if (ObjectUtils.isNotEmpty(recyclerView)) {
                    RecyclerView.Adapter adapter = recyclerView.getAdapter();
                    if (adapter != null) {
                        ((SelectRoomTypeContentAdapter) adapter).setList(contents);
                    }
                }
            }
        }
    }

    public void setSelectItem(int position, SelectRoomTypeContentAdapter adapter) {
        RoomTypeBean.DirectTypeListDTO item = adapter.getItem(position);
        item.setSelected(true);
        adapter.notifyItemChanged(position, "select");
        if(listener!=null){
            listener.onSelectItem(item);
        }
    }

    public RoomTypeBean.DirectTypeListDTO getSelectItem() {
        for (int a = 0; a < getData().size(); a++) {
            SelectRoomTypeBean selectRoomTypeBean = getData().get(a);
            int itemType = getData().get(a).getItemType();
            if (itemType == SelectRoomTypeBean.TYPE_CONTENT) {
                List<RoomTypeBean.DirectTypeListDTO> contents = selectRoomTypeBean.getContents();
                for (RoomTypeBean.DirectTypeListDTO content : contents) {
                    if (content.isSelected()) {
                        return content;
                    }
                }
            }
        }
        return null;
    }

    public void setSelectItemListener(OnSelectItemListener listener) {
        this.listener = listener;
    }

    public interface OnSelectItemListener {
        void onSelectItem(RoomTypeBean.DirectTypeListDTO item);
    }
}
