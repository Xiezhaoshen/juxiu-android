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
 * Time: 15:13
 * 项目名称：基础框架
 * 类名称：MyBankAdapter
 */
public class MyBankAdapter extends CommonQuickAdapter<BaseBankBean> {
    public MyBankAdapter() {
        super(R.layout.activity_my_bank);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, BaseBankBean baseBankBean) {

    }
}
