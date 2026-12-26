package com.benben.frame.user.activity;

import android.content.Context;
import android.content.Intent;
import android.view.View;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.basecommon.BenBenTools;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.user.R;
import com.benben.frame.user.databinding.ActivityPersonalProfileBinding;
import com.benben.mvp.BaseMVPActivity;
import com.blankj.utilcode.util.ObjectUtils;

import org.greenrobot.eventbus.EventBus;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/3/28
 * Time: 16:28
 * 项目名称：base-demo
 * 类名称：PersonalProfileActivity
 */
@Route(path = RoutePathCommon.ACTIVITY_USER_PERSONALPROFILEACTIVITY)
public class PersonalProfileActivity extends BaseMVPActivity<ActivityPersonalProfileBinding> {
    public static void toIntent(Context context, String name) {
        Intent intent = new Intent(context, PersonalProfileActivity.class);
        intent.putExtra("sign", name);
        context.startActivity(intent);
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_personal_profile;
    }

    @Override
    protected void onInitView() {
        String name = getIntent().getStringExtra("sign");
        if (ObjectUtils.isNotEmpty(name)) {
            mBinding.et.setText(name);
        }
    }

    @Override
    protected void onEvent() {
        mBinding.tvNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String sign = mBinding.et.getText().toString();
                if (BenBenTools.isStringEmpty(sign)) {
                    sign = "";
                }
                EventBus.getDefault().post(new MessageEvent(MessageEvent.REFRESH_SIGN, sign));
                finish();
            }
        });
    }
}
