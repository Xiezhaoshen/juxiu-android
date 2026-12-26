package com.benben.frame.wallet.adapter;

import android.content.Context;
import android.graphics.Color;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.bean.WithdrawRecordsBean;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/**
 * @author ： I5
 * time    ： 2020/11/24
 * package_name : com.benben.guochao.ui.service.adapter
 * usefuless    : WithdrawalDetailAdapter
 */
public class WithdrawalDetailAdapter extends CommonQuickAdapter<WithdrawRecordsBean.Records> {

    private int type = 1;

    public WithdrawalDetailAdapter(Context ctx, int type) {
        super(R.layout.item_waithdraw_detail);
        this.type = type;
    }

    @Override
    protected void convert(BaseViewHolder baseViewHolder, WithdrawRecordsBean.Records mBean) {
//        baseViewHolder.setText(R.id.tv_name, mBean.getTitle());
//
//        baseViewHolder.setText(R.id.tv_money, mBean.getSign() + mBean.getChangeGoldBean() + "星钻");
//        baseViewHolder.setText(R.id.tv_time, mBean.getCreateTime());
//
//        if (type == 2) {
//            baseViewHolder.setGone(R.id.tv_type, true);
//            return;
//        }
//        switch (mBean.getStatus()) {
//            case "0":
//                baseViewHolder.setText(R.id.tv_type, "审核中");
//                baseViewHolder.setTextColor(R.id.tv_type, Color.parseColor("#666666"));
//                break;
//            case "1":
//                baseViewHolder.setText(R.id.tv_type, "已到账");
//                baseViewHolder.setTextColor(R.id.tv_type, Color.parseColor("#666666"));
//                break;
//            case "2":
//                baseViewHolder.setText(R.id.tv_type, "审核驳回");
//                baseViewHolder.setTextColor(R.id.tv_type, Color.parseColor("#FF9D2D"));
//                break;
//        }
    }

}
