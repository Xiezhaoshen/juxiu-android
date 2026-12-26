package com.phyl.app.frame.ui.home.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;

import androidx.viewpager.widget.ViewPager;

import com.benben.adapter.MainViewPagerAdapter;
import com.phyl.app.frame.ui.home.fragment.RankTipsFragment;
import com.phyl.app.R;
import com.phyl.app.databinding.ActivityRankingTipsBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.mvp.BaseMVPFragment;
import com.blankj.utilcode.util.ColorUtils;
import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RankingTipsActivity extends BaseMVPActivity<ActivityRankingTipsBinding> {
    public static void start(Context context) {
        Intent starter = new Intent(context, RankingTipsActivity.class);
        context.startActivity(starter);
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_ranking_tips;
    }

    @Override
    protected void onInitView() {
        ArrayList<BaseMVPFragment> objects = new ArrayList<>();
        Map<String, String> homeTabTitle = new HashMap<>();
        homeTabTitle.put("富豪榜", "wealthRank");
        homeTabTitle.put("魅力榜", "charmRank");
        homeTabTitle.put("周星榜", "cycleRank");
        homeTabTitle.put("公会榜", "unionRank");
        List<String> array = Arrays.asList(homeTabTitle.keySet().toArray(new String[0]));
        for (Map.Entry<String, String> params : homeTabTitle.entrySet()) {
            String key = params.getKey();
            String value = params.getValue();
            TabLayout.Tab tab = mBinding.tabLayout.newTab().setCustomView(getTabView(key, array.indexOf(params.getKey()) == 0, array.indexOf(params.getKey())));
            mBinding.tabLayout.addTab(tab);
            RankTipsFragment rankTipsFragment = RankTipsFragment.newInstance(value);
            objects.add(rankTipsFragment);
        }
        MainViewPagerAdapter mainViewPagerAdapter = new MainViewPagerAdapter(getSupportFragmentManager(), objects);
        mBinding.viewPager.setAdapter(mainViewPagerAdapter);
        mBinding.viewPager.setOffscreenPageLimit(homeTabTitle.size());
        mBinding.viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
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
        });
    }

    @Override
    protected void onEvent() {

    }

    private View getTabView(String title, boolean isSelect, int position) {
        View inflate = LayoutInflater.from(this).inflate(R.layout.item_search_tab, null);
        inflate.setSelected(isSelect);
        TextView tvTabName = inflate.findViewById(R.id.tv_title);
        View view = inflate.findViewById(R.id.view);
        tvTabName.setTypeface(isSelect ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
        tvTabName.setText(title);
        tvTabName.setTextSize(isSelect ? 18 : 16);
        tvTabName.setTextColor(ColorUtils.getColor(isSelect ? R.color.color_9CFDDC : R.color.color_FFFFFF_80));
        view.setVisibility(isSelect ? View.VISIBLE : View.INVISIBLE);
        inflate.setOnClickListener(view1 -> mBinding.viewPager.setCurrentItem(position));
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
                tvTabName.setSelected(position == i);
                view.setVisibility(position == i ? View.VISIBLE : View.INVISIBLE);
                tvTabName.setTextSize(position == i ? 18 : 16);
                tvTabName.setTextColor(ColorUtils.getColor(position == i ? R.color.color_9CFDDC : R.color.color_FFFFFF_80));
            }
        }
    }
}
