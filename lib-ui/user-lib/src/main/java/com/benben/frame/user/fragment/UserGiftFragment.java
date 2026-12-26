package com.benben.frame.user.fragment;

import android.graphics.Typeface;
import android.view.View;

import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import com.benben.basecommon.recycle.BaseFragmentAdapter;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.user.R;
import com.benben.frame.user.databinding.FragmentUserGiftBinding;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ObjectUtils;
import com.flyco.tablayout.listener.OnTabSelectListener;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 创建日期   2025/3/13 15:25
 *
 * @author bcai
 * @类说明
 */
public class UserGiftFragment extends BaseMVPFragment<FragmentUserGiftBinding> {
    private String userId = "";
    private int lightType = 0;//0已点亮，1未点亮
    private BaseFragmentAdapter baseFragmentAdapter;

    public UserGiftFragment(String userId) {
        this.userId = userId;
    }

    public UserGiftFragment() {
    }

//    @Override
//    public void onResume() {
//        super.onResume();
//        if (baseFragmentAdapter != null) {
//            int current = mBinding.viewPager.getCurrentItem();
//            Fragment item = baseFragmentAdapter.getItem(current);
//            item.onResume();
//        }
//    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_user_gift;
    }

    @Override
    protected void onInitView() {
        String[] mTitle = {"收到礼物", "冠名礼物"};
        List<Fragment> fragments = new ArrayList<>();
        fragments.add(UserGiftChildFragment.newInstance(1, userId, lightType));
        fragments.add(UserGiftTitleFragment.newInstance(2, userId));
        baseFragmentAdapter = new BaseFragmentAdapter(getChildFragmentManager(), fragments, mTitle);
        mBinding.viewPager.setAdapter(baseFragmentAdapter);
        mBinding.tabLayout.setViewPager(mBinding.viewPager);
        mBinding.tabLayout.setCurrentTab(0);
        mBinding.tabLayout.setOnTabSelectListener(new OnTabSelectListener() {
            @Override
            public void onTabSelect(int position) {
                mBinding.viewPager.setCurrentItem(position);
            }

            @Override
            public void onTabReselect(int position) {

            }
        });
        mBinding.viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
                if (position == 0) {
                    mBinding.llGiftLighten.setVisibility(View.VISIBLE);
                } else {
                    mBinding.llGiftLighten.setVisibility(View.GONE);
                }
            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });
        getLightenNum();
    }

    @Override
    protected void onEvent() {
        mBinding.tvGiftLightenOn.setOnClickListener(view -> {
            mBinding.tvGiftLightenOn.setTextColor(getResources().getColor(R.color.white));
            mBinding.tvGiftLightenOff.setTextColor(getResources().getColor(R.color.future_text_secondary));
            mBinding.tvGiftLightenOn.setTypeface(Typeface.DEFAULT_BOLD);

            mBinding.tvGiftLightenOn.setBackgroundResource(R.drawable.shape_main_12radius);
            mBinding.tvGiftLightenOff.setBackgroundResource(0);

            lightType = 0;
            refresh();
        });
        mBinding.tvGiftLightenOff.setOnClickListener(view -> {
            mBinding.tvGiftLightenOn.setTextColor(getResources().getColor(R.color.future_text_secondary));
            mBinding.tvGiftLightenOff.setTextColor(getResources().getColor(R.color.white));

            mBinding.tvGiftLightenOn.setBackgroundResource(0);
            mBinding.tvGiftLightenOff.setBackgroundResource(R.drawable.shape_main_12radius);
            lightType = 1;
            refresh();
        });
    }

    private void refresh() {
        if (baseFragmentAdapter != null) {
            List<Fragment> data = baseFragmentAdapter.getData();
            if (data != null) {
                for (Fragment datum : data) {
                    if (datum instanceof UserGiftChildFragment) {
                        ((UserGiftChildFragment) datum).setLightType(lightType);
                    }
                }
            }
        }
    }

    /**
     * 点亮未点亮数量
     */
    private void getLightenNum() {
        ProRequest.get(getActivity()).setUrl(BaseRequestApi.URL_LIGHTEN_NUM)
                .addParam("toUserId",userId)
                .build().getAsync(new ICallback<Map<String, String>>(false) {
                    @Override
                    public void onSuccess(Map<String, String> response) {
                        if (ObjectUtils.isNotEmpty(response)) {
                            String lightGoodsNum = response.get("lightGoodsNum");
                            String unLightGoodsNum = response.get("unLightGoodsNum");
                            mBinding.tvGiftLightenOn.setText(String.format("已点亮(%s)", lightGoodsNum));
                            mBinding.tvGiftLightenOff.setText(String.format("未点亮(%s)", unLightGoodsNum));
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }
}
