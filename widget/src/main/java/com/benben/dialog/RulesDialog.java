package com.benben.dialog;

import android.content.Context;
import android.text.Html;
import android.text.TextUtils;
import android.text.method.ScrollingMovementMethod;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.widget.R;
import com.benben.widget.databinding.DialogRulesShowBinding;


/**
 * Created by Android Studio.
 * User: yj
 * Date: 2022/3/24
 * Time: 9:08
 * 项目名称：RotateLive
 * 类名称：RulesDialog
 */
public class RulesDialog extends BaseBindingDialog<DialogRulesShowBinding> {
    String title;
    String content;


    public RulesDialog(@NonNull Context context) {
        super(context);
    }

    @Override
    protected void initView() {
        setCancelable(false);
        binding.ivCloses.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });
        if(!TextUtils.isEmpty(title))
        binding.titles.setText(title);
        if(!TextUtils.isEmpty(content))
            binding.tvContents.setText(Html.fromHtml(content));
        binding.tvContents.setMovementMethod(ScrollingMovementMethod.getInstance());
    }

    public void setTitle(String title) {
        this.title = title == null ? "" : title;
    }

    public void setContent(String content) {
        this.content = content == null ? "" : content;
    }

    @Override
    protected int getLayoutId() {
        return R.layout.dialog_rules_show;
    }
}
