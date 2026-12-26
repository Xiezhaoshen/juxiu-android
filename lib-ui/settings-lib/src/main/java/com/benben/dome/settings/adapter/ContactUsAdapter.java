package com.benben.dome.settings.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.dome.settings.R;
import com.benben.dome.settings.bean.ContactBaseBean;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/11/3
 * Time: 15:00
 * 项目名称：基础框架
 * 类名称：ContactUsAdapter
 */
public class ContactUsAdapter extends CommonQuickAdapter<ContactBaseBean> {
    public ContactUsAdapter() {
        super(R.layout.adapter_contact);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, ContactBaseBean bean) {
            holder.setText(R.id.title,bean.contactTitle());
            holder.setText(R.id.way,bean.contactWay());
            holder.setImageResource(R.id.iv_logo,bean.logoID());
            holder.setGone(R.id.copy,bean.isShowCall());
            holder.setGone(R.id.call,!bean.isShowCall());
    }
}
