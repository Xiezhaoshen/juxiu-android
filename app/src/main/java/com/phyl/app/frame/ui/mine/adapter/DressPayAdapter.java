package com.phyl.app.frame.ui.mine.adapter;

import android.graphics.Paint;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.phyl.app.R;
import com.phyl.app.frame.ui.mine.bean.DressListBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import java.util.List;

public class DressPayAdapter extends BaseQuickAdapter<DressListBean.PriceList, BaseViewHolder> {
    private int selectPosition = 0;

    public DressPayAdapter() {
        super(R.layout.item_pay_dress);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, DressListBean.PriceList data) {
        String days = data.getDuration();

        if (days.equals("-1")){
            viewHolder.setText(R.id.tv_pay_day, "永久");
        }else{
            viewHolder.setText(R.id.tv_pay_day, days + "天");
        }

        String price = data.getPrice();//实际价格
        String originalPrice = data.getOldPrice();//划线价
        viewHolder.setText(R.id.tv_rose_num, price + "星币");
        TextView tvDiscountPrice = viewHolder.getView(R.id.tv_discount_price);
        tvDiscountPrice.setPaintFlags(tvDiscountPrice.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        viewHolder.setText(R.id.tv_discount_price, "原价" + originalPrice);
        viewHolder.getView(R.id.ll_content).setSelected(data.isSelect());
//        viewHolder.getView(R.id.iv_dress).setVisibility(data.isSelect() ? View.VISIBLE : View.GONE);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, DressListBean.PriceList item, @NonNull List<?> payloads) {
        if (payloads.isEmpty()) {
            super.convert(holder, item, payloads);
        } else {
            holder.getView(R.id.ll_content).setSelected(item.isSelect());
            holder.getView(R.id.tv_pay_day).setSelected(item.isSelect());
//            holder.getView(R.id.iv_dress).setVisibility(item.isSelect() ? View.VISIBLE : View.GONE);
        }

    }

    public void setItemSelect(int position) {
        DressListBean.PriceList selectItem = getItem(selectPosition);
        selectItem.setSelect(false);
        notifyItemChanged(selectPosition, "select");
        DressListBean.PriceList item = getItem(position);
        item.setSelect(true);
        selectPosition = position;
        notifyItemChanged(position, "select");
    }

    public DressListBean.PriceList getItemSelect() {
        List<DressListBean.PriceList> data = getData();
        for (DressListBean.PriceList datum : data) {
            if (datum.isSelect()) {
                return datum;
            }
        }
        return null;
    }
}
