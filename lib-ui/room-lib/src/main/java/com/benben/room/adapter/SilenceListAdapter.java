package com.benben.room.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.room.R;
import com.benben.room.bean.BannedDirectListBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class SilenceListAdapter extends BaseQuickAdapter<BannedDirectListBean, BaseViewHolder> {
    public SilenceListAdapter() {
        super(R.layout.item_silence);
        addChildClickViewIds(R.id.tv_delete);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, BannedDirectListBean bannedDirectListBean) {
        ImageLoader.loadNetImage(getContext(), bannedDirectListBean.getAvatar(), R.mipmap.ava_default, baseViewHolder.getView(R.id.riv_header));
        baseViewHolder.setText(R.id.tv_name, bannedDirectListBean.getNickname());
        String userId = bannedDirectListBean.getShowId();
        baseViewHolder.setText(R.id.tv_user_id, "ID:" + userId);

        int sex = bannedDirectListBean.getSex();
        ImageView ivSex = baseViewHolder.getView(R.id.iv_sex);
        ivSex.setVisibility(sex == 0 ? View.GONE : View.VISIBLE);
        ivSex.setImageResource(sex == 2 ? R.mipmap.ic_sex_woman : R.mipmap.ic_sex_man);
    }
}
