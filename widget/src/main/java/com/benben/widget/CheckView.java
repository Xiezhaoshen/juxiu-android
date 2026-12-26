package com.benben.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;

import com.blankj.utilcode.util.ToastUtils;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2024/2/5
 * Time: 10:23
 * 项目名称：基础框架
 * 类名称：选中按钮
 */
public class CheckView extends androidx.appcompat.widget.AppCompatImageView {


    private int checkImg;
    private int unCheckImg;
    private boolean isAuto;
    private boolean isCheck;

    public boolean isCheck() {
        return isCheck;
    }

    public CheckView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        intView(context, attrs);
    }


    public CheckView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        intView(context, attrs);
    }


    private void intView(Context context, AttributeSet attrs) {
        TypedArray ta = getContext().obtainStyledAttributes(attrs, R.styleable.CheckView);
        checkImg = ta.getResourceId(R.styleable.CheckView_check_check_img, R.mipmap.ic_check);
        unCheckImg = ta.getResourceId(R.styleable.CheckView_check_uncCheck_img, R.mipmap.ic_check_no);
        isAuto = ta.getBoolean(R.styleable.CheckView_check_isAuto, true);
        isCheck = ta.getBoolean(R.styleable.CheckView_check_isCheck, false);

        ta.recycle();

        setScaleType(ScaleType.CENTER_CROP);
        switchover(isCheck);
        if (isAuto) {
            setOnClickListener(new OnClickListener() {
                @Override
                public void onClick(View v) {
                    isCheck = !isCheck;
                    switchImg();
                }
            });
        }
    }


    /**
     * 手动切换选中未选中
     */
    public void switchover() {
        isCheck = !isCheck;
        switchImg();
    }

    /**
     * 手动切换选中未选中
     */
    public void switchover(boolean isCheck) {
        this.isCheck = isCheck;
        switchImg();
    }

    private void switchImg() {
        if (checkImg == -1 || unCheckImg == -1) {
            ToastUtils.showShort(checkImg == -1 ? getResources().getString(R.string.please_setting_chek) :
                    getResources().getString(R.string.please_setting_unChek));
            return;
        }
        setImageResource(isCheck ? checkImg : unCheckImg);
    }

}
