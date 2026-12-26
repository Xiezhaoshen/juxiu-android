package com.benben.frame.wallet.adapter;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.frame.wallet.R;
import com.benben.frame.wallet.bean.MoneyToRoseBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import java.util.List;

public class RechargeAdapter extends BaseQuickAdapter<MoneyToRoseBean, BaseViewHolder> {
    public RechargeAdapter() {
        super(R.layout.item_exchange_rose);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, MoneyToRoseBean data) {
        viewHolder.getView(R.id.ll_content).setSelected(data.isSelect());
        TextView tvRoseNum = viewHolder.getView(R.id.tv_rose_num);
        TextView tvRosePrice = viewHolder.getView(R.id.tv_rose_price);
        if ("-1".equals(data.getId())) {
            tvRosePrice.setVisibility(View.INVISIBLE);
            tvRoseNum.setText("自定义");
        } else {
            viewHolder.setText(R.id.tv_rose_num, data.getPrice() + "星币");
            String price = data.getMoney();
            viewHolder.setText(R.id.tv_rose_price, String.format("%s元", price));
        }
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, MoneyToRoseBean item, @NonNull List<?> payloads) {
        if (payloads.isEmpty()) {
            super.convert(holder, item, payloads);
        } else {
            holder.getView(R.id.ll_content).setSelected(item.isSelect());
        }
    }

    public void setSelectItem(int selectItem) {
        List<MoneyToRoseBean> data = getData();
        for (int i = 0; i < data.size(); i++) {
            MoneyToRoseBean exchangeRoseBean = data.get(i);
            boolean select = exchangeRoseBean.isSelect();
            if (select) {
                exchangeRoseBean.setSelect(false);
                notifyItemChanged(i, "select");
                break;
            }
        }
        if (selectItem != -1) {
            data.get(selectItem).setSelect(true);
            notifyItemChanged(selectItem, "select");
        }
    }
    public MoneyToRoseBean getSelectItem(){
        List<MoneyToRoseBean> data = getData();
        for (int i = 0; i < data.size(); i++) {
            MoneyToRoseBean exchangeRoseBean = data.get(i);
            if (exchangeRoseBean.isSelect()) {
                return exchangeRoseBean;
            }
        }
        return null;
    }
}
