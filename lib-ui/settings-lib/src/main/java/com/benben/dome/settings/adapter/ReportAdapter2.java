package com.benben.dome.settings.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.dome.settings.R;
import com.benben.frame.base.bean.BaseCheckBean;
import com.benben.widget.CheckView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2024/2/22
 * Time: 17:22
 * 项目名称：基础框架
 * 类名称：ReportAdapter2
 */
public class ReportAdapter2 extends CommonQuickAdapter<BaseCheckBean> {
    public ReportAdapter2() {
        super(R.layout.adapter_report_type);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, BaseCheckBean baseReportBean) {
            holder.setText(R.id.content,baseReportBean.checkContent());
           CheckView checkView =  holder.getView(R.id.iv_check);
           checkView.switchover(baseReportBean.isCheck());
    }
}
