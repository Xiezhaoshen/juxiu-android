package com.benben.dome.settings;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.benben.dome.settings.adapter.ClearReasonAdapter;
import com.benben.dome.settings.bean.ClearReasonBean;
import com.benben.dome.settings.databinding.ActivityClearAccountReasonBinding;
import com.benben.frame.base.commonRequest.CommonConfigurationUtils;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;

import java.util.List;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/3/25
 * Time: 14:28
 * 项目名称：base-demo
 * 类名称：注销账号原因
 */
public class ClearAccountReasonActivity extends BaseMVPActivity<ActivityClearAccountReasonBinding> {
    private ClearReasonAdapter mAdapter;
    private String mReason;
    private String id;
    private int currentPosition;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_clear_account_reason;
    }

    @Override
    protected void onInitView() {
        setCenterTitle(getResources().getString(R.string.cancel_account));
        setBarBack(R.color.white);
        mBinding.rcvReason.setLayoutManager(new LinearLayoutManager(this));
        mAdapter = new ClearReasonAdapter();
        mBinding.rcvReason.setAdapter(mAdapter);
        getClearAccountData();
    }

    private void getClearAccountData() {
        CommonConfigurationUtils.getInstance().getData(mPresenter, 1, new ICallback<List<ClearReasonBean>>() {
            @Override
            public void onSuccess(List<ClearReasonBean> response) {
                if (response != null && response.size() > 0) {
                    response.get(0).setChecked(true);
                    id = response.get(0).getId();
                }


                mAdapter.addNewData(response);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    @Override
    protected void onEvent() {
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                ClearReasonBean dataBean = mAdapter.getData().get(position);
                id = dataBean.getId();

//                mBinding.llWriteOther.setVisibility(View.GONE);
                mReason = dataBean.getCancelName();
                mBinding.edWriteReason.setText("");
                mAdapter.getData().get(position).setChecked(true);
                mAdapter.notifyItemChanged(position);

                if (currentPosition != position) {
                    mAdapter.getData().get(currentPosition).setChecked(false);
                    mAdapter.notifyItemChanged(currentPosition);
                }
                currentPosition = position;
            }
        });

        click(mBinding.tvWriteNext, o -> {

            if (mBinding.edWriteReason.getText().toString().length() > 0) {
                mReason = mBinding.edWriteReason.getText().toString();
            }

            if (TextUtils.isEmpty(mReason)) {
                toast(getResources().getString(R.string.please_fill_clear_account_reason));
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("reason", mReason);
            bundle.putString("type", id);
            openActivity(ClearAccountEndActivity.class, bundle);
        });
    }

}
