package com.phyl.app.frame.dialog;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

import androidx.annotation.NonNull;

import com.phyl.app.R;
import com.phyl.app.databinding.DialogInputNameplateBinding;
import com.phyl.app.databinding.DialogMyDressDetailsBinding;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.core.CenterPopupView;
import com.tencent.qcloud.tuicore.util.ToastUtil;

public class InputNameplateDialog extends CenterPopupView {

    private DialogInputNameplateBinding mBinding;

    public InputNameplateDialog(@NonNull Context context) {
        super(context);
    }
    @Override
    protected int getImplLayoutId() {
        return R.layout.dialog_input_nameplate;
    }
    @Override
    protected void onCreate() {
        super.onCreate();

        mBinding = DialogInputNameplateBinding.bind(getPopupImplView());

        initEdit();

        mBinding.tvCancel.setOnClickListener(view -> {
            dismiss();
        });

        mBinding.tvConfirm.setOnClickListener(view -> {
            String name = mBinding.etName.getText().toString();
            if (TextUtils.isEmpty(name)){
                ToastUtils.showShort("请输入铭牌名称");
                return;
            }

            if (mOnInputNameplateListener != null){
                mOnInputNameplateListener.onInputNameplate(name);
                dismiss();
            }

        });


    }

    private void initEdit() {
        mBinding.etName.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                mBinding.tvNum.setText(editable.toString().length()+"/4");
            }
        });
    }

    private OnInputNameplateListener mOnInputNameplateListener;

    public void setOnInputNameplateListener(OnInputNameplateListener listener){
       this.mOnInputNameplateListener = listener;
    }
    public interface OnInputNameplateListener{
        void onInputNameplate(String name);
    }
}
