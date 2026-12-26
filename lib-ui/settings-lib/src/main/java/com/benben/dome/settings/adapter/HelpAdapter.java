package com.benben.dome.settings.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.dome.settings.R;
import com.benben.dome.settings.bean.HelpBean;
import com.benben.widget.CustomMineTextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/4/4
 * Time: 14:12
 * 项目名称：base-demo
 * 类名称：HelpAdapter
 */
public class HelpAdapter extends CommonQuickAdapter<HelpBean> {
    public HelpAdapter() {
        super(R.layout.item_help);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, HelpBean helpBean) {
        CustomMineTextView tv = holder.getView(R.id.tv);
        tv.setLeftText(helpBean.helPTitle());
    }
}
