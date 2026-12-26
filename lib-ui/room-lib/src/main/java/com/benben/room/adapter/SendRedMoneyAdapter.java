package com.benben.room.adapter;

import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.room.R;
import com.benben.room.bean.SendRedNumBean;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class SendRedMoneyAdapter extends CommonQuickAdapter<SendRedNumBean> {

    public SendRedMoneyAdapter() {
        super(R.layout.item_send_red_money);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, SendRedNumBean bean) {
        LinearLayout llRoot = baseViewHolder.getView(R.id.ll_root);
        TextView tvNumber = baseViewHolder.getView(R.id.tv_content);
        String content = bean.getContent();
        if (!content.contains("自定义")) {
            tvNumber.setText(bean.getContent() + "星币");
        } else {
            tvNumber.setText(bean.getContent());
        }
        llRoot.setSelected(bean.isChecked());

    }

    public SendRedNumBean getChecked() {
        for (SendRedNumBean datum : getData()) {
            if (datum.isChecked()) {
                return datum;
            }
        }
        return null;
    }
}
