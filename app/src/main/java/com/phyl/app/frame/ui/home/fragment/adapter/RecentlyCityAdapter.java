package com.phyl.app.frame.ui.home.fragment.adapter;

import android.text.TextUtils;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.phyl.app.R;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tencent.qcloud.tuikit.tuicontact.bean.ContactItemBean;

public class RecentlyCityAdapter extends CommonQuickAdapter<ContactItemBean> {

    public RecentlyCityAdapter() {
        super(R.layout.item_recently_city);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, ContactItemBean contactItemBean) {
        if (!TextUtils.isEmpty(contactItemBean.getName())){
            baseViewHolder.setText(R.id.tv_city, contactItemBean.getName());
        }
    }
}
