package com.benben.dome.settings;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.dome.SettingsRequestApi;
import com.benben.dome.settings.adapter.HelpAdapter;
import com.benben.dome.settings.bean.HelpBean;
import com.benben.dome.settings.databinding.ActivityHelpBinding;
import com.benben.frame.base.bean.CommonConfig;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.benben.widget.customrecyclerview.BaseCustomRecyclerView;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/3/24
 * Time: 19:19
 * 项目名称：base-demo
 * 类名称：HelpActivity
 */
public class HelpActivity extends BaseMVPActivity<ActivityHelpBinding> {
    HelpAdapter helpAdapter;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_help;
    }

    @Override
    protected void onInitView() {
        helpAdapter = new HelpAdapter();
        mBinding.crv.setAdapter(helpAdapter);

    }

    @Override
    protected void onEvent() {

        helpAdapter.setOnItemClickListener((adapter, view, position) -> {
            HelpBean helpBean = helpAdapter.getData().get(position);
            HelpDetailActivity.toIntent(this, helpBean.helPID(), helpBean.getTitle(),helpBean.getContent());
        });
        click(mBinding.llFeedback, o -> openActivity(FeedBackActivity.class));
        mBinding.crv.setRefreshListener(new BaseCustomRecyclerView.RefreshListener() {
            @Override
            public void refresh(int page) {
                getData(page);
            }

            @Override
            public void load(int page) {
                getData(page);
            }
        });
    }

    private void getData(int page) {
        Map<String, Object> params = new HashMap<>();
        params.put("pageNum",page);
        params.put("pageSize", CommonConfig.PAGE_SIZE);
        mPresenter.addGet2(SettingsRequestApi.HELP, params, new ICallback<ListBean<HelpBean>>() {
            @Override
            public void onSuccess(ListBean<HelpBean> response) {
                    mBinding.crv.finishRefresh(response.getRecords());
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
                    mBinding.crv.addDataError();
            }
        });
    }

}
