package com.phyl.app.frame.ui.mine.adapter;

import android.widget.ImageView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.phyl.app.R;
import com.phyl.app.frame.ui.mine.bean.UserNobilityBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/**
 * 创建日期   2025/3/26 17:38
 *
 * @author bcai
 * @类说明
 */
public class UserNobilityAdapter extends BaseQuickAdapter<UserNobilityBean.EquitieListBean, BaseViewHolder> {
    public UserNobilityAdapter() {
        super(R.layout.item_user_nobility);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, UserNobilityBean.EquitieListBean data) {
        String image = data.getImage();
        ImageView ivWealthLevel = viewHolder.getView(R.id.iv_wealth_level);
        ImageLoader.loadNetImage(ivWealthLevel.getContext(), image, ivWealthLevel);
        viewHolder.setText(R.id.tv_wealth_title, data.getTitle());
        viewHolder.setText(R.id.tv_wealth_level, data.getMessage());
    }
}
