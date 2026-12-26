package com.benben.room.fragment;

import static android.view.View.VISIBLE;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.bean.RoomSeatBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.ChooseSongListAdapter;
import com.benben.room.bean.UserSongListBean;
import com.benben.room.databinding.FragmentChooseSongBinding;
import com.benben.room.pop.ChooseSongSelectUserPop;
import com.benben.room.widget.room.RoomDataManager;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.XPopup;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.List;

/**
 * 歌单列表
 */
public class ChooseSongFragment extends BaseMVPFragment<FragmentChooseSongBinding> {
    private ChooseSongListAdapter chooseSongListAdapter;
    private OnDismissListener listener;
    private int pageNum = 1;

    public static ChooseSongFragment newInstance() {
        Bundle args = new Bundle();
        ChooseSongFragment fragment = new ChooseSongFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_choose_song;
    }

    @Override
    protected void onInitView() {
        initWheatAdapter();
        getSongList(true);
    }

    private void initWheatAdapter() {
        chooseSongListAdapter = new ChooseSongListAdapter(false);
        mBinding.recyclerView.setAdapter(chooseSongListAdapter);
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                getSongList(false);
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                getSongList(false);
            }
        });
        chooseSongListAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            if (view.getId() == R.id.tv_submit) {
                UserSongListBean item = chooseSongListAdapter.getItem(position);
                ChooseSongSelectUserPop chooseSongSelectUserPop = new ChooseSongSelectUserPop(view.getContext(), item, (pop,data, selectSeat) -> chooseSong(pop,item.getId(), selectSeat));
                new XPopup.Builder(view.getContext()).enableDrag(false).asCustom(chooseSongSelectUserPop).show();
            }
        });
    }

    /**
     * 获取歌单
     *
     */
    private void getSongList(boolean isShowLoading) {
        String id = RoomDataManager.getInstance().getRoomDetails().getId();
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("directId", id)
                .addParam("pageNum", pageNum)
                .addParam("pageSize",10)
                .setUrl(BaseRequestApi.URL_USER_SONG_LIST_ONLINE)
                .build()
                .getAsync(new ICallback<ListBean<UserSongListBean>>(isShowLoading) {
                    @Override
                    public void onSuccess(ListBean<UserSongListBean> response) {
                        if (response == null) {
                            mBinding.emptyLayout.setVisibility(VISIBLE);
                            return;
                        }
                        List<UserSongListBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        if (pageNum == 1) {
                            chooseSongListAdapter.setList(rows);
                            mBinding.emptyLayout.setVisibility(rows.isEmpty() ? VISIBLE : View.GONE);
                        } else {
                            chooseSongListAdapter.addData(rows);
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


    @Override
    protected void onEvent() {
    }

    private void chooseSong(ChooseSongSelectUserPop pop, String originalIds, RoomSeatBean selectItem) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .addParam("originalId", originalIds)
                .addParam("toUserId", selectItem.getUserId())
                .setUrl(BaseRequestApi.URL_USER_SONG_CHOICE)
                .build()
                .postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("点歌成功");
                        pop.dismiss();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    public void refresh() {
        if (chooseSongListAdapter != null) {
            getSongList(false);
        }
    }

    public void setOnDismissListener(OnDismissListener listener) {
        this.listener = listener;
    }

    public interface OnDismissListener {
        void onDismiss();
    }
}
