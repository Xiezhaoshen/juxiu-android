package com.phyl.app.frame.ui.mine.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.phyl.app.R;
import com.benben.frame.base.bean.BankCardBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.lxj.xpopup.XPopup;

public class BankCardAdapter extends BaseQuickAdapter<BankCardBean, BaseViewHolder> {
    private OnItemLongClickListener onTipsClickListener;

    public BankCardAdapter() {
        super(R.layout.item_bank_card);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, BankCardBean bankCardBean) {
        TextView tvTitle = baseViewHolder.getView(R.id.tv_title);
        TextView tvBankNumber = baseViewHolder.getView(R.id.tv_bank_number);
        ImageView ivMore = baseViewHolder.getView(R.id.iv_more);
        String cardBankName = bankCardBean.getCardBankName();
        tvTitle.setText(cardBankName);
        String cardBankNo = bankCardBean.getCardBankNo();
        tvBankNumber.setText(formatCardNumber(cardBankNo));
        final XPopup.Builder builder = new XPopup.Builder(getContext()).watchView(ivMore);
        ivMore.setOnClickListener(v -> {
            if (onTipsClickListener != null) {
                onTipsClickListener.onTipsClick(bankCardBean, builder, ivMore);
            }
        });
    }

    public String formatCardNumber(String cardNumber) {
        if (cardNumber == null || cardNumber.length() < 4) {
            return cardNumber;
        }
        int length = cardNumber.length();
        String lastFourDigits = cardNumber.substring(length - 4);
        String maskedPart = "****".repeat(Math.max(0, (length - 4) / 4));

        return maskedPart + " " + lastFourDigits;
    }

    public void setOnTipsClickListener(OnItemLongClickListener onTipsClickListener) {
        this.onTipsClickListener = onTipsClickListener;
    }

    public interface OnItemLongClickListener {
        void onTipsClick(BankCardBean bankCardBean, XPopup.Builder builder, View view);
    }
}
