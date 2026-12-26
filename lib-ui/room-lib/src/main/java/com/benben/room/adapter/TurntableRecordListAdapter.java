package com.benben.room.adapter;

import android.widget.ImageView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.room.R;
import com.benben.room.bean.TurntableRecordListBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class TurntableRecordListAdapter extends BaseQuickAdapter<TurntableRecordListBean, BaseViewHolder> {
    public TurntableRecordListAdapter() {
        super(R.layout.item_turntable_record);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, TurntableRecordListBean turntableRecordListBean) {
        ImageView imageView = viewHolder.getView(R.id.iv);
        ImageLoader.loadNetImage(imageView.getContext(), turntableRecordListBean.getTurnplateImage(), R.mipmap.ic_default_wide, imageView);
        String turnplateName = turntableRecordListBean.getTurnplateName();
        viewHolder.setText(R.id.tv_title, "抽中" + turnplateName);
        viewHolder.setText(R.id.tv_time, "中奖时间:" + turntableRecordListBean.getCreateTime());
    }
}
