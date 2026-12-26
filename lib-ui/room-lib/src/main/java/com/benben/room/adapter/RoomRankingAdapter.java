package com.benben.room.adapter;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.room.R;
import com.benben.room.bean.RoomRankingBean;
import com.benben.widget.UserDetailsLabelView;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

import java.util.ArrayList;

public class RoomRankingAdapter extends BaseQuickAdapter<RoomRankingBean.RankListDTO, BaseViewHolder> {
    private final String type;

    public RoomRankingAdapter(String type) {
        super(R.layout.item_room_rank_user);
        addChildClickViewIds(R.id.iv_avatar);
        this.type = type;
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, RoomRankingBean.RankListDTO rankListDTO) {
        RoundedImageView ivAvatar = viewHolder.getView(R.id.iv_avatar);
        TextView tvNickName = viewHolder.getView(R.id.tv_nick_name);
        TextView tvRanking = viewHolder.getView(R.id.tv_ranking);
        TextView tvRankingNum = viewHolder.getView(R.id.tv_ranking_num);
        UserDetailsLabelView userDetailsLabel = viewHolder.getView(R.id.user_details_label_view);
        ImageView ivRanking = viewHolder.getView(R.id.iv_ranking);
        TextView tvKing = viewHolder.getView(R.id.tv_king);
//        ImageView iv = viewHolder.getView(R.id.iv);
        ImageView ivSex = viewHolder.getView(R.id.iv_sex);
        String kingName = rankListDTO.getKingName();
        tvKing.setVisibility(ObjectUtils.isNotEmpty(kingName) ? VISIBLE : GONE);
        tvKing.setText(kingName);
        int sex = rankListDTO.getSex();
        ivSex.setVisibility(sex > 0 ? VISIBLE : GONE);
        ivSex.setImageResource(sex == 2 ? R.mipmap.ic_sex_woman : R.mipmap.ic_sex_man);
        tvRankingNum.setText(rankListDTO.getRankIntegralNum() + ("1".equals(type) ? " 财富值" : " 魅力值"));
//        iv.setImageResource("1".equals(type) ? R.mipmap.ic_room_ranking_wealth : R.mipmap.ic_room_rank_charm);
        String avatar = rankListDTO.getAvatar();
        String nickname = rankListDTO.getNickname();
        ImageLoader.loadNetImage(ivAvatar.getContext(), avatar, R.mipmap.ava_default, ivAvatar);
        tvNickName.setText(nickname);
        int rank = rankListDTO.getRank();
        String colorTone = rankListDTO.getColorTone();
        if (ObjectUtils.isNotEmpty(colorTone)) {
            tvNickName.setTextColor(ColorUtils.string2Int(colorTone));
        } else {
            tvNickName.setTextColor(ColorUtils.getColor(R.color.white));
        }
        if (rank < 4 && rank > -1) {
            tvRanking.setVisibility(GONE);
        } else {
            tvRanking.setVisibility(VISIBLE);
            tvRanking.setText(rank + "");
        }
        switch (rank) {
            case 1:
                ivRanking.setImageResource(R.mipmap.img_ranking_top1);
                break;
            case 2:
                ivRanking.setImageResource(R.mipmap.img_ranking_top2);
                break;
            case 3:
                ivRanking.setImageResource(R.mipmap.img_ranking_top3);
                break;
            default:
                ivRanking.setImageResource(R.mipmap.img_ranking_top_bg);
        }
        if (ObjectUtils.isNotEmpty(rankListDTO.getKingName())) {
            tvNickName.setText(rankListDTO.getKingName());
        }
        ArrayList<UserDetailsLabelView.LabelItem> objects = new ArrayList<>();
        String peerageImage = rankListDTO.getPeerageImage();
        if (ObjectUtils.isNotEmpty(peerageImage)) {
            objects.add(new UserDetailsLabelView.LabelItem(false, true, peerageImage));
        }
        String wealthImage = rankListDTO.getWealthImage();
        if (ObjectUtils.isNotEmpty(wealthImage)) {
            objects.add(new UserDetailsLabelView.LabelItem(false, true, wealthImage));
        }
        String charmImage = rankListDTO.getCharmImage();
        if (ObjectUtils.isNotEmpty(charmImage)) {
            objects.add(new UserDetailsLabelView.LabelItem(false, true, charmImage));
        }
        userDetailsLabel.refreshItems(objects);
    }
}
