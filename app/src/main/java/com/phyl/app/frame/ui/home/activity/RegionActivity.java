package com.phyl.app.frame.ui.home.activity;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.phyl.app.R;
import com.phyl.app.databinding.ActivityRegionBinding;
import com.phyl.app.frame.ui.home.fragment.adapter.RegionAdapter;
import com.benben.mvp.BaseMVPActivity;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

public class RegionActivity extends BaseMVPActivity<ActivityRegionBinding> implements OnRefreshLoadMoreListener {


    private RegionAdapter mAdapter;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_region;
    }

    @Override
    protected void onInitView() {
        initAdapter();
        initEditText();
    }

    private void initAdapter() {
        mBinding.srlRefresh.setOnRefreshLoadMoreListener(this);
        mBinding.rvContent.setLayoutManager(new LinearLayoutManager(this));
        mAdapter = new RegionAdapter();
        mBinding.rvContent.setAdapter(mAdapter);
    }

    private void initEditText() {

        mBinding.etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String keyWords = s.toString();
                if (!TextUtils.isEmpty(keyWords)){
                    mBinding.ivClear.setVisibility(View.VISIBLE);
//                    dynamicPresenter.getDynamicList(1,keyWords,"","","");
                }else{
                    mBinding.ivClear.setVisibility(View.GONE);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {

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

    private void setSearch(String searchContent) {
    }

    @Override
    protected void onEvent() {

    }

    @Override
    public void onLoadMore(@NonNull RefreshLayout refreshLayout) {

    }

    @Override
    public void onRefresh(@NonNull RefreshLayout refreshLayout) {

    }
}