package com.benben.room.adapter;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;

import com.benben.room.R;
import com.benben.room.bean.SongRecordListBean;
import com.benben.room.widget.room.RoomDataManager;
import com.blankj.utilcode.util.ColorUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class SongRecordAdapter extends BaseQuickAdapter<SongRecordListBean, BaseViewHolder> {
    public SongRecordAdapter() {
        super(R.layout.item_song_records);
        addChildClickViewIds(R.id.tv_song_state);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, SongRecordListBean songRecordListBean) {
        int userIdentity = RoomDataManager.getInstance().getRoomDetails().getUserIdentity();
        TextView tvSongName = baseViewHolder.getView(R.id.tv_song_name);
        TextView tvSingerName = baseViewHolder.getView(R.id.tv_singer_name);
        TextView tvChooseSong = baseViewHolder.getView(R.id.tv_choose_song);
        TextView tvCreateTime = baseViewHolder.getView(R.id.tv_create_time);
        TextView tvSongState = baseViewHolder.getView(R.id.tv_song_state);
        TextView tvStatus = baseViewHolder.getView(R.id.tv_status);
        LinearLayout llSongStatus = baseViewHolder.getView(R.id.ll_song_status);
        TextView tvSongStatus = baseViewHolder.getView(R.id.tv_song_status);
        ImageView ivSongStatus = baseViewHolder.getView(R.id.iv_song_status);
        tvSongName.setText(songRecordListBean.getOriginalName());
        tvSingerName.setText(String.format("演唱者：%s", songRecordListBean.getUserName()));
        tvChooseSong.setText(String.format("点唱者：%s", songRecordListBean.getClickUserName()));

        tvCreateTime.setText(songRecordListBean.getCreateTime());
        String status = songRecordListBean.getStatus();
        ivSongStatus.setVisibility(GONE);
        tvStatus.setVisibility(GONE);
        llSongStatus.setVisibility(GONE);
        if ("2".equals(status)) {
            tvSongStatus.setText("演唱中");
            llSongStatus.setBackgroundResource(R.drawable.shape_room_wheat_tag_1);
            tvSongStatus.setTextColor(ColorUtils.getColor(R.color.white));
            ivSongStatus.setVisibility(VISIBLE);
            llSongStatus.setVisibility(VISIBLE);
            if (userIdentity == 0 || userIdentity == 3) {
                tvSongState.setVisibility(VISIBLE);
            } else {
                tvSongState.setVisibility(GONE);
            }
            tvSongState.setText("结束演唱");
            tvSongState.setTextColor(ColorUtils.getColor(R.color.main_color));
            tvSongState.setBackgroundResource(R.drawable.shape_main_25radius_stroke);
        } else if ("0".equals(status)) {
            tvSongStatus.setText("准备演唱");
            llSongStatus.setBackgroundResource(0);
            ivSongStatus.setVisibility(GONE);
            llSongStatus.setVisibility(VISIBLE);
            tvSongStatus.setTextColor(ContextCompat.getColor(getContext(), R.color.main_color));
            if (userIdentity == 0 || userIdentity == 3) {
                tvSongState.setVisibility(VISIBLE);
            } else {
                tvSongState.setVisibility(GONE);
            }
            tvSongState.setText("开始演唱");
            tvSongState.setTextColor(ColorUtils.getColor(R.color.color_063A52));
            tvSongState.setBackgroundResource(R.drawable.shape_main_25radius);
        } else {
            ivSongStatus.setVisibility(GONE);
            llSongStatus.setVisibility(VISIBLE);
            llSongStatus.setBackgroundResource(0);
            String gapDiamondNum = songRecordListBean.getGapIntegralNum();
            tvSongStatus.setText("相差" + gapDiamondNum + "星币");
            tvSongStatus.setTextColor(ContextCompat.getColor(getContext(), R.color.color_FFFD92));
            tvSongState.setText("+星币");
            tvSongState.setBackgroundResource(R.drawable.shape_fffd92_14);
            tvSongState.setVisibility(VISIBLE);
            tvStatus.setVisibility(VISIBLE);
        }
    }
}
