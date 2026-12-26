package com.benben.room.fragment;

import static com.benben.frame.base.app.BaseRequestApi.URL_USER_SONG_ADD_PRICE;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.SongRecordAdapter;
import com.benben.room.bean.SongRecordListBean;
import com.benben.room.databinding.FragmentSongRecordsBinding;
import com.benben.room.pop.SongAddPricePop;
import com.benben.room.widget.room.RoomDataManager;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.XPopup;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.List;

/**
 * 已点歌曲
 */
public class ChooseSongRecordFragment extends BaseMVPFragment<FragmentSongRecordsBinding> {
    private int pageNum = 1;
    private SongRecordAdapter songRecordAdapter;

    public static ChooseSongRecordFragment newInstance() {
        Bundle args = new Bundle();
        ChooseSongRecordFragment fragment = new ChooseSongRecordFragment();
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
        songRecordAdapter = new SongRecordAdapter();
        mBinding.recyclerView.setAdapter(songRecordAdapter);
        songRecordAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            if (view.getId() == R.id.tv_song_state) {
                SongRecordListBean item = songRecordAdapter.getItem(position);
                String status = item.getStatus();
                if ("2".equals(status)) {
                    //演唱中
                    AppDialogUtils.showTwoBTDialog("提醒", "确认结束演唱吗？", "取消", "确定", () -> {
                        markSongRecord(songRecordAdapter.getItem(position));
                    });
                } else if ("0".equals(status)) {
                    AppDialogUtils.showTwoBTDialog("提醒", "确认开始演唱吗？", "取消", "确定", () -> {
                        startSong(songRecordAdapter.getItem(position));
                    });
                } else {
                    SongAddPricePop songAddPricePop = new SongAddPricePop(view.getContext(), item, (data, count) -> addPrice(data.getId(), count));
                    new XPopup.Builder(view.getContext()).enableDrag(false).asCustom(songAddPricePop).show();
                }
            }
        });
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
                .setUrl(BaseRequestApi.URL_USER_SONG_RECORD_LIST)
                .build()
                .getAsync(new ICallback<ListBean<SongRecordListBean>>(isShowLoading) {
                    @Override
                    public void onSuccess(ListBean<SongRecordListBean> response) {
                        List<SongRecordListBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        if (pageNum == 1) {
                            if (ObjectUtils.isNotEmpty(rows)) {
                                if (!rows.isEmpty()) {
                                    SongRecordListBean songRecordListBean = rows.get(0);
                                    String status = songRecordListBean.getStatus();
                                    if ("1".equals(status)) {
                                        songRecordListBean.setStatus("0");
                                    }
                                    if (rows.size() > 1) {
                                        SongRecordListBean songRecordListBean1 = rows.get(1);
                                        if ("2".equals(status)) {
                                            songRecordListBean1.setStatus("0");
                                        }
                                    }
                                }
                            }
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

    /**
     * 标记已唱
     */
    private void markSongRecord(SongRecordListBean data) {
        ProRequest.get(getActivity())
                .addParam("originalClickId", data.getId())
                .setUrl(BaseRequestApi.URL_USER_SONG_MARK_SOLD)
                .build()
                .postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        pageNum = 1;
                        getChooseSongRecordList(false);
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

    private void startSong(SongRecordListBean data) {
        ProRequest.get(requireActivity())
                .addParam("originalClickId", data.getId())
                .setUrl(BaseRequestApi.URL_USER_SONG_START_SING)
                .build()
                .postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        pageNum = 1;
                        getChooseSongRecordList(false);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }

    private void addPrice(String originalId, String price) {
        ProRequest.get(getActivity())
                .addParam("addDiamondNum", price)
                .addParam("originalClickId", originalId)
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .setUrl(URL_USER_SONG_ADD_PRICE)
                .build()
                .postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("加价成功");
                        pageNum = 1;
                        getChooseSongRecordList(false);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }
}
