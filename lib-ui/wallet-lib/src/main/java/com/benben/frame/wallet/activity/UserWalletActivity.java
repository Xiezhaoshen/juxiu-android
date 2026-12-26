package com.benben.frame.wallet.activity;

import android.graphics.Typeface;

import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.databinding.ActivityMyWalletBinding;
import com.benben.frame.wallet.fragment.UserWalletDiamondFragment;
import com.benben.frame.wallet.fragment.UserWalletGoldFragment;
import com.benben.frame.wallet.weight.ZoomOutPageTransformer;
import com.benben.mvp.BaseMVPActivity;
import com.benben.widget.tabandviewpage.ViewpagerFragmentAdapter;

import java.util.ArrayList;
import java.util.List;


/**
 * @Author : mi
 * @Time : On 2021/6/5 17:00
 * @Description : 我的余额/用户
 */
@Route(path = RoutePathCommon.ACTIVITY_USER_WALLET)
public class UserWalletActivity extends BaseMVPActivity<ActivityMyWalletBinding> {
    List<Fragment> fragments;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_my_wallet;
    }

    @Override
    protected void onInitView() {
        fragments = new ArrayList<>();

        UserWalletGoldFragment goldFragment = UserWalletGoldFragment.getInstance();
        fragments.add(goldFragment);
        UserWalletDiamondFragment diamondFragment = UserWalletDiamondFragment.getInstance();
        fragments.add(diamondFragment);
//        UserWalletCoinsFragment coinsFragment = UserWalletCoinsFragment.getInstance();
//        fragments.add(coinsFragment);
        ZoomOutPageTransformer zoomOutPageTransformer = new ZoomOutPageTransformer();
        zoomOutPageTransformer.setType(false, false);
        ViewpagerFragmentAdapter viewpagerFragmentAdapter = new ViewpagerFragmentAdapter(getSupportFragmentManager(), fragments);
        mBinding.viewPager.setAdapter(viewpagerFragmentAdapter);
        mBinding.viewPager.setPageTransformer(true, zoomOutPageTransformer);
        mBinding.viewPager.setPageMargin(20);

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

        if (getIntent().getIntExtra("type", 0) == 2) {
            mBinding.viewPager.setCurrentItem(1);
        }
    }

    private void setSelectTab(int position) {
        switch (position) {
            case 0:
                mBinding.tvGold.setTextColor(getResources().getColor(R.color.main_color));
                mBinding.tvGold.setTextSize(14);
                mBinding.tvGold.setBackgroundResource(R.drawable.shape_stroke_main_8radius);
                mBinding.tvGold.setTypeface(Typeface.DEFAULT_BOLD);

                mBinding.tvDiamond.setTextColor(getResources().getColor(R.color.color_FFFFFF_50));
                mBinding.tvDiamond.setTextSize(14);
                mBinding.tvDiamond.setBackgroundResource(0);
                mBinding.tvDiamond.setTypeface(Typeface.DEFAULT);

                mBinding.tvGoldCoins.setTextColor(getResources().getColor(R.color.color_FFFFFF_50));
                mBinding.tvGoldCoins.setTextSize(14);
                mBinding.tvGoldCoins.setBackgroundResource(0);
                mBinding.tvGoldCoins.setTypeface(Typeface.DEFAULT);
                break;
            case 1:
                mBinding.tvGold.setTextColor(getResources().getColor(R.color.color_FFFFFF_50));
                mBinding.tvGold.setTextSize(14);
                mBinding.tvGold.setTypeface(Typeface.DEFAULT);
                mBinding.tvGold.setBackgroundResource(0);

                mBinding.tvDiamond.setTextColor(getResources().getColor(R.color.main_color));
                mBinding.tvDiamond.setTextSize(14);
                mBinding.tvDiamond.setTypeface(Typeface.DEFAULT_BOLD);
                mBinding.tvDiamond.setBackgroundResource(R.drawable.shape_stroke_main_8radius);

                mBinding.tvGoldCoins.setTextColor(getResources().getColor(R.color.color_FFFFFF_50));
                mBinding.tvGoldCoins.setTextSize(14);
                mBinding.tvGoldCoins.setTypeface(Typeface.DEFAULT);
                mBinding.tvGoldCoins.setBackgroundResource(0);
                break;
//            case 2:
//                mBinding.tvGold.setTextColor(getResources().getColor(R.color.future_text_primary));
//                mBinding.tvGold.setTextSize(14);
//                mBinding.tvDiamond.setTextColor(getResources().getColor(R.color.future_text_primary));
//                mBinding.tvDiamond.setTextSize(14);
//                mBinding.tvGoldCoins.setTextColor(getResources().getColor(R.color.main_color));
//                mBinding.tvGoldCoins.setTextSize(16);
//                break;
        }
    }

    @Override
    protected void onEvent() {
        /*绑定账号*/
//        mBinding.bar.setOnRightClick(() -> routeActivity(RoutePathCommon.ACTIVITY_BINDING_ACC));

        mBinding.tvGold.setOnClickListener(v -> {
            mBinding.viewPager.setCurrentItem(0);
        });
        mBinding.tvDiamond.setOnClickListener(v -> {
            mBinding.viewPager.setCurrentItem(1);
        });
        mBinding.tvGoldCoins.setOnClickListener(v -> {
            mBinding.viewPager.setCurrentItem(2);
        });
    }
}
