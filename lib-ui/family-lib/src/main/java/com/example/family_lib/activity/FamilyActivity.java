package com.example.family_lib.activity;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.base.utils.StringUtils;
import com.benben.mvp.BaseMVPActivity;
import com.benben.utils.AppDialogUtils;
import com.example.family_lib.FamilyPresenter;
import com.example.family_lib.R;
import com.example.family_lib.adapter.FamilyAdapter;
import com.example.family_lib.bean.FamilyBean;
import com.example.family_lib.databinding.ActivityFamilyBinding;
import com.example.family_lib.pop.AnchorAgreementPop;
import com.lxj.xpopup.XPopup;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.List;

/**
 * 创建日期   2023/3/23 16:12
 *
 * @author jiangxiangyang
 * @类说明
 */
public class FamilyActivity extends BaseMVPActivity<ActivityFamilyBinding> {

    private FamilyAdapter mAdapter;
    private int mPage = 1;
    private FamilyPresenter mPresenter;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_family;
    }

    @Override
    protected void onEvent() {

    }

    @Override
    protected void onInitView() {
        setCenterTitle("公会");
        setRightImage(R.mipmap.ic_search_black, view -> {
            Bundle bundle = new Bundle();
            bundle.putString("indexWord", "");
            bundle.putString("indexFrom", "family");
            //            routeActivity(RoutePathCommon.ACTIVITY_HOME_SEARCH, bundle);
        });

        initAdapter();
        initPresenter();

        //我的公会
        if (!StringUtils.isEmpty(AccountManger.getInstance().getUserInfo().getUnionName()) && !"0".equals(AccountManger.getInstance().getUserInfo().getUnionName())) {
            mBinding.tvFamilyCreate.setVisibility(View.GONE);
        } else {
            mBinding.tvFamilyCreate.setVisibility(View.VISIBLE);
        }

        mBinding.tvFamilyCreate.setOnClickListener(v -> {
            openActivity(FamilyCreateActivity.class);
            finish();
        });
    }

    private void initPresenter() {
        mPresenter = new FamilyPresenter(mActivity, new FamilyPresenter.PresenterView() {
            @Override
            public void onFail(String errorMsg) {
                toast(errorMsg);
            }

            @Override
            public void getFamilyListSuccess(List<FamilyBean> data) {
                if (data != null && data.size() > 0) {
                    initData(data);
                } else {
                    initData(new ArrayList<>());
                }
            }

            @Override
            public void getFamilyAddSuccess(String data, String familyId, int position) {
                //                Bundle bundleFamily = new Bundle();
                //                bundleFamily.putString("index", familyId);
                //                routeActivity(RoutePathCommon.ACTIVITY_HOME_FAMILY_MINE, bundleFamily);
                //                finish();
                toast("申请成功");
                mAdapter.getData().get(position).setUserStatus(1);
                mAdapter.notifyItemChanged(position);
            }
        });
        mPresenter.getFamilyList(mPage);
    }

    private void initAdapter() {

        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                mPage++;
                mPresenter.getFamilyList(mPage);
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                mPage = 1;
                mPresenter.getFamilyList(mPage);
            }
        });

        mBinding.rvList.setLayoutManager(new LinearLayoutManager(mActivity));

        mAdapter = new FamilyAdapter(mActivity, 1);
        mBinding.rvList.setAdapter(mAdapter);

        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            FamilyBean bean = mAdapter.getData().get(position);
            //申请记录 1-未申请 2-已申请 3-已加入
//            if (0 == bean.getUserStatus()) {
//                Bundle bundleFamily = new Bundle();
//                bundleFamily.putString("index", mAdapter.getData().get(position).getId());
//                routeActivity(RoutePathCommon.ACTIVITY_HOME_FAMILY_MINE, bundleFamily);
//            } else {
//                Bundle bundleFamily = new Bundle();
//                bundleFamily.putString("index", mAdapter.getData().get(position).getId());
//                routeActivity(RoutePathCommon.ACTIVITY_HOME_FAMILY_MINE, bundleFamily);
//            }
        });
        mAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            FamilyBean bean = mAdapter.getData().get(position);
            //	状态（0.未申请，1.申请中，2.已加入）
            switch (bean.getUserStatus()) {
                case 0:
                    int realNameStatus = AccountManger.getInstance().getUserInfo().getIsCertification();
                    if (realNameStatus != 1) {
                        AppDialogUtils.showTwoBTDialog("提示", "请先进行实名认证", "取消", "确定", () -> routeActivity(RoutePathCommon.ACTIVITY_AUTH_REAL));
                        return;
                    }
                    AnchorAgreementPop anchorAgreementPop = new AnchorAgreementPop(mActivity);
                    anchorAgreementPop.setOnSignListener(() -> mPresenter.getFamilyAdd(mAdapter.getData().get(position).getId(), position));
                    new XPopup.Builder(mActivity).enableDrag(false).asCustom(anchorAgreementPop).show();
                    break;
                case 1:
                    toast("已申请");
                    break;
                case 2:
                    toast("已加入");
                    break;
            }

        });
    }

    private void initData(List<FamilyBean> listBean) {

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
    }
}
