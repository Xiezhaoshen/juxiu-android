package com.benben.widget.tabandviewpage;

import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.constraintlayout.widget.ConstraintLayout;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.widget.R;
import com.benben.widget.tabandviewpage.model.CustomTabAndViewpageBean;
import com.benben.widget.tabandviewpage.model.TabConfig;
import com.blankj.utilcode.util.SizeUtils;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import org.jetbrains.annotations.NotNull;


/**
 * Created by Android Studio.
 * User: yj
 * Date: 2021/6/24
 * Time: 15:24
 * 项目名称：BaseFramework
 * 类名称：TopAdapter
 */
public class TopAdapter  extends CommonQuickAdapter<CustomTabAndViewpageBean> {
    TabConfig tabConfig;

    public TopAdapter(TabConfig tabConfig) {
        super(R.layout.item_top);
        this.tabConfig = tabConfig;
        addChildClickViewIds(R.id.cl);
    }




    @Override
    protected void convert(@NotNull BaseViewHolder baseViewHolder, CustomTabAndViewpageBean customTabAndViewpageBean) {
        TextView tv = (TextView) baseViewHolder.getView(R.id.content);
                tv.setTextSize(TypedValue.COMPLEX_UNIT_PX,tabConfig.getTabTextSize());
                tv.setTextColor(tabConfig.getColor(customTabAndViewpageBean.isSelector()));
                tv.setText(customTabAndViewpageBean.getContent());
        baseViewHolder.setBackgroundColor(R.id.v_line,
                tabConfig.getLineColor());
        baseViewHolder.setGone(R.id.v_line,!customTabAndViewpageBean.isSelector());
        View view = baseViewHolder.getView(R.id.v_line);
        ConstraintLayout item = baseViewHolder.getView(R.id.cl);
        ViewGroup.LayoutParams itemLayoutParams = item.getLayoutParams();
        baseViewHolder.setGone(R.id.tv_number,customTabAndViewpageBean.getNumber()==0);
        if(tabConfig.getTabWidth()!=-1){
            itemLayoutParams.width = tabConfig.getTabWidth();
        }else {
            itemLayoutParams.width = ViewGroup.LayoutParams.MATCH_PARENT;
        }
        item.setLayoutParams(itemLayoutParams);
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) view.getLayoutParams();
        if(tabConfig.getLineHeight()!=-1){
            layoutParams.height = tabConfig.getLineHeight();
        }
        if(tabConfig.getLineWidth()!=-1){
            layoutParams.width = tabConfig.getLineWidth();
        }
        if(tabConfig.getLineBottom()!=-1){
            layoutParams.bottomMargin = SizeUtils.dp2px(tabConfig.getLineBottom());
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
