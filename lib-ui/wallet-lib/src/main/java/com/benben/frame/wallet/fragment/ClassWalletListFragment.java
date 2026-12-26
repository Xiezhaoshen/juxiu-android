package com.benben.frame.wallet.fragment;


import com.benben.frame.wallet.R;
import com.benben.frame.wallet.adapter.UserWalletAdapter;
import com.benben.frame.wallet.databinding.LayoutRecyclerRefreshBinding;
import com.benben.mvp.BaseMVPFragment;
import com.benben.widget.customrecyclerview.BaseCustomRecyclerView;

public class ClassWalletListFragment extends BaseMVPFragment<LayoutRecyclerRefreshBinding> {


    private UserWalletAdapter mUserWalletAdapter;
    private int mType = 0;//type 0全部，1收入记录，2支出记录
    private int mTypePage = 0;//type //0余额明细，1推广收益明细
    private String start_data = "";//筛选开始时间
    private String end_data = "";//筛选结束时间


    private ClassWalletListFragment(int mType, int mTypePage) {
        this.mType = mType;
        this.mTypePage = mTypePage;
    }

    /**
     * 更新刷选时间
     *
     * @param mType
     * @param mTypePage
     * @param start_data
     * @param end_data
     */
    public void setStartEnd(int mType, int mTypePage, String start_data, String end_data) {
        this.mType = mType;
        this.mTypePage = mTypePage;
        this.start_data = start_data;
        this.end_data = end_data;

    }

    /**
     * 0收益明细/1推广收益
     *
     * @param mType
     * @param mTypePage 0收益明细/1推广收益
     * @return
     */
    public static ClassWalletListFragment getInstance(int mType, int mTypePage) {
        return new ClassWalletListFragment(mType, mTypePage);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();

    }

    @Override
    protected int onLayoutId() {
        return R.layout.layout_recycler_refresh;
    }

    @Override
    protected void onInitView() {
        mUserWalletAdapter = new UserWalletAdapter(getContext(), mTypePage);
        mBinding.crv.setAdapter(mUserWalletAdapter);
        mBinding.crv.setRefreshListener(new BaseCustomRecyclerView.RefreshListener() {
            @Override
            public void refresh(int page) {
                getMoneyDetail(mType == 0 ? "" : (mType + ""), page, start_data, end_data);
            }

            @Override
            public void load(int page) {
                getMoneyDetail(mType == 0 ? "" : (mType + ""), page, start_data, end_data);
            }
        });

    }

    private void getMoneyDetail(String s, int page, String startData, String endData) {

    }

    @Override
    protected void onEvent() {

    }
}