package com.benben.frame.user.activity;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;

import com.benben.basecommon.bean.MessageEvent;
import com.benben.frame.user.R;
import com.benben.frame.user.databinding.ActivityPersonalNameBinding;
import com.benben.mvp.BaseMVPActivity;

import org.greenrobot.eventbus.EventBus;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/3/28
 * Time: 17:13
 * 项目名称：base-demo
 * 类名称：修改昵称
 */
public class PersonalNameActivity extends BaseMVPActivity<ActivityPersonalNameBinding> {

    public static void toIntent(Context context, String name) {
        Intent intent = new Intent(context, PersonalNameActivity.class);
        intent.putExtra("name", name);
        context.startActivity(intent);
    }

    public static void toIntent(Context context, String name, String title) {
        Intent intent = new Intent(context, PersonalNameActivity.class);
        intent.putExtra("name", name);
        intent.putExtra("title", title);
        context.startActivity(intent);
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_personal_name;
    }

    @Override
    protected void onInitView() {
        String name = getIntent().getStringExtra("name");
        String title = "";
        try {
            title = getIntent().getStringExtra("title");
        } catch (Exception e) {
        }

        if (TextUtils.isEmpty(title)) {
            mBinding.bar.setTitleText("设置备注名");
            mBinding.tvTips.setText("备注名");
            mBinding.et.getEditText().setHint("设置备注名");
        }
        mBinding.et.getEditText().setText(name);
    }

    @Override
    protected void onEvent() {
        mBinding.tvApply.setOnClickListener(v -> {
            String name = mBinding.et.getEditTextString();
            if (TextUtils.isEmpty(name)) {
                toast(mBinding.et.getEditText().getHint().toString().trim());
                return;
            }
            if (name.length() < 2) {
                toast(getResources().getString(R.string.nickname_error));
                return;
            }
            EventBus.getDefault().post(new MessageEvent(MessageEvent.REFRESH_NAME, name));
            finish();
        });

    }
}
