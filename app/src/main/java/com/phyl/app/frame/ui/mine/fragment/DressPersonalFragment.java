package com.phyl.app.frame.ui.mine.fragment;

import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.benben.basecommon.adapter.TabFragmentPagerAdapter;
import com.phyl.app.R;
import com.phyl.app.databinding.FragmentDressPersonalBinding;
import com.benben.mvp.BaseMVPFragment;
import com.blankj.utilcode.util.SizeUtils;

import net.lucode.hackware.magicindicator.ViewPagerHelper;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * 创建日期   2025/3/18 14:17
 *
 * @author bcai
 * @类说明
 */
public class DressPersonalFragment extends BaseMVPFragment<FragmentDressPersonalBinding> {
    private List<Fragment> fragments = new ArrayList<>();
    private boolean isMine = false;
    private int type;

    public static DressPersonalFragment newInstance(boolean isMine, int type) {
        Bundle args = new Bundle();
        DressPersonalFragment fragment = new DressPersonalFragment();
        args.putBoolean("isMine", isMine);
        args.putInt("type", type);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_dress_personal;
    }

    @Override
    protected void onInitView() {
        Bundle arguments = getArguments();

        if (arguments != null) {
            isMine = arguments.getBoolean("isMine");
            type = arguments.getInt("type");
        }
        initViewPager();
    }

    @Override
    protected void onEvent() {

    }

    private void initViewPager() {
        List<String> titles = Collections.emptyList();

        //0.无，1.头像框，2.聊天气泡，3.发言光圈
        if (isMine) {
            fragments.add(MyDressFragment.newInstance(isMine, false, 3, 1));
            fragments.add(MyDressFragment.newInstance(isMine, false, 3, 2));
            fragments.add(MyDressFragment.newInstance(isMine, false, 3, 3));
        } else {
            fragments.add(DressFragment.newInstance(isMine, 3, 1));
            fragments.add(DressFragment.newInstance(isMine, 3, 2));
            fragments.add(DressFragment.newInstance(isMine, 3, 3));
        }


//        if (isMine) {
            titles = Arrays.asList(new String[]{"头像框", "聊天气泡", "发言光圈"});
//        } else {
//            titles = Arrays.asList(new String[]{"头像框", "聊天气泡"});
//        }


        CommonNavigator commonNavigator = new CommonNavigator(mActivity);
        commonNavigator.setScrollPivotX(0.65f);
        commonNavigator.setAdjustMode(false);
        List<String> finalTitles = titles;
        commonNavigator.setAdapter(new CommonNavigatorAdapter() {
            @Override
            public int getCount() {
                return finalTitles == null ? 0 : finalTitles.size();
            }

            @Override
            public IPagerTitleView getTitleView(Context context, final int index) {
                CommonPagerTitleView simplePagerTitleView = new CommonPagerTitleView(mActivity);
                simplePagerTitleView.setContentView(R.layout.tab_text_values);
                // 初始化
                final TextView titleText = (TextView) simplePagerTitleView.findViewById(R.id.tv_tab);
                titleText.setText(finalTitles.get(index));
                //设置外边距
                simplePagerTitleView.setPadding(SizeUtils.dp2px(6), 0, SizeUtils.dp2px(6), 0);

                simplePagerTitleView.setOnPagerTitleChangeListener(new CommonPagerTitleView.OnPagerTitleChangeListener() {
                    @Override
                    public void onSelected(int index, int totalCount) {
                        titleText.setTextColor(getResources().getColor(R.color.main_color));
                        titleText.setBackgroundResource(R.drawable.shape_stroke_main_22radius);
                    }

                    @Override
                    public void onDeselected(int index, int totalCount) {
                        titleText.setTextColor(getResources().getColor(R.color.future_text_secondary));
                        titleText.setBackgroundResource(R.drawable.shape_stroke_bfbfbf_22radius);
                    }

                    @Override
                    public void onLeave(int index, int totalCount, float leavePercent, boolean leftToRight) {
                    }

                    @Override
                    public void onEnter(int index, int totalCount, float enterPercent, boolean leftToRight) {
                    }
                });

                simplePagerTitleView.setOnClickListener(v -> mBinding.viewPager.setCurrentItem(index));
                return simplePagerTitleView;
            }

            @Override
            public IPagerIndicator getIndicator(Context context) {
                return null;
            }
        });
        mBinding.magicindicator.setNavigator(commonNavigator);
        TabFragmentPagerAdapter viewpagerFragmentAdapter = new TabFragmentPagerAdapter(getChildFragmentManager(), fragments);
        mBinding.viewPager.setAdapter(viewpagerFragmentAdapter);
        mBinding.viewPager.setOffscreenPageLimit(titles.size());
        ViewPagerHelper.bind(mBinding.magicindicator, mBinding.viewPager);
    }

}
