package com.phyl.app.frame.ui.home.fragment.adapter;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.adapter.CompanyImageAdapter;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.bean.BannerItemBean;
import com.phyl.app.frame.ui.home.activity.HomeRankActivity;
import com.benben.bean.ChatRoomListBean;
import com.benben.bean.RoomTagBean;
import com.benben.frame.base.WebViewActivity;
import com.benben.widget.EqualSpacingItemDecoration;
import com.benben.widget.pictureshow.BigImageUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.donkingliang.labels.LabelsView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.phyl.app.R;
import com.phyl.app.frame.bean.HomeListBean;
import com.youth.banner.Banner;
import com.youth.banner.indicator.RectangleIndicator;
import com.youth.banner.listener.OnBannerListener;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HomeListAdapter extends BaseMultiItemQuickAdapter<HomeListBean, BaseViewHolder> {
    public static final int TYPE_BANNER = 0;
    public static final int TYPE_TITLE = 1;
    public static final int TYPE_HOT_LIST = 2;
    public static final int TYPE_ROOM_LIST = 4;
    public static final int TYPE_BANNER_2 = 5;
    public static final int TYPE_ROOM_TYPE = 6;
    /** 排行榜轮播项的 skipType（后台「跳转类型」第 6 项）*/
    public static final int RANKING_SKIP_TYPE = 6;
    private final LifecycleOwner lifecycleOwner;
    private final Activity activity;

    public HomeListAdapter(LifecycleOwner lifecycleOwner, Activity activity) {
        addItemType(TYPE_BANNER, R.layout.item_home_banner);
        addItemType(TYPE_TITLE, R.layout.item_home_title);
        addItemType(TYPE_HOT_LIST, R.layout.item_home_list);
        addItemType(TYPE_ROOM_LIST, R.layout.item_home_list);
        addItemType(TYPE_BANNER_2, R.layout.item_home_banner_2);
        addItemType(TYPE_ROOM_TYPE, R.layout.item_home_room_type);
        this.lifecycleOwner = lifecycleOwner;
        this.activity = activity;
    }

    @NonNull
    @Override
    public BaseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == TYPE_BANNER) {
            View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_home_banner, parent, false);
            return new BannerViewHolder(inflate);
        } else if (viewType == TYPE_TITLE) {
            View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_home_title, parent, false);
            return new HomeTitleViewHolder(inflate);
        } else if (viewType == TYPE_HOT_LIST) {
            View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_home_list, parent, false);
            return new HomeHotViewHolder(inflate);
        } else if (viewType == TYPE_ROOM_LIST) {
            View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_home_list, parent, false);
            return new HomeListViewHolder(inflate);
        } else if (viewType == TYPE_BANNER_2) {
            View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_home_banner_2, parent, false);
            return new Banner2ViewHolder(inflate);
        } else if (viewType == TYPE_ROOM_TYPE) {
            View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_home_room_type, parent, false);
            return new HomeRoomTypeViewHolder(inflate);
        }
        return super.onCreateViewHolder(parent, viewType);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, HomeListBean homeListBean) {
        int itemViewType = getItemViewType(baseViewHolder.getLayoutPosition());
        if (itemViewType == TYPE_BANNER) {
            BannerViewHolder bannerViewHolder = (BannerViewHolder) baseViewHolder;
            List<BannerItemBean> data = homeListBean.getData();
            bannerViewHolder.setBannerData(ObjectUtils.isEmpty(data) ? new ArrayList<>() : data);
        } else if (itemViewType == TYPE_TITLE) {
            HomeTitleViewHolder titleViewHolder = (HomeTitleViewHolder) baseViewHolder;
            titleViewHolder.setData(homeListBean.getTitle());
        } else if (itemViewType == TYPE_HOT_LIST) {
            HomeHotViewHolder homeHotListViewHolder = (HomeHotViewHolder) baseViewHolder;
            homeHotListViewHolder.setData(homeListBean.getData());
        } else if (itemViewType == TYPE_ROOM_LIST) {
            HomeListViewHolder homeRoomViewHolder = (HomeListViewHolder) baseViewHolder;
            List<ChatRoomListBean> data = homeListBean.getData();
            homeRoomViewHolder.setData(data);
        } else if (itemViewType == TYPE_BANNER_2) {
            Banner2ViewHolder banner2ViewHolder = (Banner2ViewHolder) baseViewHolder;
            // data2（运营 banner + 排行榜）优先，为空时回退 data
            List<BannerItemBean> data2 = homeListBean.getData2();
            List<BannerItemBean> data = ObjectUtils.isEmpty(data2) ? homeListBean.getData() : data2;
            banner2ViewHolder.setBannerData(ObjectUtils.isEmpty(data) ? new ArrayList<>() : data, banner2ViewHolder.banner);
        } else if (itemViewType == TYPE_ROOM_TYPE) {
            HomeRoomTypeViewHolder homeRoomTypeViewHolder = (HomeRoomTypeViewHolder) baseViewHolder;
            homeRoomTypeViewHolder.bindData(homeListBean.getData());
        }
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, HomeListBean item, @NonNull List<?> payloads) {
        super.convert(holder, item, payloads);
        int itemViewType = getItemViewType(holder.getLayoutPosition());
        if (payloads.contains("add")) {
            if (itemViewType == TYPE_ROOM_LIST) {
                HomeListViewHolder homeRoomViewHolder = (HomeListViewHolder) holder;
                @SuppressWarnings("unchecked")
                List<ChatRoomListBean> addedData = (List<ChatRoomListBean>) item.getLastAddedData();
                if (addedData != null && !addedData.isEmpty()) {
                    // 真正增量追加，内部 RecyclerView 只做局部插入，避免全量刷新闪烁
                    homeRoomViewHolder.addData(addedData);
                    item.clearLastAddedData();
                }
                // 如果 lastAddedData 已过期（ViewHolder 复用/不可见），不处理。
                // 当 ViewHolder 重新进入屏幕时，完整 convert（无 payload）会重新绑定最新数据。
            }
        } else {
            if (itemViewType == TYPE_BANNER) {
                BannerViewHolder bannerViewHolder = (BannerViewHolder) holder;
                List<BannerItemBean> data = (List<BannerItemBean>) item.getData();
                bannerViewHolder.setBannerData(ObjectUtils.isEmpty(data) ? new ArrayList<>() : data);
            } else if (itemViewType == TYPE_HOT_LIST) {
                HomeHotViewHolder homeListViewHolder = (HomeHotViewHolder) holder;
                homeListViewHolder.setData(item.getData());
            } else if (itemViewType == TYPE_ROOM_LIST) {
                HomeListViewHolder homeListViewHolder = (HomeListViewHolder) holder;
                List<ChatRoomListBean> data = item.getData();
                homeListViewHolder.setData(data);
            } else if (itemViewType == TYPE_BANNER_2) {
                Banner2ViewHolder bannerViewHolder = (Banner2ViewHolder) holder;
                if (payloads.contains("banner_1") || payloads.contains("setData")) {
                    List<BannerItemBean> data = (List<BannerItemBean>) item.getData();
                    bannerViewHolder.setBannerData(ObjectUtils.isEmpty(data) ? new ArrayList<>() : data, bannerViewHolder.banner);
                }
                if (payloads.contains("banner_2")) {
                    List<BannerItemBean> data = (List<BannerItemBean>) item.getData2();
                    bannerViewHolder.setBannerData(ObjectUtils.isEmpty(data) ? new ArrayList<>() : data, bannerViewHolder.banner);
                }
            }
        }

    }

    public <T> void setDataByType(int type, List<T> data) {
        setDataByType(type, data, "setData");
    }

    public <T> void setDataByType(int type, List<T> data, String payload) {
        for (HomeListBean datum : getData()) {
            if (datum.getItemType() == type) {
                if ("banner_2".equals(payload)) {
                    datum.setData2(data);
                } else {
                    datum.setData(data);
                }
                notifyItemChanged(getData().indexOf(datum), payload);
                break;
            }
        }
    }

    private class BannerViewHolder extends BaseViewHolder {

        private final Banner banner;
        private CompanyImageAdapter imageAdapter;

        public BannerViewHolder(@NonNull View itemView) {
            super(itemView);
            banner = itemView.findViewById(R.id.banner);
            initBanner();
        }

        private void setBannerData(List<BannerItemBean> data) {
            if (imageAdapter == null) {
                initBanner();
            }
            if (data == null) {
                data = new ArrayList<>();
            }
            imageAdapter.setDatas(data);
        }

        private void initBanner() {
            banner.setBannerRound(20);
            banner.setVisibility(View.VISIBLE);
            banner.setIndicator(new RectangleIndicator(banner.getContext()));

            imageAdapter = new CompanyImageAdapter(new ArrayList<>(), banner.getContext());

            banner.addBannerLifecycleObserver(lifecycleOwner);
            banner.setAdapter(imageAdapter);
            banner.start();

            imageAdapter.setOnBannerListener((OnBannerListener) (object, position) -> {
                BannerItemBean data = imageAdapter.getData(position);
                int skipType = data.getSkipType();
                switch (skipType) {
                    case 2:
                        Intent intent = new Intent(banner.getContext(), WebViewActivity.class);
                        intent.putExtra("title", "");
                        intent.putExtra("url", data.getContent());
                        banner.getContext().startActivity(intent);
                        break;
                    case 3:
                        Intent intent2 = new Intent(banner.getContext(), WebViewActivity.class);
                        intent2.putExtra("title", "");
                        intent2.putExtra("url", data.getBusiness());
                        banner.getContext().startActivity(intent2);
                        break;
                    case 4:
                        break;
                    case 5:
                        EventBus.getDefault().post(new MessageEvent(MessageEvent.REFRESH_FAMILY));
                        break;
                    default:
                        ArrayList<String> ShowImages = new ArrayList<>();
                        ShowImages.add(data.imageUrl());
                        BigImageUtils.showBigImage(activity, 0, ShowImages);
                }
            });
        }
    }

    private class Banner2ViewHolder extends BaseViewHolder {

        private final Banner banner;
        private CompanyImageAdapter imageAdapter;

        public Banner2ViewHolder(@NonNull View itemView) {
            super(itemView);
            banner = itemView.findViewById(R.id.banner);
            initBanner(banner, true);
        }

        private void setBannerData(List<BannerItemBean> data, Banner target) {
            CompanyImageAdapter adapter = imageAdapter;
            if (adapter == null) {
                initBanner(target, true);
                adapter = imageAdapter;
            }
            if (data == null) {
                data = new ArrayList<>();
            }
            adapter.setDatas(data);
        }

        private void initBanner(Banner target, boolean isMain) {
            target.setBannerRound(20);
            target.setVisibility(View.VISIBLE);
            target.setIndicator(new RectangleIndicator(target.getContext()));

            CompanyImageAdapter adapter = new CompanyImageAdapter(new ArrayList<>(), target.getContext());
            imageAdapter = adapter;

            target.addBannerLifecycleObserver(lifecycleOwner);
            target.setAdapter(adapter);
            target.start();

            adapter.setOnBannerListener((OnBannerListener) (object, position) -> {
                BannerItemBean data = adapter.getData(position);
                int skipType = data.getSkipType();
                switch (skipType) {
                    case 2:
                        Intent intent = new Intent(target.getContext(), WebViewActivity.class);
                        intent.putExtra("title", "");
                        intent.putExtra("url", data.getContent());
                        target.getContext().startActivity(intent);
                        break;
                    case 3:
                        // 支持内嵌 scheme：hzyy://rank 直接跳原生排行榜页
                        if (isRankScheme(data.getBusiness())) {
                            target.getContext().startActivity(
                                    new Intent(target.getContext(), HomeRankActivity.class));
                            break;
                        }
                        Intent intent2 = new Intent(target.getContext(), WebViewActivity.class);
                        intent2.putExtra("title", "");
                        intent2.putExtra("url", data.getBusiness());
                        target.getContext().startActivity(intent2);
                        break;
                    case 4:
                        break;
                    case 5:
                        EventBus.getDefault().post(new MessageEvent(MessageEvent.REFRESH_FAMILY));
                        break;
                    case RANKING_SKIP_TYPE:
                        // 排行榜轮播项：点击进入排行榜
                        target.getContext().startActivity(
                                new Intent(target.getContext(), HomeRankActivity.class));
                        break;
                    default:
                        ArrayList<String> ShowImages = new ArrayList<>();
                        ShowImages.add(data.imageUrl());
                        BigImageUtils.showBigImage(activity, 0, ShowImages);
                }
            });
        }
    }

    public static class HomeTitleViewHolder extends BaseViewHolder {

        private final TextView tvTitle;

        public HomeTitleViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_title);
        }

        public void setData(String title) {
            tvTitle.setText(title);
        }
    }

    public static class HomeHotViewHolder extends BaseViewHolder {

        private final RecyclerView recyclerView;
        private final HomeRoomBigAdapter mAdapter;
        private final TextView tvTitle;

        public HomeHotViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_title);
            recyclerView = itemView.findViewById(R.id.recycler_view);
            recyclerView.setLayoutManager(new LinearLayoutManager(itemView.getContext(), LinearLayoutManager.HORIZONTAL, false));
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() {
                @Override
                public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    outRect.left = SizeUtils.dp2px(15);
                    if (childAdapterPosition == parent.getAdapter().getItemCount() - 1) {
                        outRect.right = SizeUtils.dp2px(15);
                    }
                }
            });
            mAdapter = new HomeRoomBigAdapter();
            recyclerView.setAdapter(mAdapter);
            tvTitle.setText("热门推荐");
            mAdapter.setOnItemClickListener((adapter, view, position) -> {
                ChatRoomListBean item = mAdapter.getItem(position);
                Map<String, String> params = new HashMap<>();
                params.put("directId", item.getId());
                EventBus.getDefault().post(new MessageEvent<>(MessageEvent.GO_ROOM, params));
            });

        }

        public void setData(List<ChatRoomListBean> data) {
            if (data == null) {
                data = new ArrayList<>();
            }
            tvTitle.setVisibility(ObjectUtils.isEmpty(data) ? View.GONE : View.VISIBLE);
            mAdapter.setList(data);
        }
    }

    public static class HomeListViewHolder extends BaseViewHolder {
        private final RecyclerView recyclerView;
        private final View empty;
        private final HomeRoomAdapter mAdapter;


        public HomeListViewHolder(@NonNull View itemView) {
            super(itemView);
            recyclerView = itemView.findViewById(R.id.recycler_view);
            empty = itemView.findViewById(R.id.empty);
            recyclerView.setNestedScrollingEnabled(false);
            recyclerView.setLayoutManager(new GridLayoutManager(itemView.getContext(), 2));
            mAdapter = new HomeRoomAdapter();
            recyclerView.setAdapter(mAdapter);
            recyclerView.addItemDecoration(new EqualSpacingItemDecoration(2, SizeUtils.dp2px(12), false));
            mAdapter.setOnItemClickListener((adapter, view, position) -> {
                ChatRoomListBean item = mAdapter.getItem(position);
                Map<String, String> params = new HashMap<>();
                params.put("directId", item.getId());
                EventBus.getDefault().post(new MessageEvent<>(MessageEvent.GO_ROOM, params));
            });
        }

        public void setData(List<ChatRoomListBean> data) {
            if (data == null) {
                data = new ArrayList<>();
            }
            empty.setVisibility(ObjectUtils.isEmpty(data) ? View.VISIBLE : View.GONE);
            mAdapter.setList(data);
        }

        public void addData(List<ChatRoomListBean> data) {
            if (data == null) {
                data = new ArrayList<>();
            }
            mAdapter.addData(data);
        }
    }

    public class HomeRoomTypeViewHolder extends BaseViewHolder {

        private final LabelsView labelsView;

        public HomeRoomTypeViewHolder(@NonNull View view) {
            super(view);
            labelsView = view.findViewById(R.id.ll_room_type);
        }

        public void bindData(List<RoomTagBean> data) {
            labelsView.setLabels(data, (label, position, data1) -> {
                label.setSelected(data1.isSelected());
                return data1.getTagsTitle();
            });
            labelsView.setOnLabelSelectChangeListener((label, data2, isSelect, position) -> {
                if (isSelect) {
                    if (onBannerClickListener != null) {
                        onBannerClickListener.onSelectRoomType((RoomTagBean) data2);
                    }
                }
            });
        }
    }

    public interface OnBannerClickListener {
        void onBannerClick(int type);

        void onSelectRoomType(RoomTagBean data);
    }

    private OnBannerClickListener onBannerClickListener;

    public void setOnBannerClickListener(OnBannerClickListener onBannerClickListener) {
        this.onBannerClickListener = onBannerClickListener;
    }

    /**
     * 判断跳转链接是否为排行榜内嵌 scheme
     * 支持：hzyy://rank、hzyy://ranking、app://rank、huazhou://rank
     */
    public static boolean isRankScheme(String url) {
        if (url == null) {
            return false;
        }
        String u = url.trim().toLowerCase();
        if (u.isEmpty()) {
            return false;
        }
        int idx = u.indexOf("://");
        if (idx <= 0) {
            return false;
        }
        String scheme = u.substring(0, idx);
        String host = u.substring(idx + 3);
        int slash = host.indexOf('/');
        if (slash >= 0) {
            host = host.substring(0, slash);
        }
        boolean schemeOk = "hzyy".equals(scheme) || "app".equals(scheme) || "huazhou".equals(scheme);
        boolean hostOk = "rank".equals(host) || "ranking".equals(host);
        return schemeOk && hostOk;
    }
}