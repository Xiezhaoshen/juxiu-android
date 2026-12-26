package com.benben.frame.wallet.adapter;

import androidx.annotation.NonNull;

import com.benben.frame.wallet.R;
import com.benben.frame.wallet.bean.MoneyToRoseBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import java.util.List;

public class ExchangeRoseAdapter extends BaseQuickAdapter<MoneyToRoseBean, BaseViewHolder> {
    private final int type;

    public ExchangeRoseAdapter(int type) {
        super(R.layout.item_exchange_rose);
        this.type = type;
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, MoneyToRoseBean data) {
        viewHolder.getView(R.id.ll_content).setSelected(data.isSelect());
        viewHolder.setText(R.id.tv_rose_num, data.getMoney() + "星币");
        String price = data.getPrice();
        viewHolder.setText(R.id.tv_rose_price, String.format("%s%s", price, type == 1 ? "星币" : "星钻"));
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
        data.get(selectItem).setSelect(true);
        notifyItemChanged(selectItem, "select");
    }

    public MoneyToRoseBean getSelectItem() {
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
