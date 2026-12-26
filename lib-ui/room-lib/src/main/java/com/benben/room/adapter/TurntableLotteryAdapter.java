package com.benben.room.adapter;

import androidx.annotation.NonNull;

import com.benben.room.R;
import com.benben.room.bean.NewTurntableListBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import java.util.List;

/**
 * 抽奖次数
 */
public class TurntableLotteryAdapter extends BaseQuickAdapter<NewTurntableListBean.TurnplateGoldListDTO, BaseViewHolder> {
    public TurntableLotteryAdapter() {
        super(R.layout.item_turntable_lottery);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, NewTurntableListBean.TurnplateGoldListDTO data) {
        String count = data.getCount();
        if ("1".equals(count)) {
            viewHolder.setText(R.id.tv_lottery_title, "单抽");
        } else {
            viewHolder.setText(R.id.tv_lottery_title, data.getCount() + "连抽");
        }
        viewHolder.setText(R.id.tv_rose_num, String.format("%s积分", data.getGoldNum()));
        viewHolder.getView(R.id.cl_content).setSelected(data.isSelect());
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, NewTurntableListBean.TurnplateGoldListDTO item, @NonNull List<?> payloads) {
        if (payloads.isEmpty()) {
            super.convert(holder, item, payloads);
        } else {
            holder.getView(R.id.cl_content).setSelected(item.isSelect());
        }
    }

    public void setSelectItem(int position) {
        NewTurntableListBean.TurnplateGoldListDTO selectItem = null;
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.N) {
            selectItem = getData().stream().filter(NewTurntableListBean.TurnplateGoldListDTO::isSelect).findFirst().orElse(null);
        } else {
            for (NewTurntableListBean.TurnplateGoldListDTO datum : getData()) {
                if (datum.isSelect()) {
                    selectItem = datum;
                    break;
                }
            }
        }
        if (selectItem != null) {
            int i = getData().indexOf(selectItem);
            selectItem.setSelect(false);
            setData(i, selectItem);
        }
        NewTurntableListBean.TurnplateGoldListDTO item = getItem(position);
        item.setSelect(true);
        setData(position, item);
    }

    public NewTurntableListBean.TurnplateGoldListDTO getSelectItem() {
        for (NewTurntableListBean.TurnplateGoldListDTO datum : getData()) {
            if (datum.isSelect()) {
                return datum;
            }
        }
        return null;
    }
}
