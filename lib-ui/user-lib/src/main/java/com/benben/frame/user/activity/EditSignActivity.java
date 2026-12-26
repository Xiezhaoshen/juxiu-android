package com.benben.frame.user.activity;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;

import com.benben.frame.user.R;
import com.benben.frame.user.databinding.ActivityEditSignBinding;
import com.benben.mvp.BaseMVPActivity;

import java.util.HashMap;

public class EditSignActivity extends BaseMVPActivity<ActivityEditSignBinding> {


    @Override
    protected int onLayoutId() {
        return R.layout.activity_edit_sign;
    }

    @Override
    protected void onInitView() {
        String sign = getIntent().getStringExtra("sign");
        setCenterTitle("签名");
        setRightString("保存", new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String editSign = mBinding.edtName.getText().toString().trim();
                if (TextUtils.isEmpty(editSign)) {
                    showToast("请输入签名");
                    return;
                }
                HashMap<String, Object> hashMap = new HashMap<>();
                hashMap.put("userSign",editSign);
//                mPresenter.editUserInfo(hashMap);
            }
        });

        mBinding.edtName.setText(sign);

        mBinding.textMax.setText(mBinding.edtName.getText().toString().length() + "/60");

        mBinding.edtName.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @SuppressLint("SetTextI18n")
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String content = s.toString();
                int length = content.length();
                mBinding.textMax.setText(length + "/60");
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });
    }

    @Override
    protected void onEvent() {

    }
}