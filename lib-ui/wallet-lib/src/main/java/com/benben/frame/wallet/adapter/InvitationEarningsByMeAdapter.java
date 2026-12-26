package com.benben.frame.wallet.adapter;

import android.media.audiofx.DynamicsProcessing;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.basecommon.adapter.DBCommonQuickAdapter;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.bean.YaoqingPeopleBean;
import com.benben.frame.wallet.databinding.ItemInvitationEarningsBymeBinding;
import com.chad.library.adapter.base.viewholder.BaseDataBindingHolder;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class InvitationEarningsByMeAdapter extends DBCommonQuickAdapter<YaoqingPeopleBean, ItemInvitationEarningsBymeBinding> {
    int stype=0;

    public InvitationEarningsByMeAdapter(int type) {
        super(R.layout.item_invitation_earnings_byme);
        stype=type;

    }

    @Override
    protected void convert(@NonNull BaseDataBindingHolder<ItemInvitationEarningsBymeBinding> item, YaoqingPeopleBean itemBean) {
        ItemInvitationEarningsBymeBinding dataBinding = item.getDataBinding();
        if (dataBinding == null) return;
        dataBinding.setData(itemBean);
        if(stype==1){
            dataBinding.tvMoneyTip.setVisibility(View.VISIBLE);
            dataBinding.tvMoney.setVisibility(View.VISIBLE);

        }




    }
}
