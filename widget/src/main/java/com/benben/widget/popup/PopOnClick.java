package com.benben.widget.popup;

import android.view.View;

import org.jetbrains.annotations.NotNull;

/**
 * @author ： I5
 * time    ： 2020/12/5
 * package_name : com.benben.internetexam.pop
 * usefuless    : MVP-Android
 */
public interface PopOnClick {
    //控件得点击事件
    interface OnClicks<D> {
        default void onClick(@NotNull View view, @NotNull D d) {

        }

        default void onLongClick(@NotNull View view, @NotNull D d) {

        }
    }

}
