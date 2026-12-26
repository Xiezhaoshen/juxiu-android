package com.example.family_lib.activity;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.manager.AccountManger;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.utils.AppDialogUtils;
import com.benben.widget.edittext.SearchEditText;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.example.family_lib.FamilyRequestApi;
import com.example.family_lib.R;
import com.example.family_lib.adapter.FamilyAdapter;
import com.example.family_lib.bean.FamilyBean;
import com.example.family_lib.databinding.ActivitySearchFamilyBinding;
import com.example.family_lib.pop.AnchorAgreementPop;
import com.lxj.xpopup.XPopup;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FamilySearchActivity extends BaseMVPActivity<ActivitySearchFamilyBinding> {
    private int page = 1;
    private String search = "";
    private FamilyAdapter mAdapter;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_search_family;
    }

    @Override
    protected void onInitView() {
        initAdapter();
        getFamilyList();
        initEdit();
    }

    private void initEdit() {
        mBinding.search.setOnEditorCallBackListener(new SearchEditText.OnEditorCallBackListener() {
            @Override
            public void editorResult(String message) {

                /*隐藏软键盘*/
                InputMethodManager inputMethodManager = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                if (inputMethodManager.isActive()) {
                    inputMethodManager.hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
                }

                page = 1;
                FamilySearchActivity.this.search = message;
                getFamilyList();
            }
        });

    }

    private void initAdapter() {
        mAdapter = new FamilyAdapter(this, 1);
        mBinding.recyclerView.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {

            }
        });
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                page++;
                getFamilyList();
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                page = 1;
                getFamilyList();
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
                anchorAgreementPop.setOnSignListener(() -> getFamilyAdd(mAdapter.getData().get(position).getId(), position));
                new XPopup.Builder(mActivity).enableDrag(false).asCustom(anchorAgreementPop).show();
            }
        });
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
    }

    public void getFamilyList() {
        Map<String, Object> params = new HashMap<>();
        params.put("pageNum", page);
        params.put("pageSize", 10);
        params.put("keyword", search);
        ProRequest.get(mActivity).setUrl(FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_LIST))
                .addParams(params)
                .setLoading(true)
                .build().getAsync(true, new ICallback<ListBean<FamilyBean>>() {
                    @Override
                    public void onSuccess(ListBean<FamilyBean> response) {
                        List<FamilyBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        if (mBinding.refreshLayout != null) {
                            mBinding.refreshLayout.finishRefresh();
                            mBinding.refreshLayout.finishLoadMore();
                        }
                        if (page == 1) {
                            mAdapter.setNewInstance(rows);
                        } else {
                            mAdapter.addData(rows);
                        }
                        if (rows.size() < 10) {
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

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        mBinding.refreshLayout.finishRefresh();
                        mBinding.refreshLayout.finishLoadMore();
                    }
                });
    }

    public void getFamilyAdd(String id, int position) {
        Map<String, Object> params = new HashMap<>();
        params.put("unionId", id);
        ProRequest.get(mActivity).setUrl(FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_ADD))
                .addParams(params)
                .build().postAsync(true, new ICallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        mAdapter.getItem(position).setUserStatus(1);
                        mAdapter.notifyItemChanged(position);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }

    @Override
    protected void onEvent() {

    }
}
