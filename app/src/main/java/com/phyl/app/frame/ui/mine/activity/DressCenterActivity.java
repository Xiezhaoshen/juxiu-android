package com.phyl.app.frame.ui.mine.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.basecommon.adapter.TabFragmentPagerAdapter;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.wallet.activity.RechargeActivity;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.phyl.app.R;
import com.phyl.app.databinding.ActivityCenterListGiftBinding;
import com.phyl.app.frame.ui.mine.fragment.DressEquityFragment;
import com.phyl.app.frame.ui.mine.fragment.DressFragment;

import net.lucode.hackware.magicindicator.ViewPagerHelper;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView;

import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 装扮中心
 */
@Route(path = RoutePathCommon.ACTIVITY_DRESS_CENTER)
public class DressCenterActivity extends BaseMVPActivity<ActivityCenterListGiftBinding> {
    private List<Fragment> fragments = new ArrayList<>();

    public static void start(Context context, String type, String dressType, String typeName) {
        Intent starter = new Intent(context, DressCenterActivity.class);
        starter.putExtra("type", type);
        starter.putExtra("dressType", dressType);
        starter.putExtra("typeName", typeName);
        context.startActivity(starter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        userExtend();
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_center_list_gift;
    }

    @Override
    protected void onInitView() {
        mBinding.bar.setTitleText("装扮商城");
        List<String> title = new ArrayList<>();
        title.add("热门");
        title.add("进场特效");
        title.add("头像框");
        title.add("聊天气泡");
//        title.add("个人主页");
        //类型（1.礼物，2.座驾，3.个性装扮，4.靓号，5.铭牌，6.个人主页）
        fragments.add(DressFragment.newInstance(false, -1));
        fragments.add(DressFragment.newInstance(false, 2));
        fragments.add(DressFragment.newInstance(false, 3, 1));
        fragments.add(DressFragment.newInstance(false, 3, 2));
        fragments.add(DressFragment.newInstance(false, 6));
        initTab(title);
        String extra = getIntent().getStringExtra("typeName");
        int i = 0;
        if (ObjectUtils.isNotEmpty(extra)) {
            i = title.indexOf(extra);
        }
        mBinding.viewPager.setCurrentItem(i);
        mBinding.tvRecharge.setOnClickListener(view -> openActivity(RechargeActivity.class));
    }

    @Override
    protected void onEvent() {
        mBinding.bar.setOnRightClick(() -> openActivity(MyDressActivity.class));
    }

    private void initTab(List<String> titles) {
        CommonNavigator commonNavigator = new CommonNavigator(this);
        commonNavigator.setScrollPivotX(0.65f);
        commonNavigator.setAdjustMode(false);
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
                titleText.setTextSize(SizeUtils.applyDimension(16, TypedValue.COMPLEX_UNIT_PX));
                titleImg.setVisibility(View.GONE);
                titleImg.setImageResource(R.mipmap.ic_search_tab);

                simplePagerTitleView.setOnPagerTitleChangeListener(new CommonPagerTitleView.OnPagerTitleChangeListener() {
                    @Override
                    public void onSelected(int index, int totalCount) {
                        //                        titleText.setTextSize(16);
                        titleText.setTextColor(getResources().getColor(R.color.main_color));
                        titleText.setTypeface(Typeface.DEFAULT_BOLD);
                        titleImg.setVisibility(View.VISIBLE);
                    }

                    @Override
                    public void onDeselected(int index, int totalCount) {
                        //                        titleText.setTextSize(14);
                        titleText.setTypeface(Typeface.DEFAULT);
                        titleText.setTextColor(getResources().getColor(R.color.white_40));
                        titleImg.setVisibility(View.GONE);
                    }

                    @Override
                    public void onLeave(int index, int totalCount, float leavePercent, boolean leftToRight) {
                    }

                    @Override
                    public void onEnter(int index, int totalCount, float enterPercent, boolean leftToRight) {
                    }
                });

                simplePagerTitleView.setOnClickListener(v -> mBinding.viewPager.setCurrentItem(index));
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

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void message(MessageEvent event) {
        if (event.getType() == MessageEvent.REFRESH_DRESS) {
            Integer data = (Integer) event.getData();
            for (Fragment fragment : fragments) {
                if (fragment instanceof DressFragment) {
                    ((DressFragment) fragment).refreshData(data);
                } else if (fragment instanceof DressEquityFragment) {
                    {
                        ((DressEquityFragment) fragment).refreshData(data);
                    }
                }
            }
        }
    }

    @Override
    protected boolean isUseEventBus() {
        return true;
    }

    private void userExtend() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.URL_USER_EXTEND_DETAIL)
                .addParam("toUserId", AccountManger.getInstance().getUserInfo().getUserId())
                .build().getAsync(new ICallback<Map<String, String>>(false) {
                    @Override
                    public void onSuccess(Map<String, String> response) {
                        String integralNum = ObjectUtils.isEmpty(response.get("integralNum")) ? "0" : response.get("integralNum");
                        mBinding.tvGoldCount.setText(integralNum);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }
}
