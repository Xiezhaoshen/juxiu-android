package com.benben.frame.dynamic;

import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;

import androidx.viewpager.widget.ViewPager;

import com.benben.adapter.MainViewPagerAdapter;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.dynamic.databinding.FragmentDynamicBinding;
import com.benben.mvp.BaseMVPFragment;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.SPUtils;
import com.google.android.material.tabs.TabLayout;
import com.google.gson.Gson;
import com.tencent.qcloud.tuikit.tuicontact.bean.ContactItemBean;

import java.util.ArrayList;
import java.util.List;

/**
 * 动态
 */
public class DynamicFragment extends BaseMVPFragment<FragmentDynamicBinding> {
    private List<BaseMVPFragment> fragments = new ArrayList<>();

    private String latitude = "";  //获取纬度
    private String longitude = ""; //获取经度
    private RecommendDynamicFragment recommendDynamicFragment;
    private RecommendDynamicFragment recommendDynamicFragment2;
    private RecommendDynamicFragment recommendDynamicFragment3;
//    private RecommendDynamicFragment recommendDynamicFragment4;

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_dynamic;
    }

    @Override
    protected void onInitView() {
        initViewPager();
    }

    private void initViewPager() {
        String selectCity = SPUtils.getInstance().getString("selectcity");
        Gson gson = new Gson();
        if (!TextUtils.isEmpty(selectCity)) {
            ContactItemBean contactItemBean = gson.fromJson(selectCity, ContactItemBean.class);
            latitude = contactItemBean.getLat() + "";
            longitude = contactItemBean.getLng() + "";
        } else {
            latitude = SPUtils.getInstance().getString("latitude", "");
            longitude = SPUtils.getInstance().getString("longitude", "");
        }
        String[] tableTitles = getResources().getStringArray(R.array.home_dynamic_title);
        for (int i = 0; i < tableTitles.length; i++) {
            TabLayout.Tab tab = mBinding.tabLayout.newTab().setCustomView(getTabView(tableTitles[i], i == 0, i));
            mBinding.tabLayout.addTab(tab);
        }
        //类型（1.推荐 2.关注 3.最新 4.热门）
        recommendDynamicFragment = new RecommendDynamicFragment(2, longitude, latitude, "");
        recommendDynamicFragment2 = new RecommendDynamicFragment(1, longitude, latitude, "");
        recommendDynamicFragment3 = new RecommendDynamicFragment(3, longitude, latitude, "");
//        recommendDynamicFragment4 = new RecommendDynamicFragment(4, longitude, latitude, "");

        fragments.add(recommendDynamicFragment);
        fragments.add(recommendDynamicFragment2);
        fragments.add(recommendDynamicFragment3);
//        fragments.add(recommendDynamicFragment4);
        mBinding.viewPager.setAdapter(new MainViewPagerAdapter(getChildFragmentManager(), fragments));
        mBinding.viewPager.addOnPageChangeListener(new MyOnPageChangeListener());
        mBinding.viewPager.setOffscreenPageLimit(fragments.size());
        mBinding.viewPager.setCurrentItem(1);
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

    @Override
    protected void onEvent() {

        mBinding.flPublish.setOnClickListener(view -> {
            openActivity(PublishDynamicActivity.class);
        });
        mBinding.flSearch.setOnClickListener(view -> routeActivity(RoutePathCommon.ACTIVITY_SHARE_NEW_ACTIVITY));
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

    private View getTabView(String title, boolean isSelect, int i) {
        View inflate = LayoutInflater.from(getActivity()).inflate(R.layout.item_dynamic_tab, null);
        inflate.setSelected(isSelect);
        TextView tvTabName = inflate.findViewById(R.id.tv_title);
        View view = inflate.findViewById(R.id.view);
        tvTabName.setTypeface(Typeface.DEFAULT_BOLD);
        tvTabName.setTextSize(14);
        tvTabName.setText(title);
        tvTabName.setSelected(isSelect);
        tvTabName.setTextColor(ColorUtils.getColor(isSelect ? R.color.ui_lime : R.color.color_B9BABB));
        view.setVisibility(isSelect ? View.VISIBLE : View.GONE);
        inflate.setOnClickListener(view1 -> mBinding.viewPager.setCurrentItem(i));
        return inflate;
    }

    private void setSelectTab(int position) {
        for (int i = 0; i < mBinding.tabLayout.getTabCount(); i++) {
            TabLayout.Tab tab = mBinding.tabLayout.getTabAt(i);
            if (tab != null && tab.getCustomView() != null) {
                View inflate = tab.getCustomView();
                TextView tvTabName = inflate.findViewById(R.id.tv_title);
                View view = inflate.findViewById(R.id.view);
                tvTabName.setTypeface(Typeface.DEFAULT_BOLD);
                tvTabName.setTextSize(14);
                tvTabName.setSelected(position == i);
                tvTabName.setTextColor(ColorUtils.getColor(position == i ? R.color.ui_lime : R.color.color_B9BABB));
                view.setVisibility(position == i ? View.VISIBLE : View.GONE);
            }
        }
    }

    public void updateLocation(String latitude, String longitude) {
        LogUtils.e("Okhttp----    aMapLocation.getCity()   " + latitude);

        if (!TextUtils.isEmpty(latitude)) {
            if (recommendDynamicFragment != null) {
                recommendDynamicFragment.updateLocation(latitude, longitude);
            }
            if (recommendDynamicFragment2 != null) {
                recommendDynamicFragment2.updateLocation(latitude, longitude);
            }

            if (recommendDynamicFragment3 != null) {
                recommendDynamicFragment3.updateLocation(latitude, longitude);
            }
        }
    }
}
