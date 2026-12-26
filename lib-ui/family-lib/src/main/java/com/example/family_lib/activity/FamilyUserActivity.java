package com.example.family_lib.activity;

import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.benben.basecommon.bean.MessageEvent;
import com.benben.frame.base.manager.AccountManger;
import com.benben.mvp.BaseMVPActivity;
import com.benben.utils.AppDialogUtils;
import com.benben.widget.databinding.ActivityListRefreshBinding;
import com.benben.widget.edittext.SearchEditText;
import com.example.family_lib.FamilyPresenter;
import com.example.family_lib.R;
import com.example.family_lib.adapter.FamilyUserLineAdapter;
import com.example.family_lib.bean.ZhuboListBean;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshLoadMoreListener;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.List;

/**
 * 创建日期   2025/1/8 08:51
 *
 * @author bcai
 * @类说明
 */
public class FamilyUserActivity extends BaseMVPActivity<ActivityListRefreshBinding> {

    private FamilyUserLineAdapter mAdapter;
    private int mPage = 1;
    private FamilyPresenter mPresenter;
    private String mFamilyId;
    // 2 移除    3 转让
    private String mFamilyType;
    private String searchContent = "";

    @Override
    protected int onLayoutId() {
        return R.layout.activity_list_refresh;
    }

    @Override
    protected void onEvent() {

    }

    @Override
    protected void onInitView() {
        mFamilyId = getIntent().getStringExtra("index");
        mFamilyType = getIntent().getStringExtra("indexType");
        if ("2".equals(mFamilyType)) {
            mBinding.toolbar
                    .setTitleText("移除成员");
        } else if ("3".equals(mFamilyType)) {
            mBinding.toolbar
                    .setTitleText("转让公会");
        }
        initAdapter();
        initPresenter();
        initEdit();
    }

    private void initEdit() {
        mBinding.search.setOnEditorCallBackListener(new SearchEditText.OnEditorCallBackListener() {
            @Override
            public void editorResult(String message) {
                searchContent = message;
                /*隐藏软键盘*/
                InputMethodManager inputMethodManager = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                if (inputMethodManager.isActive()) {
                    inputMethodManager.hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
                }
                mPage = 1;
                mPresenter.getFamilyPeople(mFamilyId, searchContent, mPage);
            }
        });

    }

    private void initPresenter() {
        mPresenter = new FamilyPresenter(mActivity, new FamilyPresenter.PresenterView() {
            @Override
            public void onFail(String errorMsg) {
                toast(errorMsg);
            }

            @Override
            public void getFamilyPeopleSuccess(List<ZhuboListBean> data) {
                if (data != null && data.size() > 0) {
                    initData(data);
                } else {
                    initData(new ArrayList<>());
                }
            }

            @Override
            public void setFamilyCancelUserSuccess(int position) {
                EventBus.getDefault().post(new MessageEvent<>(MessageEvent.REFRESH_FAMILY_USER, mAdapter.getData().get(position).getId()));
                mAdapter.remove(position);
            }

            @Override
            public void setFamilyMakeOverUserSuccess(int position) {
                EventBus.getDefault().post(new MessageEvent<>(MessageEvent.REFRESH_FAMILY_MAKEOVER));
                finish();
            }
        });
        mPresenter.getFamilyPeople(mFamilyId, searchContent, mPage);
    }

    private void initAdapter() {
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                mPage++;
                mPresenter.getFamilyPeople(mFamilyId, searchContent, mPage);
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                mPage = 1;
                mPresenter.getFamilyPeople(mFamilyId, searchContent, mPage);
            }
        });

        mBinding.rvList.setLayoutManager(new LinearLayoutManager(mActivity));

        mAdapter = new FamilyUserLineAdapter(mActivity, mFamilyType);
        mBinding.rvList.setAdapter(mAdapter);

        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            if ("2".equals(mFamilyType)) {
                AppDialogUtils.showTwoBTDialog("提示", "确定将用户踢出公会？", "取消", "确定", () -> {
                    mPresenter.setFamilyCancelUser(mAdapter.getData().get(position).getId(), mFamilyId, position);
                });
            } else if ("3".equals(mFamilyType)) {
                AppDialogUtils.showTwoBTDialog("提示", "确定将公会转让给该用户？", "取消", "确定", () -> {
                    mPresenter.setFamilyMakeOverUser(mAdapter.getData().get(position).getId(), mFamilyId, position);
                });
            }
        });
    }

    private void initData(List<ZhuboListBean> listBean) {

        if (mBinding.refreshLayout != null) {
            mBinding.refreshLayout.finishRefresh();
            mBinding.refreshLayout.finishLoadMore();
        }
        if (mPage == 1) {
            mAdapter.setNewInstance(listBean);
        } else {
            mAdapter.addData(listBean);
        }

        if (listBean.size() < 10) {
            mBinding.refreshLayout.finishLoadMoreWithNoMoreData();
        } else {
            mBinding.refreshLayout.setEnableLoadMore(false);
        }

        if (mAdapter.getData().size() > 0) {
            mBinding.noData.setVisibility(View.GONE);
        } else {
            mBinding.noData.setVisibility(View.VISIBLE);
        }

        for (int i = 0; i < listBean.size(); i++) {
            ZhuboListBean recordsBean = listBean.get(i);
            if (recordsBean.getId().equals(AccountManger.getInstance().getUserId())) {
                mAdapter.remove(recordsBean);
            }
        }
    }

}
