package com.phyl.app.frame.ui.mine.fragment;

import static com.benben.basecommon.bean.MessageEvent.REFRESH_DRESS;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.SvgaGiftBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.room.utils.DressBubblePreviewHelper;
import com.phyl.app.frame.dialog.DressMyDetailsDialog;
import com.phyl.app.frame.ui.mine.adapter.MyDressEquityAdapter;
import com.phyl.app.frame.ui.mine.bean.MyDressListBean;
import com.phyl.app.R;
import com.phyl.app.databinding.FragmentDressMyBinding;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.noHttp.core.ICallback;
import com.benben.widget.EqualSpacingItemDecoration;
import com.blankj.utilcode.util.ObjectUtils;
import com.lxj.xpopup.XPopup;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshLoadMoreListener;
import com.tencent.qgame.animplayer.util.ScaleType;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MyDressFragment extends BaseMVPFragment<FragmentDressMyBinding> {
    private int type;
    private int dressType = -1;
    private int pageNum = 1;
    private MyDressEquityAdapter mAdapter;

    public static MyDressFragment newInstance(boolean isMine, boolean isShowTips, int type) {
        Bundle args = new Bundle();
        args.putBoolean("isMine", isMine);
        args.putBoolean("isShowTips", isShowTips);
        args.putInt("type", type);
        MyDressFragment fragment = new MyDressFragment();
        fragment.setArguments(args);
        return fragment;
    }

    public static MyDressFragment newInstance(boolean isMine, boolean isShowTips, int type, int dressType) {
        Bundle args = new Bundle();
        args.putBoolean("isMine", isMine);
        args.putBoolean("isShowTips", isShowTips);
        args.putInt("type", type);
        args.putInt("dressType", dressType);
        MyDressFragment fragment = new MyDressFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_dress_my;
    }

    @Override
    protected void onInitView() {
        Bundle arguments = getArguments();
        boolean isMine = false;
        boolean isShowTips = false;
        if (arguments != null) {
            isMine = arguments.getBoolean("isMine");
            isShowTips = getArguments().getBoolean("isShowTips");
            type = getArguments().getInt("type");
            dressType = getArguments().getInt("dressType", -1);
        }
        mBinding.effectView.setScaleType(ScaleType.FIT_CENTER);
        mBinding.recyclerView.addItemDecoration(new EqualSpacingItemDecoration(3, 32, true));
        mAdapter = new MyDressEquityAdapter(isMine, isShowTips);
        mBinding.recyclerView.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            MyDressListBean item = mAdapter.getItem(position);
            mAdapter.setSelect(item);
            setPlayImage(item);
        });
        mAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            if (view.getId() == R.id.iv_dress_tips) {
//                MyDressListBean item = mAdapter.getItem(position);
//                String equitDes = item.getEquitDes();
//                new XPopup.Builder(view.getContext()).asCustom(new TipsDialog(view.getContext(), equitDes,"特权说明")).show();
            } else if (view.getId() == R.id.tv_dress_tips) {
                MyDressListBean item = mAdapter.getItem(position);
                DressMyDetailsDialog dressDetailsDialog = new DressMyDetailsDialog(view.getContext(), item, type, dressType);
                dressDetailsDialog.setOnDressStatusListener(status -> {
                    pageNum = 1;
                    queryOutfitCardByType();
                    EventBus.getDefault().post(new MessageEvent<>(REFRESH_DRESS, type));
                });
                new XPopup.Builder(view.getContext()).asCustom(dressDetailsDialog).show();
            }
        });

        queryOutfitCardByType();
    }

    @Override
    protected void onEvent() {
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                queryOutfitCardByType();
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                queryOutfitCardByType();
            }
        });
    }

    private void queryOutfitCardByType() {
        Map<String, Object> params = new HashMap<>();
        params.put("type", type);
        if (dressType != -1) {
            params.put("dressType", dressType);
        }
        params.put("pageNum", pageNum);
        params.put("pageSize", 10);
        mPresenter.addGet2(BaseRequestApi.URL_USER_KNAPSACK_MY_OUTFIT_CARD, params, new ICallback<ListBean<MyDressListBean>>() {
            @Override
            public void onSuccess(ListBean<MyDressListBean> response) {
                List<MyDressListBean> rows = response.getRows();
                if (rows == null) {
                    rows = new ArrayList<>();
                }
                if (pageNum == 1) {
                    mAdapter.setList(rows);
                    mBinding.noData.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                    if (ObjectUtils.isNotEmpty(rows)) {
                        MyDressListBean myDressListBean = rows.get(0);
                        myDressListBean.setIsSelect(1);
                        setPlayImage(myDressListBean);
                    } else {
                        mBinding.ivCover.setVisibility(View.GONE);
                        mBinding.effectView.setVisibility(View.GONE);
                        mBinding.bubblePreview.clearPreview();
                    }
                } else {
                    mAdapter.addData(rows);
                }
                if (rows.size() >= 10) {
                    mBinding.refreshLayout.setEnableLoadMore(true);
                } else {
                    mBinding.refreshLayout.finishLoadMoreWithNoMoreData();
                }
                mBinding.refreshLayout.finishRefresh();
                mBinding.refreshLayout.finishLoadMore();
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
                mBinding.refreshLayout.finishRefresh();
                mBinding.refreshLayout.finishLoadMore();
            }
        });
    }

    private void setPlayImage(MyDressListBean item) {
        if (item == null) {
            mBinding.ivCover.setVisibility(View.GONE);
            mBinding.effectView.setVisibility(View.GONE);
            mBinding.bubblePreview.clearPreview();
            return;
        }
        // Tab 已指定时严格跟 Tab；仅 dressType=-1（混合列表）时回落 item.dressType
        int previewType = dressType != -1 ? dressType : item.getDressType();
        if (DressBubblePreviewHelper.isChatBubbleDress(previewType)) {
            mBinding.effectView.stopPlayAnim();
            mBinding.ivCover.setVisibility(View.GONE);
            mBinding.effectView.setVisibility(View.GONE);
            mBinding.bubblePreview.setVisibility(View.VISIBLE);
            mBinding.bubblePreview.bind(item.getImage(), item.getImageEffects());
            return;
        }
        mBinding.bubblePreview.clearPreview();
        String imageEffects = item.getImageEffects();
        if (ObjectUtils.isNotEmpty(imageEffects)) {
            mBinding.ivCover.setVisibility(View.GONE);
            mBinding.effectView.setVisibility(View.VISIBLE);
            mBinding.effectView.loadEffect(new SvgaGiftBean(imageEffects, item.getEffectsMd5()));
        } else if (ObjectUtils.isNotEmpty(item.getImage())) {
            mBinding.ivCover.setVisibility(View.VISIBLE);
            mBinding.effectView.setVisibility(View.GONE);
            ImageLoader.loadNetImage(getContext(), item.getImage(), R.mipmap.banner_default, mBinding.ivCover);
        } else {
            mBinding.ivCover.setVisibility(View.GONE);
            mBinding.effectView.setVisibility(View.GONE);
        }
    }
}
