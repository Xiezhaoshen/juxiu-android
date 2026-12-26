package com.benben.dialog;

import android.text.SpannableString;

public class OperatingHintsDialogConfig {
    public boolean isLeftButtonShow = true;
    public boolean isRightButtonShow = true;
    public boolean isInput = false;
    public boolean isShowTitle = true;
    public String textLeft;
    public String textRight;
    public SpannableString title;
    public SpannableString content;
    public String hintContentInput;
    public int leftButtonColor;
    public int rightButtonColor;
    public int leftTextColor;
    public int rightTextColor;
    public int rightIconRes;
    public int inputLength = -1;
    public int inputType = -1;
    public boolean isShowRightIcon = false;
    public boolean isCanceledOnTouchOutside = false;
    public int minValue;
    public int maxValue = Integer.MAX_VALUE;
}
