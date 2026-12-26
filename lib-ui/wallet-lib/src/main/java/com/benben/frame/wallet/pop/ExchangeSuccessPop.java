package com.benben.frame.wallet.pop;

import android.content.Context;
import android.view.Gravity;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;

import com.benben.frame.base.pop.BasePopup;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.databinding.PopExchangeSuccessBinding;

/**
 * 兑换弹窗
 */
public class ExchangeSuccessPop extends BasePopup {

    private PopExchangeSuccessBinding mBinding;
    private String                    money = "";

    public ExchangeSuccessPop(Context context, String money) {
        super(context);
        this.money = money;
        setPopupGravity(Gravity.BOTTOM);
        setContentView(createPopupById(R.layout.pop_exchange_success));
    }

    @Override
    public void onViewCreated(@NonNull View contentView) {
        super.onViewCreated(contentView);
        mBinding = DataBindingUtil.bind(getContentView());

        mBinding.tvConfirm.setOnClickListener(v -> {
            onExchangeSuccessListener.onConfirm();
            dismiss();

        });

        mBinding.ivClose.setOnClickListener(view -> {
            dismiss();
        });
    }

    private OnExchangeSuccessListener onExchangeSuccessListener;

    public void setOnExchangeSuccessListener(OnExchangeSuccessListener onExchangeSuccessListener) {
        this.onExchangeSuccessListener = onExchangeSuccessListener;
    }

    public interface OnExchangeSuccessListener {
        void onConfirm();
    }
}
