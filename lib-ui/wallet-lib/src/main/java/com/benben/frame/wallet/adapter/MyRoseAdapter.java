package com.benben.frame.wallet.adapter;

import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.basecommon.adapter.DBCommonQuickAdapter;
import com.benben.bean.RechargeMenuBean;
import com.benben.bean.SelectPeopleBean;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.databinding.ItemMyRoseBinding;
import com.chad.library.adapter.base.viewholder.BaseDataBindingHolder;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class MyRoseAdapter extends DBCommonQuickAdapter<RechargeMenuBean, ItemMyRoseBinding> {

    public MyRoseAdapter() {
        super(R.layout.item_my_rose);
    }

    @Override
    protected void convert(@NonNull BaseDataBindingHolder<ItemMyRoseBinding> item, RechargeMenuBean itemBean) {
        itemBean.setImg(AccountManger.getInstance().getUserInfo().getAvatar());
        ItemMyRoseBinding dataBinding = item.getDataBinding();
        if (dataBinding == null) return;
        if (itemBean.ischose()) {
            dataBinding.ivChose.setBackgroundResource(R.mipmap.ic_check);
        } else {
            dataBinding.ivChose.setBackgroundResource(R.mipmap.ic_check_no);
        }
        dataBinding.setData(itemBean);
        dataBinding.llItem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                for (RechargeMenuBean datum : getData()) {
                    datum.setIschose(false);
                }

                itemBean.setIschose(!itemBean.ischose());
                notifyDataSetChanged();
            }
        });

    }
}
