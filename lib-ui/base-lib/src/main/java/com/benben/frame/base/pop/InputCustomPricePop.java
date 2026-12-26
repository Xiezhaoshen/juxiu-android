package com.benben.frame.base.pop;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;

import androidx.annotation.NonNull;

import com.benben.frame.base.R;
import com.benben.frame.base.databinding.PopInputCustomPriceBinding;
import com.blankj.utilcode.util.ObjectUtils;
import com.lxj.xpopup.core.CenterPopupView;

public class InputCustomPricePop extends CenterPopupView {

    private com.benben.frame.base.databinding.PopInputCustomPriceBinding mBinding;
    private OnConfirmClickListener listener;

    public InputCustomPricePop(@NonNull Context context) {
        super(context);
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_input_custom_price;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopInputCustomPriceBinding.bind(getPopupImplView());
        mBinding.cancel.setOnClickListener(view -> dismiss());
        mBinding.edInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                try {
                    int value = Integer.parseInt(editable.toString());
                    if (value < 1) {
                        mBinding.edInput.setText("1");
                        mBinding.edInput.setSelection(mBinding.edInput.getText().length());
                    } else if (value > 5000) {
                        mBinding.edInput.setText("5000");
                        mBinding.edInput.setSelection(mBinding.edInput.getText().length());
                    }
                } catch (NumberFormatException e) {
                    // 处理异常情况
                }
            }
        });
        mBinding.sure.setOnClickListener(view -> {
            String price = mBinding.edInput.getText().toString();
            if (ObjectUtils.isEmpty(price)) {
                return;
            }
            if (listener != null) {
                listener.onConfirmClick(price);
                dismiss();
            }
        });
    }

    public void setOnConfirmClickListener(OnConfirmClickListener listener) {
        this.listener = listener;
    }

    public interface OnConfirmClickListener {
        void onConfirmClick(String price);
    }
}
