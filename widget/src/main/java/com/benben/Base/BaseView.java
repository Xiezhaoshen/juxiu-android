package com.benben.Base;

import android.app.Activity;
import android.content.Context;

import androidx.appcompat.app.AppCompatActivity;

import com.benben.network.noHttp.ProgressUtils;

public interface BaseView {
    default void onError() {

    }

    void release();

}
