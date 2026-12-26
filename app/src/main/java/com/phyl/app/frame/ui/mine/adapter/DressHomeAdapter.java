package com.phyl.app.frame.ui.mine.adapter;

import android.content.Intent;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.adapter.CompanyImageAdapter;
import com.benben.bean.BannerItemBean;
import com.benben.frame.base.WebViewActivity;
import com.blankj.utilcode.util.SizeUtils;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.phyl.app.R;
import com.phyl.app.frame.bean.DressHomeListBean;
import com.phyl.app.frame.bean.DressHomeMultiBean;
import com.phyl.app.frame.ui.mine.activity.DressCenterActivity;
import com.phyl.app.frame.ui.mine.bean.DressListBean;
import com.youth.banner.Banner;
import com.youth.banner.indicator.RectangleIndicator;
import com.youth.banner.listener.OnBannerListener;

import java.util.ArrayList;
import java.util.List;

public class DressHomeAdapter extends BaseMultiItemQuickAdapter<DressHomeMultiBean, BaseViewHolder> {
    public static final int TYPE_DRESS_CLASS = 0;//分类
    public static final int TYPE_DRESS_CONTENT = 1;//对应列表
    public static final int TYPE_DRESS_BANNER = 2;//banner
    private final LifecycleOwner lifecycleOwner;
    private OnGoodsClickListener onGoodsClickListener;

    public DressHomeAdapter(LifecycleOwner lifecycleOwner, OnGoodsClickListener onGoodsClickListener) {
        addItemType(TYPE_DRESS_CLASS, R.layout.item_dress_calss);
        addItemType(TYPE_DRESS_CONTENT, R.layout.item_dress_list);
        addItemType(TYPE_DRESS_BANNER, R.layout.item_dress_banner);
        this.onGoodsClickListener = onGoodsClickListener;
        this.lifecycleOwner = lifecycleOwner;
    }

    @NonNull
    @Override
    public BaseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater from = LayoutInflater.from(parent.getContext());
        if (viewType == TYPE_DRESS_CLASS) {
            View inflate = from.inflate(R.layout.item_dress_calss, parent, false);
            return new ClassViewHolder(inflate);
        } else if (viewType == TYPE_DRESS_CONTENT) {
            View inflate = from.inflate(R.layout.item_dress_list, parent, false);
            return new ContentViewHolder(inflate);
        } else if (viewType == TYPE_DRESS_BANNER) {
            View inflate = from.inflate(R.layout.item_dress_banner, parent, false);
            return new BannerViewHolder(inflate);
        }
        return super.onCreateViewHolder(parent, viewType);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, DressHomeMultiBean dressHomeListBean) {
        int itemType = dressHomeListBean.getItemType();
        if (itemType == TYPE_DRESS_CLASS) {
            ClassViewHolder holder = (ClassViewHolder) baseViewHolder;
            holder.bindData(dressHomeListBean);
        } else if (itemType == TYPE_DRESS_CONTENT) {
            ContentViewHolder holder = (ContentViewHolder) baseViewHolder;
            holder.bindData(dressHomeListBean);
        }
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, DressHomeMultiBean item, @NonNull List<?> payloads) {
        super.convert(holder, item, payloads);
        if (payloads.contains("setData")) {
            if (holder instanceof BannerViewHolder bannerViewHolder) {
                bannerViewHolder.bindData(item.getBannerList());
            }
        }
    }

    public static class ClassViewHolder extends BaseViewHolder {

        private final RecyclerView recyclerView;
        private final DressClassAdapter dressClassAdapter;

        public ClassViewHolder(@NonNull View view) {
            super(view);
            recyclerView = view.findViewById(R.id.rv_class_list);
            dressClassAdapter = new DressClassAdapter();
            recyclerView.setAdapter(dressClassAdapter);
            dressClassAdapter.setOnItemClickListener((adapter, view1, position) -> {
                DressHomeListBean item = dressClassAdapter.getItem(position);
                String type = item.getType();
                String dressType = item.getDressType();
                String typeName = item.getTypeName();
                DressCenterActivity.start(view1.getContext(), type, dressType, typeName);
            });
        }

        public void bindData(DressHomeMultiBean dressHomeListBean) {
            List<DressHomeListBean> data = dressHomeListBean.getClassList();
            ArrayList<DressHomeListBean> objects = new ArrayList<>();
            for (DressHomeListBean datum : data) {
                if (!"-1".equals(datum.getType())) {
                    objects.add(datum);
                }
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof GridLayoutManager manager) {
                manager.setSpanCount(objects.size());
            }
            dressClassAdapter.setList(objects);
        }
    }

    public class ContentViewHolder extends BaseViewHolder {

        private final TextView tvTitle;
        private final RecyclerView recyclerView;
        private final DressHomeGoodsAdapter dressHomeGoodsAdapter;
        private final LinearLayout llMore;

        public ContentViewHolder(@NonNull View view) {
            super(view);
            llMore = view.findViewById(R.id.ll_more);
            tvTitle = view.findViewById(R.id.tv_title);
            recyclerView = view.findViewById(R.id.rv_dress_list);
            dressHomeGoodsAdapter = new DressHomeGoodsAdapter();
            recyclerView.setAdapter(dressHomeGoodsAdapter);
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() {
                @Override
                public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
                    super.getItemOffsets(outRect, view, parent, state);
                    if (recyclerView.getChildAdapterPosition(view) == 0) {
                        outRect.left = SizeUtils.dp2px(12);
                    } else {
                        outRect.left = SizeUtils.dp2px(8);
                    }
                }
            });
            dressHomeGoodsAdapter.setOnItemClickListener((adapter, view1, position) -> {
                DressListBean item = dressHomeGoodsAdapter.getItem(position);
                if (onGoodsClickListener != null) {
                    onGoodsClickListener.onGoodsClick(item);
                }
            });
        }

        public void bindData(DressHomeMultiBean dressHomeListBean) {
            String typeName = dressHomeListBean.getTypeName();
            tvTitle.setText(typeName);
            String type1 = dressHomeListBean.getType();
            dressHomeGoodsAdapter.setHot("-1".equals(type1));
            dressHomeGoodsAdapter.setList(dressHomeListBean.getGoods());
            llMore.setOnClickListener(view -> {
                String type = dressHomeListBean.getType();
                String dressType = dressHomeListBean.getDressType();
                String typeName1 = dressHomeListBean.getTypeName();
                DressCenterActivity.start(view.getContext(), type, dressType, typeName1);
            });
        }
    }

    public class BannerViewHolder extends BaseViewHolder {

        private final Banner banner;
        private CompanyImageAdapter imageAdapter;

        public BannerViewHolder(@NonNull View view) {
            super(view);
            banner = view.findViewById(R.id.banner);
            initBanner();
        }

        public void bindData(List<BannerItemBean> data) {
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
                    default:
                }
            });
        }
    }

    public void setDataByType(int type, List<BannerItemBean> data) {
        for (DressHomeMultiBean datum : getData()) {
            if (datum.getItemType() == type) {
                datum.setBannerList(data);
                notifyItemChanged(getData().indexOf(datum), "setData");
                break;
            }
        }
    }

    public interface OnGoodsClickListener {
        void onGoodsClick(DressListBean goodsListDTO);
    }
}
