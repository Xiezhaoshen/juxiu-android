package com.benben.dome.settings.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.dome.settings.bean.ClearReasonBean;
import com.benben.dome.settings.R;
import com.benben.widget.CheckView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;


/**
 * @Author : Ben
 * @Time : On 2021/9/6 15:58
 * @Description : ClearReasonAdapter
 */
public class ClearReasonAdapter extends CommonQuickAdapter<ClearReasonBean> {
    public int curSelect = -1;

    public ClearReasonAdapter() {
        super(R.layout.item_clear_reason);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, ClearReasonBean baseReportBean) {
        holder.setText(R.id.content,baseReportBean.getCancelName());
        CheckView checkView =  holder.getView(R.id.iv_check);
        checkView.switchover(baseReportBean.isChecked());
    }
}
