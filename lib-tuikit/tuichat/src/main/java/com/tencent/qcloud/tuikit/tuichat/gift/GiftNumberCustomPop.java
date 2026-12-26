package com.tencent.qcloud.tuikit.tuichat.gift;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;

import androidx.databinding.DataBindingUtil;


import com.blankj.utilcode.util.ObjectUtils;
import com.tencent.qcloud.tuicore.util.ToastUtil;
import com.tencent.qcloud.tuikit.tuichat.R;
import com.tencent.qcloud.tuikit.tuichat.databinding.PopGiftNumberCustom1Binding;

public class GiftNumberCustomPop extends PopupWindow {

    private PopGiftNumberCustom1Binding mBinding;


    private final Activity mContext;

    public GiftNumberCustomPop(Activity context) {
        this.mContext = context;
        initView();
        initData();
    }

    private void initData() {
        mBinding.etGiftNumber.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                String newText = s.toString();
                if (ObjectUtils.isNotEmpty(newText)) {
                    int number = Integer.parseInt(newText);
                    if (number > 10000) {
                        mBinding.etGiftNumber.setText("10000");
                    }
                }
            }
        });

        mBinding.tvCancel.setOnClickListener(v -> {
            dismiss();
        });

        mBinding.tvConfirm.setOnClickListener(v -> {
            if (mBinding.etGiftNumber.getText().toString().isEmpty()) {
                ToastUtil.toastShortMessage("请输入数量");
                return;
            }
            giftNumberCustomListener.onClick(mBinding.etGiftNumber.getText().toString());
            dismiss();
        });
    }

    public void initView() {
        View view = LayoutInflater.from(mContext).inflate(R.layout.pop_gift_number_custom1, null);
        mBinding = DataBindingUtil.bind(view);
        // 导入布局
        this.setContentView(view);
        //防止事件穿透，但是会点击外部消失
        setFocusable(true);
        // 设置宽高自适应
        this.setWidth(WindowManager.LayoutParams.WRAP_CONTENT);
        this.setHeight(WindowManager.LayoutParams.WRAP_CONTENT);
        //默认不可点击外部
        this.setOutsideTouchable(false);
        final ColorDrawable dw = new ColorDrawable(0x0000000);
        view.measure(View.MeasureSpec.UNSPECIFIED, View.MeasureSpec.UNSPECIFIED);
        setBackgroundDrawable(dw);
    }


    @Override
    public void dismiss() {
        super.dismiss();
    }

    GiftNumberCustomListener giftNumberCustomListener = null;

    public void setGiftNumberCustomListener(GiftNumberCustomListener giftNumberCustomListener) {
        this.giftNumberCustomListener = giftNumberCustomListener;
    }

    public interface GiftNumberCustomListener {
        void onClick(String number);
    }
}
