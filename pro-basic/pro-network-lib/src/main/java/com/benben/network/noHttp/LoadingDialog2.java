package com.benben.network.noHttp;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.benben.network.R;

public class LoadingDialog2 extends Dialog {
    private String message = "";

    public LoadingDialog2(@NonNull Context context) {
        super(context, R.style.LoadingDialogStyle);
    }

    public LoadingDialog2(@NonNull Context context, int themeResId) {
        super(context, R.style.LoadingDialogStyle);
    }

    protected LoadingDialog2(@NonNull Context context, boolean cancelable, @Nullable OnCancelListener cancelListener) {
        super(context, cancelable, cancelListener);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_loding);
        TextView tvLoading = findViewById(R.id.tv_loading);
        tvLoading.setText(message);
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
