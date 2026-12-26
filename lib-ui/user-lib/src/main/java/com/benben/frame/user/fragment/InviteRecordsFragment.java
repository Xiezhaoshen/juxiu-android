package com.benben.frame.user.fragment;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.user.R;
import com.benben.frame.user.adapter.InviteRecordNewAdapter;
import com.benben.frame.user.bean.InviteDetailsBean;
import com.benben.frame.user.bean.InviteRecordsIncomeBean;
import com.benben.frame.user.bean.InviteRecordsListBean;
import com.benben.frame.user.bean.InviteUserListBean;
import com.benben.frame.user.databinding.FragmentInviteRecordsBinding;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.lxj.xpopup.XPopup;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshLoadMoreListener;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

/**
 * 推广中心 - 邀请记录 Fragment（ViewPager 内使用）
 * <p>
 * type: 1=人数，2=收入
 * time: 0=累计，1=今日，2=昨日，3=本月，4=上月
 */
public class InviteRecordsFragment extends BaseMVPFragment<FragmentInviteRecordsBinding> {

    /**
     * 时间筛选选项
     */
    private static final String[] TIME_OPTIONS = {"累计", "今日"};

    private InviteRecordNewAdapter mAdapter;
    private InviteDetailsBean inviteDetailsBean;
    private int type;   // 1：人数，2：收入
    private int time;   // 2=累计，1=今日，2=昨日，3=本月，4=上月
    private int pageNum = 1;

    public static InviteRecordsFragment newInstance(int type, int time) {
        Bundle args = new Bundle();
        args.putInt("type", type);
        args.putInt("time", time);
        InviteRecordsFragment fragment = new InviteRecordsFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_invite_records;
    }

    @Override
    protected void onInitView() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            type = arguments.getInt("type");
            time = arguments.getInt("time");
        }
        initAdapter();
        updateTitleBar();
    }

    @Override
    protected void onEvent() {
        // 时间筛选弹窗：累计 / 今日 / 昨日 / 本月 / 上月
        mBinding.tvTimeSwitch.setOnClickListener(v ->
                new XPopup.Builder(getActivity())
                        .hasShadowBg(true)
                        .isDarkTheme(false)
                        .atView(mBinding.tvTimeSwitch)
                        .asAttachList(TIME_OPTIONS, new int[]{}, (position, text) -> {
                            if (position == time) return;
                            time = position;
                            mBinding.tvTimeSwitch.setText(text);
                            pageNum = 1;
                            updateTitleBar();
                            loadData();
                        }).show());
    }

    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (isVisibleToUser && isResumed()) {
            pageNum = 1;
            loadData();
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (getUserVisibleHint()) {
            pageNum = 1;
            loadData();
        }
    }

    private void initAdapter() {
        mAdapter = new InviteRecordNewAdapter(type);
        mBinding.recyclerView.setAdapter(mAdapter);

        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                loadData();
            }

            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                loadData();
            }
        });
    }

    /**
     * 更新顶部标题和切换按钮
     */
    private void updateTitleBar() {
        mBinding.tvTimeSwitch.setText(TIME_OPTIONS[time]);
        // 1：人数，2：收入
        if (type == 1) {
            mBinding.tvTitle.setText("邀请人数：--");
        } else {
            mBinding.tvTitle.setText("收入:--");
        }
    }

    /**
     * 加载数据：先获取详情（更新标题），再获取列表
     */
    private void loadData() {
        if (type == 1) {
            getInviteUserList();
        } else {
            getInviteIncomeList();
        }
    }

    /**
     * 邀请人数列表
     */
    private void getInviteUserList() {
        int timeType = time == 0 ? 2 : 1;
        ProRequest.get(getActivity())
                .addParam("pageNum", pageNum)
                .addParam("pageSize", 10)
                .addParam("type", timeType)
                .setUrl(BaseRequestApi.URL_INVITE_USER_LIST)
                .build()
                .postAsync(new ICallback<ListBean<InviteUserListBean>>() {
                    @Override
                    public void onSuccess(ListBean<InviteUserListBean> response) {
                        List<InviteUserListBean> records = (response == null || response.getRows() == null)
                                ? new ArrayList<>() : response.getRows();
                        List<InviteRecordsListBean> list = new ArrayList<>();
                        for (InviteUserListBean bean : records) {
                            list.add(new InviteRecordsListBean(
                                    bean.getId(),
                                    bean.getUserId(),
                                    bean.getUserName(),
                                    bean.getUserMobileEncrypt(),
                                    bean.getUserAvatar(),
                                    String.valueOf(bean.getInviteMoney()),
                                    bean.getUserShowId(),
                                    bean.getCreateTime()
                            ));
                        }
                        handleResult(list, records.isEmpty());
                        int total = 0;
                        if (response != null) {
                            total = response.getTotal();
                        }
                        mBinding.tvTitle.setText("邀请人数：" + total);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        finishRefresh();
                    }
                });
    }

    /**
     * 邀请收入列表
     */
    private void getInviteIncomeList() {
        int timeType = time == 0 ? 2 : 1;
        ProRequest.get(getActivity())
                .addParam("pageNum", pageNum)
                .addParam("pageSize", 10)
                .addParam("type", timeType)
                .setUrl(BaseRequestApi.URL_INVITE_INCOME_LIST)
                .build()
                .postAsync(new ICallback<ListBean<InviteRecordsIncomeBean>>() {
                    @Override
                    public void onSuccess(ListBean<InviteRecordsIncomeBean> response) {
                        List<InviteRecordsIncomeBean> records = (response == null || response.getRows() == null)
                                ? new ArrayList<>() : response.getRows();

                        List<InviteRecordsListBean> list = new ArrayList<>();
                        for (InviteRecordsIncomeBean bean : records) {
                            list.add(new InviteRecordsListBean(
                                    bean.getId(),
                                    bean.getUserId(),
                                    bean.getUserName(),
                                    bean.getUserMobileEncrypt(),
                                    bean.getUserAvatar(),
                                    String.valueOf(bean.getIntegralNum()),
                                    bean.getUserShowId(),
                                    bean.getCreateTime()
                            ));
                        }
                        handleResult(list, records.isEmpty());
                        if (inviteDetailsBean != null) {
                            String title = time == 0 ? inviteDetailsBean.getInviteMoney() : inviteDetailsBean.getDayInviteMoney();
                            mBinding.tvTitle.setText("收入:" + title);
                        } else {
                            mBinding.tvTitle.setText("收入:--");
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        finishRefresh();
                    }
                });
    }

    /**
     * 处理列表数据
     */
    private void handleResult(List<InviteRecordsListBean> list, boolean isEmpty) {
        if (pageNum == 1) {
            mAdapter.setList(list);
            mBinding.emptyView.setVisibility(isEmpty ? View.VISIBLE : View.GONE);
        } else {
            mAdapter.addData(list);
        }
        finishRefresh();
    }

    private void finishRefresh() {
        mBinding.refreshLayout.finishRefresh();
        mBinding.refreshLayout.finishLoadMore();
    }

    public void setInviteDetails(@NotNull InviteDetailsBean it) {
        this.inviteDetailsBean = it;
    }
}
