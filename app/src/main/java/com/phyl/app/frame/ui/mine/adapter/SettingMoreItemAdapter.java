package com.phyl.app.frame.ui.mine.adapter;

import androidx.annotation.NonNull;

import com.phyl.app.R;
import com.phyl.app.frame.ui.mine.bean.SettingItemBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import java.util.List;

/**
 * 创建日期   2025/3/13 14:00
 *
 * @author bcai
 * @类说明
 */
public class SettingMoreItemAdapter extends BaseQuickAdapter<SettingItemBean, BaseViewHolder> {
    public SettingMoreItemAdapter(List<SettingItemBean> data) {
        super(R.layout.item_setting_more, data);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, SettingItemBean settingItemBean) {
        viewHolder.setImageResource(R.id.iv_title, settingItemBean.getResId());
        viewHolder.setText(R.id.tv_title, settingItemBean.getTitle());
        int index =  viewHolder.getLayoutPosition();
        if ((getData().size() - 1 ) == index) {
            viewHolder.setGone(R.id.view_line, true);
        } else {
            viewHolder.setVisible(R.id.view_line, true);
        }
    }
}
