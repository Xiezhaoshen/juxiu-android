package com.benben.frame.user.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.frame.user.R;
import com.benben.frame.user.bean.MyInviteBean;
import com.benben.picture.selectgvimage.picture.ImageLoaderUtils;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class MyInviteAdapter extends CommonQuickAdapter<MyInviteBean.Records> {

    public MyInviteAdapter() {
        super(R.layout.item_my_invite);
    }


    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, MyInviteBean.Records records) {
        ImageLoaderUtils.display(getContext(),baseViewHolder.getView(R.id.riv_header),records.getAvatar());

        baseViewHolder.setText(R.id.tv_name,records.getNickName())
                .setText(R.id.tv_show_id,"用户ID:"+records.getIdNum())
                .setText(R.id.tv_profit,"累计收益(追心币)："+records.getAllProfit())
                .setText(R.id.tv_time,"注册时间："+records.getRegisterTime());
    }
}
