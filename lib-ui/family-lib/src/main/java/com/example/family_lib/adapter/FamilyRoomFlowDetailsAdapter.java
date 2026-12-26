package com.example.family_lib.adapter;

import android.widget.TextView;

import androidx.annotation.NonNull;

import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.example.family_lib.R;
import com.example.family_lib.bean.FamilyRoomDetailsBean;

public class FamilyRoomFlowDetailsAdapter extends BaseMultiItemQuickAdapter<FamilyRoomDetailsBean, BaseViewHolder> {
    public FamilyRoomFlowDetailsAdapter() {
        addItemType(0, R.layout.item_room_flow_title);
        addItemType(1, R.layout.item_room_flow_content);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, FamilyRoomDetailsBean item) {
        int itemType = item.getItemType();
        if (itemType == 0) {
            TextView tvTotalFlow = baseViewHolder.getView(R.id.tv_total_flow);
            tvTotalFlow.setText(item.getCreateDate());
        } else if (itemType == 1) {
            TextView tvTitle = baseViewHolder.getView(R.id.tv_title);
            TextView tvTips = baseViewHolder.getView(R.id.tv_tips);
            TextView tvGoldNum = baseViewHolder.getView(R.id.tv_gold_num);
            FamilyRoomDetailsBean.BudgetListDTO budgetListDTO = item.getBudgetListDTO();
            int inOut = budgetListDTO.getInOut();
            tvGoldNum.setText(String.format("%s%s%s", inOut == 1 ? "+" : "-", budgetListDTO.getIntegralNumStr(), "星币"));
            tvTips.setText(String.format("%s%s%s", inOut == 1 ? "获得" : "支出", budgetListDTO.getIntegralNumStr(), " 星币"));
            //（1-充值 2-购买&赠送商品 3-大转盘 4-星钻兑换 5-购买贵族返利 6-发放红包 7-心动连线 8-抢红包 9-退还红包 10-分销收益 11-购买幸运盒子）
            int type = budgetListDTO.getType();
            switch (type) {
                case 1:
                    tvTitle.setText("充值");
                    tvTips.setText("充值");
                    break;
                case 2:
                    tvTitle.setText("购买商品");
                    tvTips.setText("购买商品");
                    break;
                case 3:
                    tvTitle.setText("大转盘");
                    tvTips.setText("大转盘");
                    break;
                case 4:
                    tvTitle.setText("星钻兑换");
                    tvTips.setText("星钻兑换");
                    break;
                case 5:
                    tvTitle.setText("购买贵族返利");
                    tvTips.setText("购买贵族返利");
                    break;
                case 6:
                    tvTitle.setText("发放红包");
                    tvTips.setText("发放红包");
                    break;
                case 7:
                    tvTitle.setText("心动连线");
                    tvTips.setText("心动连线");
                    break;
                case 8:
                    tvTitle.setText("抢红包");
                    tvTips.setText("抢红包");
                    break;
                case 9:
                    tvTitle.setText("退还红包");
                    tvTips.setText("退还红包");
                    break;
                case 10:
                    tvTitle.setText("分销收益");
                    tvTips.setText("分销收益");
                    break;
                case 11:
                    tvTitle.setText("购买幸运盒子");
                    tvTips.setText("购买幸运盒子");
                    break;
            }
        }

    }
}
