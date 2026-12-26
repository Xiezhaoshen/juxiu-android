package com.phyl.app.frame.ui.mine.adapter;

import android.view.View;

import androidx.annotation.NonNull;

import com.allen.library.helper.ShapeBuilder;
import com.allen.library.shape.ShapeTextView;
import com.benben.basecommon.imageload.ImageLoader;
import com.blankj.utilcode.util.ColorUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.phyl.app.R;
import com.phyl.app.frame.ui.mine.bean.MyDressListBean;

import java.util.List;

public class MyDressEquityAdapter extends BaseQuickAdapter<MyDressListBean, BaseViewHolder> {
    private final boolean isShowTips;

    public MyDressEquityAdapter(boolean isMine, boolean isShowTips) {
        super(isMine ? R.layout.item_my_dress : R.layout.item_my_dress_equity);
        this.isShowTips = isShowTips;
        if (isShowTips) {
            addChildClickViewIds(R.id.iv_dress_tips, R.id.tv_dress_tips);
        } else {
            addChildClickViewIds(R.id.tv_dress_tips);
        }
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, MyDressListBean data) {
        if (isShowTips) {
            viewHolder.getView(R.id.iv_dress_tips).setVisibility(View.VISIBLE);
        }
        viewHolder.getView(R.id.ll_content).setSelected(data.getIsSelect() == 1);
        ShapeTextView view = viewHolder.getView(R.id.tv_dress_tips);
        ShapeBuilder shapeBuilder = view.getShapeBuilder();
        if (data.getIsWear() == 1) {
            view.setText("装扮中");
            shapeBuilder.setShapeSolidColor(ColorUtils.getColor(R.color.main_color_10));
            shapeBuilder.setShapeGradientStartColor(-1);
            shapeBuilder.setShapeGradientEndColor(-1);
            view.setTextColor(ColorUtils.getColor(R.color.main_color));
        } else {
            view.setText("装扮");
            shapeBuilder.setShapeGradientStartColor(ColorUtils.getColor(R.color.main_start_color));
            shapeBuilder.setShapeGradientEndColor(ColorUtils.getColor(R.color.main_end_color));
            view.setTextColor(ColorUtils.getColor(R.color.color_063A52));
        }
        shapeBuilder.into(view);
        ImageLoader.loadNetImage(getContext(), data.getImage(), viewHolder.getView(R.id.iv_dress_img));
        viewHolder.setText(R.id.tv_gift_name, data.getName());
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, MyDressListBean item, @NonNull List<?> payloads) {
        super.convert(holder, item, payloads);
        if (!payloads.isEmpty()) {
            holder.getView(R.id.ll_content).setSelected(item.getIsSelect() == 1);
        }
    }

    public void setSelect(MyDressListBean item) {
        for (MyDressListBean datum : getData()) {
            if (datum.getIsSelect() == 1) {
                datum.setIsSelect(0);
                notifyItemChanged(getData().indexOf(datum), "");
            }
        }
        item.setIsSelect(1);
        notifyItemChanged(getData().indexOf(item), "");
    }
}
