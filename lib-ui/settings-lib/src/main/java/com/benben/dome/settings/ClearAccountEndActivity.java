package com.benben.dome.settings;

import android.util.Log;

import com.benben.dialog.CommonDialog;
import com.benben.dome.SettingsRequestApi;
import com.benben.dome.settings.databinding.ActivityClearAccountEndBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ActivityUtils;

import java.util.HashMap;
import java.util.Map;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/3/25
 * Time: 14:53
 * 项目名称：base-demo
 * 类名称：注销账号确认
 */
public class ClearAccountEndActivity extends BaseMVPActivity<ActivityClearAccountEndBinding> {
    String mReason;
    private String type;


    @Override
    protected int onLayoutId() {
        return R.layout.activity_clear_account_end;
    }

    @Override
    protected void onInitView() {
        setBarBack(R.color.white);
        mReason = getIntent().getExtras().getString("reason");
        type = getIntent().getExtras().getString("type");

    }

    @Override
    protected void onEvent() {
        click(mBinding.tvCheckOk, o -> {
            AppDialogUtils.showTwoBTDialog(getResources().getString(R.string.cancel_account_alarm_sure),
                    new CommonDialog.OnClickListener() {
                        @Override
                        public void leftOnClick() {

                        }

                        @Override
                        public void rightOnClick() {
                            submitClearAccount();
                        }
                    });
        });

        click(mBinding.tvCheckCancel, o -> {
            finish();
        });
    }

    /**
     *
     */
    public void submitClearAccount() {
        Map<String, Object> params = new HashMap<>();
        params.put("reason", mReason);
        params.put("cancelId", type);

        Log.e("ywh", "cancelid----" + type);
        mPresenter.addPost2(SettingsRequestApi.URL_CLEAR_ACCOUNT_SUBMIT, params, new ICallback<String>() {
            @Override
            public void onSuccess(String response) {
                openActivity(SubmitAccountActivity.class);
                ActivityUtils.finishActivity(ClearAccountReasonActivity.class);
                ActivityUtils.finishActivity(ClearAccountActivity.class);
                finish();
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });

    }
}
