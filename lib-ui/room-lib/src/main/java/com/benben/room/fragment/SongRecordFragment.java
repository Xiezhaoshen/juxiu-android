package com.benben.room.fragment;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.SongRecord2Adapter;
import com.benben.room.bean.SongRecordListBean;
import com.benben.room.databinding.FragmentSongRecordsBinding;
import com.benben.room.widget.room.RoomDataManager;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.List;

/**
 * 已点歌曲
 */
public class SongRecordFragment extends BaseMVPFragment<FragmentSongRecordsBinding> {
    private int pageNum = 1;
    private SongRecord2Adapter songRecordAdapter;

    public static SongRecordFragment newInstance() {
        Bundle args = new Bundle();
        SongRecordFragment fragment = new SongRecordFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_song_records;
    }

    @Override
    protected void onInitView() {
        initAdapter();
        getChooseSongRecordList(true);
    }

    private void initAdapter() {
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                getChooseSongRecordList(false);
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                getChooseSongRecordList(false);
            }
        });
        songRecordAdapter = new SongRecord2Adapter();
        mBinding.recyclerView.setAdapter(songRecordAdapter);
    }

    @Override
    protected void onEvent() {

    }

    /**
     * 已点历史
     */
    private void getChooseSongRecordList(boolean isShowLoading) {
        ProRequest.get(requireActivity())
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .addParam("pageNum", pageNum)
                .addParam("pageSize", 10)
                .setUrl(BaseRequestApi.URL_USER_SONG_LIST_END)
                .build()
                .getAsync(new ICallback<ListBean<SongRecordListBean>>(isShowLoading) {
                    @Override
                    public void onSuccess(ListBean<SongRecordListBean> response) {
                        List<SongRecordListBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        if (pageNum == 1) {
                            mBinding.emptyLayout.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                            songRecordAdapter.setList(rows);
                        } else {
                            songRecordAdapter.addData(rows);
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

                    }
                });

    }

    public void refresh() {
        pageNum = 1;
        getChooseSongRecordList(false);
    }
}
