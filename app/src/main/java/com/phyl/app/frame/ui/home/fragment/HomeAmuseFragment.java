package com.phyl.app.frame.ui.home.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;

import androidx.viewpager.widget.ViewPager;

import com.benben.adapter.MainViewPagerAdapter;
import com.phyl.app.R;
import com.benben.frame.base.app.BaseRequestApi;
import com.phyl.app.databinding.FragmentHomeAmuseBinding;
import com.phyl.app.frame.pop.HomeAllChannelPop;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.bean.RoomTagBean;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;
import java.util.List;

/**
 * 首页-娱乐
 */
public class HomeAmuseFragment extends BaseMVPFragment<FragmentHomeAmuseBinding> {
    public static HomeAmuseFragment newInstance() {
        Bundle args = new Bundle();
        HomeAmuseFragment fragment = new HomeAmuseFragment();
        fragment.setArguments(args);
        return fragment;
    }


    @Override
    protected int onLayoutId() {
        return R.layout.fragment_home_amuse;
    }

    @Override
    protected void onInitView() {
        getRoomTagList();
    }


    private void initViewPager(List<RoomTagBean> rows) {
        RoomTagBean roomTagBean = new RoomTagBean();
        roomTagBean.setName("全部");
        roomTagBean.setId("-1");
        rows.add(0, roomTagBean);
        List<BaseMVPFragment> fragments = new ArrayList<>();
        for (int a = 0; a < rows.size(); a++) {
            mBinding.tabLayout.addTab(mBinding.tabLayout.newTab().setCustomView(getTabView(rows.get(a), a)));
            if (a == 0) {
                //第一页是固定推荐页面
                HomeRecommendFragment homeRecommendFragment = HomeRecommendFragment.newInstance();
                fragments.add(homeRecommendFragment);
            } else {
                RoomListFragment roomListFragment = RoomListFragment.newInstance(rows.get(a).getType(),rows.get(a).getId());
                fragments.add(roomListFragment);
            }
        }
        mBinding.viewPager.setAdapter(new MainViewPagerAdapter(getChildFragmentManager(), fragments));
    }

    @Override
    protected void onEvent() {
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
        mBinding.ivMore.setOnClickListener(v -> {
            List<RoomTagBean> roomTagBeans = new ArrayList<>();
            for (int a = 0; a < mBinding.tabLayout.getTabCount(); a++) {
                TabLayout.Tab tabAt = mBinding.tabLayout.getTabAt(a);
                if (ObjectUtils.isNotEmpty(tabAt) && ObjectUtils.isNotEmpty(tabAt.getCustomView())) {
                    Object tag = tabAt.getCustomView().getTag();
                    if (tag instanceof RoomTagBean) {
                        roomTagBeans.add((RoomTagBean) tag);
                    }
                }
            }
            HomeAllChannelPop homeAllChannelPop = new HomeAllChannelPop(getActivity(), roomTagBeans, roomTagBean -> {
                String id = roomTagBean.getId();
                for (int a = 0; a < mBinding.tabLayout.getTabCount(); a++) {
                    TabLayout.Tab tabAt = mBinding.tabLayout.getTabAt(a);
                    if (ObjectUtils.isNotEmpty(tabAt) && ObjectUtils.isNotEmpty(tabAt.getCustomView())) {
                        Object tag = tabAt.getCustomView().getTag();
                        if (tag instanceof RoomTagBean) {
                            if (((RoomTagBean) tag).getId().equals(id)) {
                                setSelectTab(a);
                                break;
                            }
                        }
                    }
                }
            });
            homeAllChannelPop.showPopupWindow(v);
        });
    }

    /**
     * 获取自定义Tab
     *
     * @param roomTagBean
     * @param position
     * @return
     */
    private View getTabView(RoomTagBean roomTagBean, int position) {
        View inflate = LayoutInflater.from(getActivity()).inflate(R.layout.item_home_amuse_tab, null);
        inflate.setSelected(position == 0);
        roomTagBean.setSelected(position == 0);
        TextView tvTabName = inflate.findViewById(R.id.tv_title);
        tvTabName.setText(roomTagBean.getName());
        if (position == 0) {
            inflate.setPadding(SizeUtils.dp2px(12), 0, 0, 0);
        } else {
            inflate.setPadding(SizeUtils.dp2px(8), 0, 0, 0);
        }
        inflate.setTag(roomTagBean);
        return inflate;
    }

    /**
     * 设置选中频道
     *
     * @param position
     */
    private void setSelectTab(int position) {
        for (int i = 0; i < mBinding.tabLayout.getTabCount(); i++) {
            TabLayout.Tab tab = mBinding.tabLayout.getTabAt(i);
            if (tab != null && tab.getCustomView() != null) {
                View inflate = tab.getCustomView();
                inflate.setSelected(position == i);
                Object tag = inflate.getTag();
                if (tag instanceof RoomTagBean) {
                    RoomTagBean roomTagBean = (RoomTagBean) tag;
                    roomTagBean.setSelected(position == i);
                }
                if (position == i) {
                    tab.select();
                }
            }
        }
        mBinding.viewPager.setCurrentItem(position);
    }

    private void getRoomTagList() {
        ProRequest.get(getActivity())
                .setUrl(BaseRequestApi.URL_HOME_TAG_LIST)
                .build()
                .getAsync(new ICallback<List<RoomTagBean>>(true) {
                    @Override
                    public void onSuccess(List<RoomTagBean> response) {
                        if (response == null) {
                            response = new ArrayList<>();
                        }
                        initViewPager(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }
}
