package com.phyl.app.frame.ui.mine.activity;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.benben.basecommon.adapter.TabFragmentPagerAdapter;
import com.phyl.app.frame.ui.mine.fragment.MyLevelCharmFragment;
import com.phyl.app.frame.ui.mine.fragment.MyLevelWealthFragment;
import com.phyl.app.R;
import com.phyl.app.databinding.ActivityMyLevelBinding;
import com.benben.mvp.BaseMVPActivity;
import com.blankj.utilcode.util.SizeUtils;

import net.lucode.hackware.magicindicator.ViewPagerHelper;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 创建日期   2025/3/18 20:07
 *
 * @author bcai
 * @类说明
 */
public class MyLevelActivity extends BaseMVPActivity<ActivityMyLevelBinding> {
    @Override
    protected int onLayoutId() {
        return R.layout.activity_my_level;
    }

    @Override
    protected void onInitView() {
        mBinding.bar.setTitleText("我的等级");
        List<String> titles = Arrays.asList("财富", "魅力");
        List<Fragment> fragments = new ArrayList<>();
        fragments.add(MyLevelWealthFragment.newInstance(1));
        fragments.add(MyLevelCharmFragment.newInstance(2));
        initTab(titles, fragments);
    }

    private void initTab(List<String> titles, List<Fragment> fragments) {
        CommonNavigator commonNavigator = new CommonNavigator(this);
        commonNavigator.setScrollPivotX(0.65f);
        commonNavigator.setAdjustMode(true);
        commonNavigator.setAdapter(new CommonNavigatorAdapter() {
            @Override
            public int getCount() {
                return titles == null ? 0 : titles.size();
            }

            @Override
            public IPagerTitleView getTitleView(Context context, final int index) {
                CommonPagerTitleView simplePagerTitleView = new CommonPagerTitleView(mActivity);
                simplePagerTitleView.setContentView(R.layout.tab_text_values);
                // 初始化
                final ImageView titleImg = (ImageView) simplePagerTitleView.findViewById(R.id.iv_filter);
                final TextView titleText = (TextView) simplePagerTitleView.findViewById(R.id.tv_tab);
                titleImg.setImageResource(R.mipmap.ic_search_tab);
                titleText.setText(titles.get(index));
                titleText.setTextSize(SizeUtils.applyDimension(14, TypedValue.COMPLEX_UNIT_PX));
                titleText.setTextColor(getResources().getColor(R.color.white));
                titleText.setPadding(SizeUtils.dp2px(40), SizeUtils.dp2px(5), SizeUtils.dp2px(40), SizeUtils.dp2px(5));

                simplePagerTitleView.setOnPagerTitleChangeListener(new CommonPagerTitleView.OnPagerTitleChangeListener() {
                    @Override
                    public void onSelected(int index, int totalCount) {
                        titleText.setTextColor(ContextCompat.getColor(titleText.getContext(), R.color.main_color));
                        titleImg.setVisibility(View.VISIBLE);
                    }

                    @Override
                    public void onDeselected(int index, int totalCount) {
                        titleText.setTextColor(ContextCompat.getColor(titleText.getContext(), R.color.white));
                        titleImg.setVisibility(View.INVISIBLE);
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
        TabFragmentPagerAdapter viewpagerFragmentAdapter = new TabFragmentPagerAdapter(getSupportFragmentManager(), fragments);
        mBinding.viewPager.setAdapter(viewpagerFragmentAdapter);
        mBinding.viewPager.setOffscreenPageLimit(titles.size());
        ViewPagerHelper.bind(mBinding.magicindicator, mBinding.viewPager);
    }

    @Override
    protected void onEvent() {

    }
}
