package com.benben.room.adapter;

import android.view.View;

import androidx.annotation.NonNull;

import com.benben.room.R;
import com.benben.room.bean.PkEndCaseListBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import java.util.List;

public class EndPkAdapter extends BaseQuickAdapter<PkEndCaseListBean, BaseViewHolder> {
    public EndPkAdapter() {
        super(R.layout.item_end_pk);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, PkEndCaseListBean item) {
        View view = viewHolder.getView(R.id.ll_content);
        view.setSelected(item.isSelect());

        String name = item.getName();
        viewHolder.setText(R.id.tv_content, name);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, PkEndCaseListBean item, @NonNull List<?> payloads) {
        super.convert(holder, item, payloads);
        if (payloads.contains("select")) {
            View view = holder.getView(R.id.ll_content);
            view.setSelected(item.isSelect());
        }
    }

    public void setSelect(int position) {
        for (PkEndCaseListBean datum : getData()) {
            if (datum.isSelect()) {
                datum.setSelect(false);
                notifyItemChanged(getData().indexOf(datum), "select");
            }
        }
        getData().get(position).setSelect(true);
        notifyItemChanged(position, "select");
    }

    public PkEndCaseListBean getSelect() {
        for (PkEndCaseListBean datum : getData()) {
            if (datum.isSelect()) {
                return datum;
            }
        }
        return null;
    }
}
