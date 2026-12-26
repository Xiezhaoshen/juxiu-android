package com.phyl.app.wxapi;

import android.os.Bundle;

import androidx.annotation.Nullable;

import com.umeng.socialize.weixin.view.WXCallbackActivity;


public class WXEntryActivity extends WXCallbackActivity {
    //实现友盟一定不要实现IWXAPIEventHandler接口，否在无法回调
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

}



