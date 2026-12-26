package com.phyl.app.frame.dialog;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import com.benben.basecommon.baseapp.AppManager;
import com.benben.frame.base.BaseGoto;
import com.benben.frame.base.commonRequest.AgreementUtils;
import com.blankj.utilcode.util.ActivityUtils;
import com.phyl.app.R;
import com.phyl.app.frame.presenter.IAgreementView;

public class UserTreatyDialog extends AlertDialog implements IAgreementView {
    Activity mActivity;
    private setOnClick onclick;

    public UserTreatyDialog(Activity mActivity, setOnClick onclick) {
        super(mActivity, R.style.dialog_custom);
        this.mActivity = mActivity;
        this.onclick = onclick;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //指定为自己的布局
        setContentView(R.layout.dialog_usertreaty);
        TextView tvRegistrationProtocol = findViewById(R.id.tv_registration_protocol);
        TextView tvRivacyProtocol = findViewById(R.id.tv_rivacy_protocol);
        TextView tvGaree = findViewById(R.id.tv_garee);
        TextView tvCancel = findViewById(R.id.tv_cancel);

        if (tvRegistrationProtocol != null) {
            tvRegistrationProtocol.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {// 注册协议
                    getConfig(mActivity.getResources().getString(com.benben.frame.login.R.string.agreement_user), "registrationAgreement", "registrationAgreement");
                }
            });
        }
        if (tvRivacyProtocol != null) {
            tvRivacyProtocol.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {// 隐私协议
                    getConfig(mActivity.getResources().getString(R.string.agreement_private), "privacyAgreement", "privacyAgreement");
                }
            });
        }

        if (tvGaree != null) {
            tvGaree.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (onclick != null) {
                        onclick.onClick();
                    }
                    dismiss();
                }
            });
        }
        if (tvCancel != null) {
            //点击事件 用了Java8 lambda表达式取消
            tvCancel.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ActivityUtils.finishAllActivities();
                    AppManager.getAppManager().AppExit(mActivity, true);
                    dismiss();
                }
            });
        }

        Window window = this.getWindow();
        window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));// 有白色背景，加这句代码
        //保证EditText能弹出键盘
        this.getWindow().clearFlags(WindowManager.LayoutParams.FLAG_ALT_FOCUSABLE_IM);
        this.setCanceledOnTouchOutside(false);
        this.setCancelable(false);

        this.setOnKeyListener(new OnKeyListener() {
            @Override
            public boolean onKey(DialogInterface dialog, int keyCode, KeyEvent event) {
                if (event.getKeyCode() == KeyEvent.KEYCODE_BACK) {
                    AppManager.getAppManager().AppExit(mActivity, true);
                    dismiss();
                    return true;
                }
                return false;
            }
        });
    }

    /**
     * 1注册协议，2隐私政策，3直播公约
     */
    private void getConfig(String title, String name, String group) {
        AgreementUtils.getConfigByGroup(mActivity, title, name, group);
    }


    @Override
    public void show() {
        super.show();
    }

    public void close(View view) {
        dismiss();
    }

    @Override
    public void agreementCallBack(String response, String name) {
        if (TextUtils.isEmpty(response)) {
            BaseGoto.toWebView(mActivity, name, response);
        }
    }

    public interface setOnClick {
        void onClick();
    }
}
