package com.benben.widget.grideview;

import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.constraintlayout.widget.ConstraintLayout;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.widget.R;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2024/3/18
 * Time: 10:36
 * 项目名称：PackMyHome
 * 类名称：GrideAdapter
 */
public class GridAdapter extends CommonQuickAdapter<GridBaseBean> {
    GridConfigBean bottomConfig;

    public GridAdapter(GridConfigBean bottomConfig) {
        super(R.layout.adapter_gride);
        this.bottomConfig = bottomConfig;
        addChildClickViewIds(R.id.item);
    }

    @Override
    protected void convert(@NotNull BaseViewHolder baseViewHolder, GridBaseBean customTabAndViewpageBean) {
        TextView tv = (TextView) baseViewHolder.getView(R.id.name);
        ConstraintLayout item = (ConstraintLayout) baseViewHolder.getView(R.id.item);
        tv.setTextSize(TypedValue.COMPLEX_UNIT_PX, bottomConfig.getItemTextSize());
        tv.setText(customTabAndViewpageBean.getContent());
        ImageView logo = baseViewHolder.getView(R.id.logo);
        TextView tvNumber = baseViewHolder.getView(R.id.tv_number);
        View ivTips = baseViewHolder.getView(R.id.iv_tips);
        tvNumber.setText(String.valueOf(customTabAndViewpageBean.getNumber()));
        tvNumber.setVisibility(customTabAndViewpageBean.getNumber() > 0 ? View.VISIBLE : View.GONE);
        ivTips.setVisibility(customTabAndViewpageBean.isTips() ? View.VISIBLE : View.GONE);
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) logo.getLayoutParams();

        layoutParams.height = bottomConfig.getImageHeight();
        layoutParams.width = bottomConfig.getImageWidth();
        layoutParams.setMargins(0, 0, 0, bottomConfig.getImgMarginBottom());
        if(TextUtils.isEmpty(customTabAndViewpageBean.getContent())) {
            tv.setVisibility(View.GONE);
        }else {
            tv.setVisibility(View.VISIBLE);
        }
        logo.setLayoutParams(layoutParams);

        logo.setImageResource(customTabAndViewpageBean.getImageID());
        if(bottomConfig.getPaddingVertical()!=-1)
            item.setPadding(item.getPaddingLeft(),bottomConfig.getPaddingVertical(),item.getPaddingRight(),
                bottomConfig.getPaddingVertical());
        else
            item.setPadding(item.getPaddingLeft(),bottomConfig.getPaddingTop()!=-1?bottomConfig.getPaddingTop():item.getPaddingTop(),item.getPaddingRight(),
                bottomConfig.getPaddingBottom()!=-1?bottomConfig.getPaddingBottom():item.getPaddingBottom());
    }

}
