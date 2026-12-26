package com.phyl.app.frame.ui.message;

import static com.benben.frame.base.RoutePathCommon.ACTIVITY_SHARE_NEW_ACTIVITY;

import android.graphics.Typeface;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.TextView;

import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.ViewPager;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.adapter.MainViewPagerAdapter;
import com.phyl.app.frame.ui.home.fragment.SearchRoomFragment;
import com.phyl.app.R;
import com.phyl.app.databinding.ActivitySearchBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.mvp.BaseMVPFragment;
import com.blankj.utilcode.util.ObjectUtils;
import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;

/**
 * 搜索
 */
@Route(path = ACTIVITY_SHARE_NEW_ACTIVITY)
public class SearchActivity extends BaseMVPActivity<ActivitySearchBinding> {

    private ArrayList<BaseMVPFragment> objects;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_search;
    }

    @Override
    protected void onInitView() {
        initEditText();
        initFragment();
    }

    private void initFragment() {
        objects = new ArrayList<>();
        String[] homeTabTitle = getResources().getStringArray(R.array.search_title);
        for (int i = 0; i < homeTabTitle.length; i++) {
            TabLayout.Tab tab = mBinding.tabLayout.newTab().setCustomView(getTabView(homeTabTitle[i], i == 0));
            mBinding.tabLayout.addTab(tab);
            SearchRoomFragment searchRoomFragment = SearchRoomFragment.newInstance(i + 1);
            objects.add(searchRoomFragment);
        }
        MainViewPagerAdapter mainViewPagerAdapter = new MainViewPagerAdapter(getSupportFragmentManager(), objects);
        mBinding.viewPager.setAdapter(mainViewPagerAdapter);
        mBinding.viewPager.setOffscreenPageLimit(homeTabTitle.length);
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

    }

    private void initEditText() {
        mBinding.etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                String keyWords = s.toString();
                if (ObjectUtils.isEmpty(keyWords)) {
                    keyWords = "";
                }
                for (BaseMVPFragment object : objects) {
                    if (object instanceof SearchRoomFragment) {
                        SearchRoomFragment searchRoomFragment = (SearchRoomFragment) object;
                        searchRoomFragment.setSearchHint(keyWords);
                    }
                }
            }
        });
        mBinding.etSearch.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if (actionId == EditorInfo.IME_ACTION_SEARCH) {   // 按下完成按钮，这里和上面imeOptions对应
                    String searchContent = mBinding.etSearch.getText().toString();
                    setSearch(searchContent);
                    return false;   //返回true，保留软键盘。false，隐藏软键盘
                }
                return false;
            }
        });
    }

    private View getTabView(String title, boolean isSelect) {
        View inflate = LayoutInflater.from(this).inflate(R.layout.item_home_amuse_tab, null);
        inflate.setSelected(isSelect);
        TextView tvTabName = inflate.findViewById(R.id.tv_title);
        View view = inflate.findViewById(R.id.iv_indicate);
        tvTabName.setTypeface(Typeface.DEFAULT_BOLD);
        tvTabName.setText(title);
        tvTabName.setTextColor(ContextCompat.getColor(this, isSelect ? R.color.white : R.color.color_B9BABB));
        view.setVisibility(isSelect ? View.VISIBLE : View.GONE);
        return inflate;
    }

    private void setSelectTab(int position) {
        for (int i = 0; i < mBinding.tabLayout.getTabCount(); i++) {
            TabLayout.Tab tab = mBinding.tabLayout.getTabAt(i);
            if (tab != null && tab.getCustomView() != null) {
                View inflate = tab.getCustomView();
                TextView tvTabName = inflate.findViewById(R.id.tv_title);
                View view = inflate.findViewById(R.id.iv_indicate);
                tvTabName.setSelected(position == i);
                tvTabName.setTextColor(ContextCompat.getColor(this, position == i ? R.color.white : R.color.color_B9BABB));
                view.setVisibility(position == i ? View.VISIBLE : View.GONE);
            }
        }
    }

    private void setSearch(String searchContent) {
    }

    @Override
    protected void onEvent() {
        mBinding.ivBack.setOnClickListener(v -> {
            finish();
        });
    }
}