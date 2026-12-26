package com.benben.dialog;

import android.content.Context;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.widget.R;
import com.benben.widget.databinding.DialogCommonBinding;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2022/1/2
 * Time: 22:58
 * 项目名称：LoveStreet
 * 类名称：CommonDialog
 */
public class CommonDialog extends BaseBindingDialog<DialogCommonBinding> {

    private OnClickListener onClickListener;
    private OperatingHintsDialogConfig config;

    public CommonDialog(@NonNull Context context, OperatingHintsDialogConfig config) {
        super(context);
        this.config = config;
        setCanceledOnTouchOutside(config.isCanceledOnTouchOutside);
    }


    public void setOnClickListener(OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    @Override
    protected void initView() {
        binding.ivClose.setVisibility(config.isShowRightIcon ? View.VISIBLE : View.GONE);
        binding.cancel.setVisibility(config.isLeftButtonShow ? View.VISIBLE : View.GONE);
        binding.cancel.setText(TextUtils.isEmpty(config.textLeft) ? context.getResources().getString(R.string.cancel) : config.textLeft);
        binding.sure.setVisibility(config.isRightButtonShow ? View.VISIBLE : View.GONE);
        binding.sure.setText(TextUtils.isEmpty(config.textRight) ? context.getResources().getString(R.string.sure) : config.textRight);
        if (config.leftButtonColor != 0) {
            binding.cancel.setBackgroundColor(config.leftButtonColor);
        }
        if (config.rightButtonColor != 0) {
            binding.sure.setBackgroundColor(config.rightButtonColor);
        }
        if (TextUtils.isEmpty(config.title)) {
            binding.title.setText("");
            binding.title.setVisibility(View.GONE);
        } else {
            binding.title.setText(config.title);
            binding.title.setVisibility(config.isShowTitle ? View.VISIBLE : View.GONE);
        }
        if (config.content != null) {
            binding.tvContent.setText(config.content);
        }
        binding.tvContent.setMovementMethod(LinkMovementMethod.getInstance());

        binding.cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
                if (onClickListener != null) {
                    onClickListener.leftOnClick();
                }
            }
        });

        binding.sure.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                dismiss();
                if (onClickListener != null) {
                    onClickListener.rightOnClick();

                }
            }
        });
        binding.sureOne.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                dismiss();
                if (onClickListener != null) {
                    onClickListener.rightOnClick();

                }
            }
        });
        binding.ivClose.setOnClickListener(v -> dismiss());
    }


    @Override
    protected int getLayoutId() {
        return R.layout.dialog_common;
    }

    public interface OnClickListener {
        default void leftOnClick() {
        }

        void rightOnClick();
    }
}

