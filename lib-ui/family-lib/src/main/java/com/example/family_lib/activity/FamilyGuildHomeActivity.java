package com.example.family_lib.activity;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.InputMethodManager;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.bean.ConfigValueBean;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.base.utils.StringUtils;
import com.benben.mvp.BaseMVPActivity;
import com.example.family_lib.FamilyPresenter;
import com.example.family_lib.R;
import com.example.family_lib.bean.FamilyInfoBean;
import com.example.family_lib.databinding.ActivityFamilyGuildHomeBinding;
import com.example.family_lib.fragment.FamilyCreateGuildFragment;
import com.example.family_lib.fragment.FamilyJoinGuildFragment;

/**
 * 公会主页
 * <p>
 * CoordinatorLayout + AppBarLayout + ViewPager2：
 * banner/我的公会随滑动收起，按钮+搜索栏固定悬浮。
 * ViewPager2 页面为裸 RecyclerView / NestedScrollView，嵌套滑动直达 CoordinatorLayout。
 */
@Route(path = RoutePathCommon.ACTIVITY_FAMILY_GUILD_HOME)
public class FamilyGuildHomeActivity extends BaseMVPActivity<ActivityFamilyGuildHomeBinding> {

    private static final int PAGE_JOIN = 0;
    private static final int PAGE_CREATE = 1;

    private FamilyPresenter mPresenter;
    private String mMyGuildId;

    private FamilyJoinGuildFragment mJoinFragment;
    private FamilyCreateGuildFragment mCreateFragment;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_family_guild_home;
    }

    @Override
    protected void onInitView() {
        setCenterTitle(getString(R.string.family_guild_home_title));
        initViewPager();
        initSearch();
        initMyGuild();
    }

    @Override
    protected void onResume() {
        super.onResume();
        initMyGuild();
    }

    @Override
    protected void onEvent() {
        mBinding.tvTabJoin.setOnClickListener(v -> mBinding.vpGuild.setCurrentItem(PAGE_JOIN));
        mBinding.tvTabCreate.setOnClickListener(v -> mBinding.vpGuild.setCurrentItem(PAGE_CREATE));
        mBinding.ivBanner.setOnClickListener(v -> { /* banner 预留点击 */ });
        mBinding.tvMyGuildDetail.setOnClickListener(v -> {
            if (StringUtils.isEmpty(mMyGuildId)) return;
            mPresenter.getFamilyApply();
        });
    }

    // ========================== ViewPager2 ==========================

    private void initViewPager() {
        mBinding.vpGuild.setAdapter(new GuildPagerAdapter(this));
        mBinding.vpGuild.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                mBinding.tvTabJoin.setSelected(position == PAGE_JOIN);
                mBinding.tvTabCreate.setSelected(position == PAGE_CREATE);
                mBinding.llSearch.setVisibility(position == PAGE_JOIN ? View.VISIBLE : View.GONE);
            }
        });
    }

    private class GuildPagerAdapter extends FragmentStateAdapter {

        public GuildPagerAdapter(@NonNull FragmentActivity fa) {
            super(fa);
        }

        @NonNull
        @Override
        public Fragment createFragment(int position) {
            if (position == PAGE_JOIN) {
                if (mJoinFragment == null) {
                    mJoinFragment = new FamilyJoinGuildFragment();
                }
                return mJoinFragment;
            } else {
                if (mCreateFragment == null) {
                    mCreateFragment = new FamilyCreateGuildFragment();
                }
                return mCreateFragment;
            }
        }

        @Override
        public int getItemCount() {
            return 2;
        }
    }

    // ========================== 搜索 ==========================

    private void initSearch() {
        mBinding.etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                String keyword = mBinding.etSearch.getText().toString().trim();
                if (mJoinFragment != null) {
                    mJoinFragment.search(keyword);
                }
            }
        });
    }

    private void hideKeyboard() {
        InputMethodManager imm = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
        if (imm != null && getCurrentFocus() != null) {
            imm.hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
        }
    }

    // ========================== 我的公会 ==========================

    private void initMyGuild() {
        initPresenter();
        String unionId = AccountManger.getInstance().getUserInfo().getUnionId();
//        if (StringUtils.isEmpty(unionId) || "0".equals(unionId)) {
//            mBinding.llMyGuild.setVisibility(View.GONE);
//        } else {
//            mBinding.llMyGuild.setVisibility(View.VISIBLE);
//        }
        mMyGuildId = unionId;
        mPresenter.getConfigValueRequest("union", "joinImage");
    }

    private void initPresenter() {
        if (mPresenter != null) return;
        mPresenter = new FamilyPresenter(mActivity, new FamilyPresenter.PresenterView() {
            @Override
            public void onFail(String errorMsg) {
            }

            @Override
            public void getFamilyInfoSuccess(FamilyInfoBean response) {
                if (response == null || isFinishing() || isDestroyed()) return;
                mMyGuildId = response.getId();
                mBinding.tvMyGuildName.setText(response.getName());
                ImageLoader.loadNetImage(mActivity, response.getAvatar(), mBinding.ivMyGuildAvatar);
            }

            @Override
            public void getConfigValue(ConfigValueBean response) {
                String configValue = response.getConfigValue();
                ImageLoader.loadNetImage(mActivity, configValue, mBinding.ivBanner);
            }

            @Override
            public void getFamilyApplySuccess(FamilyInfoBean response) {
                if (response == null) {
                    return;
                }
                //状态（0审核中 1审核通过 2审核拒绝）
                if (response.getStatus() == 0 || response.getStatus() == 2) {//审核中
                    openActivity(FamilyResultActivity.class);
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putString("mFamilyId", mMyGuildId);
                    openActivity(FamilyMineActivity.class, bundle);
                }
            }
        });
    }
}
