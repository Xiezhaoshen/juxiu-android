package com.example.family_lib.adapter;

import static android.view.View.VISIBLE;

import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.frame.base.utils.StringUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.example.family_lib.R;
import com.example.family_lib.bean.FamilyRoomBean;
import com.makeramen.roundedimageview.RoundedImageView;

import java.util.List;

/**
 * 创建日期   2025/1/2 15:39
 *
 * @author bcai
 * @类说明
 */
public class FamilyRoomAdapter extends CommonQuickAdapter<FamilyRoomBean> {
    private int type;

    public FamilyRoomAdapter() {
        super(R.layout.item_family_room);
    }

    public FamilyRoomAdapter(int type) {
        super(R.layout.item_family_room);
        this.type = type;
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, FamilyRoomBean data) {
        RoundedImageView ivCover = viewHolder.getView(R.id.iv_cover);
        LinearLayout llRoomTips = viewHolder.getView(R.id.ll_room_tips);
        LinearLayout llRoomRank = viewHolder.getView(R.id.ll_room_rank);
        TextView tvRoomType = viewHolder.getView(R.id.tv_room_type);
        ImageView ivRank = viewHolder.getView(R.id.iv_rank);
        ImageLoader.loadNetImage(ivCover.getContext(), data.getImage(), R.mipmap.banner_default, ivCover);
        viewHolder.setText(R.id.tv_room_introduce, data.getNickName());
        viewHolder.setText(R.id.tv_room_title, data.getTitle());
        viewHolder.setText(R.id.tv_room_hot, data.getPopularityNumStr());
        List<String> userAvatars = data.getUserAvatars();
        RecyclerView view = viewHolder.getView(R.id.rv_online_user);
        TextView tvOnlineUserCount = viewHolder.getView(R.id.tv_online_user_count);
        tvOnlineUserCount.setText(data.getUserNum() + "人");
        view.setVisibility(ObjectUtils.isEmpty(userAvatars) ? View.GONE : VISIBLE);
        llRoomTips.setVisibility(VISIBLE);
        tvRoomType.setText(data.getDirectTypeTitle());

        int hourRank = data.getHourRank();
        if (hourRank == -1) {
            llRoomRank.setVisibility(View.GONE);
        } else {
            llRoomRank.setVisibility(VISIBLE);
            if (hourRank == 1) {
                ivRank.setImageResource(R.mipmap.ic_room_rank_latter_1);
            } else if (hourRank == 2) {
                ivRank.setImageResource(R.mipmap.ic_room_rank_latter_2);
            } else if (hourRank == 3) {
                ivRank.setImageResource(R.mipmap.ic_room_rank_latter_3);
            } else {
                llRoomRank.setVisibility(View.GONE);
            }
        }
        if (view.getItemDecorationCount() == 0) {
            view.addItemDecoration(new RecyclerView.ItemDecoration() {
                @Override
                public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
                    super.getItemOffsets(outRect, view, parent, state);
                    int position = parent.getChildAdapterPosition(view);
                    if (position > 0) {
                        outRect.left = SizeUtils.dp2px(-6);
                    }
                }
            });
        }
        RoomUserAvatarAdapter adapter = (RoomUserAvatarAdapter) view.getAdapter();
        if (adapter == null) {
            adapter = new RoomUserAvatarAdapter();
            view.setAdapter(adapter);
        }
        adapter.setList(userAvatars);
    }
}
