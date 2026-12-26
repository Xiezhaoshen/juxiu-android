package com.benben.dome.settings;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import com.alibaba.android.arouter.utils.MapUtils;
import com.benben.dome.SettingsRequestApi;
import com.benben.dome.settings.adapter.ReportAdapter2;
import com.benben.dome.settings.bean.ReportBean;
import com.benben.dome.settings.databinding.ActivityReport2Binding;
import com.benben.frame.base.bean.BaseCheckBean;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.benben.widget.customrecyclerview.BaseCustomRecyclerView;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * Created by Android Studio.
 * User: yj
 * Date: 2024/2/22
 * Time: 17:11
 * 项目名称：基础框架
 * 类名称：Report2Activity
 */
public class Report2Activity extends BaseMVPActivity<ActivityReport2Binding> {
    String workID;
    String userID;
    int type;//, 1-举报用户, 2-举报动态, 3-举报直播, 4-举报短视频
    public static void toIntent(Context context, String id, int type, String userID) {
        Intent intent = new Intent(context, Report2Activity.class);
        Bundle bundle1= new Bundle();
        bundle1.putString("ID", id);
        bundle1.putInt("type", type);
        bundle1.putString("userID", userID);
        intent.putExtras(bundle1);

        context.startActivity(intent);
    }
    private ReportAdapter2 mAdapter;
    private int nowPosition;

    private void initSingleAdapter() {
        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (nowPosition != -1) {
                mAdapter.getData().get(nowPosition).setCheck(false);
                mAdapter.notifyItemChanged(nowPosition);
            }
            mAdapter.getData().get(position).setCheck(true);
            mAdapter.notifyItemChanged(position);
            nowPosition = position;
        });
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_report2;
    }

    @Override
    protected void onInitView() {
        if (getIntent().getExtras() != null) {
            workID = getIntent().getExtras().getString("ID");
            userID = getIntent().getExtras().getString("userID");
            type = getIntent().getExtras().getInt("type", 0);
        }
        initAdapter();
    }

    @Override
    protected void onEvent() {
        initSingleAdapter();
        click(mBinding.sure,o -> {
                    submit();
        });
    }

    private void submit() {
        if(nowPosition==-1){
            toast(getResources().getString(R.string.please_selector_report_reason));
            return;
        }
        report();
    }

    private void report() {
        Map<String, Object> params = new HashMap<>();
        params.put("dataId", workID);
        params.put("dataType", type);
        params.put("reportType",mAdapter.getData().get(nowPosition).checkID() );
        params.put("targetUserId", userID);
        mPresenter.addJsonPost2(SettingsRequestApi.URL_REPORT, params, new ICallback<String>() {
            @Override
            public void onSuccess(String response) {
                toast(getResources().getString(R.string.report_success));
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }
    private void initAdapter() {
        // 初始化评价列表的适配器
        mAdapter = new ReportAdapter2();
        mBinding.crv.setAdapter(mAdapter);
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
        params.put("pageSize", 10);
        params.put("pageNum", page);
        mPresenter.addGet2(SettingsRequestApi.URL_REPORT_TYPE, params, new ICallback<List<ReportBean>>() {

            @Override
            public void onSuccess(List<ReportBean> response) {
                List<BaseCheckBean> list = new ArrayList<>();
                list.addAll(response);
                mAdapter.addNewData(list);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }
}
