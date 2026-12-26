package com.example.family_lib.fragment;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.benben.adapter.ListBean;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.base.utils.StringUtils;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.example.family_lib.FamilyRequestApi;
import com.example.family_lib.R;
import com.example.family_lib.activity.FamilyMineActivity;
import com.example.family_lib.activity.FamilyMineRoomActivity;
import com.example.family_lib.adapter.FamilyAdapter;
import com.example.family_lib.bean.FamilyBean;
import com.example.family_lib.databinding.FragmentFamilyJoinGuildBinding;
import com.example.family_lib.pop.AnchorAgreementPop;
import com.lxj.xpopup.XPopup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 公会主页 - 加入公会（裸 RecyclerView，无 SmartRefreshLayout）
 */
public class FamilyJoinGuildFragment extends BaseMVPFragment<FragmentFamilyJoinGuildBinding> {

    private FamilyAdapter mAdapter;
    private int mPage = 1;
    private String mKeyword = "";

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_family_join_guild;
    }

    @Override
    protected void onInitView() {
        initAdapter();
        getFamilyList();
    }

    @Override
    protected void onEvent() {
    }

    private void initAdapter() {
        mBinding.rvList.setLayoutManager(new LinearLayoutManager(mActivity));
        mAdapter = new FamilyAdapter(mActivity, 1);
        mBinding.rvList.setAdapter(mAdapter);

        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                FamilyBean bean = mAdapter.getData().get(position);
                if (bean == null) return;
                String id = bean.getId();
                String unionId = AccountManger.getInstance().getUserInfo().getUnionId();
                int type = AccountManger.getInstance().getUserInfo().getUnionType();
                Bundle bundle = new Bundle();
                if (!unionId.equals(id)) {
                    bundle.putString("mFamilyId", id);
                    openActivity(FamilyMineRoomActivity.class, bundle);
                    return;
                }
                bundle.putString("mFamilyId", unionId);
                if (type == 3) {
                    openActivity(FamilyMineRoomActivity.class, bundle);
                } else {
                    openActivity(FamilyMineActivity.class, bundle);
                }
            }
        });

        mAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            if (view.getId() == R.id.tv_submit) {
                FamilyBean bean = mAdapter.getData().get(position);
                if (bean == null || bean.getUserStatus() != 0) return;
                int realNameStatus = AccountManger.getInstance().getUserInfo().getIsCertification();
                if (realNameStatus != 1) {
                    AppDialogUtils.showTwoBTDialog(
                            getString(R.string.family_guild_dialog_title),
                            getString(R.string.family_guild_dialog_auth_tip),
                            getString(R.string.family_guild_dialog_cancel),
                            getString(R.string.family_guild_dialog_confirm),
                            () -> routeActivity(RoutePathCommon.ACTIVITY_AUTH_REAL));
                    return;
                }
                AnchorAgreementPop pop = new AnchorAgreementPop(mActivity);
                pop.setOnSignListener(() -> getFamilyAdd(bean.getId(), position));
                new XPopup.Builder(mActivity).enableDrag(false).asCustom(pop).show();
            }
        });

        mAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
            mPage++;
            getFamilyList();
        });
    }

    /**
     * Activity 搜索时调用
     */
    public void search(String keyword) {
        mKeyword = keyword;
        mPage = 1;
        getFamilyList();
    }

    private void getFamilyList() {
        Map<String, Object> params = new HashMap<>();
        params.put("pageNum", mPage);
        params.put("pageSize", 10);
        params.put("keyword", mKeyword);
        ProRequest.get(mActivity)
                .setUrl(FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_LIST))
                .addParams(params)
                .setLoading(mPage == 1)
                .build()
                .getAsync(true, new ICallback<ListBean<FamilyBean>>() {
                    @Override
                    public void onSuccess(ListBean<FamilyBean> response) {
                        List<FamilyBean> rows = response == null || response.getRows() == null
                                ? new ArrayList<>() : response.getRows();
                        setListData(rows);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        mAdapter.getLoadMoreModule().loadMoreFail();
                    }
                });
    }

    private void setListData(List<FamilyBean> list) {
        if (mBinding == null) return;
        if (mPage == 1) {
            mAdapter.setNewInstance(list);
        } else {
            mAdapter.addData(list);
        }
        if (list.size() < 10) {
            mAdapter.getLoadMoreModule().loadMoreEnd();
        } else {
            mAdapter.getLoadMoreModule().loadMoreComplete();
        }
        mBinding.emptyLayout.setVisibility(mAdapter.getData().size() > 0 ? View.GONE : View.VISIBLE);
    }

    private void getFamilyAdd(String id, int position) {
        Map<String, Object> params = new HashMap<>();
        params.put("unionId", id);
        ProRequest.get(mActivity)
                .setUrl(FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_ADD))
                .addParams(params)
                .build()
                .postAsync(true, new ICallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        mAdapter.getItem(position).setUserStatus(1);
                        mAdapter.notifyItemChanged(position);
                        ToastUtils.showShort(R.string.family_guild_toast_apply_success);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }
}
