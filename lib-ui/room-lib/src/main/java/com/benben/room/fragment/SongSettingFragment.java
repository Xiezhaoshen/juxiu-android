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
import com.benben.room.adapter.ChooseSongListAdapter;
import com.benben.room.bean.UserSongListBean;
import com.benben.room.databinding.FragmentSongSettingBinding;
import com.benben.room.pop.SongInfoPop;
import com.benben.room.widget.room.RoomDataManager;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.XPopup;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 已点歌曲
 */
public class SongSettingFragment extends BaseMVPFragment<FragmentSongSettingBinding> {
    private int pageNum = 1;
    private ChooseSongListAdapter songRecordAdapter;

    public static SongSettingFragment newInstance() {
        Bundle args = new Bundle();
        SongSettingFragment fragment = new SongSettingFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_song_setting;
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
        songRecordAdapter = new ChooseSongListAdapter(true);
        mBinding.recyclerView.setAdapter(songRecordAdapter);
        songRecordAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            UserSongListBean item = songRecordAdapter.getItem(position);
            String id = item.getId();
            if (view.getId() == R.id.tv_submit) {
                SongInfoPop songInfoPop = new SongInfoPop(view.getContext(), item, (pop, data, name, price) -> addSong(name, price, pop, data));
                new XPopup.Builder(view.getContext()).enableDrag(false).autoFocusEditText(false).asCustom(songInfoPop).show();
            } else if (view.getId() == R.id.ll_edit) {
                AppDialogUtils.showTwoBTDialog("提醒", "确认删除该歌曲？", "取消", "确认", () -> deleteSong(id));
            }
        });
    }

    @Override
    protected void onEvent() {
        mBinding.tvSubmit.setOnClickListener(view -> {
            SongInfoPop songInfoPop = new SongInfoPop(view.getContext(), null, (pop, data, name, price) -> addSong(name, price, pop, null));
            new XPopup.Builder(view.getContext()).enableDrag(false).autoFocusEditText(false).asCustom(songInfoPop).show();
        });
    }

    /**
     * 歌单列表
     */
    private void getChooseSongRecordList(boolean isShowLoading) {
        ProRequest.get(requireActivity())
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .addParam("pageNum", pageNum)
                .addParam("pageSize", 10)
                .setUrl(BaseRequestApi.URL_USER_SONG_LIST_ONLINE)
                .build()
                .getAsync(new ICallback<ListBean<UserSongListBean>>(isShowLoading) {
                    @Override
                    public void onSuccess(ListBean<UserSongListBean> response) {
                        List<UserSongListBean> rows = response.getRows();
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

    private void addSong(String name, String price, SongInfoPop pop, UserSongListBean data) {
        Map<String, Object> params = new HashMap<>();
        params.put("directId", RoomDataManager.getInstance().getRoomDetails().getId());
        params.put("name", name);
        params.put("price", price);
        if (data != null) {
            String id = data.getId();
            params.put("id", id);
        }
        ProRequest.get(getActivity())
                .addParams(params)
                .setUrl(data == null ? BaseRequestApi.URL_USER_SONG_ADD : BaseRequestApi.URL_USER_SONG_UPDATE)
                .build()
                .postAsync(new ICallback<Object>(true) {
                    @Override
                    public void onSuccess(Object response) {
                        refresh();
                        if (pop != null) {
                            pop.dismiss();
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    private void deleteSong(String songId) {
        ProRequest.get(requireActivity())
                .addParam("id", songId)
                .setUrl(BaseRequestApi.URL_USER_SONG_DELETE)
                .build()
                .postAsync(new ICallback<Object>(true) {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("删除成功");
                        refresh();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }
}
