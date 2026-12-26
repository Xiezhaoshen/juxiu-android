package com.phyl.app.frame.ui.mine.activity;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.basecommon.adapter.TabFragmentPagerAdapter;
import com.benben.frame.base.RoutePathCommon;
import com.phyl.app.frame.ui.mine.fragment.MyDressFragment;
import com.phyl.app.R;
import com.phyl.app.databinding.ActivityMyGiftBinding;
import com.benben.mvp.BaseMVPActivity;

import net.lucode.hackware.magicindicator.ViewPagerHelper;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView;

import java.util.ArrayList;
import java.util.List;

/**
 * 我的装扮
 */
@Route(path = RoutePathCommon.ACTIVITY_DRESS_MY)
public class MyDressActivity extends BaseMVPActivity<ActivityMyGiftBinding> {
    @Override
    protected int onLayoutId() {
        return R.layout.activity_my_gift;
    }

    @Override
    protected void onInitView() {
        mBinding.bar.setTitleText("我的装扮");

        List<Fragment> fragments = new ArrayList<>();
        List<String> title = new ArrayList<>();
        title.add("进场特效");
        title.add("头像框");
        title.add("聊天气泡");
//        title.add("发言光圈");
        title.add("靓号");
//        title.add("铭牌");
//        title.add("个人主页");
        //类型（1.礼物，2.座驾，3.个性装扮，4.靓号，5.铭牌，6.个人主页）
        fragments.add(MyDressFragment.newInstance(true, false, 2));
        fragments.add(MyDressFragment.newInstance(true, false, 3, 1));
        fragments.add(MyDressFragment.newInstance(true, false, 3, 2));
//        fragments.add(MyDressFragment.newInstance(true, false, 3, 3));
        fragments.add(MyDressFragment.newInstance(true, false, 4));
//        fragments.add(MyDressFragment.newInstance(true, false, 5));
//        fragments.add(MyDressFragment.newInstance(true, false, 6));
        initTab(title, fragments);
    }

    @Override
    protected void onEvent() {

    }

    private void initTab(List<String> titles, List<Fragment> fragments) {
        CommonNavigator commonNavigator = new CommonNavigator(this);
        commonNavigator.setScrollPivotX(0.65f);
        commonNavigator.setAdjustMode(false);
        commonNavigator.setAdapter(new CommonNavigatorAdapter() {
            @Override
            public int getCount() {
                return titles == null ? 0 : titles.size();
            }

            @Override
            public IPagerTitleView getTitleView(Context context, final int index) {
                CommonPagerTitleView simplePagerTitleView = new CommonPagerTitleView(mActivity);
                simplePagerTitleView.setContentView(R.layout.tab_text_value);
                // 初始化
                final ImageView titleImg = (ImageView) simplePagerTitleView.findViewById(R.id.iv_filter);
                final TextView titleText = (TextView) simplePagerTitleView.findViewById(R.id.tv_tab);
                titleText.setText(titles.get(index));
                titleImg.setVisibility(View.GONE);
                titleImg.setImageResource(R.mipmap.ic_search_tab);

                simplePagerTitleView.setOnPagerTitleChangeListener(new CommonPagerTitleView.OnPagerTitleChangeListener() {
                    @Override
                    public void onSelected(int index, int totalCount) {
                        //                        titleText.setTextSize(16);
                        titleText.setTextColor(getResources().getColor(R.color.main_color));
                        titleText.setTypeface(Typeface.DEFAULT_BOLD);
                        titleImg.setVisibility(View.VISIBLE);
                    }

                    @Override
                    public void onDeselected(int index, int totalCount) {
                        //                        titleText.setTextSize(14);
                        titleText.setTextColor(getResources().getColor(R.color.color_FFFFFF_70));
                        titleText.setTypeface(Typeface.DEFAULT);
                        titleImg.setVisibility(View.GONE);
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
                        mBinding.viewPager.setCurrentItem(index);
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
        TabFragmentPagerAdapter viewpagerFragmentAdapter = new TabFragmentPagerAdapter(getSupportFragmentManager(), fragments);
        mBinding.viewPager.setAdapter(viewpagerFragmentAdapter);
        mBinding.viewPager.setOffscreenPageLimit(titles.size());
        ViewPagerHelper.bind(mBinding.magicindicator, mBinding.viewPager);
    }
}
