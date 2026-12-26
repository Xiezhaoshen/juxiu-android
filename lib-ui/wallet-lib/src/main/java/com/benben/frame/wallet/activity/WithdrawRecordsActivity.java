package com.benben.frame.wallet.activity;

import androidx.viewpager.widget.ViewPager;

import android.view.View;

import com.benben.adapter.MainViewPagerAdapter;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.fragment.WithdrawRecordsFragment;
import com.benben.frame.wallet.databinding.ActivityWithdrawRecordsBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.mvp.BaseMVPFragment;

import java.util.ArrayList;
import java.util.List;

/**
 * 提现记录
 */
public class WithdrawRecordsActivity extends BaseMVPActivity<ActivityWithdrawRecordsBinding> {


    private List<BaseMVPFragment> fragments = new ArrayList<>();

    @Override
    protected int onLayoutId() {
        return R.layout.activity_withdraw_records;
    }

    @Override
    protected void onInitView() {
        mBinding.title.centerTitle.setText("历史记录");
        mBinding.title.centerTitle.setTextColor(getResources().getColor(R.color.text_white));
        mBinding.title.imgBack.setImageResource(R.mipmap.ic_back_white);

        fragments.add(new WithdrawRecordsFragment(1));
        fragments.add(new WithdrawRecordsFragment(2));
        mBinding.viewPager.setAdapter(new MainViewPagerAdapter(getSupportFragmentManager(), fragments));
        mBinding.viewPager.addOnPageChangeListener(new MyOnPageChangeListener());
        mBinding.viewPager.setOffscreenPageLimit(3);
        mBinding.viewPager.setCurrentItem(0);
    }

    @Override
    protected void onEvent() {

        mBinding.tvWithdrawRecords.setOnClickListener(v -> {
            changeTab(0);
            mBinding.viewPager.setCurrentItem(0);
        });

        mBinding.tvExchangeRecords.setOnClickListener(v -> {
            changeTab(1);
            mBinding.viewPager.setCurrentItem(1);
        });

        mBinding.title.imgBack.setOnClickListener(v -> {
            finish();
        });
    }


    private class MyOnPageChangeListener implements ViewPager.OnPageChangeListener {
        @Override
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

        }

        @Override
        public void onPageSelected(int position) {
            changeTab(position);
        }

        @Override
        public void onPageScrollStateChanged(int state) {

        }


    }

    private void changeTab(int position) {
        switch (position){
            case 0:
                mBinding.viewHistoryLine.setVisibility(View.VISIBLE);
                mBinding.viewExchangeLine.setVisibility(View.INVISIBLE);

                mBinding.viewPager.setCurrentItem(0);
                break;
            case 1:
                mBinding.viewHistoryLine.setVisibility(View.INVISIBLE);
                mBinding.viewExchangeLine.setVisibility(View.VISIBLE);

                mBinding.viewPager.setCurrentItem(1);
                break;
        }
    }

}