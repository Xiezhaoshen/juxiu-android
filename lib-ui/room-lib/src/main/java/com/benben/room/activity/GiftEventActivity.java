package com.benben.room.activity;

import static com.benben.frame.base.RoutePathCommon.ACTIVITY_GIFT_EVENT;

import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;

import androidx.viewpager.widget.ViewPager;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.adapter.MainViewPagerAdapter;
import com.benben.mvp.BaseMVPActivity;
import com.benben.mvp.BaseMVPFragment;
import com.benben.room.R;
import com.benben.room.fragment.EventGiftFragment;
import com.benben.widget.databinding.ActivityGiftEventsBinding;
import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;

/**
 * 福利活动
 */
@Route(path = ACTIVITY_GIFT_EVENT)
public class GiftEventActivity extends BaseMVPActivity<ActivityGiftEventsBinding> {
    @Override
    protected int onLayoutId() {
        return R.layout.activity_gift_events;
    }

    @Override
    protected void onInitView() {
        ArrayList<BaseMVPFragment> objects = new ArrayList<>();
        String[] tableTitles = getResources().getStringArray(R.array.gift_event_tab);
        for (int i = 0; i < tableTitles.length; i++) {
            TabLayout.Tab tab = mBinding.tabLayout.newTab().setCustomView(getTabView(tableTitles[i], i == 0));
            mBinding.tabLayout.addTab(tab);
            objects.add(EventGiftFragment.newInstance(i+1));
        }
        MainViewPagerAdapter mainViewPagerAdapter = new MainViewPagerAdapter(getSupportFragmentManager(), objects);
        mBinding.viewPager.setAdapter(mainViewPagerAdapter);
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

    private View getTabView(String title, boolean isSelect) {
        View inflate = LayoutInflater.from(this).inflate(R.layout.item_room_tab, null);
        inflate.setSelected(isSelect);
        TextView tvTabName = inflate.findViewById(R.id.tv_title);
        View view = inflate.findViewById(R.id.view);
        tvTabName.setTypeface(isSelect ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
        tvTabName.setText(title);
        view.setVisibility(isSelect ? View.VISIBLE : View.INVISIBLE);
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
                view.setVisibility(position == i ? View.VISIBLE : View.INVISIBLE);
                tvTabName.setSelected(position==i);
            }
        }
    }
}
