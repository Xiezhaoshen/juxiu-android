package com.example.family_lib.activity;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.bean.ConfigValueBean;
import com.benben.frame.base.manager.AccountManger;
import com.benben.mvp.BaseMVPActivity;
import com.benben.picture.selectgvimage.picture.ImageLoaderUtils;
import com.benben.utils.AppDialogUtils;
import com.benben.widget.ToolBarView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.example.family_lib.FamilyPresenter;
import com.example.family_lib.R;
import com.example.family_lib.adapter.FamilyAdapter;
import com.example.family_lib.bean.FamilyBean;
import com.example.family_lib.bean.FamilyInfoBean;
import com.example.family_lib.databinding.ActivityFamilyNoBinding;
import com.example.family_lib.pop.AnchorAgreementPop;
import com.lxj.xpopup.XPopup;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.List;

/**
 * 创建日期   2022/10/5 09:56
 *
 * @author jiangxiangyang
 * @类说明
 */
public class FamilyNoActivity extends BaseMVPActivity<ActivityFamilyNoBinding> {

    private FamilyAdapter mAdapter;
    private int mPage = 1;
    private FamilyPresenter mPresenter;
    private String unionId;
    private FamilyInfoBean familyInfoBean;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_family_no;
    }


    @Override
    protected void onInitView() {
        unionId = getIntent().getStringExtra("unionId");
        mBinding.toolBar.setTitleText("公会");
        initAdapter();
        initPresenter();


        if (TextUtils.isEmpty(unionId)) {
            mBinding.llNoFamily.setVisibility(View.VISIBLE);
            mBinding.clFamily.setVisibility(View.GONE);
        } else {
            mBinding.llNoFamily.setVisibility(View.GONE);
            mBinding.clFamily.setVisibility(View.VISIBLE);
            mPresenter.getFamilyInfo(unionId);
        }
        mPresenter.getConfigValueRequest("union", "joinImage");
        mPresenter.getRecommendFamilyList(mPage, 2);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (mPresenter != null) {
            if (!TextUtils.isEmpty(unionId)) {
                mPresenter.getFamilyInfo(unionId);
            }
        }
        if (TextUtils.isEmpty(unionId)) {
            mBinding.llNoFamily.setVisibility(View.VISIBLE);
            mBinding.clFamily.setVisibility(View.GONE);
        } else {
            mBinding.llNoFamily.setVisibility(View.GONE);
            mBinding.clFamily.setVisibility(View.VISIBLE);
            mPresenter.getFamilyInfo(unionId);
        }
    }

    @Override
    protected void onEvent() {
        mBinding.toolBar.setOnRightClick(new ToolBarView.OnToolBarClick() {
            @Override
            public void rightClick() {
                Bundle bundle = new Bundle();
                bundle.putString("indexWord", "");
                bundle.putString("indexFrom", "family");
                openActivity(FamilySearchActivity.class, bundle);
            }
        });
        mBinding.tvFamilyAdd.setOnClickListener(v -> {
            //            routeActivity(RoutePathCommon.ACTIVITY_HOME_FAMILY);
            openActivity(FamilyListActivity.class);
        });
        mBinding.tvFamilyCreate.setOnClickListener(v -> {
            mPresenter.getFamilyApply();
        });

        mBinding.tvFamilyDetails.setOnClickListener(view -> {
            if (familyInfoBean == null) {
                return;
            }
            Bundle bundle1 = new Bundle();
            bundle1.putString("mFamilyId", unionId);
            if (AccountManger.getInstance().getUserInfo().getUnionType() == 3) {
                //会员
                openActivity(FamilyMineRoomActivity.class, bundle1);
            } else {
                //主播  管理员
                openActivity(FamilyMineActivity.class, bundle1);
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
            public void getFamilyListSuccess(List<FamilyBean> data) {
                if (data != null && data.size() > 0) {
                    initData(data);
                } else {
                    initData(new ArrayList<>());
                }
            }

            @Override
            public void getConfigValue(ConfigValueBean response) {
                String configValue = response.getConfigValue();
                if (configValue != null) {
                    Glide.with(mBinding.ivBg.getContext())
                            .load(configValue)
                            .into(mBinding.ivBg);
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


            @Override
            public void getFamilyApplySuccess(FamilyInfoBean response) {
                if (response == null) {
                    openActivity(FamilyCreateActivity.class);
                    return;
                }
                //状态（0审核中 1审核通过 2审核拒绝）
                if (response.getStatus() == 0 || response.getStatus() == 2) {//审核中
                    openActivity(FamilyResultActivity.class);
                } else {

                }
            }

            @Override
            public void getFamilyInfoSuccess(FamilyInfoBean response) {
                familyInfoBean = response;
                setFamilyInfo(response);
            }
        });

    }

    private void setFamilyInfo(FamilyInfoBean bean) {
        ImageLoaderUtils.display(mActivity, mBinding.rivCover, bean.getAvatar());
        mBinding.tvFamilyName.setText("" + bean.getName());
        mBinding.tvFamilyIntro.setText("公会简介：" + bean.getIntro());
        mBinding.tvFamilyOwner.setText("公会长" + bean.getLinkman());
        mBinding.tvFamilyNum.setText(bean.getUserNum() + "人");
        mBinding.tvFamilyId.setText("ID：" + bean.getShowId());
    }

    private void initAdapter() {

        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                mPage++;
                mPresenter.getRecommendFamilyList(mPage, 2);
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                mPage = 1;
                mPresenter.getRecommendFamilyList(mPage, 2);
            }
        });

        mBinding.rvList.setLayoutManager(new LinearLayoutManager(mActivity));

        mAdapter = new FamilyAdapter(mActivity, 1);
        mBinding.rvList.setAdapter(mAdapter);

        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                String id = mAdapter.getData().get(position).getId();
                String unionId = AccountManger.getInstance().getUserInfo().getUnionId();
                int type = AccountManger.getInstance().getUserInfo().getUnionType();
                if (!unionId.equals(id)) {
                    Bundle bundle1 = new Bundle();
                    bundle1.putString("mFamilyId", id);
                    openActivity(FamilyMineRoomActivity.class, bundle1);
                    return;
                }

                if (type == 3) {
                    Bundle bundle1 = new Bundle();
                    bundle1.putString("mFamilyId", id);
                    openActivity(FamilyMineRoomActivity.class, bundle1);
                    return;
                }

                Bundle bundle1 = new Bundle();
                bundle1.putString("mFamilyId", unionId);
                if (AccountManger.getInstance().getUserInfo().getUnionType() == 3) {
                    //会员
                    openActivity(FamilyMineRoomActivity.class, bundle1);
                } else {
                    //主播  管理员
                    openActivity(FamilyMineActivity.class, bundle1);
                }


            }
        });
        mAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            FamilyBean bean = mAdapter.getData().get(position);
            //申请记录 1-未申请 2-已申请 3-已加入
//            if ("1".equals(bean.getApplyStatus())) {
//                mPresenter.getFamilyAdd(mAdapter.getData().get(position).getId(), position);
//            } else if ("2".equals(bean.getApplyStatus())) {
//                toast("已申请");
//            } else if ("3".equals(bean.getApplyStatus())) {
//                toast("已加入");
//            }

            if (bean.getUserStatus() == 0) {
                int realNameStatus = AccountManger.getInstance().getUserInfo().getIsCertification();
                if (realNameStatus != 1) {
                    AppDialogUtils.showTwoBTDialog("提示", "请先进行实名认证", "取消", "确定", () -> routeActivity(RoutePathCommon.ACTIVITY_AUTH_REAL));
                    return;
                }
                AnchorAgreementPop anchorAgreementPop = new AnchorAgreementPop(mActivity);
                anchorAgreementPop.setOnSignListener(() -> mPresenter.getFamilyAdd(mAdapter.getData().get(position).getId(), position));
                new XPopup.Builder(mActivity).enableDrag(false).asCustom(anchorAgreementPop).show();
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
