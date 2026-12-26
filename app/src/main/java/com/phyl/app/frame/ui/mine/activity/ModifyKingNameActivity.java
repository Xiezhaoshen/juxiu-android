package com.phyl.app.frame.ui.mine.activity;

import android.text.TextUtils;

import com.benben.dialog.CommonDialog;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.wallet.activity.OrderPayActivity;
import com.phyl.app.R;
import com.phyl.app.databinding.ActivityModifyKingNameBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ToastUtils;

import java.util.HashMap;
import java.util.Map;

public class ModifyKingNameActivity extends BaseMVPActivity<ActivityModifyKingNameBinding> {


    private int kingDegreeNum;
    private String name;
    private String id;
    private String money;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_modify_king_name;
    }

    @Override
    protected void onInitView() {
        kingDegreeNum = getIntent().getIntExtra("kingDegreeNum", -1);
        name = getIntent().getStringExtra("name");
        id = getIntent().getStringExtra("id");
        money = getIntent().getStringExtra("money");
        mBinding.ivKing.setText(name);
        if (name.equals("国王")) {
            mBinding.tvTips.setText("注：国王可免费修改2次称号，超出需续费国王称号");
        } else {
            mBinding.tvTips.setText("注：帝皇可免费修改2次称号，超出需续费帝皇称号");
        }
    }

    @Override
    protected void onEvent() {
        mBinding.tvSave.setOnClickListener(view -> {

            if (kingDegreeNum <= 0) {
                //续费提醒
                showRenewalPop();
                return;
            }

            modifyName();

        });
    }

    private void modifyName() {
        String kingName = mBinding.etKingName.getText().toString();
        if (TextUtils.isEmpty(kingName)) {
            ToastUtils.showShort("请输入称号");
            return;
        }
        Map<String, Object> params = new HashMap<>();
        params.put("kingName", kingName);
        mPresenter.addPost2(BaseRequestApi.URL_MODIFY_KING_NAME, params, new ICallback<String>() {
            @Override
            public void onSuccess(String response) {
                ToastUtils.showShort("设置成功");
                finish();
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }


    private void showRenewalPop() {
        AppDialogUtils.showTwoBTDialog("提醒",
                "免费修改称号次数已用光，续费" +
                        name +
                        "爵位将获得2次机会", "取消",
                "立即续费",
                new CommonDialog.OnClickListener() {
                    @Override
                    public void leftOnClick() {

                    }

                    @Override
                    public void rightOnClick() {
                        //	类型（1.星币充值，2.RMB修改性别，3.购买爵位）
                        OrderPayActivity.toIntent(mActivity, money, id, 3);

                    }
                });
    }
}