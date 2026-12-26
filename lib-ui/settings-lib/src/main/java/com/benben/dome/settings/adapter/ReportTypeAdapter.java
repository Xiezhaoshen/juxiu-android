package com.benben.dome.settings.adapter;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.dome.settings.R;
import com.benben.dome.settings.bean.ReportBean;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/10/28
 * Time: 12:02
 * 项目名称：木火通明
 * 类名称：ReportTypeAdapter
 */
public class ReportTypeAdapter extends CommonQuickAdapter<ReportBean> {
    public ReportTypeAdapter() {
        super(R.layout.adapter_report);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, ReportBean reportBean) {

        holder.setText(R.id.label,reportBean.checkContent());
            holder.setBackgroundResource(R.id.label,reportBean.isCheck()?
                    R.drawable.shape_main_8radius:R.drawable.shape_faf9f9_8);
            holder.setTextColor(R.id.label, ContextCompat.getColor(getContext(),
                    reportBean.isCheck()?R.color.white:R.color.future_text_primary));
    }
}
