package com.example.family_lib.activity;

import android.content.Context;
import android.graphics.Typeface;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;

import androidx.viewpager.widget.ViewPager;

import com.benben.adapter.ListBean;
import com.benben.basecommon.recycle.BaseFragmentAdapter;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.widget.customrecyclerview.BaseCustomRecyclerView;
import com.example.family_lib.FamilyPresenter;
import com.example.family_lib.FamilyRequestApi;
import com.example.family_lib.R;
import com.example.family_lib.adapter.FamilyApplyAdapterNew;
import com.example.family_lib.bean.FamilyInfoBean;
import com.example.family_lib.bean.GonghuiShenqingBean;
import com.example.family_lib.databinding.ActivityListFamilyApplyBinding;
import com.example.family_lib.fragment.FamilyApplyExitFragment;
import com.example.family_lib.fragment.FamilyApplyJoinFragment;
import com.example.family_lib.fragment.FamilyDetailsFragment1;
import com.example.family_lib.fragment.FamilyDetailsFragment2;
import com.example.family_lib.fragment.FamilyDetailsFragment3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * 申请列表
 * <p>
 * 创建日期   2022/9/30 18:29
 *
 * @author jiangxiangyang
 * @类说明
 */
public class FamilyApplyNoteActivity extends BaseMVPActivity<ActivityListFamilyApplyBinding> {

    private FamilyApplyAdapterNew mAdapter;
    private String                mFamilyId;
    private FamilyApplyJoinFragment fragment1;
    private FamilyApplyExitFragment fragment2;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_list_family_apply;
    }

    @Override
    protected void onEvent() {

    }

    @Override
    protected void onInitView() {
        setCenterTitle("申请消息");

        mFamilyId = getIntent().getStringExtra("mFamilyId");
        initViewPager();

        mBinding.etContent.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                boolean handled = false;
                if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                    //开始搜索
                    handled = true;

                    /*隐藏软键盘*/
                    InputMethodManager inputMethodManager = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                    if (inputMethodManager.isActive()) {
                        inputMethodManager.hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
                    }
                    String searchContent = v.getText().toString().trim();
                    setSearch(searchContent);
                }
                return handled;
            }
        });
    }

    private void setSearch(String searchContent) {
        if (fragment1 != null){
            fragment1.refreshData(searchContent);
        }

        if (fragment2 != null){
            fragment2.refreshData(searchContent);
        }
    }

    private void initViewPager() {
        fragment1 = FamilyApplyJoinFragment.getInstance(mFamilyId);
        fragment2 = FamilyApplyExitFragment.getInstance(mFamilyId);
        BaseFragmentAdapter mFragmentAdapter = new BaseFragmentAdapter(getSupportFragmentManager());
        mBinding.vpContent.setAdapter(mFragmentAdapter);
        mBinding.vpContent.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
                for (int i = 0; i < mBinding.tab.getTabCount(); i++) {
                    if (position == i) {
                        mBinding.tab.getTitleView(position).setTextSize(16f);
                    } else {
                        mBinding.tab.getTitleView(i).setTextSize(14f);
                    }
                }
            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });

        mFragmentAdapter.add(fragment1);
        mFragmentAdapter.add(fragment2);

        mFragmentAdapter.notifyDataSetChanged();
        mBinding.vpContent.setOffscreenPageLimit(3);
        ArrayList<String> strings = new ArrayList<>();
        strings.add("入会申请");
        strings.add("退会申请");
        String[] stringArray = strings.toArray(new String[0]);
        mBinding.tab.setViewPager(mBinding.vpContent, stringArray);
        mBinding.tab.getTitleView(0).setTextSize(16f);
        mBinding.vpContent.setCurrentItem(0);
    }
}
