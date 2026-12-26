package com.benben.room.pop;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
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
import com.benben.room.databinding.PopProgramListBinding;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ColorUtils;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.BottomPopupView;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.List;

/**
 * 节目单列表
 */
public class ProgramListPop extends BottomPopupView {

    private final String toUserId;
    private com.benben.room.databinding.PopProgramListBinding mBinding;
    private ProgramListAdapter programListAdapter;
    private int type = 2;//1:节目单,2:歌单
    private int pageNum = 1;

    public ProgramListPop(@NonNull Context context, String toUserId) {
        super(context);
        this.toUserId = toUserId;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_program_list;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopProgramListBinding.bind(getPopupImplView());
        mBinding.tv.setText("节目单");
        mBinding.tvCreate.setText("添加节目单");
        mBinding.tvCreate.setOnClickListener(v -> {
            AddProgramPop addProgramPop = new AddProgramPop(getContext(), type, null, (isEdit, name) -> {
                addOriginal(name);
            });
            new XPopup.Builder(getContext()).autoFocusEditText(false).asCustom(addProgramPop).show();
        });
        initAdapter();
        originalList();
    }

    private void initAdapter() {
        List<ProgramTitleItem> titles = new ArrayList<>();
        titles.add(new ProgramTitleItem("才艺", true, 2));
        titles.add(new ProgramTitleItem("歌单", false, 1));
        ProgramTitleAdapter programTitleAdapter = new ProgramTitleAdapter();
        mBinding.rlTitle.setAdapter(programTitleAdapter);
        programTitleAdapter.setOnItemClickListener((adapter, view, position) -> {
            programTitleAdapter.setSelected(position);
            ProgramTitleItem item = programTitleAdapter.getItem(position);
            type = item.getId();
            pageNum = 1;
            originalList();
        });
        programTitleAdapter.setList(titles);
        programListAdapter = new ProgramListAdapter(true, type);
        mBinding.recyclerView.setAdapter(programListAdapter);
        programListAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            RoomSongListBean item = programListAdapter.getItem(position);
            if (view.getId() == R.id.iv_program_delete) {
                removeOriginal(item);
            } else if (view.getId() == R.id.tv_edit_program) {
                AddProgramPop addProgramPop = new AddProgramPop(getContext(), type, item, (isEdit, name) -> {
                    if (isEdit) {
                        editOriginal(name, item.getId());
                    }
                });
                new XPopup.Builder(getContext()).autoFocusEditText(false).asCustom(addProgramPop).show();
            }
        });
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                originalList();
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                originalList();
            }
        });
    }

    private void setProgramCount(String count) {
        SpannableStringBuilder spannableStringBuilder = SpannableStringBuilder.valueOf(count);
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(16, true), 0, count.length(), SpannableStringBuilder.SPAN_INCLUSIVE_EXCLUSIVE);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(ColorUtils.getColor(R.color.white)), 0, count.length(), SpannableStringBuilder.SPAN_INCLUSIVE_EXCLUSIVE);
        spannableStringBuilder.append("/100");
        mBinding.tvProgramCount.setText(spannableStringBuilder);
    }

    /**
     * 节目单
     */
    private void originalList() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("pageNum", pageNum)
                .addParam("pageSize", 10)
                .addParam("type", type)
                .addParam("toUserId", toUserId)
                .setUrl(BaseRequestApi.URL_ORIGINAL_LIST)
                .build().getAsync(new ICallback<ListBean<RoomSongListBean>>() {
                    @Override
                    public void onSuccess(ListBean<RoomSongListBean> response) {
                        List<RoomSongListBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        setProgramCount(response.getTotal() + "");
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

    /**
     * 添加节目单
     */
    private void addOriginal(String name) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("name", name)
                .addParam("type", type)
                .setUrl(BaseRequestApi.URL_ORIGINAL_ADD)
                .build().postAsync(new ICallback<ListBean<RoomSongListBean>>() {
                    @Override
                    public void onSuccess(ListBean<RoomSongListBean> response) {
                        pageNum = 1;
                        originalList();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    /**
     * 添加节目单
     */
    private void editOriginal(String name, String originalId) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("name", name)
                .addParam("originalId", originalId)
                .setUrl(BaseRequestApi.URL_ORIGINAL_EDIT)
                .build().postAsync(new ICallback<ListBean<RoomSongListBean>>() {
                    @Override
                    public void onSuccess(ListBean<RoomSongListBean> response) {
                        for (RoomSongListBean datum : programListAdapter.getData()) {
                            if (datum.getId().equals(originalId)) {
                                int i = programListAdapter.getData().indexOf(datum);
                                datum.setName(name);
                                programListAdapter.notifyItemChanged(i, "update");
                                break;
                            }
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    /**
     * 删除节目单
     */
    private void removeOriginal(RoomSongListBean item) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("id", item.getId())
                .setUrl(BaseRequestApi.URL_ORIGINAL_DELETE)
                .build().postAsync(new ICallback<ListBean<RoomSongListBean>>() {
                    @Override
                    public void onSuccess(ListBean<RoomSongListBean> response) {
                        pageNum = 1;
                        originalList();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }
}
