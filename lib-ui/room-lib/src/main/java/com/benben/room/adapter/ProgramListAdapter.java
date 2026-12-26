package com.benben.room.adapter;

import android.view.View;
import android.widget.ImageView;

import androidx.annotation.NonNull;

import com.benben.room.R;
import com.benben.room.bean.RoomSongListBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import java.util.List;

public class ProgramListAdapter extends BaseQuickAdapter<RoomSongListBean, BaseViewHolder> {
    private final boolean isShowEdit;
    private final int type;

    public ProgramListAdapter(boolean isShowEdit, int type) {
        super(R.layout.item_program);
        addChildClickViewIds(R.id.iv_program_delete, R.id.tv_edit_program);
        this.isShowEdit = isShowEdit;
        this.type = type;
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, RoomSongListBean data) {
        viewHolder.setText(R.id.tv_program_name, data.getName());
        View view = viewHolder.getView(R.id.iv_program_delete);
        View ivProgramEdit = viewHolder.getView(R.id.tv_edit_program);
        view.setVisibility(isShowEdit ? View.VISIBLE : View.GONE);
        ivProgramEdit.setVisibility(isShowEdit ? View.VISIBLE : View.GONE);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, RoomSongListBean item, @NonNull List<?> payloads) {
        super.convert(holder, item, payloads);
        holder.setText(R.id.tv_program_name, item.getName());
    }
}
