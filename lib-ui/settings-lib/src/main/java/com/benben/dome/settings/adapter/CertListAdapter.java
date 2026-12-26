package com.benben.dome.settings.adapter;

import androidx.annotation.NonNull;

import com.benben.dome.settings.R;
import com.benben.dome.settings.bean.CertListBean;
import com.benben.widget.CustomMineTextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class CertListAdapter extends BaseQuickAdapter<CertListBean, BaseViewHolder> {
    public CertListAdapter() {
        super(R.layout.item_cert_config);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, CertListBean certListBean) {
        CustomMineTextView tvExchange = viewHolder.getView(R.id.tv_exchange);
        tvExchange.setLeftText(certListBean.getName());
    }
}
