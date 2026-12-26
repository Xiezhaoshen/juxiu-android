package com.phyl.app.frame.ui.home.fragment;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.adapter.ListBean;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.bean.ChatRoomListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.SizeUtils;
import com.phyl.app.frame.ui.home.fragment.adapter.HomeRoomAdapter;
import com.phyl.app.R;
import com.phyl.app.databinding.FragmentRoomListBinding;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 首页-房间列表
 */
public class RoomListFragment extends BaseMVPFragment<FragmentRoomListBinding> {

    private String directTagsId;
    private String type;
    private int pageNum = 1;
    private HomeRoomAdapter homeRoomAdapter;

    public static RoomListFragment newInstance(String type, String id) {
        Bundle args = new Bundle();
        args.putString("directTagsId", id);
        args.putString("type", type);
        RoomListFragment fragment = new RoomListFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (isVisibleToUser && isResumed()) {
            pageNum = 1;
            getChatRoomList(true);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (getUserVisibleHint()) {
            pageNum = 1;
            getChatRoomList(true);
        }
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_room_list;
    }

    @Override
    protected void onInitView() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            directTagsId = arguments.getString("directTagsId", "");
            type = arguments.getString("type", "");
        }
        initRecyclerView();
    }

    private void initRecyclerView() {
        mBinding.recyclerView.setNestedScrollingEnabled(true);
        mBinding.recyclerView.setLayoutManager(new LinearLayoutManager(getContext()) {
            @Override
            public boolean canScrollVertically() {
                return true;
            }
        });
        mBinding.recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() {
            @Override
            public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                if (childAdapterPosition == 0) {
                    outRect.top = SizeUtils.dp2px(15);
                } else {
                    outRect.top = SizeUtils.dp2px(10);
                }
                outRect.left = SizeUtils.dp2px(15);
                outRect.right = SizeUtils.dp2px(15);
            }
        });

        homeRoomAdapter = new HomeRoomAdapter();
        mBinding.recyclerView.setAdapter(homeRoomAdapter);
        homeRoomAdapter.setOnItemClickListener((adapter, view, position) -> {
            ChatRoomListBean item = homeRoomAdapter.getItem(position);
            Map<String, String> params = new HashMap<>();
            params.put("directId", item.getId());
            EventBus.getDefault().post(new MessageEvent<>(MessageEvent.GO_ROOM, params));
        });
    }

    @Override
    protected void onEvent() {

    }

    /**
     * 根据标签id获取房间列表
     *
     * @param isShowLoading
     */
    private void getChatRoomList(boolean isShowLoading) {
        Map<String, Object> params = new HashMap<>();
        params.put("pageNum", pageNum);
        params.put("pageSize", 10);
        if ("-1".equals(directTagsId) || "-2".equals(directTagsId)) {
            params.put("type", "-1".equals(directTagsId) ? "1" : "2");
        } else {
            params.put("1".equals(type) ? "directTypeId" : "directTagsId", directTagsId);
        }
        ProRequest.get(getActivity())
                .addParams(params)
                .setUrl(BaseRequestApi.URL_CHAT_LIST)
                .build()
                .postAsync(new ICallback<ListBean<ChatRoomListBean>>(isShowLoading) {
                    @Override
                    public void onSuccess(ListBean<ChatRoomListBean> response) {
                        List<ChatRoomListBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        if (pageNum == 1) {
                            mBinding.empty.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                            homeRoomAdapter.setNewInstance(rows);
                        } else {
                            homeRoomAdapter.addData(rows);
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    public void refresh() {
        pageNum = 1;
        getChatRoomList(false);
    }

    public void loadMore() {
        pageNum++;
        getChatRoomList(false);
    }
}
