package com.benben.frame.user.activity;

import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;

import androidx.viewpager.widget.ViewPager;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.adapter.MainViewPagerAdapter;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.user.R;
import com.benben.frame.user.databinding.ActivityUserFriendApplyBinding;
import com.benben.frame.user.fragment.FriendApplyFragment;
import com.benben.mvp.BaseMVPActivity;
import com.benben.mvp.BaseMVPFragment;
import com.blankj.utilcode.util.ColorUtils;
import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;
import java.util.List;

/**
 * 挚友申请
 */
@Route(path = RoutePathCommon.ACTIVITY_FRIEND_APPLY)
public class FriendApplyActivity extends BaseMVPActivity<ActivityUserFriendApplyBinding> {
    @Override
    protected int onLayoutId() {
        return R.layout.activity_user_friend_apply;
    }

    @Override
    protected void onInitView() {
        initViewPager();
    }

    private void initViewPager() {
        List<BaseMVPFragment> fragments = new ArrayList<>();
        String[] title = {"我收到的", "我发出的"};
        for (int i = 0; i < title.length; i++) {
            TabLayout.Tab tab = mBinding.tabLayout.newTab().setCustomView(getTabView(title[i], i == 0));
            mBinding.tabLayout.addTab(tab);
        }
        fragments.add(FriendApplyFragment.newInstance(1));
        fragments.add(FriendApplyFragment.newInstance(2));
        mBinding.viewPager.addOnPageChangeListener(new MyOnPageChangeListener());
        mBinding.viewPager.setAdapter(new MainViewPagerAdapter(getSupportFragmentManager(), fragments));
        mBinding.tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                mBinding.viewPager.setCurrentItem(tab.getPosition());
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {

            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {

            }
        });
    }

    private class MyOnPageChangeListener implements ViewPager.OnPageChangeListener {
        @Override
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

        }

        @Override
        public void onPageSelected(int position) {
            setSelectTab(position);
        }

        @Override
        public void onPageScrollStateChanged(int state) {

        }
    }

    @Override
    protected void onEvent() {

    }

    private View getTabView(String title, boolean isSelect) {
        View inflate = LayoutInflater.from(this).inflate(R.layout.layout_friend_tab, null);
        inflate.setSelected(isSelect);
        TextView tvTabName = inflate.findViewById(R.id.tv_title);
        View view = inflate.findViewById(R.id.iv);
        tvTabName.setTypeface(isSelect ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
        tvTabName.setText(title);
        tvTabName.setTextColor(ColorUtils.getColor(isSelect ? R.color.main_color : R.color.future_text_secondary));
        view.setVisibility(isSelect ? View.VISIBLE : View.GONE);
        return inflate;
    }

    private void setSelectTab(int position) {
        for (int i = 0; i < mBinding.tabLayout.getTabCount(); i++) {
            TabLayout.Tab tab = mBinding.tabLayout.getTabAt(i);
            if (tab != null && tab.getCustomView() != null) {
                View inflate = tab.getCustomView();
                TextView tvTabName = inflate.findViewById(R.id.tv_title);
                View view = inflate.findViewById(R.id.iv);
                tvTabName.setTypeface(position == i ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
                view.setVisibility(position == i ? View.VISIBLE : View.GONE);
                tvTabName.setTextColor(ColorUtils.getColor(position == i ? R.color.main_color : R.color.future_text_secondary));
            }
        }

    }
}
