package com.benben.frame.wallet.dialog;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;

import com.alibaba.android.arouter.launcher.ARouter;
import com.benben.basecommon.widget.PasswordView;
import com.benben.dialog.BaseBindingDialog;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.databinding.LayoutPasswordDialogLayoutBinding;


public class PasswordDialog extends BaseBindingDialog<LayoutPasswordDialogLayoutBinding> {

    private setClick mClick;
    private PasswordView tvAddressUrl;

    public PasswordDialog(Activity activity) {
        super(activity);
    }


    /**
     * @param callback
     */
    public void setOnBackListener(setClick callback) {
        this.mClick = callback;
    }



    @Override
    protected int getLayoutId() {
        return R.layout.layout_password_dialog_layout;
    }

    @Override
    protected void initView() {
        tvAddressUrl = findViewById(R.id.et_text);
        tvAddressUrl.setFocusable(true);
        tvAddressUrl.setFocusableInTouchMode(true);
        tvAddressUrl.requestFocus();

        binding.tvCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });

        binding.tvConfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (tvAddressUrl.getPassword().length() == 6) {
                    mClick.onClickListeners(tvAddressUrl.getPassword());
                    dismiss();
                }
            }
        });

        binding.tvPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Bundle bundle = new Bundle();
                bundle.putInt("ModifyType",2);
                ARouter.getInstance().build(RoutePathCommon.ACTIVITY_CHANGE_PWD)
                        .with(bundle)
                        .navigation();
            }
        });
    }

    public void showSoft() {
        show();
        tvAddressUrl.post(new Runnable() {
            @Override
            public void run() {

            }
        });
    }

    public interface setClick {
        void onClickListeners(String password);
    }
}

