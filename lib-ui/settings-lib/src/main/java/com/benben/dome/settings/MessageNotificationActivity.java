package com.benben.dome.settings;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationManagerCompat;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.Base.BaseBindingActivity;
import com.benben.dome.settings.databinding.ActivityMessageNotificationBinding;
import com.benben.frame.base.RoutePathCommon;
import com.benben.mvp.BaseMVPActivity;


@Route(path = RoutePathCommon.ACTIVITY_MESSAGE_NOTIFICATION)
public class MessageNotificationActivity extends BaseMVPActivity< ActivityMessageNotificationBinding> {

    @Override
    protected int onLayoutId() {
        return R.layout.activity_message_notification;
    }

    @Override
    protected void onInitView() {
        mBinding.switchBt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                alterNotificationState();
            }
        });


    }

    @Override
    protected void onEvent() {

    }

    @Override
    protected void onResume() {
        super.onResume();
        boolean b = NotificationManagerCompat.from(this).areNotificationsEnabled();
        mBinding.switchBt.setSelected(b);
    }

    private void alterNotificationState() {
        Intent intent = new Intent();
        if (Build.VERSION.SDK_INT >= 26) {
            // android 8.0引导
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", getPackageName());
        } else if (Build.VERSION.SDK_INT >= 21) {
            // android 5.0-7.0
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("app_package", getPackageName());
            intent.putExtra("app_uid", getApplicationInfo().uid);
        } else {
            // 其他
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", getPackageName(), null));
        }
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
    }
}