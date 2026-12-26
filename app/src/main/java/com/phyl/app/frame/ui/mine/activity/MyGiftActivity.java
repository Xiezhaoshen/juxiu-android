package com.phyl.app.frame.ui.mine.activity;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.benben.basecommon.adapter.TabFragmentPagerAdapter;
import com.phyl.app.R;
import com.phyl.app.databinding.ActivityMyGiftBinding;
import com.phyl.app.frame.ui.mine.fragment.MyGiftFragment;
import com.benben.mvp.BaseMVPActivity;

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
 * 我的礼物
 */
public class MyGiftActivity extends BaseMVPActivity<ActivityMyGiftBinding> {
    @Override
    protected int onLayoutId() {
        return R.layout.activity_my_gift;
    }

    @Override
    protected void onInitView() {
        mBinding.bar.setTitleText("我的礼物");
        List<String> titles = Arrays.asList(new String[]{"我收到的礼物", "我赠送的礼物"});
        List<Fragment> fragments = new ArrayList<>();
        fragments.add(MyGiftFragment.newInstance(1));
        fragments.add(MyGiftFragment.newInstance(2));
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
                simplePagerTitleView.setContentView(R.layout.tab_text_value);
                // 初始化
                final ImageView titleImg = (ImageView) simplePagerTitleView.findViewById(R.id.iv_filter);
                final TextView titleText = (TextView) simplePagerTitleView.findViewById(R.id.tv_tab);
                titleText.setText(titles.get(index));
                //                titleText.setTypeface(null, Typeface.BOLD);
                titleImg.setVisibility(View.GONE);
                titleImg.setImageResource(R.drawable.shape_user_detail_tab);

                simplePagerTitleView.setOnPagerTitleChangeListener(new CommonPagerTitleView.OnPagerTitleChangeListener() {
                    @Override
                    public void onSelected(int index, int totalCount) {
                        //                        titleText.setTextSize(16);
                        titleText.setTextColor(getResources().getColor(R.color.main_color));
                        titleImg.setVisibility(View.VISIBLE);
                    }

                    @Override
                    public void onDeselected(int index, int totalCount) {
                        //                        titleText.setTextSize(14);
                        titleText.setTextColor(getResources().getColor(R.color.future_text_primary));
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

    @Override
    protected void onEvent() {

    }
}
