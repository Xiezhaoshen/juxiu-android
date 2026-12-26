package com.example.family_lib.activity;

import android.graphics.Typeface;

import androidx.viewpager.widget.ViewPager;

import com.benben.basecommon.recycle.BaseFragmentAdapter;
import com.benben.mvp.BaseMVPActivity;
import com.example.family_lib.R;
import com.example.family_lib.databinding.ActivityFamilyIncomeFlowBinding;
import com.example.family_lib.fragment.FamilyIncomeRecordsFragment;
import com.example.family_lib.pop.SelectTimePop;

import java.util.ArrayList;

public class FamilyIncomeRecordsActivity extends BaseMVPActivity<ActivityFamilyIncomeFlowBinding> {

    private BaseFragmentAdapter mFragmentAdapter;
    private String unionId;
    private FamilyIncomeRecordsFragment roomGiftFragment;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_family_income_flow;
    }

    @Override
    protected void onInitView() {
        unionId = getIntent().getStringExtra("familyId");
        initViewPager();
    }

    private void initViewPager() {
        mFragmentAdapter = new BaseFragmentAdapter(getSupportFragmentManager());
        mFragmentAdapter.add(roomGiftFragment = FamilyIncomeRecordsFragment.newInstance(1, unionId));
        mBinding.vpContent.setAdapter(mFragmentAdapter);
        mBinding.vpContent.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override
            public void onPageSelected(int position) {
                for (int i = 0; i < mBinding.tab.getTabCount(); i++) {
                    mBinding.tab.getTitleView(position).setTextSize(18f);
                    if (position != i) {
                        mBinding.tab.getTitleView(i).setTextSize(16f);
                    }
                }
            }

            @Override
            public void onPageScrollStateChanged(int state) {
            }
        });
        mFragmentAdapter.notifyDataSetChanged();
        mBinding.vpContent.setOffscreenPageLimit(0);

        ArrayList<String> strings = new ArrayList<>();
        strings.add("\u623f\u95f4\u6536\u793c");
        String[] stringArray = strings.toArray(new String[0]);
        mBinding.tab.setViewPager(mBinding.vpContent, stringArray);
        mBinding.tab.getTitleView(0).setTextSize(18f);
        mBinding.tab.getTitleView(0).setTypeface(Typeface.DEFAULT_BOLD);
    }

    @Override
    protected void onEvent() {
        mBinding.imgBack.setOnClickListener(v -> finish());
        mBinding.llTime.setOnClickListener(view -> showTimePop());
    }

    private void showTimePop() {
        SelectTimePop selectTimePop = new SelectTimePop(this);
        selectTimePop.showPopupWindow(mBinding.tvTime);
        selectTimePop.setSelectTimeListener((type, time) -> {
            mBinding.tvTime.setText(time);
            if (roomGiftFragment != null) {
                roomGiftFragment.refreshData(type);
            }
        });
    }
}
