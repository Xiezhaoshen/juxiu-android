package com.benben.frame.wallet.dialog;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;

import com.benben.basecommon.BenBenTools;
import com.benben.frame.wallet.R;
import com.just.agentweb.AgentWebView;

public class WithdrawalRulesDialog extends AlertDialog{
    Context mContext;
    private String title = "";
    private String connet = "";

    /**
     * 初始化WithdrawalRulesDialog
     * @param context
     * @param connet
     */
    public WithdrawalRulesDialog(Context context, String title, String connet ) {
        super(context, R.style.dialog_custom);
        mContext = context;
        this.connet = connet;
        this.title = title;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        //指定为自己的布局
        setContentView(R.layout.dialog_withdrawal_rules);
        TextView tvTitle = findViewById(R.id.tv_title);
        AgentWebView tvConnet = findViewById(R.id.tv_connet);
        ImageView ivClose = findViewById(R.id.iv_close);

        if (!BenBenTools.isStringEmpty(title)){
            tvTitle.setText(title+"");
        }

        if (!BenBenTools.isStringEmpty(connet)){
            if (!TextUtils.isEmpty(connet) && connet.startsWith("http")) {
                tvConnet.loadUrl(connet);
            } else if (!TextUtils.isEmpty(connet)) {
                tvConnet.loadDataWithBaseURL(null,connet, "text/html", "utf-8", null);
            }
        }

        //点击事件 用了Java8 lambda表达式取消
        ivClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });

        Window window = this.getWindow();
        window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));// 有白色背景，加这句代码
        //保证EditText能弹出键盘
        this.getWindow().clearFlags(WindowManager.LayoutParams.FLAG_ALT_FOCUSABLE_IM);
        this.setCanceledOnTouchOutside(true);
        this.setCancelable(true);

        this.setOnKeyListener(new OnKeyListener() {
            @Override
            public boolean onKey(DialogInterface dialog, int keyCode, KeyEvent event) {
                if (event.getKeyCode() == KeyEvent.KEYCODE_BACK) {
                    dismiss();
                    return true;
                }
                return false;
            }
        });
    }


    @Override
    public void show() {
        super.show();
    }

    public void close(View view) {
        dismiss();
    }


}
