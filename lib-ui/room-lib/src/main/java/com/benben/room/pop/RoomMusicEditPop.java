package com.benben.room.pop;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.adapter.ListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.RoomMusicAdapter;
import com.benben.room.bean.RoomMusicListBean;
import com.benben.room.databinding.PopRoomMusicEditBinding;
import com.benben.room.widget.room.RoomDataManager;
import com.benben.utils.AppDialogUtils;
import com.benben.widget.CheckView;
import com.lxj.xpopup.core.BottomPopupView;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.List;

/**
 * 播放列表批量编辑
 */
public class RoomMusicEditPop extends BottomPopupView {

    private com.benben.room.databinding.PopRoomMusicEditBinding mBinding;
    private RoomMusicAdapter roomMusicAdapter;
    private int pageNum = 1;

    public RoomMusicEditPop(@NonNull Context context) {
        super(context);
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_room_music_edit;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopRoomMusicEditBinding.bind(getPopupImplView());
        initAdapter();
        initClick();
        getPlayMusicList();
    }

    private void initClick() {
        //全选
        mBinding.tvMusicAll.setOnClickListener(v -> {
            List<RoomMusicListBean> strings = roomMusicAdapter.setAllSelect();
            mBinding.tvSelectNum.setText(String.format("已选择%s音乐", strings.size()));
            mBinding.tvDelete.setText(String.format("删除（%s）", strings.size()));
        });
        //关闭
        mBinding.tvClose.setOnClickListener(v -> dismiss());
        //删除歌曲
        mBinding.tvDelete.setOnClickListener(v -> {
            List<RoomMusicListBean> selectItem = roomMusicAdapter.getSelectItem();
            AppDialogUtils.showTwoBTDialog("提醒", String.format("确定要删除选中的%s首音乐吗？", selectItem.size()), "再想想", "确定", () -> {
                mBinding.tvSelectNum.setText("已选择0音乐");
                mBinding.tvDelete.setText("删除（0）");
            });
        });
    }

    private void initAdapter() {
        mBinding.tvDelete.measure(0, 0);
        roomMusicAdapter = new RoomMusicAdapter(true);
        mBinding.recyclerView.setAdapter(roomMusicAdapter);
        mBinding.recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() {
            @Override
            public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
                super.getItemOffsets(outRect, view, parent, state);
                if (parent.getChildAdapterPosition(view) == roomMusicAdapter.getData().size() - 1) {
                    outRect.bottom = mBinding.tvDelete.getMeasuredHeight() + 10;
                }
            }
        });
        roomMusicAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            if (view.getId() == R.id.checkbox) {
                CheckView checkbox = (CheckView) roomMusicAdapter.getViewByPosition(position, R.id.checkbox);
                if (checkbox != null) {
                    checkbox.switchover(!checkbox.isCheck());
                    List<RoomMusicListBean> selectItem = roomMusicAdapter.getSelectItem();
                    mBinding.tvSelectNum.setText(String.format("已选择%s音乐", selectItem.size()));
                    mBinding.tvDelete.setText(String.format("删除（%s）", selectItem.size()));
                }
            }
        });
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
            }
        });
    }

    private void getPlayMusicList() {
        ProRequest.get(getActivity())
                .addParam("pageNum", pageNum)
                .addParam("pageSize", 99)
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .setUrl(BaseRequestApi.URL_MUSIC_PLAY_LIST)
                .build().getAsync(new ICallback<ListBean<RoomMusicListBean>>() {
                    @Override
                    public void onSuccess(ListBean<RoomMusicListBean> response) {
                        List<RoomMusicListBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        if (pageNum == 1) {
                            mBinding.noData.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                            roomMusicAdapter.setList(rows);
                        } else {
                            roomMusicAdapter.addData(rows);
                        }
                        if (rows.size() >= 99) {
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
}
