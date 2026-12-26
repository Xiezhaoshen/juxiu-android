package com.benben.dialog;

import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.InputType;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.widget.R;
import com.benben.widget.databinding.DialogCommonInputBinding;
import com.blankj.utilcode.util.ObjectUtils;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2024/7/12
 * Time: 17:18
 * 项目名称：基础框架
 * 类名称：CommonInputDialog
 */
public class CommonInputDialog extends BaseBindingDialog<DialogCommonInputBinding> {


    private InputContentListener inputContentListener;
    private OperatingHintsDialogConfig config;

    public CommonInputDialog(@NonNull Context context, OperatingHintsDialogConfig config) {
        super(context);
        this.config = config;
    }


    public void setInputContentListener(InputContentListener inputContentListener) {
        this.inputContentListener = inputContentListener;
    }


    @Override
    protected void initView() {
        binding.cancel.setVisibility(config.isLeftButtonShow ? View.VISIBLE : View.GONE);
        binding.cancel.setText(TextUtils.isEmpty(config.textLeft) ?
                context.getResources().getString(R.string.cancel) : config.textLeft);
        binding.sure.setVisibility(config.isRightButtonShow ? View.VISIBLE : View.GONE);
        binding.sure.setText(TextUtils.isEmpty(config.textRight) ?
                context.getResources().getString(R.string.sure) : config.textRight);
        if (config.inputType > 0) {
            binding.edInput.setInputType(config.inputType);
            if(config.inputType==InputType.TYPE_CLASS_NUMBER){
                binding.edInput.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                    }

                    @Override
                    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                    }

                    @Override
                    public void afterTextChanged(Editable editable) {
                        try {
                            int value = Integer.parseInt(editable.toString());
                            if (value < config.minValue) {
                                binding.edInput.setText("1");
                            } else if (value > config.maxValue) {
                                binding.edInput.setText(String.format("%s", config.maxValue));
                            }
                        } catch (NumberFormatException e) {
                        }
                    }
                });
            }
        }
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

        if (!TextUtils.isEmpty(config.hintContentInput)) {
            binding.edInput.setHint(config.hintContentInput);
        }
        if (!TextUtils.isEmpty(config.content)) {
            binding.edInput.setText(config.content);
        }
        if (!config.isLeftButtonShow || !config.isRightButtonShow) {
            binding.llTwo.setVisibility(View.GONE);
            binding.sureOne.setVisibility(View.VISIBLE);
        }
        if (config.inputLength > 0)
            binding.edInput.setFilters(new InputFilter[]{new InputFilter.LengthFilter(config.inputLength)});
        binding.cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });

        binding.sure.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (inputContentListener != null) {
                    inputContentListener.inputContent(TextUtils.isEmpty(binding.edInput.getText().toString().trim()) ? "" : binding.edInput.getText().toString().trim());
                    dismiss();
                }
            }
        });

        binding.sureOne.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                dismiss();
                if (inputContentListener != null) {
                    inputContentListener.inputContent(TextUtils.isEmpty(binding.edInput.getText().toString().trim()) ? "" : binding.edInput.getText().toString().trim());
                }
            }
        });

    }


    @Override
    protected int getLayoutId() {
        return R.layout.dialog_common_input;
    }

    public interface InputContentListener {
        void inputContent(String content);
    }


}
