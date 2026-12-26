package com.benben.dome.settings;


import androidx.activity.OnBackPressedCallback;

import com.benben.basecommon.bean.MessageEvent;
import com.benben.dome.settings.databinding.ActivitySubmitAccountBinding;
import com.benben.mvp.BaseMVPActivity;

import org.greenrobot.eventbus.EventBus;


public class SubmitAccountActivity extends BaseMVPActivity< ActivitySubmitAccountBinding> {

    @Override
    protected int onLayoutId() {
        return R.layout.activity_submit_account;
    }

    @Override
    protected void onInitView() {
        setBarBack(R.color.white);
        setCenterTitle(getResources().getString(R.string.cancel_account));
        int type = getIntent().getIntExtra("type", 0);
        if (type == 1) {
            String describe = getIntent().getStringExtra("describe");
            mBinding.tvStatus.setText(getResources().getString(R.string.in_process));
            mBinding.ivStatus.setImageResource(R.mipmap.in_process);
            mBinding. tvDescribe.setText(describe);
        }else{
            mBinding.tvStatus.setText(getResources().getString(R.string.cancel_account_submit_success));
            mBinding.ivStatus.setImageResource(R.mipmap.icon_review_sucss);
            mBinding. tvDescribe.setText(getResources().getString(R.string.cancel_account_submit_alarm));
        }
    }

    @Override
    protected void onEvent() {
        click(mBinding.sure,o -> {
            clearUserinfo();
            finish();
        });
        //处于审核状态，所有账号还可以使用，所以不要做回退的处理
//        getOnBackPressedDispatcher().addCallback(new OnBackPressedCallback(true) {
//                @Override
//            public void handleOnBackPressed() {
//                clearUserinfo();
//            }
//        });
        mBinding.bar.getBackView().setOnClickListener(v -> {
            finish();
        });



    }

    private void clearUserinfo() {
//        EventBus.getDefault().post(new MessageEvent(MessageEvent.LOGIN_OUT));
    }


}
