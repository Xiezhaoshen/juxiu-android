package com.phyl.app.frame.ui.home.fragment;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.adapter.ListBean;
import com.benben.bean.BannerItemBean;
import com.benben.bean.ChatRoomListBean;
import com.benben.bean.RoomTagBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ActivityUtils;
import com.phyl.app.R;
import com.phyl.app.databinding.FragmentHomeListBinding;
import com.phyl.app.frame.bean.HomeListBean;
import com.phyl.app.frame.ui.home.activity.HomeRankActivity;
import com.phyl.app.frame.ui.home.fragment.adapter.HomeListAdapter;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HomeListFragment extends BaseMVPFragment<FragmentHomeListBinding> {

    private static final int ROOM_PAGE_SIZE = 10;

    /** 推荐（大）place=1 与 推荐（小）place=6 合并后的轮播数据 */
    private final List<BannerItemBean> bannerMergedList = new ArrayList<>();
    /** place=1「推荐（大）」最新一次返回 */
    private List<BannerItemBean> bannerPlaceOne;
    /** place=6「推荐（小）」最新一次返回 */
    private List<BannerItemBean> bannerPlaceSix;

    private HomeListAdapter mAdapter;
    private String directTagsId;
    private int pageNum = 1;
    private String directTypeId = "2";
    private boolean isLoadingRoomList;
    private boolean hasMoreRooms = true;
    private int roomRequestVersion;
    /**
     * 本次请求的 page=1 是"到底后循环回到第一页"，需要追加到列表末尾而不是替换整个列表。
     */
    private boolean loopBackToFirstPage;
    /** 循环回收是否已停用（服务端连续返回空页时，避免空请求死循环） */
    private boolean loopDisabled;
    /** 无限滚动时列表保留的最大条数，超出后裁掉最早的数据，避免内存持续增长 */
    private static final int MAX_LOOP_ITEMS = 300;
    /**
     * 本轮循环一共有多少页。
     * 0 表示还没探明。探明后，即使第一页不满一屏，也会按 1→2→…→N→1 的顺序循环，
     * 不会退化成"一直加载第一页"。
     */
    private int cycleTotalPages;

    public static HomeListFragment newInstance(String type, String id) {
        Bundle args = new Bundle();
        args.putString("directTagsId", id);
        args.putString("type", type);
        HomeListFragment fragment = new HomeListFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onResume() {
        super.onResume();
        pageNum = 1;
        hasMoreRooms = true;
        isLoadingRoomList = false;
        loopBackToFirstPage = false;
        loopDisabled = false;
        cycleTotalPages = 0;
        getBannerData();
        getBanner2Data();
//        getHotRoomList(false, 1, 10);
        getRoomList(false, pageNum, ROOM_PAGE_SIZE);
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_home_list;
    }

    @Override
    protected void onInitView() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            directTagsId = arguments.getString("directTagsId");
        }
        mAdapter = new HomeListAdapter(getViewLifecycleOwner(), getActivity());
        mBinding.recyclerView.setAdapter(mAdapter);
        List<HomeListBean> homeListBeans = new ArrayList<>();
        //-1：推荐房间,-2:关注
        //所有标签统一用「关注/推荐」那套大轮播，派对/聊天/颜值/跳舞不再用另一套窄 banner
        HomeListBean<List<BannerItemBean>> banner = new HomeListBean<>(HomeListAdapter.TYPE_BANNER_2);
        homeListBeans.add(banner);
        if ("-3".equals(directTagsId)) {
            HomeListBean<RoomTagBean> roomTypeBanner = new HomeListBean<>(HomeListAdapter.TYPE_ROOM_TYPE);
            RoomTagBean roomTagBean = new RoomTagBean();
            roomTagBean.setTagsTitle("音频");
            roomTagBean.setId("2");
            roomTagBean.setType("2");
            roomTagBean.setSelected(true);
            RoomTagBean roomTagBean1 = new RoomTagBean();
            roomTagBean1.setTagsTitle("小窝");
            roomTagBean1.setId("3");
            roomTagBean1.setType("3");
            RoomTagBean roomTagBean2 = new RoomTagBean();
            roomTagBean2.setTagsTitle("KTV");
            roomTagBean2.setId("4");
            roomTagBean2.setType("4");
            List<RoomTagBean> list = new ArrayList<>();
            list.add(roomTagBean);
            list.add(roomTagBean1);
            list.add(roomTagBean2);
            roomTypeBanner.setData(list);
            homeListBeans.add(roomTypeBanner);
        }
//        HomeListBean<List<ChatRoomListBean>> hot = new HomeListBean<>(HomeListAdapter.TYPE_HOT_LIST);
//        homeListBeans.add(hot);
        HomeListBean<List<ChatRoomListBean>> room = new HomeListBean<>(HomeListAdapter.TYPE_ROOM_LIST);
        homeListBeans.add(room);
        mAdapter.setList(homeListBeans);
        mAdapter.setOnBannerClickListener(new HomeListAdapter.OnBannerClickListener() {

            @Override
            public void onBannerClick(int type) {
                if (type == 2) {
                    openActivity(HomeRankActivity.class);
                }
            }

            @Override
            public void onSelectRoomType(RoomTagBean data) {
                directTypeId = data.getId();
                getRoomList(false, 1, 10);
            }
        });
    }

    @Override
    protected void onEvent() {
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                loadNextRoomPage();
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                hasMoreRooms = true;
                loopBackToFirstPage = false;
                loopDisabled = false;
                cycleTotalPages = 0;
                getBannerData();
                getBanner2Data();
                getHotRoomList(false, 1, 10);
                getRoomList(true, pageNum, ROOM_PAGE_SIZE);
            }
        });
        mBinding.recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                if (!recyclerView.canScrollVertically(1)) {
                    loadNextRoomPage();
                }
            }
        });
    }

    private void loadNextRoomPage() {
        if (isLoadingRoomList) {
            return;
        }
        if (loopDisabled) {
            mBinding.refreshLayout.finishLoadMoreWithNoMoreData();
            return;
        }
        int nextPage = pageNum + 1;
        // 本轮页数已知时，到上限才回到第 1 页；否则按服务端是否还有数据判断
        boolean cycleEnd = cycleTotalPages > 0 ? (nextPage > cycleTotalPages) : !hasMoreRooms;
        if (cycleEnd) {
            // 一轮到底：回到第 1 页继续追加，之后是第 2 页、第 3 页……
            // 形成 1→2→…→N→1 的连续无限滚动，而不是一直重复第 1 页。
            loopBackToFirstPage = true;
            getRoomList(false, 1, ROOM_PAGE_SIZE);
            return;
        }
        getRoomList(false, nextPage, ROOM_PAGE_SIZE);
    }

    private void maybeLoadMoreForViewport() {
        mBinding.recyclerView.post(() -> {
            if (isLoadingRoomList || loopDisabled) {
                return;
            }
            if (!mBinding.recyclerView.canScrollVertically(1)) {
                // 首屏没铺满：页数未知前允许继续翻，但一轮探明后不再无限追赶
                if (cycleTotalPages > 0 && pageNum >= cycleTotalPages) {
                    return;
                }
                loadNextRoomPage();
            }
        });
    }

    /**
     * 合并「推荐（大）」place=1 与「推荐（小）」place=6 两个位置的轮播。
     * <p>
     * 背景：后台运营习惯在「推荐（大）」配置轮播，但首页此前只渲染 place=6，
     * 导致在「推荐（大）」里配好的内容根本不会出现在首页。
     * 这里把两个位置的条目合并、按 sort 升序、按 id 去重后统一展示，
     * 运营在任一位置配置都能生效。
     */
    private void applyMergedBanner() {
        List<BannerItemBean> merged = new ArrayList<>();
        java.util.Set<String> seen = new java.util.HashSet<>();
        List<BannerItemBean> one = bannerPlaceOne == null ? new ArrayList<>() : bannerPlaceOne;
        List<BannerItemBean> six = bannerPlaceSix == null ? new ArrayList<>() : bannerPlaceSix;
        for (List<BannerItemBean> src : java.util.Arrays.asList(one, six)) {
            for (BannerItemBean bean : src) {
                if (bean == null) {
                    continue;
                }
                String id = String.valueOf(bean.getId());
                if (seen.contains(id)) {
                    continue;
                }
                seen.add(id);
                merged.add(bean);
            }
        }
        // 按后台排序值升序，同值保持插入顺序（place=1 在前）
        java.util.Collections.sort(merged, (a, b) -> Integer.compare(a.getSort(), b.getSort()));
        bannerMergedList.clear();
        bannerMergedList.addAll(merged);
        mAdapter.setDataByType(HomeListAdapter.TYPE_BANNER_2, new ArrayList<>(bannerMergedList), "setData");
    }

    public void getBannerData() {
        // 所有标签统一取 place=1 的轮播内容，跟关注/推荐保持一致
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.URL_BANNER_LIST)
                .addParam("place", "1")
                .build().getAsync(new ICallback<List<BannerItemBean>>(false) {
                    @Override
                    public void onSuccess(List<BannerItemBean> list) {
                        if (list == null) {
                            list = new ArrayList<>();
                        }
                        if (!list.isEmpty()) {
                            for (BannerItemBean record : list) {
                                String image = record.getImage();
                                record.setType(0);
                                record.setImage(image);
                            }
                        }
                        bannerPlaceOne = list;
                        applyMergedBanner();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    /**
     * 首页大轮播：后台 place=6「推荐（小）」配置的图片
     * 排行榜由后台新增一条轮播项 + 跳转类型选「跳转排行榜」实现，此处不再硬编码
     */
    public void getBanner2Data() {
        // 所有标签都拉一次，保证派对/聊天/颜值/跳舞的轮播与关注/推荐完全一致
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.URL_BANNER_LIST)
                .addParam("place", "6")
                .build().getAsync(new ICallback<List<BannerItemBean>>(false) {
                    @Override
                    public void onSuccess(List<BannerItemBean> list) {
                        if (list == null) {
                            list = new ArrayList<>();
                        }
                        if (!list.isEmpty()) {
                            for (BannerItemBean record : list) {
                                String image = record.getImage();
                                record.setType(0);
                                record.setImage(image);
                            }
                        }
                        bannerPlaceSix = list;
                        applyMergedBanner();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    /**
     * 获取推荐房间列表
     *
     * @param isShowLoading
     */
    private void getHotRoomList(boolean isShowLoading, int pageNum, int pageSize) {
        ProRequest.get(getActivity())
                .addParam("pageNum", pageNum)
                .addParam("pageSize", pageSize)
                .addParam("type", 1)
                .setUrl(BaseRequestApi.URL_CHAT_LIST)
                .build()
                .postAsync(new ICallback<ListBean<ChatRoomListBean>>(isShowLoading) {
                    @Override
                    public void onSuccess(ListBean<ChatRoomListBean> response) {
                        List<ChatRoomListBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        mAdapter.setDataByType(HomeListAdapter.TYPE_HOT_LIST, rows);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    private void getRoomList(boolean isShowLoading, int pageNum, int pageSize) {
        final int requestedPage = pageNum;
        final int requestedPageSize = pageSize;
        final int requestVersion = ++roomRequestVersion;
        // 本次是"追加"还是"替换"：非第一页追加；
        // 第一页只有在下拉刷新/首次进入时替换，循环回首时同样要追加。
        final boolean appendMode = (requestedPage != 1) || loopBackToFirstPage;
        loopBackToFirstPage = false;
        if (requestedPage == 1) {
            hasMoreRooms = true;
        }
        isLoadingRoomList = true;
        Map<String, Object> params = new HashMap<>();
        params.put("pageNum", requestedPage);
        params.put("pageSize", requestedPageSize);
        if ("-1".equals(directTagsId)) {
            params.put("type", 1);
        } else if ("-2".equals(directTagsId)) {
            //关注的房间
            params.put("status", 1);
        } else if ("-3".equals(directTagsId)) {
            params.put("directTypeId", directTypeId);
        } else {
            params.put("directTagsId", directTagsId);
        }
        ProRequest.get(getActivity())
                .addParams(params)
                .setUrl(BaseRequestApi.URL_CHAT_LIST)
                .build()
                .postAsync(new ICallback<ListBean<ChatRoomListBean>>(isShowLoading) {
                    @Override
                    public void onSuccess(ListBean<ChatRoomListBean> response) {
                        if (requestVersion != roomRequestVersion) {
                            return;
                        }
                        isLoadingRoomList = false;
                        List<ChatRoomListBean> rows = response == null ? null : response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        HomeListFragment.this.pageNum = requestedPage;
                        hasMoreRooms = rows.size() >= requestedPageSize;
                        if (!hasMoreRooms && !rows.isEmpty()) {
                            // 本轮到底（当前页不满一屏），记下总页数，供后续循环判断
                            cycleTotalPages = requestedPage;
                        } else if (requestedPage == 1 && !appendMode) {
                            // 新一轮开始，重新探测
                            cycleTotalPages = 0;
                        }
                        if (!appendMode) {
                            // 首次加载 / 下拉刷新：整页替换
                            mAdapter.setDataByType(HomeListAdapter.TYPE_ROOM_LIST, rows);
                        } else if (rows.isEmpty()) {
                            // 循环回到第一页却没有数据：停用循环，避免空页反复请求
                            loopDisabled = true;
                        } else {
                            List<HomeListBean> dataList = mAdapter.getData();
                            for (int i = 0; i < dataList.size(); i++) {
                                HomeListBean datum = dataList.get(i);
                                if (datum.getItemType() == HomeListAdapter.TYPE_ROOM_LIST) {
                                    datum.addAllItem(rows);
                                    List<?> all = datum.getData();
                                    if (all != null && all.size() > MAX_LOOP_ITEMS) {
                                        // 超出上限：裁掉最早的数据并整体重绑
                                        all.subList(0, all.size() - MAX_LOOP_ITEMS).clear();
                                        datum.clearLastAddedData();
                                        mAdapter.notifyItemChanged(i);
                                    } else {
                                        mAdapter.notifyItemChanged(i, "add");
                                    }
                                    break;
                                }
                            }
                        }
                        if (loopDisabled) {
                            mBinding.refreshLayout.finishLoadMoreWithNoMoreData();
                        } else {
                            // 循环模式下永远不显示"没有更多了"
                            mBinding.refreshLayout.finishLoadMore();
                        }
                        mBinding.refreshLayout.finishRefresh();
                        if (!loopDisabled) {
                            maybeLoadMoreForViewport();
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        if (requestVersion != roomRequestVersion) {
                            return;
                        }
                        isLoadingRoomList = false;
                        mBinding.refreshLayout.finishLoadMore();
                        mBinding.refreshLayout.finishRefresh();
                    }
                });
    }
}
