package com.benben.room.pop;

import android.content.Context;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.room.R;
import com.benben.room.activity.HeartBeatActivity;
import com.lxj.xpopup.core.CenterPopupView;
import com.tencent.qcloud.tuikit.tuicallkit.base.TUICallingAction;

/**
 * 心动连线提示框
 */
public class HeartBeatPop extends CenterPopupView {
    public HeartBeatPop(@NonNull Context context) {
        super(context);
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_heart_beat;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        View tvOnline = findViewById(R.id.tv_online);
        tvOnline.setOnClickListener(v -> {
            HeartBeatActivity.start(getContext());
            dismiss();
        });
    }
}
