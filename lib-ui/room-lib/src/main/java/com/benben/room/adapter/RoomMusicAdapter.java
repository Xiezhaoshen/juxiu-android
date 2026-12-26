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
import com.mcxtzhang.swipemenulib.SwipeMenuLayout;

import java.util.ArrayList;
import java.util.List;

public class RoomMusicAdapter extends BaseQuickAdapter<RoomMusicListBean, BaseViewHolder> {
    private final boolean isSelect;
    private boolean isAllSelect;

    public RoomMusicAdapter(boolean isShowSelect) {
        super(R.layout.item_room_music);
        this.isSelect = isShowSelect;
        addChildClickViewIds(R.id.tv_delete, R.id.checkbox,R.id.iv_music_cover,R.id.cl_content);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, RoomMusicListBean item) {
        CheckView checkView = viewHolder.getView(R.id.checkbox);
        TextView tvMusicName = viewHolder.getView(R.id.tv_music_name);
        TextView tvMusicTime = viewHolder.getView(R.id.tv_music_time);
        ImageView ivMusicPlayStatus = viewHolder.getView(R.id.iv_music_play_status);
        tvMusicTime.setText(item.getMusicNum());
        tvMusicName.setText(item.getMusicName());
        checkView.setVisibility(isSelect ? View.VISIBLE : View.GONE);
        SwipeMenuLayout swipeMenuLayout = viewHolder.getView(R.id.swipemenulayout);
        swipeMenuLayout.setSwipeEnable(!isSelect);
        RoundedImageView ivMusicCover = viewHolder.getView(R.id.iv_music_cover);
        if (ObjectUtils.isNotEmpty(item.getMusicCover())) {
            ImageLoader.loadNetImage(ivMusicCover.getContext(), item.getMusicCover(), R.mipmap.ic_music_cover, ivMusicCover);
        } else {
            ivMusicCover.setImageResource(R.mipmap.ic_music_cover);
        }
        ivMusicPlayStatus.setVisibility(item.isPlaying() ? View.VISIBLE : View.GONE);
        tvMusicName.setSelected(item.isPlaying());
    }

    public List<RoomMusicListBean> setAllSelect() {
        List<RoomMusicListBean> objects = new ArrayList<>();
        List<RoomMusicListBean> data = getData();
        for (int i = 0; i < data.size(); i++) {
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

    public void setPlaying(String id, int status) {
        for (int i = 0; i < getData().size(); i++) {
            RoomMusicListBean roomMusicListBean = getData().get(i);
            if (roomMusicListBean.getId().equals(id)) {
                roomMusicListBean.setPlayStatus(status);
            } else {
                roomMusicListBean.setPlayStatus(0);
            }
        }
        notifyDataSetChanged();
    }
}
