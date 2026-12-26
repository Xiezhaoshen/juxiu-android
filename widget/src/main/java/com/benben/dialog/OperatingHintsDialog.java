package com.benben.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.widget.R;
import com.benben.widget.databinding.DialogAlarmHintsBinding;


public class OperatingHintsDialog extends BaseBindingDialog<DialogAlarmHintsBinding> {


    private InputContentListener inputContentListener;
    private OnClickListener onClickListener;
    private OperatingHintsDialogConfig config;
    private IRightIconClickListener rightIconClickListener;

    public OperatingHintsDialog(@NonNull Context context, OperatingHintsDialogConfig config) {
        super(context);
        this.config = config;
    }


    public void setInputContentListener(InputContentListener inputContentListener) {
        this.inputContentListener = inputContentListener;
    }

    public void setOnClickListener(OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    public void setRightIconClickListener(IRightIconClickListener listener) {
        rightIconClickListener = listener;
    }

    @Override
    protected void initView() {
        binding.ivRightIcon.setVisibility(config.isShowRightIcon ? View.VISIBLE : View.GONE);
        binding.ivRightIcon.setImageResource(config.rightIconRes);
        binding.cancel.setVisibility(config.isLeftButtonShow ? View.VISIBLE : View.GONE);
        binding.cancel.setText(TextUtils.isEmpty(config.textLeft) ?
                context.getResources().getString(R.string.cancel) : config.textLeft);
        binding.sure.setVisibility(config.isRightButtonShow ? View.VISIBLE : View.GONE);
        binding.sure.setText(TextUtils.isEmpty(config.textRight) ?
                context.getResources().getString(R.string.sure) : config.textRight);
        if (config.leftButtonColor != 0) {
            binding.cancel.setBackgroundColor(config.leftButtonColor);
        }
        if (config.rightButtonColor != 0) {
            binding.sure.setBackgroundColor(config.rightButtonColor);
        }

        if (config.leftTextColor != 0) {
            binding.sure.setTextColor(config.leftTextColor);
        }

        if (config.rightTextColor != 0) {
            binding.sure.setTextColor(config.rightTextColor);
        }

        if (TextUtils.isEmpty(config.title)) {
            binding.title.setText(R.string.alarm);
        } else {
            binding.title.setText(config.title);
        }

        binding.title.setVisibility(config.isShowTitle ? View.VISIBLE : View.GONE);

        if (config.content != null) {
            binding.tvInput.setText(config.content);
        }
        binding.tvInput.setMovementMethod(LinkMovementMethod.getInstance());

        if (!TextUtils.isEmpty(config.hintContentInput)) {
            binding.edInput.setHint(config.hintContentInput);
        }

        if (config.isInput) {
            binding.edInput.setVisibility(View.VISIBLE);
            binding.tvInput.setVisibility(View.GONE);
        } else {
            binding.edInput.setVisibility(View.GONE);
            binding.tvInput.setVisibility(View.VISIBLE);
        }

        if (!config.isLeftButtonShow || config.isLeftButtonShow) {
            binding.view.setVisibility(View.GONE);
        }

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
                if (inputContentListener != null) {
                    inputContentListener.inputContent(TextUtils.isEmpty(binding.edInput.getText().toString().trim()) ? "" : binding.edInput.getText().toString().trim());
                }

                if (onClickListener != null) {
                    onClickListener.rightOnClick();
                }
            }
        });

        setOnDismissListener(new OnDismissListener() {
            @Override
            public void onDismiss(DialogInterface dialog) {
                inputContentListener = null;
                onClickListener = null;
            }
        });

        binding.ivRightIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (rightIconClickListener != null) {
                    rightIconClickListener.onClick();
                }
            }
        });
    }


    @Override
    protected int getLayoutId() {
        return R.layout.dialog_alarm_hints;
    }

    public interface InputContentListener {
        void inputContent(String content);
    }

    public interface IRightIconClickListener {
        void onClick();
    }

    public interface OnClickListener {
        void leftOnClick();

        void rightOnClick();
    }
}
