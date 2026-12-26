package com.benben.room.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.room.R;
import com.benben.room.bean.OperateWheatBean;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class OperateWheatAdapter extends CommonQuickAdapter<OperateWheatBean> {


    public OperateWheatAdapter() {
        super(R.layout.item_operate_wheat);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, OperateWheatBean bean) {
        baseViewHolder.setText(R.id.tv_content,bean.getContent());
    }
}
