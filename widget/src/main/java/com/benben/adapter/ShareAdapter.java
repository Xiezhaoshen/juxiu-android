package com.benben.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.dialog.ShareBean;
import com.benben.widget.R;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2022/10/6
 * Time: 15:39
 * 项目名称：loverv
 * 类名称：ShareAdapter
 */
public class ShareAdapter extends CommonQuickAdapter<ShareBean> {

    public ShareAdapter() {
        super(R.layout.adapter_share);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, ShareBean shareBean) {
        holder.setText(R.id.name,shareBean.getShareName());
        holder.setImageResource(R.id.logo,shareBean.getRes());
    }
}
