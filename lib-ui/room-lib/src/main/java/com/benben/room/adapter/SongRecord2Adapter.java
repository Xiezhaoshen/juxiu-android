package com.benben.room.adapter;

import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.room.R;
import com.benben.room.bean.SongRecordListBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class SongRecord2Adapter extends BaseQuickAdapter<SongRecordListBean, BaseViewHolder> {
    public SongRecord2Adapter() {
        super(R.layout.item_song_records_2);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, SongRecordListBean songRecordListBean) {
        TextView tvSongName = baseViewHolder.getView(R.id.tv_song_name);
        TextView tvSingerName = baseViewHolder.getView(R.id.tv_singer_name);
        TextView tvChooseSong = baseViewHolder.getView(R.id.tv_choose_song);
        TextView tvCreateTime = baseViewHolder.getView(R.id.tv_create_time);
        tvSongName.setText(songRecordListBean.getOriginalName());
        tvSingerName.setText(String.format("演唱者：%s", songRecordListBean.getUserName()));
        tvChooseSong.setText(String.format("点唱者：%s", songRecordListBean.getClickUserName()));

        tvCreateTime.setText(songRecordListBean.getCreateTime());
    }
}
