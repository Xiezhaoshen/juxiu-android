package com.benben.dialog;

import android.util.TypedValue;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.bean.BaseSelectorStringBean;
import com.benben.bean.SelectorStringConfig;
import com.benben.widget.R;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;


/**
 * Created by Android Studio.
 * User: yj
 * Date: 2022/1/13
 * Time: 16:41
 * 项目名称：LoveStreet
 * 类名称：BottomListAdapter2
 */
public class BottomListAdapter2 extends CommonQuickAdapter<BaseSelectorStringBean> {

    SelectorStringConfig config;

    public void setConfig(SelectorStringConfig config) {
        this.config = config;
    }

    public BottomListAdapter2() {
        super(R.layout.item_bottom_list2);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, BaseSelectorStringBean bottomListBean) {

        TextView tv_title = baseViewHolder.getView(R.id.tv_title);
        tv_title.setText(bottomListBean.stringName());
        if (bottomListBean.isSelector()) {
            tv_title.setTextSize(TypedValue.COMPLEX_UNIT_SP,config.itemTextSelectorSize);
            tv_title.setTextColor(ContextCompat.getColor(getContext(),config.itemSelectorColor));
        } else {
            tv_title.setTextSize(TypedValue.COMPLEX_UNIT_SP,config.itemTextSize);
            tv_title.setTextColor(ContextCompat.getColor(getContext(),config.itemColor));
        }
        baseViewHolder.setGone(R.id.view,!config.isItemShowLine);
        baseViewHolder.setBackgroundColor(R.id.view,ContextCompat.getColor(getContext(),config.lineColor));

    }
}