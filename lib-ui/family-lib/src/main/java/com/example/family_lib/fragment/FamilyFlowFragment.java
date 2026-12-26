package com.example.family_lib.fragment;

import android.os.Bundle;

import com.benben.mvp.BaseMVPFragment;
import com.example.family_lib.FamilyPresenter;
import com.example.family_lib.R;
import com.example.family_lib.activity.FamilyIncomeRecordsActivity;
import com.example.family_lib.bean.FamilyInfoBean;
import com.example.family_lib.databinding.FragmentFamilyFlowBinding;

public class FamilyFlowFragment extends BaseMVPFragment<FragmentFamilyFlowBinding> {

    private FamilyPresenter mPresenter;

    private String mFamilyId;


    public FamilyFlowFragment() {
        // Required empty public constructor
    }

    public FamilyFlowFragment(String familyId) {
        mFamilyId = familyId;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_family_flow;
    }

    @Override
    protected void onInitView() {
        initPresenter();
        mPresenter.getFamilyInfo(mFamilyId);
    }

    private void initPresenter() {
        mPresenter = new FamilyPresenter(mActivity, new FamilyPresenter.PresenterView() {
            @Override
            public void onFail(String errorMsg) {

            }

            @Override
            public void getFamilyInfoSuccess(FamilyInfoBean data) {
                setFamilyInfo(data);
            }

        });

    }

    private void setFamilyInfo(FamilyInfoBean bean) {
        //日返点
        mBinding.tvPointDay.setText("" + bean.getDayPointNum());
        //周返点
        mBinding.tvPointWeek.setText("" + bean.getWeekPointNum());
        //年流水
        mBinding.tvIncomeYear.setText("" + bean.getYearIncomeNum());
        //季度流水
        mBinding.tvIncomeQuarte.setText("" + bean.getQuarteIncomeNum());
        //月流水
        mBinding.tvIncomeMonth.setText("" + bean.getMonthIncomeNum());
        //周流水
        mBinding.tvIncomeWeek.setText("" + bean.getWeekIncomeNum());
    }

    @Override
    protected void onEvent() {
        mBinding.tvIncomeRecords.setOnClickListener(view -> {
            Bundle bundle = new Bundle();
            bundle.putString("familyId", mFamilyId);
            openActivity(FamilyIncomeRecordsActivity.class, bundle);
        });
    }
}
