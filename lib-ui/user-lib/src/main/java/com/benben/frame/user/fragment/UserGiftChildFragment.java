package com.benben.frame.user.fragment;

import android.os.Bundle;
import android.util.ArrayMap;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.user.R;
import com.benben.frame.user.adapter.UserGiftChildAdapter;
import com.benben.frame.user.bean.MyGiftListBean;
import com.benben.frame.user.databinding.FragmentUserGiftChildBinding;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.noHttp.core.ICallback;
import com.benben.widget.EqualSpacingItemDecoration;
import com.blankj.utilcode.util.ObjectUtils;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 创建日期   2025/3/13 15:49
 * 收到的礼物
 *
 * @author bcai
 * @类说明
 */
public class UserGiftChildFragment extends BaseMVPFragment<FragmentUserGiftChildBinding> {

    private UserGiftChildAdapter mAdapter;
    private int type;
    private int pageNum = 1;//1收到的礼物
    private int priceOptions = 1;//价格排序 -1倒序 1升序
    private int numOptions = 1;//数量排序 -1倒序 1升序
    private int lightType;//0:已点亮，1：未点亮

    private String userId = "";

    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (isVisibleToUser && isResumed()) {
            if (ObjectUtils.isEmpty(userId)) {
                Bundle arguments = getArguments();
                if (arguments != null) {
                    type = arguments.getInt("type");
                    userId = arguments.getString("userId");
                    lightType = arguments.getInt("lightType");
                }
            }
            getDonateList(false);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (getUserVisibleHint()) {
            if (ObjectUtils.isEmpty(userId)) {
                Bundle arguments = getArguments();
                if (arguments != null) {
                    type = arguments.getInt("type");
                    userId = arguments.getString("userId");
                    lightType = arguments.getInt("lightType");
                }
            }
            getDonateList(false);
        }
    }

    public static UserGiftChildFragment newInstance(int type, String userId, int lightType) {
        Bundle args = new Bundle();
        args.putInt("type", type);
        args.putString("userId", userId);
        args.putInt("lightType", lightType);
        UserGiftChildFragment fragment = new UserGiftChildFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_user_gift_child;
    }

    @Override
    protected void onInitView() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            type = arguments.getInt("type");
            userId = arguments.getString("userId");
            lightType = arguments.getInt("lightType");
        }
        initAdapter();
    }

    private void initAdapter() {
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                getDonateList(false);
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                getDonateList(false);
            }
        });
        mBinding.recyclerView.addItemDecoration(new EqualSpacingItemDecoration(5, 16, true));
        mAdapter = new UserGiftChildAdapter(lightType);
        mBinding.recyclerView.setAdapter(mAdapter);
        mBinding.refreshLayout.setEnableLoadMore(false);
        mBinding.refreshLayout.setEnableRefresh(false);
    }

    @Override
    protected void onEvent() {
        mBinding.rlPriceOptions.setOnClickListener(view -> {
            if (priceOptions == -1) {
                priceOptions = 1;
            } else {
                priceOptions = -1;
            }
            if (priceOptions == 1) {
                mBinding.ivPriceOptions.setImageResource(R.mipmap.icon_options_up);
            } else {
                mBinding.ivPriceOptions.setImageResource(R.mipmap.icon_options_down);
            }
            getDonateList(false);
        });
        mBinding.rlNumOptions.setOnClickListener(view -> {
            if (numOptions == -1) {
                numOptions = 1;
            } else {
                numOptions = -1;
            }
            if (numOptions == 1) {
                mBinding.ivNumOptions.setImageResource(R.mipmap.icon_options_up);
            } else {
                mBinding.ivNumOptions.setImageResource(R.mipmap.icon_options_down);
            }
            getDonateList(false);
        });
    }

    private void getDonateList(boolean isShowLoading) {
        Map<String, Object> params = new ArrayMap<>();
        params.put("toUserId", userId);
        String url = "";
        if (lightType == 0) {
            params.put("numSort", numOptions);
            params.put("priceSort", priceOptions);
            url = BaseRequestApi.URL_DONATE_LIST;
        } else {
            url = BaseRequestApi.URL_DONATE_LIST_NO;
        }
        mPresenter.addGet2(url, params, new ICallback<List<MyGiftListBean>>(isShowLoading) {
            @Override
            public void onSuccess(List<MyGiftListBean> rows) {
                if (rows == null) {
                    rows = new ArrayList<>();
                }
                mAdapter.setList(rows,lightType);
                mBinding.noData.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    /**
     * 切换类型
     *
     * @param lightType
     */
    public void setLightType(int lightType) {
        this.lightType = lightType;
        mBinding.rlPriceOptions.setVisibility(lightType == 0 ? View.VISIBLE : View.GONE);
        mBinding.rlNumOptions.setVisibility(lightType == 0 ? View.VISIBLE : View.GONE);
        getDonateList(true);
    }
}
