package com.benben.room.fragment;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.RoomRankingAdapter;
import com.benben.room.bean.RoomRankingBean;
import com.benben.room.databinding.FragmentChildListBinding;
import com.benben.room.widget.room.RoomDataManager;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 榜单列表
 */
public class RoomWealthChildFragment extends BaseMVPFragment<FragmentChildListBinding> {

    private String type;
    private String kind;
    private RoomRankingAdapter roomRankingAdapter;

    public static RoomWealthChildFragment newInstance(String type, String number) {
        Bundle args = new Bundle();
        args.putString("kind", number);
        args.putString("type", type);
        RoomWealthChildFragment fragment = new RoomWealthChildFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_child_list;
    }

    @Override
    protected void onInitView() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            type = arguments.getString("type");
            kind = arguments.getString("kind");
        }
        initAdapter();
        rankingList();
    }

    private void initAdapter() {
        roomRankingAdapter = new RoomRankingAdapter(type);
        mBinding.recyclerView.setAdapter(roomRankingAdapter);
        roomRankingAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            RoomRankingBean.RankListDTO item = roomRankingAdapter.getItem(position);
            if (view.getId() == R.id.iv_avatar) {
                Bundle bundle = new Bundle();
                bundle.putString("userId", item.getId());
                routeActivity(RoutePathCommon.ACTIVITY_USER_DETAILS, bundle);
            }
        });
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {

            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                rankingList();
            }
        });
        mBinding.refreshLayout.setEnableLoadMore(false);
    }

    @Override
    protected void onEvent() {

    }

    /**
     * 财富魅力值值排行榜
     */
    private void rankingList() {
        Map<String, Object> params = new HashMap<>();
        params.put("kind", kind);
        params.put("type", type);
        params.put("directId", RoomDataManager.getInstance().getRoomDetails().getId());
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.URL_ROOM_RANKING_LIST)
                .addParams(params)
                .build()
                .getAsync(new ICallback<RoomRankingBean>() {
                    @Override
                    public void onSuccess(RoomRankingBean response) {
                        if (response != null) {
                            List<RoomRankingBean.RankListDTO> rankList = response.getRankList();
                            if (rankList == null) {
                                rankList = new ArrayList<>();
                            }
                            roomRankingAdapter.setList(rankList);
                            mBinding.noData.setVisibility(rankList.isEmpty() ? View.VISIBLE : View.INVISIBLE);
                            mBinding.refreshLayout.finishRefresh();
                            String userAvatar = response.getUserAvatar();
                            String userId = response.getUserId();
                            if (ObjectUtils.isNotEmpty(userId)) {
                                ImageLoader.loadNetImage(mBinding.ivAvatar.getContext(), userAvatar, R.mipmap.ava_default, mBinding.ivAvatar);
                                mBinding.tvNickName.setText(response.getUserName());
                                int rank = response.getRank();
                                mBinding.tvNoRanking.setVisibility(rank == -1 ? View.VISIBLE : View.INVISIBLE);
                                mBinding.tvRanking.setVisibility(rank > 0 ? View.VISIBLE : View.GONE);
                                mBinding.tvRanking.setText(rank + "");
                                mBinding.tvRankingNum.setText(response.getIntegralNum() + ("1".equals(type) ? " 财富值" : " 魅力值"));
                                if (rank > -1) {
                                    mBinding.ivRanking.setVisibility(View.VISIBLE);
                                    switch (rank) {
                                        case 1:
                                            mBinding.ivRanking.setImageResource(R.mipmap.img_ranking_top1);
                                            break;
                                        case 2:
                                            mBinding.ivRanking.setImageResource(R.mipmap.img_ranking_top2);
                                            break;
                                        case 3:
                                            mBinding.ivRanking.setImageResource(R.mipmap.img_ranking_top3);
                                            break;
                                        default:
                                            mBinding.ivRanking.setImageResource(R.mipmap.img_ranking_top_bg);
                                    }
                                } else {
                                    mBinding.ivRanking.setVisibility(View.GONE);
                                }
                            }
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });

    }
}
