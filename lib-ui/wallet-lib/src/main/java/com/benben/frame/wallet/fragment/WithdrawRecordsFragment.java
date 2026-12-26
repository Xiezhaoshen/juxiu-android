package com.benben.frame.wallet.fragment;

import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.adapter.WithdrawalDetailAdapter;
import com.benben.frame.wallet.bean.MyEarningsBean;
import com.benben.frame.wallet.bean.WithdrawRecordsBean;
import com.benben.frame.wallet.databinding.FragmentWithdrawRecordsBinding;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.noHttp.core.ICallback;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WithdrawRecordsFragment extends BaseMVPFragment<FragmentWithdrawRecordsBinding> implements OnRefreshLoadMoreListener {

    private int type;
    private int page = 1;
    private WithdrawalDetailAdapter mAdapter;

    private List<WithdrawRecordsBean.Records> dataList = new ArrayList<>();

    public WithdrawRecordsFragment(){}

    public WithdrawRecordsFragment(int type){
        this.type = type;
    }
    @Override
    protected int onLayoutId() {
        return R.layout.fragment_withdraw_records;
    }

    @Override
    protected void onInitView() {
        initAdapter();

        getMoneyInfo();
        getList();

    }

    private void initAdapter() {
        mBinding.srf.setOnRefreshLoadMoreListener(this);
        mBinding.rvContent.setLayoutManager(new LinearLayoutManager(getActivity()));
        mAdapter = new WithdrawalDetailAdapter(getActivity(),type);
        mBinding.rvContent.setAdapter(mAdapter);
    }

    private void getList() {

        Map<String, Object> params = new HashMap<>();
        params.put("billType", type);
        params.put("pageNo",page);
        params.put("pageSize",BaseRequestApi.PAGE_SIZE);
        mPresenter.addGet2(BaseRequestApi.URL_ACCOUNT_BILL,params, new ICallback<WithdrawRecordsBean>() {

            @Override
            public void onSuccess(WithdrawRecordsBean response) {
                mBinding.srf.finishRefresh();
                mBinding.srf.finishLoadMore();

                List<WithdrawRecordsBean.Records> list = response.getRows();
                if (list != null){
                    dataList.addAll(list);
                }

                mAdapter.setList(dataList);

                if (dataList.size()>0){
                    mBinding.noData.setVisibility(View.GONE);
                }else{
                    mBinding.noData.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });

    }

    private void getMoneyInfo() {

        Map<String, Object> params = new HashMap<>();
        params.put("othUserId", AccountManger.getInstance().getUserInfo().getId());
        mPresenter.addPost2(BaseRequestApi.URL_EARNINGS_INFO,params, new ICallback<MyEarningsBean>() {
            @Override
            public void onSuccess(MyEarningsBean bean) {
                if (type == 1){
                    mBinding.tvMoney.setText(bean.getGoldWithdrawal());
                    mBinding.tvTips.setText("累计提现(元）"+"");
                }else{
                    mBinding.tvMoney.setText(bean.getGoldExchange()+"");
                    mBinding.tvTips.setText("累计兑换(追心币）");
                }

            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });

    }

    @Override
    protected void onEvent() {

    }

    @Override
    public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
        page = page+1;
        getList();
    }

    @Override
    public void onRefresh(@NonNull RefreshLayout refreshLayout) {
        page = 1;
        dataList.clear();
        getList();
    }
}
