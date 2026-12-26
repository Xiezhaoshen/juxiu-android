package com.phyl.app.frame.ui.home.fragment.adapter;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.common.BigDecimalUtils;
import com.benben.basecommon.imageload.ImageLoader;
import com.phyl.app.R;
import com.benben.frame.base.utils.StringUtils;
import com.benben.room.bean.RankingTradeBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/**
 * 创建日期   2024/12/28 11:32
 *
 * @author bcai
 * @类说明
 */
public class HomeRankChildTradeAdapter extends BaseQuickAdapter<RankingTradeBean.RankListDTO, BaseViewHolder> {

    public HomeRankChildTradeAdapter() {
        super(R.layout.item_home_rank_child_trade);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, RankingTradeBean.RankListDTO s) {
        holder.setText(R.id.tv_num, String.format("%02d", s.getRank()));
        holder.setText(R.id.tv_name, s.getName());
        TextView tvDistance = holder.getView(R.id.tv_distance);
        holder.setText(R.id.tv_value, StringUtils.getWanStr(s.getRankIntegralNum()));
        ImageLoader.loadNetImage(getContext(), s.getAvatar(), R.mipmap.ava_default, holder.getView(R.id.img_header));
        String gapIntegralNum = s.getGapIntegralNum();
        if (BigDecimalUtils.compare(gapIntegralNum, "0") > 0) {
            tvDistance.setVisibility(View.VISIBLE);
            tvDistance.setText("距前一名 " + gapIntegralNum);
        } else {
            tvDistance.setVisibility(View.GONE);
        }
    }
}
