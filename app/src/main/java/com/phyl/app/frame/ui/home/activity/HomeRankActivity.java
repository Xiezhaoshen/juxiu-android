package com.phyl.app.frame.ui.home.activity;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.basecommon.adapter.TabFragmentPagerAdapter;
import com.benben.frame.base.RoutePathCommon;
import com.phyl.app.frame.ui.home.fragment.HomeRankChildFragment;
import com.phyl.app.R;
import com.phyl.app.databinding.ActivityHomeRankBinding;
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
 * 创建日期   2024/12/27 19:03
 *
 * @author bcai
 * @类说明
 */
@Route(path = RoutePathCommon.ACTIVITY_RANKING)
public class HomeRankActivity extends BaseMVPActivity<ActivityHomeRankBinding> {

    private ArrayList<String> titles = new ArrayList<>();
    private CommonNavigator commonNavigator;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_home_rank;
    }

    @Override
    protected void onInitView() {
        initTab();
    }

    @Override
    protected void onEvent() {
        mBinding.rlBack.setOnClickListener(v -> finish());
        mBinding.rlRight.setOnClickListener(view -> {
            RankingTipsActivity.start(mActivity);
        });
    }

    private void initTab() {
        titles.clear();
        titles.add("魅力榜");
        titles.add("富豪榜");
        titles.add("公会榜");
        titles.add("周星榜");

        commonNavigator = new CommonNavigator(this);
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
                titleText.setTypeface(null, Typeface.BOLD);
                titleImg.setVisibility(GONE);

                simplePagerTitleView.setOnPagerTitleChangeListener(new CommonPagerTitleView.OnPagerTitleChangeListener() {
                    @Override
                    public void onSelected(int index, int totalCount) {
                        titleText.setTextSize(18);
                        titleText.setTextColor(getResources().getColor(R.color.color_9CFDDC));
                        titleImg.setVisibility(VISIBLE);
                    }

                    @Override
                    public void onDeselected(int index, int totalCount) {
                        titleText.setTextSize(16);
                        titleText.setTextColor(getResources().getColor(R.color.white_20));
                        titleImg.setVisibility(GONE);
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
        // 页面顺序：魅力、贡献、公会、周星；接口 type 约定：1.财富(贡献)榜，2.魅力榜，3.周星榜；公会为本地占位 4（走公会接口）。
        int[] rankTypes = {2, 1, 4, 3};
        for (int i = 0; i < titles.size(); i++) {
            fragments.add(HomeRankChildFragment.newInstances(rankTypes[i]));
        }
        TabFragmentPagerAdapter viewpagerFragmentAdapter = new TabFragmentPagerAdapter(getSupportFragmentManager(), fragments);
        mBinding.viewpager.setAdapter(viewpagerFragmentAdapter);
        mBinding.viewpager.setOffscreenPageLimit(titles.size());
    }
}
