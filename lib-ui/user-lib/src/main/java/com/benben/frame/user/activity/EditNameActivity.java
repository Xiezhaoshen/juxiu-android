package com.benben.frame.user.activity;

import android.view.View;

import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.user.R;
import com.benben.mvp.BaseMVPActivity;
import com.benben.frame.user.databinding.ActivityModifyNameBinding;

import com.blankj.utilcode.util.ToastUtils;

/**
 * 修改昵称
 */
public class EditNameActivity extends BaseMVPActivity<ActivityModifyNameBinding> {

    @Override
    protected int onLayoutId() {
        return R.layout.activity_modify_name;
    }

    @Override
    protected void onInitView() {
        setRightString("保存", new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });


        mBinding.etName.setText(AccountManger.getInstance().getUserInfo().getNickname());
mBinding.tvApply.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        String  name = mBinding.etName.getText().toString();
        if (name.length() <2){
            ToastUtils.showShort("请输入2-8个字符");
        }
    }
});


    }

    @Override
    protected void onEvent() {

    }
}