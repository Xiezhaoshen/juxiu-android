package com.benben.room.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.room.R;
import com.benben.room.bean.UserSongListBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class ChooseSongListAdapter extends BaseQuickAdapter<UserSongListBean, BaseViewHolder> {

    private final boolean isSetting;

    public ChooseSongListAdapter(boolean isSetting) {
        super(R.layout.item_song);
        addChildClickViewIds(R.id.tv_submit, R.id.ll_edit);
        this.isSetting = isSetting;
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, UserSongListBean userSongListBean) {
        TextView tvSongName = baseViewHolder.getView(R.id.tv_song_name);
        TextView tvDiamond = baseViewHolder.getView(R.id.tv_diamond);
        TextView tvSubmit = baseViewHolder.getView(R.id.tv_submit);
        LinearLayout ivEdit = baseViewHolder.getView(R.id.ll_edit);
        ivEdit.setVisibility(isSetting ? View.VISIBLE : View.GONE);
        tvSubmit.setText(isSetting ? "编辑" : "点歌");
        tvSubmit.setVisibility(View.VISIBLE);
        tvSongName.setText(userSongListBean.getName());
        tvDiamond.setText(userSongListBean.getPrice());
    }
}
