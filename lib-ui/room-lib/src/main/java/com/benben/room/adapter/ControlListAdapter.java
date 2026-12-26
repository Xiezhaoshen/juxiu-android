package com.benben.room.adapter;

import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.room.R;
import com.benben.room.bean.ControlListBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import java.util.List;

public class ControlListAdapter extends BaseQuickAdapter<ControlListBean, BaseViewHolder> {

    public ControlListAdapter() {
        super(R.layout.item_manager_user);
        addChildClickViewIds(R.id.tv_add_manager);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, ControlListBean controlListBean) {
        String avatar = controlListBean.getAvatar();
        String nickname = controlListBean.getNickname();
        viewHolder.setText(R.id.tv_name, nickname);
        ImageLoader.loadNetImage(getContext(), avatar, R.mipmap.ava_default, viewHolder.getView(R.id.riv_header));
        TextView tvAddManager = viewHolder.getView(R.id.tv_add_manager);
        tvAddManager.setSelected(true);
        tvAddManager.setText("移除管理员");
        int sex = controlListBean.getSex();
        ImageView ivSex = viewHolder.getView(R.id.iv_sex);
        ivSex.setImageResource(sex == 2 ? R.mipmap.ic_sex_woman : R.mipmap.ic_sex_man);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, ControlListBean item, @NonNull List<?> payloads) {
        if(payloads.isEmpty()){
            super.convert(holder, item, payloads);
        }else{
            TextView tvAddManager = holder.getView(R.id.tv_add_manager);
        }
    }
}
