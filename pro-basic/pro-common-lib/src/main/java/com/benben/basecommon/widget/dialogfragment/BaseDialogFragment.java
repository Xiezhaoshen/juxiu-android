package com.benben.basecommon.widget.dialogfragment;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;

import androidx.annotation.FloatRange;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;

import com.benben.basecommon.R;


/*
 * 操作人 :  yzhg
 * 时  间 :  2019/9/21 0021
 * 描  述 :
 */public abstract class BaseDialogFragment extends DialogFragment {

    @LayoutRes
    protected int mLayoutResId;   //设置自定义布局

    //设置背景透明度
    private float mLucencyFloat = 0f;
    //是否是在底部显示
    private boolean mShowBottomEnable = false;
    //左右边距
    private int mMargin = 0;
    //动画
    private int mAnimStyle = 0;
    //点击外部取消
    private boolean mOutCancel = true;
    //获取上下文
    protected Context mContext;
    //设置宽度
    private int mWidth;
    //设置高度
    private int mHeight;


    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mContext = context;
    }


    /**
     * <style name="BaseDialog" parent="@android:style/Theme.Dialog">
     * <item name="android:windowNoTitle">true</item>
     * <item name="android:windowBackground">@android:color/transparent</item>
     * <item name="android:windowFrame">@null</item>
     * <item name="android:windowIsFloating">true</item>
     * <item name="android:windowIsTranslucent">true</item>
     * </style>
     */
    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(DialogFragment.STYLE_NO_TITLE, R.style.BaseDialog);
        mLayoutResId = setUpLayoutId();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(mLayoutResId, container, false);
        initParamsView();
        convertView(ViewHolder.create(view), this);
        return view;
    }

    /**
     * 初始化参数使用
     */
    protected void initParamsView() {

    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        return super.onCreateDialog(savedInstanceState);
    }

    @Override
    public void onStart() {
        super.onStart();
        initParams();
    }

    private void initParams() {
        Window window = getDialog().getWindow();
        if (window != null) {
            WindowManager.LayoutParams params = window.getAttributes();
            params.dimAmount = mLucencyFloat;

            //设置dialog显示位置
            if (mShowBottomEnable) {
                params.gravity = Gravity.BOTTOM;
            } else {
                params.gravity = Gravity.CENTER;
            }

            if (mShowBottomEnable) {
                window.setBackgroundDrawableResource(android.R.color.transparent);  //设置背景,如果不设置,一下设置无效
                Display Dd = window.getWindowManager().getDefaultDisplay();  //获取屏幕状态
                params.width = Dd.getWidth();
                params.y = 0;
            } else {
                //设置dialog高度
                if (mWidth == 0) {
                    params.width = WindowManager.LayoutParams.WRAP_CONTENT;
                } else {
                    params.width = dp2px(mContext, mWidth);
                }
            }

            //设置dialog高度
            if (mHeight == 0) {
                params.height = WindowManager.LayoutParams.WRAP_CONTENT;
            } else {
                params.height = dp2px(mContext, mHeight);
            }

            //设置dialog动画
            if (mAnimStyle != 0) {
                window.setWindowAnimations(mAnimStyle);
            } else {
                if (mShowBottomEnable) {
                    /*
                     <style name="DialogBottomAnimation" parent="android:Animation">
                     <item name="android:windowEnterAnimation">@anim/dialog_bottom_in</item>
                     <item name="android:windowExitAnimation">@anim/dialog_bottom_out</item>
                     </style>
                     */
                    window.setWindowAnimations(R.style.DialogBottomAnimation);
                } else {

                    /*
                    <style name="DialogCenterAnimation" parent="android:Animation">
                    <item name="android:windowEnterAnimation">@anim/dialog_in</item>
                    <item name="android:windowExitAnimation">@anim/dialog_out</item>
                    </style>
                     */
                    window.setWindowAnimations(R.style.DialogCenterAnimation);
                }
            }
            window.setAttributes(params);
        }
        setCancelable(mOutCancel);
    }


    /**
     * 操作人 : yzhg
     * 描  述 : 设置背景昏暗度
     */
    public BaseDialogFragment setDimAmout(@FloatRange(from = 0, to = 1) float mLucencyFloat) {
        this.mLucencyFloat = mLucencyFloat;
        return this;
    }

    /**
     * 操作人 : yzhg
     * 描  述 : 是否显示底部
     */
    public BaseDialogFragment setShowBottom(boolean showBottom) {
        mShowBottomEnable = showBottom;
        return this;
    }

    /**
     * 操作人 : yzhg
     * 描  述 : 设置宽高
     */
    public BaseDialogFragment setSize(int width, int height) {
        mWidth = width;
        mHeight = height;
        return this;
    }

    /**
     * 操作人 : yzhg
     * 描  述 : 设置左右margin
     */
    public BaseDialogFragment setMargin(int margin) {
        mMargin = margin;
        return this;
    }

    /**
     * 操作人 : yzhg
     * 描  述 : 设置进入退出动画
     */
    public BaseDialogFragment setAnimStyle(@StyleRes int animStyle) {
        mAnimStyle = animStyle;
        return this;
    }

    /**
     * 操作人 : yzhg
     * 描  述 : 设置是否点击外部取消
     */
    public BaseDialogFragment setOutCancel(boolean outCancel) {
        mOutCancel = outCancel;
        return this;
    }


    /**
     * 防止出现 Can not perform this action after onSaveInstanceState异常
     *
     * @param supportFragmentManager
     */
    public BaseDialogFragment showDialog(@NonNull FragmentManager supportFragmentManager) {
        supportFragmentManager.beginTransaction().add(this, getClassName()).commitAllowingStateLoss();
        return this;
    }

    public void dismissDialog() {
        dismissAllowingStateLoss();
        //   dismiss();
    }

    private static String getClassName() {
        StackTraceElement thisMethodStack = (new Exception()).getStackTrace()[2];
        String result = thisMethodStack.getClassName();
        int lastIndex = result.lastIndexOf(".");
        result = result.substring(lastIndex + 1, result.length());
        return result;
    }


    /**
     * 操作人 : yzhg
     * 描  述 : 设置布局
     */
    protected abstract int setUpLayoutId();

    /**
     * 操作人 : yzhg
     * 描  述 : 操作dialog
     */
    protected abstract void convertView(ViewHolder viewHolder, BaseDialogFragment baseDialog);


    /**
     * 操作人 : yzhg
     * 描  述 : 获取屏幕宽度
     */
    public static int getScreenWidth(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        return displayMetrics.widthPixels;
    }

    /**
     * 操作人 : yzhg
     * 描  述 : 单位转换
     */
    private static int dp2px(Context context, float dipValue) {
        final float scale = context.getResources().getDisplayMetrics().density;
        return (int) (dipValue * scale + 0.5f);
    }

}
