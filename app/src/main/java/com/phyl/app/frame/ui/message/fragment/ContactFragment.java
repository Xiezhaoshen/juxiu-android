package com.phyl.app.frame.ui.message.fragment;

import android.graphics.Typeface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import com.benben.adapter.MainViewPagerAdapter;
import com.benben.frame.user.activity.SearchFriendsMessageActivity;
import com.benben.mvp.BaseMVPFragment;
import com.benben.bean.RoomTagBean;
import com.benben.utils.AppDialogUtils;
import com.google.android.material.tabs.TabLayout;
import com.phyl.app.frame.ui.home.fragment.HomeContactsFragment;
import com.phyl.app.R;
import com.phyl.app.databinding.FragmentContactBinding;

import java.util.ArrayList;
import java.util.List;

/**
 * 消息
 */
public class ContactFragment extends BaseMVPFragment<FragmentContactBinding> {
    private MainViewPagerAdapter mainViewPagerAdapter;

    public static ContactFragment newInstance() {
        Bundle args = new Bundle();
        ContactFragment fragment = new ContactFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_contact;
    }

    @Override
    protected void onInitView() {
        initViewPager();
    }

    @Override
    protected void onEvent() {
        mBinding.ivSearch.setOnClickListener(v -> {
            openActivity(SearchFriendsMessageActivity.class);
        });
        mBinding.ivClear.setOnClickListener(view -> AppDialogUtils.showTwoBTDialog("提示", "一键清除未读消息？", "取消", "确定", () -> {
            if (mainViewPagerAdapter != null) {
                Fragment item = mainViewPagerAdapter.getItem(1);
                if (item instanceof MessageFragment) {
                    ((MessageFragment) item).readAll();
                }
            }
        }));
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

    private void initViewPager() {
        List<RoomTagBean> rows = new ArrayList<>();
        RoomTagBean roomTagBean = new RoomTagBean();
        roomTagBean.setId("-1");
        roomTagBean.setName("联系人");
        roomTagBean.setType("-1");
        rows.add(0, roomTagBean);
        RoomTagBean hotTag = new RoomTagBean();
        hotTag.setId("-2");
        hotTag.setName("聊天");
        hotTag.setType("-2");
        rows.add(1, hotTag);
        mBinding.tabLayout.removeAllTabs();
        for (int a = 0; a < rows.size(); a++) {
            mBinding.tabLayout.addTab(mBinding.tabLayout.newTab().setCustomView(getTabView(rows.get(a), a)));
        }
        List<BaseMVPFragment> fragments = new ArrayList<>();
        fragments.add(HomeContactsFragment.newInstance());
        fragments.add(MessageFragment.getInstance(0));
        mainViewPagerAdapter = new MainViewPagerAdapter(getChildFragmentManager(), fragments);
        mBinding.viewPager.setAdapter(mainViewPagerAdapter);
        mBinding.viewPager.setOffscreenPageLimit(mBinding.tabLayout.getTabCount());
    }

    private View getTabView(RoomTagBean roomTagBean, int position) {
        View inflate = LayoutInflater.from(getActivity()).inflate(R.layout.item_home_amuse_tab, null);
        inflate.setSelected(position == 0);
        roomTagBean.setSelected(position == 0);
        TextView tvTabName = inflate.findViewById(R.id.tv_title);
        tvTabName.setTextSize(TypedValue.COMPLEX_UNIT_SP, position == 0 ? 20 : 16);
        tvTabName.setTypeface(position == 0 ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
        tvTabName.setText(roomTagBean.getName());
        return inflate;
    }

    private void setSelectTab(int position) {
        for (int i = 0; i < mBinding.tabLayout.getTabCount(); i++) {
            TabLayout.Tab tab = mBinding.tabLayout.getTabAt(i);
            if (tab != null && tab.getCustomView() != null) {
                View inflate = tab.getCustomView();
                inflate.setSelected(position == i);
                TextView tvTabName = inflate.findViewById(R.id.tv_title);
                tvTabName.setTypeface(position == i ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
                tvTabName.setTextSize(TypedValue.COMPLEX_UNIT_SP, position == i ? 18 : 15);
                if (position == i) {
                    tab.select();
                }
            }
        }
        mBinding.viewPager.setCurrentItem(position);
    }
}
