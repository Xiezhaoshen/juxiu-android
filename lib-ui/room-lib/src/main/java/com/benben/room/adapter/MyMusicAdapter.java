package com.benben.room.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.room.R;
import com.benben.room.bean.RoomMusicListBean;
import com.benben.widget.CheckView;
import com.blankj.utilcode.util.ObjectUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

import java.util.ArrayList;
import java.util.List;

public class MyMusicAdapter extends BaseQuickAdapter<RoomMusicListBean, BaseViewHolder> {
    private boolean isShowSelect;
    private boolean isAllSelect;

    public MyMusicAdapter() {
        super(R.layout.item_my_music);
        addChildClickViewIds(R.id.tv_add_music, R.id.iv_delete_music,R.id.checkbox);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, RoomMusicListBean data) {
        TextView tvMusicName = viewHolder.getView(R.id.tv_music_name);
        TextView tvMusicTime = viewHolder.getView(R.id.tv_music_time);
        RoundedImageView ivMusicCover = viewHolder.getView(R.id.iv_music_cover);
        tvMusicName.setText(data.getMusicName());
        CheckView checkbox = viewHolder.getView(R.id.checkbox);
        TextView tvAddMusic = viewHolder.getView(R.id.tv_add_music);
        ImageView ivDeleteMusic = viewHolder.getView(R.id.iv_delete_music);
        checkbox.setVisibility(isShowSelect ? View.VISIBLE : View.GONE);
        tvAddMusic.setVisibility(isShowSelect ? View.GONE : View.VISIBLE);
        ivDeleteMusic.setVisibility(isShowSelect ? View.GONE : View.VISIBLE);
        tvMusicTime.setText(data.getMusicNum());
        if (ObjectUtils.isNotEmpty(data.getMusicCover())) {
            ImageLoader.loadNetImage(ivMusicCover.getContext(), data.getMusicCover(), R.mipmap.ic_music_cover, ivMusicCover);
        } else {
            ivMusicCover.setImageResource(R.mipmap.ic_music_cover);
        }
        tvAddMusic.setText(data.getIsPlay() == 1 ? "已添加" : "添加");
    }

    /**
     * 设置编辑状态
     *
     * @param isShow
     */
    public void setShowSelect(boolean isShow) {
        this.isShowSelect = isShow;
        notifyDataSetChanged();
    }

    public List<RoomMusicListBean> setAllSelect() {
        List<RoomMusicListBean> objects = new ArrayList<>();
        List<RoomMusicListBean> data = getData();
        for (int i = 0; i < data.size(); i++) {
            RoomMusicListBean roomMusicListBean = getData().get(i);
            CheckView checkbox = (CheckView) getViewByPosition(i, R.id.checkbox);
            if (ObjectUtils.isNotEmpty(checkbox)) {
                checkbox.switchover(!isAllSelect);
                if (checkbox.isCheck()) {
                    objects.add(getData().get(i));
                }
            }
        }
        this.isAllSelect = !isAllSelect;
        return objects;
    }

    public List<RoomMusicListBean> getSelectItem() {
        List<RoomMusicListBean> objects = new ArrayList<>();
        for (int i = 0; i < getData().size(); i++) {
            CheckView checkbox = (CheckView) getViewByPosition(i, R.id.checkbox);
            if (ObjectUtils.isNotEmpty(checkbox) && checkbox.isCheck()) {
                objects.add(getData().get(i));
            }
        }
        return objects;
    }
}
