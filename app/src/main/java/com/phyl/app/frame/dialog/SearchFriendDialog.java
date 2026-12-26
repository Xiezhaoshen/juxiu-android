package com.phyl.app.frame.dialog;

import android.content.Context;
import android.text.Editable;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.phyl.app.R;
import com.benben.frame.base.app.BaseRequestApi;
import com.phyl.app.databinding.DialogSearchFriendBinding;
import com.phyl.app.frame.ui.mine.CommonUtil;
import com.phyl.app.frame.ui.mine.adapter.SearchFriendAdapter;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.bean.FriendListBean;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.lxj.xpopup.core.BottomPopupView;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 赠送好友
 */
public class SearchFriendDialog extends BottomPopupView {

    private final String goodsId;
    private com.phyl.app.databinding.DialogSearchFriendBinding mBinding;
    private SearchFriendAdapter mAdapter;
    private int pageNum = 1;
    private OnGiveClickListener listener;

    public SearchFriendDialog(@NonNull Context context, String goodsId) {
        super(context);
        this.goodsId = goodsId;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.dialog_search_friend;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = DialogSearchFriendBinding.bind(getPopupImplView());
        mBinding.ivClose.setOnClickListener(v -> dismiss());
        mAdapter = new SearchFriendAdapter();
        mBinding.recyclerView.setAdapter(mAdapter);
        mAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            if (view.getId() == R.id.tv_give_dress) {
                FriendListBean item = mAdapter.getItem(position);
                if (listener != null) {
                    listener.onGiveClick(item, goodsId);
                }
                dismiss();
            }
        });
        mBinding.search.setOnEditorCallBackListener(message -> {
            /*隐藏软键盘*/
            CommonUtil.hideSoftInput(ActivityUtils.getTopActivity());
            pageNum = 1;
            getData(message);
        });
        mBinding.refreshLayout.setEnableRefresh(false);
        mBinding.refreshLayout.setOnLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                String message = "";
                Editable editable = mBinding.search.getEditText().getText();
                if (ObjectUtils.isNotEmpty(editable)) {
                    message = editable.toString();
                }
                getData(message);
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {

            }
        });
        getData("");
    }

    public void getData(String keywords) {
        Map<String, Object> params = new HashMap<>();
        params.put("name", keywords);
        params.put("pageNum", pageNum);
        params.put("pageSize", 10);
        ProRequest.get(ActivityUtils.getTopActivity()).addParams(params).setUrl(BaseRequestApi.URL_USER_MY_FRIEND_LIST).setLoading(false).build().postAsync(new ICallback<ListBean<FriendListBean>>() {
            @Override
            public void onSuccess(ListBean<FriendListBean> response) {
                List<FriendListBean> rows = response.getRows();
                if (rows == null) {
                    rows = new ArrayList<>();
                }
                if (pageNum == 1) {
                    mAdapter.setList(rows);
                } else {
                    mAdapter.addData(rows);
                }
                mBinding.refreshLayout.finishLoadMore();
                if (rows.size() >= 10) {
                    mBinding.refreshLayout.setEnableLoadMore(true);
                } else {
                    mBinding.refreshLayout.finishLoadMoreWithNoMoreData();
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
                mBinding.refreshLayout.finishLoadMore();
            }
        });
    }

    public void setOnGiveClickListener(OnGiveClickListener listener) {
        this.listener = listener;
    }

    public interface OnGiveClickListener {
        void onGiveClick(FriendListBean item, String goodeId);
    }
}
