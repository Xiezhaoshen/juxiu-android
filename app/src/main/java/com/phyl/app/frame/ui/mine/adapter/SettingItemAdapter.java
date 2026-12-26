package com.phyl.app.frame.ui.mine.adapter;

import androidx.annotation.NonNull;

import com.phyl.app.frame.ui.mine.bean.SettingItemBean;
import com.phyl.app.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import java.util.List;

public class SettingItemAdapter extends BaseQuickAdapter<SettingItemBean, BaseViewHolder> {
    public SettingItemAdapter(List<SettingItemBean> data, boolean isBig) {
        super(isBig ? R.layout.item_setting_big : R.layout.item_setting, data);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, SettingItemBean settingItemBean) {
        viewHolder.setImageResource(R.id.iv_title, settingItemBean.getResId());
        viewHolder.setText(R.id.tv_title, settingItemBean.getTitle());
    }
}
