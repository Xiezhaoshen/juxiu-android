package com.benben.widget.tabandviewpage;

import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.constraintlayout.widget.ConstraintLayout;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.widget.R;
import com.benben.widget.tabandviewpage.model.BottomConfig;
import com.benben.widget.tabandviewpage.model.CustomTabAndViewpageBean;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2021/7/19
 * Time: 23:00
 * 项目名称：BaseFramework
 * 类名称：BottomAdapter
 */
public class BottomAdapter extends CommonQuickAdapter<CustomTabAndViewpageBean> {
    BottomConfig bottomConfig;

    public BottomAdapter(BottomConfig bottomConfig) {
        super(R.layout.item_bottom);
        this.bottomConfig = bottomConfig;
        addChildClickViewIds(R.id.item);
    }

    @Override
    protected void convert(@NotNull BaseViewHolder baseViewHolder, CustomTabAndViewpageBean customTabAndViewpageBean) {
        TextView tv = (TextView) baseViewHolder.getView(R.id.name);
        tv.setTextSize(TypedValue.COMPLEX_UNIT_PX, bottomConfig.getTextSize());
        tv.setTextColor(bottomConfig.getColor(customTabAndViewpageBean.isSelector()));
        tv.setText(customTabAndViewpageBean.getContent());
        ImageView logo = baseViewHolder.getView(R.id.logo);
        TextView tvNumber = baseViewHolder.getView(R.id.tv_number);
        View ivTips = baseViewHolder.getView(R.id.iv_tips);
        tvNumber.setText(String.valueOf(customTabAndViewpageBean.getNumber()));
        tvNumber.setVisibility(customTabAndViewpageBean.getNumber() > 0 ? View.VISIBLE : View.GONE);
        ivTips.setVisibility(customTabAndViewpageBean.isTips() ? View.VISIBLE : View.GONE);
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) logo.getLayoutParams();
        if (!customTabAndViewpageBean.isLive()) {
            layoutParams.height = bottomConfig.getImageHeight();
            layoutParams.width = bottomConfig.getImageWidth();
            layoutParams.setMargins(0, 0, 0, bottomConfig.getMarginBottom());
            tv.setVisibility(View.VISIBLE);
        } else {
            layoutParams.height = bottomConfig.getLiveHeight();
            layoutParams.width = bottomConfig.getLiveWidth();
            layoutParams.bottomToBottom = ConstraintLayout.LayoutParams.BOTTOM;
            layoutParams.setMargins(0, 0, 0, bottomConfig.getMarginBottom());
            if(TextUtils.isEmpty(customTabAndViewpageBean.getContent())) {
                tv.setVisibility(View.GONE);
            }else {
                tv.setVisibility(View.VISIBLE);
            }
        }

        logo.setLayoutParams(layoutParams);

        logo.setImageResource(customTabAndViewpageBean.getLogoResource());

    }
}
