package com.benben.room.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.RoomSeatBean;
import com.benben.frame.base.utils.StringUtils;
import com.benben.room.R;
import com.benben.room.widget.room.RoomDataManager;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.makeramen.roundedimageview.RoundedImageView;

import java.util.ArrayList;
import java.util.List;

public class PkModeAdapter extends RecyclerView.Adapter<PkModeAdapter.TeamViewHolder> {
    private List<RoomSeatBean> mData = new ArrayList<>();
    private int type;//0:红队,1:蓝队
    private OnItemClickListener listener;

    public PkModeAdapter(int type) {
        this.type = type;
    }

    @NonNull
    @Override
    public TeamViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_pk_user_mode, parent, false);
        return new TeamViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull TeamViewHolder holder, int position) {
        RoomSeatBean roomSeatBean = mData.get(position);
        holder.ivAvatar.setBorderColor(ColorUtils.getColor(type == 0 ? R.color.color_FF8484 : R.color.color_0AB0FF));
        holder.tvUserTeam.setText(type == 0 ? "红队" : "蓝队");
        holder.tvUserTeam.setBackgroundResource(type == 0 ? R.drawable.shape_cf2121_10 : R.drawable.shape_0ab0ff_10);
        boolean isHost = RoomDataManager.getInstance().getRoomDetails().getUserId().equals(roomSeatBean.getUserId());
        boolean isInvitedAnchor = RoomDataManager.getInstance().isMultiPkMode()
                && ObjectUtils.isNotEmpty(roomSeatBean.getDirectId());
        boolean pendingInvite = isInvitedAnchor
                && !RoomDataManager.getInstance().isMultiPkInviteAccepted(roomSeatBean.getDirectId());
        holder.tvRemoveInvite.setVisibility(pendingInvite ? View.VISIBLE : View.GONE);
        if (isHost) {
            holder.tvFangTips.setText("\u623f");
            holder.tvFangTips.setVisibility(View.VISIBLE);
        } else if (isInvitedAnchor) {
            holder.tvFangTips.setText(RoomDataManager.getInstance().isMultiPkInviteAccepted(roomSeatBean.getDirectId()) ? "\u5df2" : "\u5f85");
            holder.tvFangTips.setVisibility(View.VISIBLE);
        } else {
            holder.tvFangTips.setVisibility(View.GONE);
        }
        holder.ivContingent.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(holder.ivContingent, holder.getLayoutPosition());
            }
        });
        holder.tvUserTeam.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(holder.tvUserTeam, holder.getLayoutPosition());
            }
        });
        holder.ivAvatar.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(holder.ivAvatar, holder.getLayoutPosition());
            }
        });
        holder.tvRemoveInvite.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(holder.tvRemoveInvite, holder.getLayoutPosition());
            }
        });
        adjustItemSize(holder.itemView, mData.size());
        if (ObjectUtils.isNotEmpty(roomSeatBean.getUserId())) {
            holder.ivAvatar.setImageDrawable(null);
            ImageLoader.loadNetImage(holder.itemView.getContext(), mData.get(position).getAvatar(), R.mipmap.ava_default, holder.ivAvatar);
        } else {
            holder.ivAvatar.setImageDrawable(null);
            holder.ivAvatar.setImageResource(R.mipmap.ic_wheat_default);
        }
    }

    @Override
    public int getItemCount() {
        return mData.size();
    }

    public int getUserCount() {
        int count = 0;
        for (RoomSeatBean item : mData) {
            if (ObjectUtils.isNotEmpty(item.getUserId())) {
                count++;
            }
        }
        return count;
    }

    public boolean containsUser(String userId) {
        for (RoomSeatBean item : mData) {
            if (userId != null && userId.equals(item.getUserId())) {
                return true;
            }
        }
        return false;
    }

    public boolean containsDirectId(String directId) {
        for (RoomSeatBean item : mData) {
            if (directId != null && directId.equals(item.getDirectId())) {
                return true;
            }
        }
        return false;
    }

    public boolean isStart() {
        for (RoomSeatBean mDatum : mData) {
            if (ObjectUtils.isNotEmpty(mDatum.getUserId())) {
                return true;
            }
        }
        return false;
    }

    public RoomSeatBean getItem(int position) {
        return mData.get(position);
    }

    public List<RoomSeatBean> getData() {
        return new ArrayList<>(mData);
    }

    static class TeamViewHolder extends RecyclerView.ViewHolder {
        RoundedImageView ivAvatar;
        TextView tvUserTeam;
        TextView tvFangTips;
        TextView tvRemoveInvite;
        ImageView ivContingent;

        TeamViewHolder(View itemView) {
            super(itemView);
            ivAvatar = itemView.findViewById(R.id.iv_avatar);
            tvUserTeam = itemView.findViewById(R.id.tv_pk_contingent);
            ivContingent = itemView.findViewById(R.id.iv_contingent);
            tvFangTips = itemView.findViewById(R.id.tv_fang_tips);
            tvRemoveInvite = itemView.findViewById(R.id.tv_remove_invite);
        }
    }

    private void adjustItemSize(View itemView, int count) {
        Context context = itemView.getContext();
        Resources resources = context.getResources();
        int avatarSize;
        float textSize;
        int topMargin;

        if (count >= 5) {
            avatarSize = resources.getDimensionPixelSize(R.dimen.dp_28);
            textSize = resources.getDimension(R.dimen.sp_8);
            topMargin = resources.getDimensionPixelOffset(R.dimen.dp_8);
        } else if (count == 1) {
            avatarSize = resources.getDimensionPixelSize(R.dimen.dp_52);
            textSize = resources.getDimension(R.dimen.sp_10);
            topMargin = 0;
        } else {
            avatarSize = resources.getDimensionPixelSize(R.dimen.dp_44);
            textSize = resources.getDimension(R.dimen.sp_10);
            topMargin = resources.getDimensionPixelOffset(R.dimen.dp_12);
        }
        ConstraintLayout.LayoutParams params = new ConstraintLayout.LayoutParams(avatarSize, avatarSize);
        params.startToStart = ConstraintLayout.LayoutParams.PARENT_ID;
        params.endToEnd = ConstraintLayout.LayoutParams.PARENT_ID;
        params.topToTop = ConstraintLayout.LayoutParams.PARENT_ID;
        params.topMargin = topMargin;
        RoundedImageView ivAvatar = itemView.findViewById(R.id.iv_avatar);
        ivAvatar.setLayoutParams(params);
        ivAvatar.requestLayout();
        ((TextView) itemView.findViewById(R.id.tv_pk_contingent)).setTextSize(TypedValue.COMPLEX_UNIT_PX, textSize);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public interface OnItemClickListener {
        void onItemClick(View view, int position);
    }

    public void setData(List<RoomSeatBean> data) {
        this.mData = data;
        notifyDataSetChanged();
    }

    /**
     * 添加一条数据
     *
     * @param data
     */
    public void addData(int index, RoomSeatBean data) {
        this.mData.add(index, data);
        notifyDataSetChanged();
    }

    public void addData(RoomSeatBean data) {
        this.mData.add(data);
        notifyDataSetChanged();
    }

    /**
     * 删除一条数据
     *
     * @param position
     */
    public RoomSeatBean remove(int position) {
        RoomSeatBean roomSeatBean = mData.get(position);
        this.mData.remove(position);
        notifyDataSetChanged();
        return roomSeatBean;
    }

    public void remove(RoomSeatBean roomSeatBean) {
        this.mData.remove(roomSeatBean);
        notifyDataSetChanged();
    }

    public boolean removeByDirectId(String directId) {
        if (ObjectUtils.isEmpty(directId)) {
            return false;
        }
        for (int i = mData.size() - 1; i >= 0; i--) {
            if (directId.equals(mData.get(i).getDirectId())) {
                mData.remove(i);
                notifyDataSetChanged();
                return true;
            }
        }
        return false;
    }

    /**
     * 获取主持人信息
     *
     * @return
     */
    public RoomSeatBean getMasterData() {
        String userId = RoomDataManager.getInstance().getRoomDetails().getUserId();
        for (RoomSeatBean mDatum : mData) {
            if (userId.equals(mDatum.getUserId())) {
                return mDatum;
            }
        }
        return null;
    }
    /**
     * 获取参加pk的用户
     */
    public String getPkUserData() {
        List<String> list = new ArrayList<>();
        for (RoomSeatBean mDatum : mData) {
            if (ObjectUtils.isNotEmpty(mDatum.getUserId())) {
                list.add(mDatum.getUserId());
            }
        }
        return StringUtils.listToString(list);
    }

    public String getPkDirectIdData() {
        List<String> list = new ArrayList<>();
        for (RoomSeatBean mDatum : mData) {
            if (ObjectUtils.isNotEmpty(mDatum.getUserId())
                    && ObjectUtils.isNotEmpty(mDatum.getDirectId())
                    && !list.contains(mDatum.getDirectId())) {
                list.add(mDatum.getDirectId());
            }
        }
        return StringUtils.listToString(list);
    }
}
