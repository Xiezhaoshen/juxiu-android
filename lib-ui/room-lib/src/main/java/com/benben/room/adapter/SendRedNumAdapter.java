package com.benben.room.adapter;

import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.room.R;
import com.benben.room.bean.SendRedNumBean;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class SendRedNumAdapter extends CommonQuickAdapter<SendRedNumBean> {

    public SendRedNumAdapter() {
        super(R.layout.item_send_red_num);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, SendRedNumBean bean) {

        LinearLayout llRoot = baseViewHolder.getView(R.id.ll_root);
        TextView tvNumber = baseViewHolder.getView(R.id.tv_content);
        llRoot.setSelected(bean.isChecked());
        tvNumber.setText(bean.getContent() + "");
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
