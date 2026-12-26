package com.benben.room.pop;

import android.content.Context;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.benben.room.R;
import com.benben.room.adapter.RedPacketUserAdapter;
import com.benben.room.bean.RedPacketResultBean;
import com.benben.room.databinding.PopWinningAudienceBinding;
import com.lxj.xpopup.core.CenterPopupView;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.List;

/**
 * 中奖观众
 */
public class WinningAudiencePop extends CenterPopupView {

    private final List<RedPacketResultBean.DirectRedEnvelopeListDTO> data;
    private PopWinningAudienceBinding mBinding;
    private RedPacketUserAdapter mAdapter;
    private int pageNum = 1;
    private OnRefreshLoadMoreDataListener listener;

    public WinningAudiencePop(@NonNull Context context, List<RedPacketResultBean.DirectRedEnvelopeListDTO> data) {
        super(context);
        this.data = data;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_winning_audience;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopWinningAudienceBinding.bind(getPopupImplView());
        initAdapter();
        initClick();
        initData();
    }

    private void initClick() {
        mBinding.ivClose.setOnClickListener(v -> dismiss());
    }

    private void initAdapter() {
        mBinding.srlRefresh.setEnableRefresh(false);
        mBinding.srlRefresh.setEnableLoadMore(false);
        mBinding.rvRecoded.setLayoutManager(new LinearLayoutManager(getContext()));
        mAdapter = new RedPacketUserAdapter();
        mBinding.rvRecoded.setAdapter(mAdapter);
        mBinding.srlRefresh.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                if (listener != null) {
                    pageNum++;
                    listener.onRefresh(pageNum);
                }
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                if (listener != null) {
                    pageNum = 1;
                    listener.onLoadMore(pageNum);
                }
            }
        });
    }

    private void initData() {
        addData(data, data.size());
    }


    public void addData(List<RedPacketResultBean.DirectRedEnvelopeListDTO> data, int total) {
        if (data == null) {
            data = new ArrayList<>();
        }
        mBinding.tvNumber.setText(String.format("共%d人", total));
        if (pageNum == 1) {
            if (data.isEmpty()) {
                mBinding.emptyView.setVisibility(View.VISIBLE);
            } else {
                mBinding.emptyView.setVisibility(View.GONE);
            }
            mAdapter.setList(data);
        } else {
            mAdapter.addData(data);
        }
    }

    public void setOnRefreshLoadMoreDataListener(OnRefreshLoadMoreDataListener listener) {
        this.listener = listener;
    }

    public interface OnRefreshLoadMoreDataListener {
        void onRefresh(int pageNum);

        void onLoadMore(int pageNum);
    }
}
