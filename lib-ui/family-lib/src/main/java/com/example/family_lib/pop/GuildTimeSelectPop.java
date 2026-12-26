package com.example.family_lib.pop;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.benben.frame.base.adapter.Viewpager2Adapter;
import com.benben.frame.base.pop.BasePopup;
import com.blankj.utilcode.util.ToastUtils;
import com.example.family_lib.R;
import com.example.family_lib.databinding.PopGuildTimeSelectBinding;
import com.example.family_lib.fragment.GuildTimeCustomFragment;
import com.example.family_lib.fragment.GuildTimeFragment;
import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;
import java.util.List;

public class GuildTimeSelectPop extends BasePopup{

    private PopGuildTimeSelectBinding mBinding;
    private Context mContext;
    private final List<Fragment> mFragmentList = new ArrayList<>();
    private final List<String> mTabList = new ArrayList<>();
    private String mStartTime = "";
    private String mEndTime = "";

    public GuildTimeSelectPop(Context context) {
        super(context);
        mContext = context;

        setPopupGravity(Gravity.BOTTOM);
        setContentView(R.layout.pop_guild_time_select);
    }

    @Override
    public void onViewCreated(@NonNull View contentView) {
        super.onViewCreated(contentView);

        mBinding = DataBindingUtil.bind(getContentView());

        initClick();
        initTab();
    }

    private void initClick() {
        mBinding.tvCancel.setOnClickListener(v -> {
            dismiss();
        });
    }

    public void showPop(SureListener listener) {
        showPopupWindow();

        mBinding.tvSure.setOnClickListener(v -> {
            if (TextUtils.isEmpty(mStartTime)) {
                ToastUtils.showLong("请选择时间");
                return;
            }

            Log.e("chimu时间", "showPop: " + mStartTime + "," + mEndTime);
            listener.sure(mStartTime, mEndTime);
            dismiss();
        });
    }

    private void initTab() {
        mTabList.add("日");
        mTabList.add("周");
        mTabList.add("月");
        mTabList.add("季度");
        mTabList.add("年");
        mTabList.add("自定义");

        for (int i = 0; i < mTabList.size(); i++) {
            View view = getCurrentFocus(R.layout.tab_guild_time, mTabList.get(i));
            mBinding.tabTime.addTab(mBinding.tabTime.newTab().setCustomView(view));

            if (i == mTabList.size() - 1) {
                GuildTimeCustomFragment customFragment = GuildTimeCustomFragment.instance();
                mFragmentList.add(customFragment);

                customFragment.setOnClickListener(new GuildTimeCustomFragment.OnClickListener() {
                    @Override
                    public void onClick(String startTime, String endTime) {
                        mStartTime = startTime;
                        mEndTime = endTime;
                    }
                });
            } else {
                GuildTimeFragment timeFragment = GuildTimeFragment.instance(i);
                mFragmentList.add(timeFragment);

                timeFragment.setOnClickListener(new GuildTimeFragment.OnClickListener() {
                    @Override
                    public void onClick(String startTime, String endTime) {
                        mStartTime = startTime;
                        mEndTime = endTime;
                    }
                });
            }
        }
        mBinding.viewPagerTime.setUserInputEnabled(false);
        mBinding.viewPagerTime.setAdapter(new Viewpager2Adapter((FragmentActivity) mContext, mFragmentList));
        mBinding.tabTime.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                mBinding.viewPagerTime.setCurrentItem(tab.getPosition(), false);
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {

            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {

            }
        });

        mBinding.viewPagerTime.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                super.onPageScrolled(position, positionOffset, positionOffsetPixels);
            }

            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                mBinding.tabTime.getTabAt(position).select();
            }

            @Override
            public void onPageScrollStateChanged(int state) {
                super.onPageScrollStateChanged(state);
            }
        });
    }

    public View getCurrentFocus(int layout, String name) {
        View inflate = LayoutInflater.from(mContext).inflate(layout, null);
        TextView text = inflate.findViewById(R.id.tv_name);
        text.setText(name);
        return inflate;
    }

    public interface SureListener {
        void sure(String startTime, String endTime);
    }
}
