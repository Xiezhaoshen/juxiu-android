package com.benben.frame.base.edittext;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.InputFilter;
import android.text.InputType;
import android.text.TextUtils;
import android.util.AttributeSet;

import androidx.appcompat.widget.AppCompatEditText;

import com.benben.frame.base.R;
import com.benben.basecommon.BenBenTools;
import com.blankj.utilcode.util.ToastUtils;

/**
 * author : yzhg
 * 包名: com.benben.frame.base.edittext
 * 时间: 2024-01-24 11:42
 * 描述：
 */
public class PhoneEditText extends AppCompatEditText {
    public PhoneEditText(Context context) {
        super(context, null);
    }

    public PhoneEditText(Context context, AttributeSet attrs) {
        super(context, attrs, android.R.attr.editTextStyle);
        initView(context,attrs);
    }

    @SuppressLint("ClickableViewAccessibility")
    public PhoneEditText(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initView(context,attrs);
    }

    private void initView(Context context, AttributeSet attrs) {
        //设置标记输入手机号
        setInputType(InputType.TYPE_CLASS_NUMBER);
        setFilters(new InputFilter[]{new InputFilter.LengthFilter(11)});
        //设置最大输入长度
        //设置只能输入一行
        super.setMaxLines(1);
        //判断是否有hint
        if (getHint()==null) {
            setHint(getResources().getString(R.string.please_input_phone));
        }
    }
    public String getPhone(){
        return getText().toString().trim();
    }


    public boolean checkPhone() {
        String phone = getText().toString().trim();
        //校验内容为空
        if (TextUtils.isEmpty(phone)) {
            ToastUtils.showShort(getHint().toString().trim());
            return false;
        }

        if (!BenBenTools.phoneCheck(phone)) {
            ToastUtils.showShort(getResources().getString(R.string.phone_error));
            return false;
        }
        return true;
    }


}

