package com.phyl.app.frame.ui.mine.activity;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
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
import com.phyl.app.frame.ui.mine.bean.UserNobilityBean;
import com.phyl.app.frame.ui.mine.fragment.UserNobilityFragment;
import com.phyl.app.R;
import com.phyl.app.databinding.ActivityUserNobilityBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;

import net.lucode.hackware.magicindicator.ViewPagerHelper;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView;

import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 创建日期   2025/3/25 20:24
 *
 * @author bcai
 * @类说明
 */
@Route(path = RoutePathCommon.ACTIVITY_USER_NOBILITY)
public class UserNobilityActivity extends BaseMVPActivity<ActivityUserNobilityBinding> {

    private int mCurrentTabIndex = 0;
    private String peerageId;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_user_nobility;
    }

    @Override
    protected void onInitView() {
        mBinding.bar.setTitleText("爵位权益");
        peerageId = AccountManger.getInstance().getUserInfo().getPeerageId();
        getData();
    }

    private void getData() {
        Map<String, Object> params = new HashMap<>();
        mPresenter.addGet2(BaseRequestApi.URL_NOBILITY_LEVEL, params, new ICallback<List<UserNobilityBean>>() {
            @Override
            public void onSuccess(List<UserNobilityBean> response) {
//                setData(response);
                List<Fragment> fragments = new ArrayList<>();
                List<String> titles = new ArrayList<>();
                for (int i = 0; i < response.size(); i++) {
                    UserNobilityBean userNobilityBean = response.get(i);
                    fragments.add(UserNobilityFragment.newInstance(userNobilityBean));
                    titles.add(userNobilityBean.getName());

                    if (!TextUtils.isEmpty(peerageId) && peerageId.equals(userNobilityBean.getId())) {
                        mCurrentTabIndex = i;
                    }
                }
                initTab(titles, fragments);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    private void initTab(List<String> titles, List<Fragment> fragments) {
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
                titleImg.setImageResource(R.drawable.shape_user_nobility_tab);

                simplePagerTitleView.setOnPagerTitleChangeListener(new CommonPagerTitleView.OnPagerTitleChangeListener() {
                    @Override
                    public void onSelected(int index, int totalCount) {
                        titleText.setTextColor(getResources().getColor(R.color.color_F9D2CD));
                        titleImg.setVisibility(View.VISIBLE);
                    }

                    @Override
                    public void onDeselected(int index, int totalCount) {
                        titleText.setTextColor(getResources().getColor(R.color.color_968292));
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

        mBinding.viewPager.setCurrentItem(mCurrentTabIndex);
    }

    @Override
    protected void onEvent() {

    }

    @Override
    protected boolean isUseEventBus() {
        return true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void message(MessageEvent event) {
        if (event.getType() == MessageEvent.PAY_SUCCESS || event.getType() == MessageEvent.PAY_SEX_SUCCESS) {
            String peerageId = (String) event.getData();
            Log.e("ywh", "peerageId-----" + peerageId);
            if (TextUtils.isEmpty(peerageId)) {
                return;
            }
            ToastUtils.showShort("购买成功");
            this.peerageId = peerageId;
            getData();
        }
    }
}
