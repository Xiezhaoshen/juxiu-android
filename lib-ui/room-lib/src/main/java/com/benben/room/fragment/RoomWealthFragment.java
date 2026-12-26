package com.benben.room.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.benben.basecommon.adapter.TabFragmentPagerAdapter;
import com.benben.mvp.BaseMVPFragment;
import com.benben.room.R;
import com.benben.room.databinding.FragmentRoomWealthBinding;

import net.lucode.hackware.magicindicator.ViewPagerHelper;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView;

import java.util.ArrayList;

/**
 * 语聊房-财富榜
 */
public class RoomWealthFragment extends BaseMVPFragment<FragmentRoomWealthBinding> {
    private String[] titles = new String[]{"日榜", "周榜", "月榜", "总榜"};

    public static RoomWealthFragment newInstance(String type) {
        Bundle args = new Bundle();
        args.putString("type", type);
        RoomWealthFragment fragment = new RoomWealthFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_room_wealth;
    }

    @Override
    protected void onInitView() {
        initTab();
        initFragments();
    }

    private void initFragments() {
        Bundle arguments = getArguments();
        String type = "";
        if (arguments != null) {
            type = arguments.getString("type");
        }
        ArrayList<Fragment> fragments = new ArrayList<>();
        RoomWealthChildFragment roomWealthChildFragment = RoomWealthChildFragment.newInstance(type, "1");
        fragments.add(roomWealthChildFragment);
        RoomWealthChildFragment roomWealthChildFragment2 = RoomWealthChildFragment.newInstance(type, "2");
        fragments.add(roomWealthChildFragment2);
        RoomWealthChildFragment roomWealthChildFragment3 = RoomWealthChildFragment.newInstance(type, "3");
        fragments.add(roomWealthChildFragment3);
        RoomWealthChildFragment roomWealthChildFragment4 = RoomWealthChildFragment.newInstance(type, "4");
        fragments.add(roomWealthChildFragment4);
        TabFragmentPagerAdapter viewpagerFragmentAdapter = new TabFragmentPagerAdapter(getChildFragmentManager(), fragments);
        mBinding.viewPager.setAdapter(viewpagerFragmentAdapter);
    }

    @Override
    protected void onEvent() {

    }

    private void initTab() {

        CommonNavigator commonNavigator = new CommonNavigator(getContext());
        commonNavigator.setScrollPivotX(0.65f);
        commonNavigator.setAdjustMode(true);
        commonNavigator.setAdapter(new CommonNavigatorAdapter() {
            @Override
            public int getCount() {
                return titles.length;
            }

            @Override
            public IPagerTitleView getTitleView(Context context, final int index) {
                CommonPagerTitleView simplePagerTitleView = new CommonPagerTitleView(getActivity());
                simplePagerTitleView.setContentView(R.layout.tab_text_values_14);
                // 初始化
                final TextView titleText = simplePagerTitleView.findViewById(R.id.tv_tab);
                titleText.setText(titles[index]);


                simplePagerTitleView.setOnPagerTitleChangeListener(new CommonPagerTitleView.OnPagerTitleChangeListener() {
                    @Override
                    public void onSelected(int index, int totalCount) {
                        titleText.setTextColor(getResources().getColor(R.color.color_063A52));
                        titleText.setBackgroundResource(R.drawable.shape_main_14radius);
                    }

                    @Override
                    public void onDeselected(int index, int totalCount) {
                        titleText.setTextColor(getResources().getColor(R.color.white));
                        titleText.setBackgroundResource(R.drawable.shape_20_white_14radius);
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

        ViewPagerHelper.bind(mBinding.magicindicator, mBinding.viewPager);
    }
}
