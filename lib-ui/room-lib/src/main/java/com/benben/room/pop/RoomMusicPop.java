package com.benben.room.pop;

import android.content.Context;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.activity.MyMusicActivity;
import com.benben.room.adapter.RoomMusicAdapter;
import com.benben.room.bean.RoomMusicListBean;
import com.benben.room.databinding.PopRoomMusicBinding;
import com.benben.room.widget.room.RoomDataManager;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.BottomPopupView;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.List;

/**
 * 房间音乐弹窗
 */
public class RoomMusicPop extends BottomPopupView {

    private com.benben.room.databinding.PopRoomMusicBinding mBinding;
    private int pageNum = 1;
    private RoomMusicAdapter roomMusicAdapter;

    public RoomMusicPop(@NonNull Context context) {
        super(context);
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_room_music;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopRoomMusicBinding.bind(getPopupImplView());
        mBinding.ivClose.setOnClickListener(v -> dismiss());
        mBinding.ivEditMusic.setOnClickListener(v -> {
            RoomMusicEditPop roomMusicEditPop = new RoomMusicEditPop(getContext());
            new XPopup.Builder(getContext()).enableDrag(false).autoFocusEditText(false).asCustom(roomMusicEditPop).show();
        });
        mBinding.ivAddMusic.setOnClickListener(v -> ActivityUtils.startActivity(MyMusicActivity.class));
        getPlayDetail();
        initAdapter();
        getPlayMusicList();
        RoomDataManager.getInstance().setMusicRefreshListener(() -> {
            RoomMusicListBean musicBean = RoomDataManager.getInstance().getMusicBean();
            if (ObjectUtils.isNotEmpty(musicBean)) {
                ImageLoader.loadNetImage(getContext(), musicBean.getMusicCover(), R.mipmap.ic_music_cover, mBinding.ivPlayCover);
                mBinding.tvMusicName.setText(musicBean.getMusicName());
                mBinding.ivMusicPlay.setSelected(musicBean.getPlayStatus() == 1);
            } else {
                mBinding.tvMusicName.setText("暂无播放歌曲");
                mBinding.ivMusicPlay.setSelected(false);
            }
        });
    }

    private void initAdapter() {
        roomMusicAdapter = new RoomMusicAdapter(false);
        mBinding.recyclerView.setAdapter(roomMusicAdapter);
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                getPlayMusicList();
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                getPlayMusicList();
                getPlayDetail();
            }
        });
        roomMusicAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            if (view.getId() == R.id.tv_delete) {
                RoomMusicListBean item = roomMusicAdapter.getItem(position);
                deleteMusic(item.getId());
            } else {
                RoomMusicListBean item = roomMusicAdapter.getItem(position);
                if (ObjectUtils.isNotEmpty(RoomDataManager.getInstance().getMusicBean()) && item.getId().equals(RoomDataManager.getInstance().getMusicBean().getId())) {
                    RoomMusicListBean musicBean = RoomDataManager.getInstance().getMusicBean();
                    if (musicBean.getPlayStatus() == 1) {
                        stopPlay(2, musicBean.getId());
                    } else {
                        playMusic(musicBean);
                    }
                } else {
                    playMusic(item);
                }
            }
        });
        mBinding.ivPlayCover.setOnClickListener(v -> {
            RoomMusicListBean musicBean = RoomDataManager.getInstance().getMusicBean();
            if (ObjectUtils.isNotEmpty(musicBean)) {
                if (musicBean.getPlayStatus() == 1) {
                    stopPlay(2, musicBean.getId());
                } else {
                    playMusic(musicBean);
                }
            }
        });
        mBinding.ivStop.setOnClickListener(v -> {
            if (ObjectUtils.isNotEmpty(RoomDataManager.getInstance().getMusicBean())) {
                String id = RoomDataManager.getInstance().getMusicBean().getId();
                stopPlay(0, id);
            }
        });
    }

    private void getPlayMusicList() {
        ProRequest.get(getActivity())
                .addParam("pageNum", pageNum)
                .addParam("pageSize", 10)
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .setUrl(BaseRequestApi.URL_MUSIC_PLAY_LIST)
                .build().getAsync(new ICallback<ListBean<RoomMusicListBean>>() {
                    @Override
                    public void onSuccess(ListBean<RoomMusicListBean> response) {
                        List<RoomMusicListBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        int total = response.getTotal();
                        mBinding.tvMusicTotal.setText(String.format("音乐列表 %d", total));
                        if (pageNum == 1) {
                            mBinding.noData.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                            roomMusicAdapter.setList(rows);
                        } else {
                            roomMusicAdapter.addData(rows);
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
     * 删除播放列表
     */
    private void deleteMusic(String ids) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("musicIds", ids)
                .setUrl(BaseRequestApi.URL_ADD_MUSIC_PLAY_DELETE)
                .build().postAsync(new ICallback<ListBean<RoomMusicListBean>>() {
                    @Override
                    public void onSuccess(ListBean<RoomMusicListBean> response) {
                        ToastUtils.showShort("删除成功");
                        pageNum = 1;
                        getPlayMusicList();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    private void playMusic(RoomMusicListBean bean) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("musicId", bean.getId())
                .setUrl(BaseRequestApi.URL_START_PLAY)
                .build()
                .postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        roomMusicAdapter.setPlaying(bean.getId(), 1);
                        ImageLoader.loadNetImage(getContext(), bean.getMusicCover(), R.mipmap.ic_music_cover, mBinding.ivPlayCover);
                        mBinding.tvMusicName.setText(bean.getMusicName());
                        mBinding.ivMusicPlay.setSelected(true);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    private void stopPlay(int isStop, String id) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .addParam("playStatus", isStop)
                .setUrl(BaseRequestApi.URL_STOP_PLAY)
                .build()
                .postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        if (isStop == 2) {
                            mBinding.ivMusicPlay.setSelected(false);
                        } else {
                            mBinding.tvMusicName.setText("暂无播放歌曲");
                            mBinding.ivMusicPlay.setSelected(false);
                        }
                        roomMusicAdapter.setPlaying(id, isStop);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    private void getPlayDetail() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .setUrl(BaseRequestApi.URL_DETAIL_PLAY)
                .build()
                .getAsync(new ICallback<RoomMusicListBean>(false) {
                    @Override
                    public void onSuccess(RoomMusicListBean response) {
                        if (ObjectUtils.isNotEmpty(response)) {
                            ImageLoader.loadNetImage(getContext(), response.getMusicCover(), R.mipmap.ic_music_cover, mBinding.ivPlayCover);
                            mBinding.tvMusicName.setText(response.getMusicName());
                            mBinding.ivMusicPlay.setSelected(response.getPlayStatus() == 1);
                        } else {
                            mBinding.tvMusicName.setText("暂无播放歌曲");
                            mBinding.ivMusicPlay.setSelected(false);
                        }
                        RoomDataManager.getInstance().setMusicBean(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });
    }
}
