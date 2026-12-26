package com.phyl.app.frame.ui.home.fragment;

import android.graphics.Typeface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.benben.bean.RoomTagBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.activity.NewCreateRoomActivity;
import com.benben.room.widget.room.RoomDataManager;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.material.tabs.TabLayout;
import com.phyl.app.R;
import com.phyl.app.databinding.FragmentHomeRecomedBinding;
import com.phyl.app.frame.ui.message.SearchActivity;

import java.util.ArrayList;
import java.util.List;

/**
 * 首页-娱乐-推荐
 */
public class HomeRecommendFragment extends BaseMVPFragment<FragmentHomeRecomedBinding> {

    private MainViewPagerAdapter mainViewPagerAdapter;

    public static HomeRecommendFragment newInstance() {
        Bundle args = new Bundle();
        HomeRecommendFragment fragment = new HomeRecommendFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onResume() {
        super.onResume();
        if (mainViewPagerAdapter == null) {
            initData();
        } else {
            int itemCount = mainViewPagerAdapter.getItemCount();
            if (itemCount == 0) {
                initData();
            }
        }
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_home_recomed;
    }

    @Override
    protected void onInitView() {
        initData();
        mBinding.llSearch.setOnClickListener(view -> openActivity(SearchActivity.class));
        mBinding.ivCreateRoom.setOnClickListener(view -> {
            String id = RoomDataManager.getInstance().getRoomDetails().getId();
            if (ObjectUtils.isNotEmpty(id)) {
                ToastUtils.showShort("请先退出房间");
                return;
            }
            openActivity(NewCreateRoomActivity.class);
        });
    }

    private void initData() {
        getRoomTagList();
    }

    private void initRefresh() {
    }

    /**
     * 房间标签
     */
    private void getRoomTagList() {
        ProRequest.get(getActivity())
                .setUrl(BaseRequestApi.URL_ROOM_TAG_LIST)
                .build()
                .getAsync(new ICallback<List<RoomTagBean>>(true) {
                    @Override
                    public void onSuccess(List<RoomTagBean> response) {
                        if (response == null) {
                            response = new ArrayList<>();
                        }
                        for (RoomTagBean roomTagBean : response) {
                            roomTagBean.setName(roomTagBean.getTagsTitle());
                        }
                        initViewPager(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    private void initViewPager(List<RoomTagBean> rows) {
        RoomTagBean hotTag = new RoomTagBean();
        hotTag.setId("-2");
        hotTag.setName("关注");
        hotTag.setType("-2");
        rows.add(0, hotTag);
        RoomTagBean roomTagBean = new RoomTagBean();
        roomTagBean.setId("-1");
        roomTagBean.setName("推荐");
        roomTagBean.setType("-1");
        rows.add(1, roomTagBean);
        RoomTagBean roomTagBean2 = new RoomTagBean();
        roomTagBean2.setId("-3");
        roomTagBean2.setName("派对");
        roomTagBean2.setType("-3");
        rows.add(2, roomTagBean2);
        mBinding.tabLayout.removeAllTabs();
        for (int a = 0; a < rows.size(); a++) {
            mBinding.tabLayout.addTab(mBinding.tabLayout.newTab().setCustomView(getTabView(rows.get(a), a)));
        }
        mainViewPagerAdapter = new MainViewPagerAdapter(getChildFragmentManager(), getLifecycle(), rows);
        mBinding.viewPager.setAdapter(mainViewPagerAdapter);
        mBinding.viewPager.setOffscreenPageLimit(mBinding.tabLayout.getTabCount());
        // 关闭左右滑动手势切栏：首页要竖向滑找直播间，
        // 手指带一点点横向位移就被 ViewPager2 判成翻页（推荐→派对→聊天），极难操作。
        // 现在只保留点击顶部 tab 切换。
        mBinding.viewPager.setUserInputEnabled(false);
        mBinding.viewPager.setCurrentItem(1, false);
    }

    private static class MainViewPagerAdapter extends FragmentStateAdapter {
        private List<RoomTagBean> rows;

        public MainViewPagerAdapter(FragmentManager childFragmentManager, Lifecycle lifecycle, List<RoomTagBean> rows) {
            super(childFragmentManager, lifecycle);
            this.rows = rows;
        }

        @NonNull
        @Override
        public Fragment createFragment(int position) {
            String id = rows.get(position).getId();
            String type = rows.get(position).getType();
//            if ("-1".equals(id) || "-2".equals(id)) {
//                return HomeListFragment.newInstance(type, id);
//            }
            return HomeListFragment.newInstance(type, id);
        }

        @Override
        public int getItemCount() {
            return rows.size();
        }
    }

    @Override
    protected void onEvent() {
        mBinding.viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                setSelectTab(position);
            }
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
        inflate.setSelected(position == 1);
        roomTagBean.setSelected(position == 1);
        TextView tvTabName = inflate.findViewById(R.id.tv_title);
        ImageView ivIndicate = inflate.findViewById(R.id.iv_indicate);
        tvTabName.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15);
        tvTabName.setTypeface(Typeface.DEFAULT_BOLD);
        ivIndicate.setVisibility(position == 1 ? View.VISIBLE : View.GONE);
        tvTabName.setText(roomTagBean.getName());
        tvTabName.setTextColor(ColorUtils.getColor(position == 1 ? R.color.space_tab_accent : R.color.space_text_secondary));
        inflate.setTag(roomTagBean);
        inflate.setOnClickListener(view -> mBinding.viewPager.setCurrentItem(position));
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
                TextView tvTabName = getTabName(position, tab, i);
                if (tvTabName != null) {
                    tvTabName.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15);
                    tvTabName.setTextColor(ColorUtils.getColor(position == i ? R.color.space_tab_accent : R.color.space_text_secondary));
                }
                if (position == i) {
                    tab.select();
                }
            }
        }
    }

    @Nullable
    private TextView getTabName(int position, TabLayout.Tab tab, int i) {
        View inflate = tab.getCustomView();
        if (inflate != null) {
            inflate.setSelected(position == i);
            Object tag = inflate.getTag();
            if (tag instanceof RoomTagBean) {
                RoomTagBean roomTagBean = (RoomTagBean) tag;
                roomTagBean.setSelected(position == i);
            }
            TextView tvTabName = inflate.findViewById(R.id.tv_title);
            ImageView ivIndicate = inflate.findViewById(R.id.iv_indicate);
            ivIndicate.setVisibility(position == i ? View.VISIBLE : View.GONE);
            tvTabName.setTypeface(Typeface.DEFAULT_BOLD);
            return tvTabName;
        }
        return null;
    }
}
