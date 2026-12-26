package com.benben.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

import com.benben.widget.R;


public abstract class BaseBindingDialog<T extends ViewDataBinding> extends Dialog {
    protected T binding;
    public Context context;
    private boolean isOpenBackgroundClick;

    public void setOpenBackgroundClick(boolean openBackgroundClick) {
        isOpenBackgroundClick = openBackgroundClick;
    }

    public BaseBindingDialog(@NonNull Context context) {
        super(context, R.style.Dialog);
        this.context = context;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.inflate(LayoutInflater.from(getContext()), getLayoutId(), null, false);
        setContentView(binding.getRoot());
        binding.getRoot().setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isOpenBackgroundClick) dismiss();
            }
        });
        setWidth();
        initView();
    }

    private void setWidth() {
        Window o = getWindow();
        if (o == null) {
            return;
        }
        o.setFlags(
                WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
                WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS
        );
        WindowManager.LayoutParams lp = o.getAttributes();
        WindowManager wm = (WindowManager) context
                .getSystemService(Context.WINDOW_SERVICE);
//        if (!isShowBackground()) {
//            lp.dimAmount = 0.0f;
//        } else {
//            lp.dimAmount = 0.6f;
//        }
        DisplayMetrics outMetrics = new DisplayMetrics();
        wm.getDefaultDisplay().getMetrics(outMetrics);
        lp.width = outMetrics.widthPixels;
        lp.height = outMetrics.heightPixels;
        lp.gravity = Gravity.TOP;
        o.setAttributes(lp);

        // 处理系统栏沉浸
        o.getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                        | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
        );
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            lp.layoutInDisplayCutoutMode =
                    WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES;
        }
    }

    public boolean isShowBackground() {
        return true;
    }

    protected abstract void initView();


    protected abstract int getLayoutId();
}
