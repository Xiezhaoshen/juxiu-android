package com.benben.room.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;

import androidx.viewpager.widget.ViewPager;

import com.benben.adapter.MainViewPagerAdapter;
import com.benben.bean.RoomSeatBean;
import com.benben.frame.base.commonRequest.AgreementUtils;
import com.benben.mvp.BaseMVPActivity;
import com.benben.mvp.BaseMVPFragment;
import com.benben.room.R;
import com.benben.room.databinding.ActivityRoomRankBinding;
import com.benben.room.fragment.RoomOnlineUserFragment;
import com.benben.room.fragment.RoomWealthFragment;
import com.blankj.utilcode.util.ColorUtils;
import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;

/**
 * 房间榜单
 */
public class RoomRankActivity extends BaseMVPActivity<ActivityRoomRankBinding> {
    @Override
    protected int onLayoutId() {
        return R.layout.activity_room_rank;
    }

    public static void start(Context context, RoomSeatBean item) {
        Intent starter = new Intent(context, RoomRankActivity.class);
        starter.putExtra("seatData", item);
        context.startActivity(starter);
    }

    @Override
    protected void onInitView() {

        mBinding.toolbar.setOnRightClick(() -> {
            int position = mBinding.viewPager.getCurrentItem();
            if (position == 1) {
                AgreementUtils.getConfig(mActivity, "富豪榜单说明", 43);
            } else {
                AgreementUtils.getConfig(mActivity, "魅力榜单说明", 44);
            }
        });
        mBinding.toolbar.setRightImageShow(false);
        initViewPager();
    }

    private void initViewPager() {
        String[] tableTitles = getResources().getStringArray(R.array.room_rank_tab);
        for (int i = 0; i < tableTitles.length; i++) {
            TabLayout.Tab tab = mBinding.tabLayout.newTab().setCustomView(getTabView(tableTitles[i], i == 0));
            mBinding.tabLayout.addTab(tab);
        }
        ArrayList<BaseMVPFragment> fragments = new ArrayList<>();
        RoomSeatBean seatData = (RoomSeatBean) getIntent().getSerializableExtra("seatData");
        fragments.add(RoomOnlineUserFragment.newInstance(seatData));
        fragments.add(RoomWealthFragment.newInstance("1"));
        fragments.add(RoomWealthFragment.newInstance("2"));
        mBinding.viewPager.setAdapter(new MainViewPagerAdapter(getSupportFragmentManager(), fragments));
        mBinding.viewPager.addOnPageChangeListener(new MyOnPageChangeListener());
        mBinding.viewPager.setOffscreenPageLimit(fragments.size());
        mBinding.viewPager.setCurrentItem(0);
        mBinding.tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                mBinding.toolbar.setRightImageShow(tab.getPosition() > 0);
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
            mBinding.toolbar.setRightImageShow(position > 0);
            setSelectTab(position);
        }

        @Override
        public void onPageScrollStateChanged(int state) {

        }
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
        tvTabName.setTextColor(ColorUtils.getColor(isSelect ? R.color.white : R.color.color_7C7C7C));
        tvTabName.setTextSize(isSelect ? 20 : 16);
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
                tvTabName.setTextSize(position == i ? 20 : 16);
                view.setVisibility(position == i ? View.VISIBLE : View.INVISIBLE);
                tvTabName.setTextColor(ColorUtils.getColor(position == i ? R.color.white : R.color.color_7C7C7C));
                tvTabName.setSelected(position == i);
            }
        }
    }
}
