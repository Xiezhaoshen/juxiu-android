package com.example.family_lib.activity;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.manager.AccountManger;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.utils.AppDialogUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.example.family_lib.FamilyRequestApi;
import com.example.family_lib.R;
import com.example.family_lib.adapter.FamilyAdapter;
import com.example.family_lib.bean.FamilyBean;
import com.example.family_lib.databinding.ActivityFamilyListBinding;
import com.example.family_lib.pop.AnchorAgreementPop;
import com.lxj.xpopup.XPopup;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 公会列表
 */
public class FamilyListActivity extends BaseMVPActivity<ActivityFamilyListBinding> {

    private FamilyAdapter mAdapter;
    private int sort = 0;//排序类型  	排序类型（0.默认排序，1.创建时间，2人气值）
    private int sortType = 1;//1:正序，2：倒序
    private int pageNum = 1;
    private boolean isTimeChecked = false;
    private boolean isPopularChecked = false;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_family_list;
    }

    @Override
    protected void onInitView() {
        initAdapter();
        setSort(mBinding.tvDefaultSort);
    }

    private void initAdapter() {
        mAdapter = new FamilyAdapter(this, 1);
        mBinding.recyclerView.setAdapter(mAdapter);
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                getFamilyList();
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                getFamilyList();
            }
        });


        mAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            if (view.getId() == R.id.tv_submit) {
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

    @Override
    protected void onEvent() {
        mBinding.bar.setOnRightClick(() -> {
            Bundle bundle = new Bundle();
            bundle.putString("indexWord", "");
            bundle.putString("indexFrom", "family");
            openActivity(FamilySearchActivity.class, bundle);
        });
        mBinding.tvDefaultSort.setOnClickListener(v -> setSort(v));
        mBinding.llTimeSort.setOnClickListener(v -> setSort(v));
        mBinding.llLevelSort.setOnClickListener(v -> setSort(v));
        mBinding.llPopularSort.setOnClickListener(v -> setSort(v));
    }

    /**
     * 设置排序样式
     */
    private void setSort(View view) {
        //默认排序
        if (view.getId() == R.id.tv_default_sort) {
            sort = 0;
        } else if (view.getId() == R.id.ll_time_sort) {
            if (sort == 1) {
                sortType = sortType == 1 ? 2 : 1;
            } else {
                sortType = 1;
            }
            sort = 1;
        } else if (view.getId() == R.id.ll_popular_sort) {
            if (sort == 2) {
                sortType = sortType == 1 ? 2 : 1;
            } else {
                sortType = 1;
            }
            sort = 2;
        }
//        mBinding.tvDefaultSort.setSelected(sort == 0);
        //        mBinding.tvDefaultSort.setTypeface(sort == 0 ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
        //创建时间
//        mBinding.llTimeSort.setSelected(sort == 1);
        //        mBinding.tvTimeSort.setTypeface(sort == 1 ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
        //等级
//        mBinding.llLevelSort.setSelected(sort == 2);
        //        mBinding.tvLevelSort.setTypeface(sort == 2 ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
        //人气值
//        mBinding.llPopularSort.setSelected(sort == 3);
        //        mBinding.tvPopularSort.setTypeface(sort == 3 ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
        pageNum = 1;

        if (sort == 0) {
            mBinding.ivTimeSort.setImageResource(R.mipmap.icon_options_default);
            mBinding.ivLevelSort.setImageResource(R.mipmap.icon_options_default);
            mBinding.ivPopularSort.setImageResource(R.mipmap.icon_options_default);
        } else if (sort == 1) {
            mBinding.ivPopularSort.setImageResource(R.mipmap.icon_options_default);
            if (sortType == 1) {
                mBinding.ivTimeSort.setImageResource(R.mipmap.icon_options_up);
            } else {
                mBinding.ivTimeSort.setImageResource(R.mipmap.icon_options_down);
            }
        } else if (sort == 2) {
            mBinding.ivTimeSort.setImageResource(R.mipmap.icon_options_default);
            if (sortType == 1) {
                mBinding.ivPopularSort.setImageResource(R.mipmap.icon_options_up);
            } else {
                mBinding.ivPopularSort.setImageResource(R.mipmap.icon_options_down);
            }
        }
        getFamilyList();
    }

    public void getFamilyList() {
        Map<String, Object> params = new HashMap<>();
        params.put("pageNum", pageNum);
        params.put("pageSize", 10);
        params.put("sortType", sort);
        if (sort != 0) {
            params.put("sortWay", sortType);
        }
        ProRequest.get(mActivity).setUrl(FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_LIST)).addParams(params).setLoading(true).build().getAsync(true, new ICallback<ListBean<FamilyBean>>() {
            @Override
            public void onSuccess(ListBean<FamilyBean> response) {
                if (response != null && response.getRows() != null) {
                    setListData(response.getRows());
                } else {
                    setListData(new ArrayList<>());
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
                mBinding.refreshLayout.finishRefresh();
                mBinding.refreshLayout.finishLoadMore();
            }
        });
    }

    private void setListData(List<FamilyBean> listBean) {
        if (mBinding.refreshLayout != null) {
            mBinding.refreshLayout.finishRefresh();
            mBinding.refreshLayout.finishLoadMore();
        }
        if (pageNum == 1) {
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

    /**
     * 加入公会
     *
     * @param id
     */
    public void getFamilyAdd(String id, int position) {
        Map<String, Object> params = new HashMap<>();
        params.put("unionId", id);
        ProRequest.get(mActivity).setUrl(FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_ADD)).addParams(params).build().postAsync(true, new ICallback<String>() {
            @Override
            public void onSuccess(String response) {
                mAdapter.getItem(position).setUserStatus(1);
                mAdapter.notifyItemChanged(position);
                toast("申请成功");
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }
}
