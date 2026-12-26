package com.phyl.app.frame.ui.home.fragment;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.benben.basecommon.adapter.TabFragmentPagerAdapter;
import com.phyl.app.R;
import com.phyl.app.databinding.FragmentHomeRankChildBinding;
import com.benben.mvp.BaseMVPFragment;
import com.blankj.utilcode.util.ColorUtils;

import net.lucode.hackware.magicindicator.ViewPagerHelper;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView;

import java.util.ArrayList;
import java.util.List;

/**
 * 创建日期   2024/12/27 19:06
 *
 * @author bcai
 * @类说明
 */
public class HomeRankChildFragment extends BaseMVPFragment<FragmentHomeRankChildBinding> {
    private int type = 0;  // 接口约定：1.财富(贡献)榜 2.魅力榜 3.周星榜
    private String[] titles;


    public static HomeRankChildFragment newInstances(int type) {
        Bundle args = new Bundle();
        HomeRankChildFragment fragment = new HomeRankChildFragment();
        args.putInt("type", type);
        fragment.setArguments(args);
        return fragment;//
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_home_rank_child;
    }

    @Override
    protected void onInitView() {
        type = getArguments().getInt("type", 0);
        initTab();
    }

    @Override
    protected void onEvent() {

    }

    CommonNavigator commonNavigator;

    private void initTab() {
        if (type == 3) {
            titles = new String[]{"魅力", "富豪"};
        } else {
            titles = new String[]{"日榜", "周榜", "月榜", "总榜"};
        }


        commonNavigator = new CommonNavigator(getActivity());
        commonNavigator.setScrollPivotX(0.65f);
        commonNavigator.setAdjustMode(true);
        commonNavigator.setAdapter(new CommonNavigatorAdapter() {
            @Override
            public int getCount() {
                return titles.length;
            }

            @Override
            public IPagerTitleView getTitleView(Context context, final int index) {
                CommonPagerTitleView simplePagerTitleView = new CommonPagerTitleView(getActivity());
                simplePagerTitleView.setContentView(R.layout.tab_text_values);
                // 初始化
                final ImageView titleImg = (ImageView) simplePagerTitleView.findViewById(R.id.iv_filter);
                final TextView titleText = (TextView) simplePagerTitleView.findViewById(R.id.tv_tab);
                titleText.setText(titles[index]);
                titleText.setTextSize(12);
                simplePagerTitleView.setOnPagerTitleChangeListener(new CommonPagerTitleView.OnPagerTitleChangeListener() {
                    @Override
                    public void onSelected(int index, int totalCount) {
                        titleText.setTextColor(ColorUtils.getColor(R.color.color_063A52));
                        titleText.setTypeface(Typeface.DEFAULT_BOLD);
                        titleText.setBackgroundResource(R.drawable.shape_home_rank_tab);
                    }

                    @Override
                    public void onDeselected(int index, int totalCount) {
                        titleText.setTextColor(ColorUtils.getColor(R.color.white));
                        titleText.setTypeface(Typeface.DEFAULT);
                        titleText.setBackgroundResource(R.drawable.shape_fff_20_15radius);
                    }

                    @Override
                    public void onLeave(int index, int totalCount, float leavePercent, boolean leftToRight) {
                    }

                    @Override
                    public void onEnter(int index, int totalCount, float enterPercent, boolean leftToRight) {
                    }

                });
                simplePagerTitleView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        mBinding.viewpager.setCurrentItem(index);
                    }
                });
                return simplePagerTitleView;
            }

            @Override
            public IPagerIndicator getIndicator(Context context) {
                return null;
            }
        });
        mBinding.magicindicator.setNavigator(commonNavigator);

        initFragments();

        ViewPagerHelper.bind(mBinding.magicindicator, mBinding.viewpager);
    }

    private void initFragments() {
        List<Fragment> fragments = new ArrayList<>();
        for (int i = 0; i < titles.length; i++) {
            fragments.add(HomeRankChildBoardsFragment.newInstances(i + 1, type));
        }
        TabFragmentPagerAdapter viewpagerFragmentAdapter = new TabFragmentPagerAdapter(getChildFragmentManager(), fragments);
        mBinding.viewpager.setAdapter(viewpagerFragmentAdapter);
        mBinding.viewpager.setOffscreenPageLimit(titles.length);
    }
}
