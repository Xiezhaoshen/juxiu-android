package com.benben.widget;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.widget.EditText;
import android.widget.Toast;

import com.blankj.utilcode.util.ToastUtils;

/**
 * 限制输入数字的范围
 */
public class RegionNumberEditText extends EditText {
    private int max = Integer.MAX_VALUE;
    private int min = Integer.MIN_VALUE;
    private int multiple = 1; // 倍数限制，默认1表示不限制
    private boolean isSelfChange = false;

    private final Handler adjustHandler = new Handler(Looper.getMainLooper());
    private Runnable adjustRunnable;
    private OnValueAdjustListener onValueAdjustListener;

    public interface OnValueAdjustListener {
        void onValueAdjusted(int originalValue, int adjustedValue);
    }

    public void setOnValueAdjustListener(OnValueAdjustListener listener) {
        this.onValueAdjustListener = listener;
    }

    public RegionNumberEditText(Context context) {
        super(context);
        initFocusListener();
    }

    public RegionNumberEditText(Context context, AttributeSet attrs) {
        super(context, attrs);
        initFocusListener();
    }

    public RegionNumberEditText(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initFocusListener();
    }

    /**
     * 设置输入数字的范围，并自动添加输入监听
     *
     * @param maxNum 最大数
     * @param minNum 最小数
     */
    public void setRegion(int maxNum, int minNum) {
        setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_VARIATION_NORMAL);
        this.max = maxNum;
        this.min = minNum;
        setTextWatcher();
    }

    /**
     * 设置倍数限制（>1时生效）。输入值会自动修正为指定倍数的整数倍。
     *
     * @param multiple 倍数，如 10、100 等；<=1 表示不限制
     */
    public void setMultiple(int multiple) {
        this.multiple = multiple;
    }

    public int getMultiple() {
        return multiple;
    }

    /**
     * 立即将当前值修正为指定倍数的整数倍（通常在失去焦点或提交时调用）
     */
    public void commitValue() {
        adjustHandler.removeCallbacks(adjustRunnable);
        if (multiple <= 1) return;
        String str = getText().toString().trim();
        if (str.isEmpty()) return;
        try {
            int num = Integer.parseInt(str);
            int adjusted = adjustToMultiple(num);
            if (adjusted != num) {
                isSelfChange = true;
                String result = String.valueOf(adjusted);
                setText(result);
                setSelection(result.length());
                isSelfChange = false;
                showMultipleTip();
            }
            if (onValueAdjustListener != null) {
                onValueAdjustListener.onValueAdjusted(num, adjusted);
            }
        } catch (NumberFormatException ignored) {
        }
    }

    private void showMultipleTip() {
        if (multiple <= 1) return;
        ToastUtils.showShort("只能输入" + multiple + "的倍数");
    }

    private int adjustToMultiple(int value) {
        if (multiple <= 1) return value;
        if (value == 0) return value;
        // 向下取整到最近的倍数，同时保证在 [min, max] 范围内
        int adjusted = (value / multiple) * multiple;
        if (adjusted < min && adjusted + multiple <= max) {
            adjusted += multiple;
        }
        if (adjusted > max) adjusted = (max / multiple) * multiple;
        if (adjusted < min) adjusted = min;
        return adjusted;
    }

    private void initFocusListener() {
        setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) {
                commitValue();
            }
        });
    }

    /**
     * 注册输入范围监听（已兼容旧调用，也可由 setRegion 自动调用）
     */
    public void setTextWatcher() {
        removeTextChangedListener(textWatcher);
        addTextChangedListener(textWatcher);
    }

    @Override
    public void setText(CharSequence text, BufferType type) {
        if (isSelfChange) {
            super.setText(text, type);
            return;
        }
        String result = clampText(text);
        isSelfChange = true;
        super.setText(result, type);
        isSelfChange = false;
    }

    private String clampText(CharSequence text) {
        if (text == null) return "";
        String str = text.toString().trim();
        if (str.isEmpty()) return str;
        try {
            int num = Integer.parseInt(str);
            if (num > max) num = max;
            if (num < min) num = min;
            int adjusted = adjustToMultiple(num);
            int finalNum = num;
            post(() -> {
                if (onValueAdjustListener != null) {
                    onValueAdjustListener.onValueAdjusted(finalNum, adjusted);
                }
            });
            if (adjusted != num) {
                showMultipleTip();
            }
            return String.valueOf(adjusted);
        } catch (NumberFormatException e) {
            return "";
        }
    }

    private final TextWatcher textWatcher = new TextWatcher() {
        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }

        @Override
        public void afterTextChanged(Editable s) {
            if (isSelfChange) return;

            String str = s.toString();
            if (str.isEmpty()) {
                adjustHandler.removeCallbacks(adjustRunnable);
                return;
            }

            try {
                int newNum = Integer.parseInt(str);
                int originalValue = newNum;
                boolean needAdjust = false;

                // 处理前导零（值为0时保留，多位数时移除前导零）
                if (str.length() > 1 && str.charAt(0) == '0') {
                    String noZero = str.replaceFirst("^0+", "");
                    newNum = noZero.isEmpty() ? 0 : Integer.parseInt(noZero);
                    needAdjust = true;
                }

                // 校验上限
                if (newNum > max) {
                    newNum = max;
                    needAdjust = true;
                }

                // 校验下限
                if (newNum < min) {
                    newNum = min;
                    needAdjust = true;
                }

                if (needAdjust) {
                    isSelfChange = true;
                    String result = String.valueOf(newNum);
                    setText(result);
                    setSelection(result.length());
                    isSelfChange = false;
                    if (onValueAdjustListener != null && originalValue != newNum) {
                        onValueAdjustListener.onValueAdjusted(originalValue, newNum);
                    }
                }

                // 倍数校验：延迟修正，避免打断用户连续输入
                if (multiple > 1) {
                    int adjusted = adjustToMultiple(newNum);
                    if (adjusted != newNum) {
                        adjustHandler.removeCallbacks(adjustRunnable);
                        adjustRunnable = () -> {
                            if (isSelfChange) return;
                            String currentStr = getText().toString();
                            if (currentStr.isEmpty()) return;
                            try {
                                int currentNum = Integer.parseInt(currentStr);
                                int finalAdjusted = adjustToMultiple(currentNum);
                                if (finalAdjusted != currentNum) {
                                    isSelfChange = true;
                                    String result = String.valueOf(finalAdjusted);
                                    setText(result);
                                    setSelection(result.length());
                                    isSelfChange = false;
                                    showMultipleTip();
                                    if (onValueAdjustListener != null) {
                                        onValueAdjustListener.onValueAdjusted(currentNum, finalAdjusted);
                                    }
                                }
                            } catch (NumberFormatException ignored) {
                            }
                        };
                        adjustHandler.postDelayed(adjustRunnable, 800);
                    } else {
                        adjustHandler.removeCallbacks(adjustRunnable);
                    }
                }
            } catch (NumberFormatException e) {
                // 超出int范围或解析失败，回退到上限
                adjustHandler.removeCallbacks(adjustRunnable);
                isSelfChange = true;
                String maxStr = String.valueOf(max);
                setText(maxStr);
                setSelection(maxStr.length());
                isSelfChange = false;
            }
        }
    };

    /**
     * 从 getText() 安全获取当前数值
     * 空或无效时返回 min
     */
    public int getValue() {
        String str = getText().toString().trim();
        if (str.isEmpty()) return min;
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            return min;
        }
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        adjustHandler.removeCallbacksAndMessages(null);
    }
}
