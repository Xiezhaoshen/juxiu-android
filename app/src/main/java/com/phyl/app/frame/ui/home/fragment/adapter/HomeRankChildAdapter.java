package com.phyl.app.frame.ui.home.fragment.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.common.BigDecimalUtils;
import com.benben.basecommon.imageload.ImageLoader;
import com.phyl.app.R;
import com.benben.room.bean.RoomRankingBean;
import com.benben.widget.UserDetailsLabelView;
import com.blankj.utilcode.util.ObjectUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import java.util.ArrayList;

/**
 * 创建日期   2024/12/28 11:32
 *
 * @author bcai
 * @类说明
 */
public class HomeRankChildAdapter extends BaseQuickAdapter<RoomRankingBean.RankListDTO, BaseViewHolder> {
    private int type = 0;  // 榜单类型：1贡献(财富)榜，2魅力榜，3周星榜
    private int kind;

    public HomeRankChildAdapter(int type, int kind) {
        super(R.layout.item_home_rank_child);
        this.type = type;
        this.kind = kind;
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, RoomRankingBean.RankListDTO s) {
        TextView tvNum = holder.getView(R.id.tv_num);
        ImageView ivRanking = holder.getView(R.id.iv_ranking);
        holder.setText(R.id.tv_num, s.getRank()+"");
        holder.setText(R.id.tv_name, s.getNickname());
        TextView tvDistance = holder.getView(R.id.tv_distance);
        UserDetailsLabelView userDetailsLabel = holder.getView(R.id.user_details_label);
        holder.setText(R.id.tv_value, s.getRankIntegralNum());
        ImageLoader.loadNetImage(getContext(), s.getAvatar(), R.mipmap.ava_default, holder.getView(R.id.img_header));
        ImageView ivSex = holder.getView(R.id.iv_sex);
        ivSex.setVisibility(s.getSex() > 0 ? View.VISIBLE : View.GONE);
        ivSex.setImageResource(s.getSex() == 2 ? R.mipmap.ic_sex_woman : R.mipmap.ic_sex_man);
        String gapIntegralNum = s.getGapIntegralNum();
        if (BigDecimalUtils.compare(gapIntegralNum, "0") > 0) {
            tvDistance.setVisibility(View.VISIBLE);
            tvDistance.setText(String.format("距前一名 %s", gapIntegralNum));
        } else {
            tvDistance.setVisibility(View.GONE);
        }
        if (type == 1) {
            holder.setText(R.id.tv_title, R.string.rank_contribution_value);
        } else if (type == 2) {
            holder.setText(R.id.tv_title, R.string.rank_charm_value);
        } else if (type == 3) {
            if (kind == 1) {
                holder.setText(R.id.tv_title, R.string.rank_charm_value);
            } else {
                holder.setText(R.id.tv_title, R.string.rank_contribution_value);
            }
        }
        ArrayList<UserDetailsLabelView.LabelItem> objects = new ArrayList<>();
        String peerageImage = s.getPeerageImage();
        if (ObjectUtils.isNotEmpty(peerageImage)) {
            objects.add(new UserDetailsLabelView.LabelItem(false, true, peerageImage));
        }
        String wealthImage = s.getWealthImage();
        if (ObjectUtils.isNotEmpty(wealthImage)) {
            objects.add(new UserDetailsLabelView.LabelItem(false, true, wealthImage));
        }
        String charmImage = s.getCharmImage();
        if (ObjectUtils.isNotEmpty(charmImage)) {
            objects.add(new UserDetailsLabelView.LabelItem(false, true, charmImage));
        }

        userDetailsLabel.refreshItems(objects);
    }
}
