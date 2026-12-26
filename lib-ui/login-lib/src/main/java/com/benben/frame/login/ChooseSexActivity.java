package com.benben.frame.login;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;

import com.benben.frame.ImproveInfoActivity;
import com.benben.frame.LoginRequestApi;
import com.benben.frame.base.bean.UserInfo;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.login.databinding.ActivityChooseSexBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;

import java.util.HashMap;
import java.util.Map;

public class ChooseSexActivity extends BaseMVPActivity<ActivityChooseSexBinding> {


    private int sex = -1;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_choose_sex;
    }

    @Override
    protected void onInitView() {
        SpannableStringBuilder spannableStringBuilder = SpannableStringBuilder.valueOf("");
        spannableStringBuilder.append("（");
        spannableStringBuilder.append("1", new ForegroundColorSpan(ColorUtils.getColor(R.color.future_text_primary)), 0);
        spannableStringBuilder.append("/3）");
        mBinding.tvSpeed.setText(spannableStringBuilder);
    }

    @Override
    protected void onEvent() {
        mBinding.llMan.setOnClickListener(view -> {
            sex = 1;
            setSelected();
        });

        mBinding.llWomen.setOnClickListener(view -> {
            sex = 2;
            setSelected();
        });

        mBinding.tvNext.setOnClickListener(view -> {
            if (sex == -1) {
                ToastUtils.showShort("请选择性别");
                return;
            }
            editInfo();
        });

    }

    private void setSelected() {
        mBinding.llMan.setSelected(sex == 1);
        mBinding.llWomen.setSelected(sex == 2);
    }

    private void editInfo() {
        Map<String, Object> params = new HashMap<>();
        params.put("sex", sex);
        mPresenter.addPost2(LoginRequestApi.URL_SAVE_USER_INFO, params, new ICallback<String>() {
            @Override
            public void onSuccess(String response) {
                UserInfo userInfo = AccountManger.getInstance().getUserInfo();
                userInfo.setSex(sex);
                AccountManger.getInstance().setUserInfo(userInfo);
                openActivity(ImproveInfoActivity.class);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

}