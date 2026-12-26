package com.benben.frame;

import android.os.Bundle;
import android.text.TextUtils;

import com.benben.basecommon.bean.MessageEvent;
import com.benben.dialog.SelectDatePop;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.bean.UserInfo;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.login.R;
import com.benben.frame.login.bean.CreatNikeNameBean;
import com.benben.frame.login.databinding.ActivityImproveInfoBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.XPopup;

import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.HashMap;
import java.util.Map;

public class ImproveInfoActivity extends BaseMVPActivity<ActivityImproveInfoBinding> {
    private String sigName = "";

    @Override
    protected int onLayoutId() {
        return R.layout.activity_improve_info;
    }

    @Override
    protected void onInitView() {
        randomName();
        initTime();
    }

    @Override
    protected void onEvent() {

        mBinding.tvRandomName.setOnClickListener(v -> {
            randomName();
        });


        mBinding.tvBirthday.setOnClickListener(v -> {
            SelectDatePop selectDatePop = new SelectDatePop(v.getContext(), date -> mBinding.tvBirthday.setText(date));
            new XPopup.Builder(v.getContext()).enableDrag(false).asCustom(selectDatePop).show();
        });


        mBinding.tvNext.setOnClickListener(v -> {
            String name = mBinding.etName.getText().toString();
            if (TextUtils.isEmpty(name)) {
                ToastUtils.showShort("请输入昵称");
                return;
            }
            String birthday = mBinding.tvBirthday.getText().toString();
            if (TextUtils.isEmpty(birthday)) {
                ToastUtils.showShort("请选择出生日期");
                return;
            }
            editInfo(name, birthday);
        });


        mBinding.imgBack.setOnClickListener(v -> {
            finish();
        });


        mBinding.tvJump.setOnClickListener(v -> {
            String name = mBinding.etName.getText().toString();
            if (TextUtils.isEmpty(name)) {
                ToastUtils.showShort("请输入昵称");
                return;
            }
            openActivity(SelectHeaderActivity.class);
        });

        click(mBinding.tvSign, o -> {
            Bundle bundle1 = new Bundle();
            bundle1.putString("sign", mBinding.tvSign.getText().toString());
            routeActivity(RoutePathCommon.ACTIVITY_USER_PERSONALPROFILEACTIVITY, bundle1);
        });
    }

    private void editInfo(String name, String birthday) {
        Map<String, Object> params = new HashMap<>();
        params.put("nickname", name);
        params.put("birthday", birthday);
        String signature = mBinding.tvSign.getText().toString();
        if (!TextUtils.isEmpty(signature)) {
            params.put("signature", signature);
        }
        mPresenter.addPost2(LoginRequestApi.URL_SAVE_USER_INFO, params, new ICallback<String>() {
            @Override
            public void onSuccess(String response) {
                UserInfo userInfo = AccountManger.getInstance().getUserInfo();
                userInfo.setNickname(name);
                userInfo.setBirthday(birthday);
                userInfo.setSignature(signature);
                AccountManger.getInstance().setUserInfo(userInfo);
                openActivity(SelectHeaderActivity.class);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    private void uploadNickName(String name) {
//        V2TIMUserFullInfo info= new V2TIMUserFullInfo();
//        info.setNickname(name);
//        V2TIMManager.getInstance().setSelfInfo(info, new V2TIMCallback() {
//            @Override
//            public void onSuccess() {
//                Log.e("ywh","修改成功----------");
//
//
//
//            }
//
//            @Override
//            public void onError(int code, String desc) {
//
//            }
//        });
    }


    /**
     * 初始化时间选择器
     */
    private void initTime() {


    }

    private String getTimeString(int month) {
        return (month >= 10 ? "" : "0") + month;
    }


    private void randomName() {
        Map<String, Object> params = new HashMap<>();
        mPresenter.addGet2(LoginRequestApi.RANDOM_USER_NAME, params, new ICallback<CreatNikeNameBean>() {
            @Override
            public void onSuccess(CreatNikeNameBean response) {
                mBinding.etName.setText(response.getNickname());
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    @Override
    protected boolean isUseEventBus() {
        return true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void message(MessageEvent event) {
        if (event.getType() == MessageEvent.REFRESH_SIGN) {
            sigName = (String) event.getData();
            mBinding.tvSign.setText(sigName);
        }
    }
}