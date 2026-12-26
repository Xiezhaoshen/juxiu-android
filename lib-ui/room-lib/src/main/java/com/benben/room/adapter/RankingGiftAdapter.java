package com.benben.room.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.room.R;
import com.benben.room.bean.RoomResultDetails;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class RankingGiftAdapter extends CommonQuickAdapter<RoomResultDetails.GiftContributionVOListDTO> {


    public RankingGiftAdapter() {
        super(R.layout.item_ranking_gift);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, RoomResultDetails.GiftContributionVOListDTO rankingGiftBean) {
        baseViewHolder.setText(R.id.tv_name, rankingGiftBean.getNickName());
        ImageLoader.loadNetImage(baseViewHolder.getView(R.id.riv_header).getContext(), rankingGiftBean.getAvatar(), R.mipmap.ava_default, baseViewHolder.getView(R.id.riv_header));
        int sex = rankingGiftBean.getSex();
        ImageView ivSex = baseViewHolder.getView(R.id.iv_sex);
        ivSex.setVisibility(sex == 0 ? View.GONE : View.VISIBLE);
        baseViewHolder.setImageResource(R.id.iv_sex, sex == 1 ? R.mipmap.ic_room_close_man : R.mipmap.ic_room_close_woman);


        baseViewHolder.setText(R.id.tv_money, rankingGiftBean.getGold() + "");
        ImageView ivRankingTop = baseViewHolder.getView(R.id.iv_ranking_top);
        TextView tvRankingTop = baseViewHolder.getView(R.id.tv_ranking_top);

        switch (baseViewHolder.getLayoutPosition()) {
            case 0:
                ivRankingTop.setVisibility(View.VISIBLE);
                tvRankingTop.setVisibility(View.GONE);
                ivRankingTop.setImageResource(R.mipmap.img_ranking_top1);
                break;
            case 1:
                ivRankingTop.setVisibility(View.VISIBLE);
                tvRankingTop.setVisibility(View.GONE);
                ivRankingTop.setImageResource(R.mipmap.img_ranking_top2);
                break;
            case 2:
                ivRankingTop.setVisibility(View.VISIBLE);
                tvRankingTop.setVisibility(View.GONE);
                ivRankingTop.setImageResource(R.mipmap.img_ranking_top3);
                break;
            default:
                ivRankingTop.setVisibility(View.INVISIBLE);
                tvRankingTop.setVisibility(View.VISIBLE);
                tvRankingTop.setText("0" + (baseViewHolder.getLayoutPosition() + 1));
                break;
        }
    }
}
