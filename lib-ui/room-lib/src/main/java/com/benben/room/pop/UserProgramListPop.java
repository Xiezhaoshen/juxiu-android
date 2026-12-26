package com.benben.room.pop;

import android.content.Context;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.ProgramListAdapter;
import com.benben.room.adapter.ProgramTitleAdapter;
import com.benben.room.adapter.ProgramTitleItem;
import com.benben.room.bean.RoomSongListBean;
import com.benben.room.databinding.PopUserProgramListBinding;
import com.blankj.utilcode.util.ActivityUtils;
import com.lxj.xpopup.core.BottomPopupView;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.List;

/**
 * 用户端查看节目单，音乐单列表
 */
public class UserProgramListPop extends BottomPopupView {

    private final String toUserID;
    private PopUserProgramListBinding mBinding;
    private ProgramListAdapter programListAdapter;
    private int type = 2;//1:节目单,2:歌单
    private int pageNum = 1;

    public UserProgramListPop(@NonNull Context context, String toUserID) {
        super(context);
        this.toUserID=toUserID;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_user_program_list;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopUserProgramListBinding.bind(getPopupImplView());
        mBinding.tv.setText("节目单");
        initAdapter();
        originalList();
    }

    private void initAdapter() {
        List<ProgramTitleItem> titles = new ArrayList<>();
        titles.add(new ProgramTitleItem("才艺", true, 2));
        titles.add(new ProgramTitleItem("歌单", false, 1));
        ProgramTitleAdapter programTitleAdapter = new ProgramTitleAdapter();
        mBinding.recyclerViewTitle.setAdapter(programTitleAdapter);
        programTitleAdapter.setList(titles);
        programTitleAdapter.setOnItemClickListener((adapter, view, position) -> {
            programTitleAdapter.setSelected(position);
            ProgramTitleItem item = programTitleAdapter.getItem(position);
            type = item.getId();
            pageNum = 1;
            originalList();
        });
        programListAdapter = new ProgramListAdapter(false, type);
        mBinding.recyclerView.setAdapter(programListAdapter);
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                originalList();
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                originalList();
            }
        });
    }

    /**
     * 节目单
     */
    private void originalList() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("pageNum", pageNum)
                .addParam("pageSize", 10)
                .addParam("type", type)
                .addParam("toUserId",toUserID)
                .setUrl(BaseRequestApi.URL_ORIGINAL_LIST)
                .build().getAsync(new ICallback<ListBean<RoomSongListBean>>() {
                    @Override
                    public void onSuccess(ListBean<RoomSongListBean> response) {
                        List<RoomSongListBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        if (pageNum == 1) {
                            mBinding.emptyLayout.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                            programListAdapter.setList(rows);
                        } else {
                            programListAdapter.addData(rows);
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
}
