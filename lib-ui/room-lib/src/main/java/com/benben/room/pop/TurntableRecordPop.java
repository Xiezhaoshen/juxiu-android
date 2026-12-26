package com.benben.room.pop;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.adapter.ListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.TurntableRecordListAdapter;
import com.benben.room.bean.TurntableRecordListBean;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.lxj.xpopup.core.BottomPopupView;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.List;

/**
 * 转盘中奖记录
 */
public class TurntableRecordPop extends BottomPopupView {

    private com.benben.room.databinding.PopTurntableRecordListBinding mBinding;
    private int pageNum = 1;
    private int pageSize = 10;
    private TurntableRecordListAdapter mAdapter;
    private OnLoadMoreListener loadMoreListener;

    public TurntableRecordPop(Context context) {
        super(context);
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_turntable_record_list;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = DataBindingUtil.bind(getPopupImplView());
        mBinding.ivClose.setOnClickListener(v -> dismiss());
        initAdapter();
        getTurntableRecord(pageNum);
    }

    private void initAdapter() {
        mBinding.recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() {
            @Override
            public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
                outRect.left = SizeUtils.dp2px(16);
                outRect.right = SizeUtils.dp2px(16);
            }
        });
        mAdapter = new TurntableRecordListAdapter();
        mBinding.recyclerView.setAdapter(mAdapter);
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                getTurntableRecord(pageNum);
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                getTurntableRecord(pageNum);
            }
        });
    }

    public void addData(int pageNum, List<TurntableRecordListBean> data) {
        if (data == null) {
            data = new ArrayList<>();
        }
        if (mAdapter != null) {
            if (pageNum == 1) {
                mBinding.noData.setVisibility(data.isEmpty() ? View.VISIBLE : View.GONE);
                mAdapter.setList(data);
            } else {
                mAdapter.addData(data);
            }
        }
        mBinding.refreshLayout.finishRefresh();
        mBinding.refreshLayout.finishLoadMore();
        if (data.size() >= 10) {
            mBinding.refreshLayout.setEnableLoadMore(true);
        } else {
            mBinding.refreshLayout.finishLoadMoreWithNoMoreData();
        }
    }
    public void getTurntableRecord(int pageNum) {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ROOM_LOTTERY_RECORD_LIST))
                .addParam("pageNum", pageNum)
                .addParam("pageSize", 10)
                .setLoading(true)
                .build().getAsync(new ICallback<ListBean<TurntableRecordListBean>>() {
                    @Override
                    public void onSuccess(ListBean<TurntableRecordListBean> response) {
                        List<TurntableRecordListBean> rows = response.getRows();
                       addData(pageNum, rows);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }
    public void setOnLoadMoreListener(OnLoadMoreListener listener) {
        this.loadMoreListener = listener;
    }

    public interface OnLoadMoreListener {
        void onLoadMore(int pageNum);

        void refresh(int pageNum);
    }
}
