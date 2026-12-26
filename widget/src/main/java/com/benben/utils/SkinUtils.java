package com.benben.utils;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;

import androidx.core.graphics.drawable.DrawableCompat;
import androidx.databinding.ViewDataBinding;

import com.benben.widget.R;


public class SkinUtils {

    public static Drawable tintDrawable(Drawable drawable, ColorStateList colors) {
        final Drawable wrappedDrawable = DrawableCompat.wrap(drawable);
        DrawableCompat.setTintList(wrappedDrawable, colors);
        return wrappedDrawable;
    }

    //检查当前系统是否已开启暗黑模式
    public static <V extends ViewDataBinding> boolean getDarkModeStatus(Context context) {
        /*int mode = context.getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
        return mode == Configuration.UI_MODE_NIGHT_YES;*/
        return false;
    }

    public static Drawable changeIconDark(Context context, int res) {
        Drawable drawable;
        if (SkinUtils.getDarkModeStatus(context)) {
            drawable = SkinUtils.tintDrawable(context.getResources().getDrawable(res), ColorStateList.valueOf(context.getResources().getColor(R.color.white)));
        } else {
            drawable = context.getResources().getDrawable(res);
        }
        return drawable;
    }
}
