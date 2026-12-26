package com.benben.frame.wallet.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.bean.BaseBankBean;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2024/2/26
 * Time: 14:23
 * 项目名称：基础框架
 * 类名称：BankAdapter
 */
public class BankAdapter extends CommonQuickAdapter<BaseBankBean> {
    public BankAdapter() {
        super(R.layout.adapter_bank);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, BaseBankBean baseBankBean) {
            holder.setText(R.id.content,baseBankBean.bankName());
    }
}
