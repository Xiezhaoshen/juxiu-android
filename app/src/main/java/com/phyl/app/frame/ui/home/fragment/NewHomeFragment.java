package com.phyl.app.frame.ui.home.fragment;


import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;

import androidx.viewpager.widget.ViewPager;

import com.amap.api.location.AMapLocation;
import com.benben.adapter.MainViewPagerAdapter;
import com.benben.basecommon.bean.MessageEvent;
import com.phyl.app.frame.bean.baseBean.HomeBean;
import com.phyl.app.frame.intercept.IHomeView;
import com.phyl.app.frame.ui.home.activity.HomeRankActivity;
import com.phyl.app.frame.ui.message.SearchActivity;
import com.phyl.app.R;
import com.phyl.app.databinding.FragHomeNewBinding;
import com.benben.mvp.BaseMVPFragment;
import com.google.android.material.tabs.TabLayout;

import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;


/**
 * Created by Android Studio.
 * User: yj
 * Date: 2022/4/12
 * Time: 11:43
 * 项目名称：base-demo
 * 类名称：主页
 */
public class NewHomeFragment extends BaseMVPFragment<FragHomeNewBinding> implements IHomeView {

    private List<BaseMVPFragment> fragments = new ArrayList<>();

    @Override
    public void onResume() {
        super.onResume();
    }

    @Override
    protected int onLayoutId() {
        return R.layout.frag_home_new;
    }

    @Override
    protected void onInitView() {
        initViewPager();
    }

    private void initViewPager() {
        String[] homeTabTitle = getResources().getStringArray(R.array.home_tab_title);
        for (int i = 0; i < homeTabTitle.length; i++) {
            TabLayout.Tab tab = mBinding.tabLayout.newTab().setCustomView(getTabView(homeTabTitle[i], i == 0));
            mBinding.tabLayout.addTab(tab);
        }
        HomeAmuseFragment homeAmuseFragment = HomeAmuseFragment.newInstance();
        HomeHotFragment homeHotFragment = HomeHotFragment.newInstance();
        HomeContactsFragment homeContactsFragment = HomeContactsFragment.newInstance();
        fragments.add(homeAmuseFragment);
        fragments.add(homeHotFragment);
//        fragments.add(homeBanFragment);
        fragments.add(homeContactsFragment);

        mBinding.viewPager.setAdapter(new MainViewPagerAdapter(getChildFragmentManager(), fragments));
        mBinding.viewPager.addOnPageChangeListener(new MyOnPageChangeListener());
        mBinding.viewPager.setOffscreenPageLimit(fragments.size());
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
        mBinding.ivSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openActivity(SearchActivity.class);
            }
        });
        mBinding.ivHomeRank.setOnClickListener(v -> {
            openActivity(HomeRankActivity.class);
        });
    }


    @Override
    public void setData(HomeBean response) {
    }


    @Override
    public void onError() {
        super.onError();
    }

    @Override
    public boolean isEventBus() {
        return true;

    }


    public void updateLocation(AMapLocation aMapLocation) {

    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void message(MessageEvent event) {

    }


    private View getTabView(String title, boolean isSelect) {
        View inflate = LayoutInflater.from(getActivity()).inflate(R.layout.item_home_tab, null);
        inflate.setSelected(isSelect);
        TextView tvTabName = inflate.findViewById(R.id.tv_title);
        View view = inflate.findViewById(R.id.view);
        tvTabName.setTypeface(isSelect ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
        tvTabName.setTextSize(isSelect ? 20 : 16);
        tvTabName.setText(title);
        view.setVisibility(isSelect ? View.VISIBLE : View.GONE);
        return inflate;
    }

    private void setSelectTab(int position) {
        for (int i = 0; i < mBinding.tabLayout.getTabCount(); i++) {
            TabLayout.Tab tab = mBinding.tabLayout.getTabAt(i);
            if (tab != null && tab.getCustomView() != null) {
                View inflate = tab.getCustomView();
                TextView tvTabName = inflate.findViewById(R.id.tv_title);
                View view = inflate.findViewById(R.id.view);
                tvTabName.setTypeface(position == i ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
                tvTabName.setTextSize(position == i ? 20 : 16);
                tvTabName.setSelected(position == i);
                view.setVisibility(position == i ? View.VISIBLE : View.GONE);
            }
        }
        mBinding.viewPager.setCurrentItem(position);
    }
}
