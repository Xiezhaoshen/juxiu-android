package com.phyl.app.frame.ui.mine.activity;

import android.content.Context;
import android.content.Intent;
import android.view.View;

import com.phyl.app.R;
import com.phyl.app.databinding.ActivityFaceOutComeBinding;
import com.benben.mvp.BaseMVPActivity;

/**
 * 实名认证结果
 */
public class AuthFaceOutComeActivity extends BaseMVPActivity<ActivityFaceOutComeBinding> {

    private int status;

    public static void start(Context context, int status) {
        Intent starter = new Intent(context, AuthFaceOutComeActivity.class);
        starter.putExtra("status", status);
        context.startActivity(starter);
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_face_out_come;
    }

    @Override
    protected void onInitView() {
        status = getIntent().getIntExtra("status", 0);
        mBinding.ivStatus.setImageResource(status == 1 ? R.mipmap.icon_review_sucss : R.mipmap.ic_error);
        mBinding.tvStatusTips.setVisibility(status == 1 ? View.VISIBLE : View.GONE);
        mBinding.tvStatus.setText(status == 1 ? "审核通过" : "认证未通过");
        mBinding.tvSubmit.setText(status == 1 ? "确定" : "重新认证");
        mBinding.tvCancel.setVisibility(status == 1 ? View.GONE : View.VISIBLE);
    }

    @Override
    protected void onEvent() {
        mBinding.tvSubmit.setOnClickListener(v -> {
            if (status == 1) {
                finish();
            } else {
                openActivity(RealAuthActivity.class);
            }
        });
        mBinding.tvCancel.setOnClickListener(v -> finish());
    }
}
