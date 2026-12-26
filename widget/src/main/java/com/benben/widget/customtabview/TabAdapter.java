package com.benben.widget.customtabview;

import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.constraintlayout.widget.ConstraintLayout;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.widget.R;
import com.blankj.utilcode.util.SizeUtils;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import org.jetbrains.annotations.NotNull;


/**
 * Created by Android Studio.
 * User: yj
 * Date: 2022/3/5
 * Time: 16:51
 * 项目名称：RotateLive
 * 类名称：TabAdapter
 */
public class TabAdapter extends CommonQuickAdapter<TabBean> {
 TabConfig tabConfig;

    public TabAdapter(TabConfig tabConfig) {
        super(R.layout.item_top);
        this.tabConfig = tabConfig;
        addChildClickViewIds(R.id.cl);
    }



    @Override
    protected void convert(@NotNull BaseViewHolder baseViewHolder, TabBean customTabAndViewpageBean) {
        TextView tv = (TextView) baseViewHolder.getView(R.id.content);
        tv.setTextSize(TypedValue.COMPLEX_UNIT_PX,tabConfig.getTabTextSize());
        tv.setTextColor(tabConfig.getColor(customTabAndViewpageBean.isSelector()));
        tv.setText(customTabAndViewpageBean.getContent());
        baseViewHolder.setBackgroundColor(R.id.v_line,
                tabConfig.getLineColor());
        if(tabConfig.getLineDrawable()!=null) baseViewHolder.setImageDrawable(R.id.v_line,
                tabConfig.getLineDrawable());
        baseViewHolder.setGone(R.id.v_line,!customTabAndViewpageBean.isSelector());
        View view = baseViewHolder.getView(R.id.v_line);
        ConstraintLayout item = baseViewHolder.getView(R.id.cl);
        ViewGroup.LayoutParams itemLayoutParams = item.getLayoutParams();
        if(tabConfig.getTabWidth()!=-1){
            itemLayoutParams.width = tabConfig.getTabWidth();
        }else {
            itemLayoutParams.width = ViewGroup.LayoutParams.WRAP_CONTENT;

        }
        item.setLayoutParams(itemLayoutParams);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if(tabConfig.getLineHeight()!=-1){
            layoutParams.height = tabConfig.getLineHeight();
        }
        if(tabConfig.getLineWidth()!=-1){
            layoutParams.width = tabConfig.getLineWidth();
        }
        view.setLayoutParams(layoutParams);
        ConstraintLayout.LayoutParams layoutParams1 = (ConstraintLayout.LayoutParams) tv.getLayoutParams();
        if(tabConfig.getPdRight()!=-1){
            layoutParams1.setMarginEnd(SizeUtils.dp2px(tabConfig.getPdRight()));
        }
        if(tabConfig.getPdLeft()!=-1){
            layoutParams1.setMarginStart(SizeUtils.dp2px(tabConfig.getPdRight()));
        }
        if(tabConfig.getPdTop()!=-1){
            layoutParams1.topMargin = SizeUtils.dp2px(tabConfig.getPdTop());
        }
        if(tabConfig.getPdRight()!=-1){
            layoutParams1.bottomMargin = SizeUtils.dp2px(tabConfig.getPdBottom());
        }
        tv.setLayoutParams(layoutParams1);
    }
}
