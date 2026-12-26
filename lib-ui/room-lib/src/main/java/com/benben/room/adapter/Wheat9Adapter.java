package com.benben.room.adapter;

import static com.benben.frame.base.app.BaseRequestApi.URL_HEADER_EFFECTS;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.RoomSeatBean;
import com.benben.bean.SvgaGiftBean;
import com.benben.room.R;
import com.benben.room.bean.PkInfoBean;
import com.benben.room.widget.room.RoomDataManager;
import com.benben.widget.effect.EffectSingView;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.trtc.TRTCCloudDef;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Wheat9Adapter extends BaseQuickAdapter<RoomSeatBean, BaseViewHolder> {
    private static final int VIEW_TYPE_HOST = 1; // 主持位
    private static final int VIEW_TYPE_NORMAL = 2; // 普通麦位
    private static final int VIEW_TYPE_SPECIAL = 3; // 双麦位特殊类型
    private static final int VIEW_TYPE_BLIND_TIPS = 4; // 相亲房进度条
    private boolean isShowGiftNum = true;
    private boolean audioPkHeaderHidden;
    private OnWheatClickListener onWheatClickListener;

    public Wheat9Adapter(boolean isShowGiftNum) {
        super(R.layout.item_room_wheat);
        this.isShowGiftNum = isShowGiftNum;
    }

    @Override
    public int getItemViewType(int position) {
        int size = getData().size();
        if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 7) {
            if (size == 2 || size == 3) {
                return VIEW_TYPE_SPECIAL;
            } else if (position == 0) {
                return VIEW_TYPE_HOST;
            } else if (position == 1) {
                return VIEW_TYPE_BLIND_TIPS;
            } else {
                return VIEW_TYPE_NORMAL;
            }
        } else {
            if (size == 2 || size == 3) {
                return VIEW_TYPE_SPECIAL;
            } else if (position == 0) {
                return VIEW_TYPE_HOST;
            } else {
                return VIEW_TYPE_NORMAL;
            }
        }
    }

    @NonNull
    @Override
    public BaseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        BaseViewHolder viewHolder;
        switch (viewType) {
            case VIEW_TYPE_BLIND_TIPS:
                View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_room_blind_tips, parent, false);
                viewHolder = new NormalViewHolder(inflate);
                initBlindTipsView(viewHolder);
                break;
            default:
                View inflate1 = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_room_wheat, parent, false);
                viewHolder = new HostViewHolder(inflate1, viewType);
                switch (viewType) {
                    case VIEW_TYPE_HOST:
                        initHostView(((HostViewHolder) viewHolder));
                        break;
                    case VIEW_TYPE_SPECIAL:
                        initSpecialView(((HostViewHolder) viewHolder));
                        break;
                    default:
                        initNormalView(((HostViewHolder) viewHolder));
                }
        }
        return viewHolder;
    }

    public class HostViewHolder extends BaseViewHolder {

        private final TextView tvNum;
        private final TextView tvUserName;
        private final RoundedImageView ivAvatar;
        private final LinearLayout llGiftNum;
        private final EffectSingView ivSvga;
        private final EffectSingView ivAvatarAperture;
        private final TextView tvGiftNum;
        private final TextView ivRoomHell;
        private final ImageView ivMicStatus;
        private final ImageView ivWheatGif;
        private final ImageView ivUserIdentity;
        private final ImageView ivSex;

        public HostViewHolder(@NonNull View viewHolder, int viewType) {
            super(viewHolder);
            tvNum = viewHolder.findViewById(R.id.tv_num);
            tvUserName = viewHolder.findViewById(R.id.tv_user_name);
            ivAvatar = viewHolder.findViewById(R.id.iv_avatar);
            llGiftNum = viewHolder.findViewById(R.id.ll_gift_num);
            ivSvga = viewHolder.findViewById(R.id.iv_svga);
            ivAvatarAperture = viewHolder.findViewById(R.id.iv_avatar_aperture);
            tvGiftNum = viewHolder.findViewById(R.id.tv_gift_num);
            ivRoomHell = viewHolder.findViewById(R.id.iv_room_hell);
            ivMicStatus = viewHolder.findViewById(R.id.iv_mic_status);
            ivWheatGif = viewHolder.findViewById(R.id.iv_wheat_gif);
            ivUserIdentity = viewHolder.findViewById(R.id.iv_user_identity);
            ivSex = viewHolder.findViewById(R.id.iv_sex);
        }
    }

    public final class NormalViewHolder extends BaseViewHolder {
        public NormalViewHolder(@NonNull View view) {
            super(view);
            View tv1 = view.findViewById(R.id.tv1);
            View tv2 = view.findViewById(R.id.tv2);
            View tv3 = view.findViewById(R.id.tv3);
            View tv4 = view.findViewById(R.id.tv4);
            tv1.setOnClickListener(v -> {
                if (onWheatClickListener != null) {
                    onWheatClickListener.onBlindTips("selfIntroduce");
                }
            });
            tv2.setOnClickListener(v -> {
                if (onWheatClickListener != null) {
                    onWheatClickListener.onBlindTips("sweetInteraction");
                }
            });
            tv3.setOnClickListener(v -> {
                if (onWheatClickListener != null) {
                    onWheatClickListener.onBlindTips("confessingLove");
                }
            });
            tv4.setOnClickListener(v -> {
                if (onWheatClickListener != null) {
                    onWheatClickListener.onBlindTips("mutualElection");
                }
            });
        }
    }

    private void initBlindTipsView(BaseViewHolder viewHolder) {
    }

    @Override
    public void setHasStableIds(boolean hasStableIds) {
        super.setHasStableIds(true);
    }

    @Override
    public long getItemId(int position) {
        return Long.parseLong(getData().get(position).getId());
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, RoomSeatBean seatBean) {
        int position = viewHolder.getLayoutPosition();
        int itemViewType = getItemViewType(position);
        if (itemViewType != VIEW_TYPE_BLIND_TIPS) {

            HostViewHolder holder = (HostViewHolder) viewHolder;
            String userId = seatBean.getUserId();
            holder.ivAvatar.setOnClickListener(v -> {
                if (onWheatClickListener != null) {
                    onWheatClickListener.onWheatClick(seatBean);
                }
            });
            //当前麦位没有用户上麦
            if (ObjectUtils.isEmpty(userId)) {
                String boundUserId = seatBean.getBoundUserId();
                holder.ivWheatGif.setImageDrawable(null);
                holder.ivWheatGif.setVisibility(View.GONE);
                holder.ivMicStatus.setVisibility(View.GONE);
                holder.ivRoomHell.setVisibility(View.GONE);
                holder.tvNum.setVisibility(View.GONE);
                holder.ivSex.setVisibility(View.GONE);
                holder.ivUserIdentity.setVisibility(View.GONE);
                int barleyNum = seatBean.getBarleyNum();

                //是否封麦
                int isSeal = seatBean.getIsSeal();
                holder.tvNum.setText(String.format("%s", barleyNum));
                if (barleyNum == 0) {
                    holder.tvUserName.setText("主持位");
                    if (isSeal == 0) {
                        holder.ivAvatar.setImageResource(R.mipmap.ic_room_default_wheat);
                    } else {
                        holder.ivAvatar.setImageResource(R.mipmap.icon_room_lock_wheat);
                    }
                } else {
                    if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 4) {
                        if (ObjectUtils.isNotEmpty(boundUserId)) {
                            String boundUserName = seatBean.getBoundUserName();
                            holder.tvUserName.setText(boundUserName);
                            holder.ivAvatar.setImageResource(R.mipmap.ic_radio_bind_wheat);
                        } else {
                            if (position == 1) {
                                holder.tvUserName.setText("星钻麦位");
                            } else if (position == 2) {
                                holder.tvUserName.setText("黄金麦位");
                            } else if (position == 3) {
                                holder.tvUserName.setText("白银麦位");
                            } else if (position == 4) {
                                holder.tvUserName.setText("青铜麦位");
                            } else {
                                holder.tvUserName.setText(String.format("%s号麦", barleyNum));
                            }
                            if (isSeal == 0) {
                                holder.ivAvatar.setImageResource(R.mipmap.ic_room_default_wheat);
                            } else {
                                holder.ivAvatar.setImageResource(R.mipmap.icon_room_lock_wheat);
                            }
                        }
                    } else {
                        holder.tvUserName.setText(String.format("%s号麦", barleyNum));
                        if (isSeal == 0) {
                            holder.ivAvatar.setImageResource(R.mipmap.ic_room_default_wheat);
                        } else {
                            holder.ivAvatar.setImageResource(R.mipmap.icon_room_lock_wheat);
                        }
                    }
                }
                holder.llGiftNum.setVisibility(View.INVISIBLE);
                holder.ivSvga.stopPlayAnim();
                holder.ivAvatarAperture.stopPlayAnim();
                holder.ivSvga.setVisibility(View.INVISIBLE);
                holder.ivAvatarAperture.setVisibility(View.INVISIBLE);

            } else {
                holder.ivMicStatus.setVisibility(View.VISIBLE);
                holder.ivMicStatus.setSelected(seatBean.getIsOpen() == 1);
                if (seatBean.getUserIdentity() == 0) {
                    boolean b = RoomDataManager.getInstance().getRoomDetails().getDirectType() == 1;
//                    holder.ivRoomHell.setVisibility(b ? View.VISIBLE : View.GONE);
                    holder.ivRoomHell.setVisibility(View.GONE);
                    holder.tvNum.setVisibility(View.GONE);
                    // 复用坑位：主持/房主位也要显式隐藏管理角标，勿留上一个 occupant 的残留
                    holder.ivUserIdentity.setVisibility(View.GONE);
                } else {
                    int barleyNum = seatBean.getBarleyNum();
                    holder.tvNum.setVisibility(View.VISIBLE);
                    holder.tvNum.setText(String.format("%s", barleyNum));
                    holder.ivRoomHell.setVisibility(View.GONE);
                    holder.ivUserIdentity.setVisibility(seatBean.getUserIdentity() == 1 ? View.VISIBLE : View.GONE);
                }
                holder.tvUserName.setText(seatBean.getNickname());
                ImageLoader.loadNetImage(holder.ivAvatar.getContext(), seatBean.getAvatar(), R.mipmap.ava_default, holder.ivAvatar);
                holder.llGiftNum.setVisibility(isShowGiftNum ? View.VISIBLE : View.INVISIBLE);
                holder.tvGiftNum.setText(seatBean.getGiftNum());
                String avatarFrameImage = seatBean.getAvatarFrameEffects();
                String speakStopEffects = seatBean.getSpeakStopEffects();
                if (ObjectUtils.isEmpty(speakStopEffects)) {
                    speakStopEffects = URL_HEADER_EFFECTS;
                    seatBean.setSpeakStopEffects(speakStopEffects);
                }
                if (ObjectUtils.isNotEmpty(speakStopEffects)) {
                    holder.ivAvatarAperture.loadEffect(new SvgaGiftBean(speakStopEffects, ""));
                }
                holder.ivAvatarAperture.setVisibility(View.INVISIBLE);
                if (ObjectUtils.isNotEmpty(avatarFrameImage)) {
                    holder.ivSvga.setVisibility(View.VISIBLE);
                    holder.ivSvga.loadEffect(new SvgaGiftBean(avatarFrameImage, ""));
                } else {
                    holder.ivSvga.setVisibility(View.INVISIBLE);
                }
                int sex = seatBean.getSex();
                holder.ivSex.setVisibility(sex > 0 ? View.VISIBLE : View.GONE);
                holder.ivSex.setImageResource(sex == 1 ? R.mipmap.ic_sex_man : R.mipmap.ic_sex_woman);
                LinkedList<String> wheatGifs = seatBean.getWheatGifs();
                if (ObjectUtils.isNotEmpty(wheatGifs)) {
                    holder.ivWheatGif.setVisibility(View.VISIBLE);
                    loadGif(seatBean, holder.ivWheatGif);
                } else {
                    holder.ivWheatGif.setImageDrawable(null);
                    holder.ivWheatGif.setVisibility(View.GONE);
                }
            }
            updatePkInfo(seatBean, viewHolder);
            applyAudioPkHostHeaderVisibility(holder);
        }
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, RoomSeatBean item, @NonNull List<?> payloads) {
        super.convert(holder, item, payloads);
        if (holder instanceof HostViewHolder && !payloads.isEmpty()) {
            if (payloads.contains("isShowGiftNum")) {
                String userId = item.getUserId();
                if (ObjectUtils.isEmpty(userId)) {
                    ((HostViewHolder) holder).llGiftNum.setVisibility(View.INVISIBLE);
                    return;
                }
                ((HostViewHolder) holder).llGiftNum.setVisibility(isShowGiftNum ? View.VISIBLE : View.INVISIBLE);
                ((HostViewHolder) holder).tvGiftNum.setText(item.getGiftNum());
            } else if (payloads.contains("isSealWheat")) {
                int isSeal = item.getIsSeal();
                if (isSeal == 0) {
                    ((HostViewHolder) holder).ivAvatar.setImageResource(R.mipmap.ic_room_default_wheat);
                } else {
                    ((HostViewHolder) holder).ivAvatar.setImageResource(R.mipmap.icon_room_lock_wheat);
                }
            } else if (payloads.contains("userIdentity")) {
                // 管理角标：仅有人在麦且为管理员时显示，其余一律隐藏（含复用残留）
                boolean showBadge = ObjectUtils.isNotEmpty(item.getUserId()) && item.getUserIdentity() == 1;
                ((HostViewHolder) holder).ivUserIdentity.setVisibility(showBadge ? View.VISIBLE : View.GONE);
            } else if (payloads.contains("isShowAperture")) {
                String speakStopEffects = item.getSpeakStopEffects();
                if (ObjectUtils.isNotEmpty(speakStopEffects) && item.isShowAvatarAperture() && item.getIsOpen() == 1) {
                    if (((HostViewHolder) holder).ivAvatarAperture.getVisibility() != View.VISIBLE) {
                        ((HostViewHolder) holder).ivAvatarAperture.setVisibility(View.VISIBLE);
                        ((HostViewHolder) holder).ivAvatarAperture.loadEffect(new SvgaGiftBean(speakStopEffects, ""));
                    }
//                if (ObjectUtils.isNotEmpty(speakStopEffects) && item.isShowAvatarAperture() && item.getIsOpen() == 1) {
//                    if (ivAvatarAperture.getVisibility() != View.VISIBLE) {
//                        ivAvatarAperture.setVisibility(View.VISIBLE);
//                        ivAvatarAperture.loadEffect(new SvgaGiftBean(speakStopEffects, ""));
//                    }
                } else {
                    ((HostViewHolder) holder).ivAvatarAperture.setVisibility(View.INVISIBLE);
                }
            } else if (payloads.contains("isOpenMic")) {
                ((HostViewHolder) holder).ivMicStatus.setSelected(item.getIsOpen() == 1);
                String speakStopEffects = item.getSpeakStopEffects();
                if (ObjectUtils.isNotEmpty(speakStopEffects) && item.isShowAvatarAperture() && item.getIsOpen() == 1) {
                    if (((HostViewHolder) holder).ivAvatarAperture.getVisibility() != View.VISIBLE) {
                        ((HostViewHolder) holder).ivAvatarAperture.setVisibility(View.VISIBLE);
                        ((HostViewHolder) holder).ivAvatarAperture.loadEffect(new SvgaGiftBean(speakStopEffects, ""));
                    }
                } else {
                    ((HostViewHolder) holder).ivAvatarAperture.setVisibility(View.INVISIBLE);
                }
            } else if (payloads.contains("updateInfo")) {
                String giftNum = item.getGiftNum();
                ((HostViewHolder) holder).tvGiftNum.setText(giftNum);
                if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 4
                        && ObjectUtils.isEmpty(item.getUserId())) {
                    int barleyNum = item.getBarleyNum();
                    String boundUserId = item.getBoundUserId();
                    int isSeal = item.getIsSeal();
                    if (barleyNum == 0) {
                        ((HostViewHolder) holder).tvUserName.setText("主持位");
                        if (isSeal == 0) {
                            ((HostViewHolder) holder).ivAvatar.setImageResource(R.mipmap.ic_room_default_wheat);
                        } else {
                            ((HostViewHolder) holder).ivAvatar.setImageResource(R.mipmap.icon_room_lock_wheat);
                        }
                    } else {
                        if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 4) {
                            if (ObjectUtils.isNotEmpty(boundUserId)) {
                                String boundUserName = item.getBoundUserName();
                                ((HostViewHolder) holder).tvUserName.setText(boundUserName);
                                ((HostViewHolder) holder).ivAvatar.setImageResource(R.mipmap.ic_radio_bind_wheat);
                            } else {
                                if (barleyNum == 1) {
                                    ((HostViewHolder) holder).tvUserName.setText("星钻麦位");
                                } else if (barleyNum == 2) {
                                    ((HostViewHolder) holder).tvUserName.setText("黄金麦位");
                                } else if (barleyNum == 3) {
                                    ((HostViewHolder) holder).tvUserName.setText("白银麦位");
                                } else if (barleyNum == 4) {
                                    ((HostViewHolder) holder).tvUserName.setText("青铜麦位");
                                } else {
                                    ((HostViewHolder) holder).tvUserName.setText(String.format("%s号麦", barleyNum));
                                }
                                if (isSeal == 0) {
                                    ((HostViewHolder) holder).ivAvatar.setImageResource(R.mipmap.ic_room_default_wheat);
                                } else {
                                    ((HostViewHolder) holder).ivAvatar.setImageResource(R.mipmap.icon_room_lock_wheat);
                                }
                            }
                        } else {
                            ((HostViewHolder) holder).tvUserName.setText(String.format("%s号麦", barleyNum));
                            if (isSeal == 0) {
                                ((HostViewHolder) holder).ivAvatar.setImageResource(R.mipmap.ic_room_default_wheat);
                            } else {
                                ((HostViewHolder) holder).ivAvatar.setImageResource(R.mipmap.icon_room_lock_wheat);
                            }
                        }
                    }
                }
            } else if (payloads.contains("showWheatGif")) {
                loadGif(item, ((HostViewHolder) holder).ivWheatGif);
            } else if (payloads.contains("updatePkInfo")) {
                updatePkInfo(item, holder);
            }
        }
        if (holder instanceof HostViewHolder) {
            applyAudioPkHostHeaderVisibility((HostViewHolder) holder);
        }
    }

    private void initHostView(HostViewHolder viewHolder) {
        // 主持位特有配置
        setViewSize(viewHolder, 75, 60);
    }

    private void initSpecialView(HostViewHolder viewHolder) {
        // 双麦位配置
        setViewSize(viewHolder, 75, 60);
    }

    private void initNormalView(HostViewHolder viewHolder) {
        //普通麦位
        setViewSize(viewHolder, 59, 47);
    }

    private void setViewSize(HostViewHolder holder, int svgaDp, int avatarDp) {

        ViewGroup.LayoutParams svgaParams = holder.ivSvga.getLayoutParams();
        svgaParams.width = SizeUtils.dp2px(svgaDp);
        svgaParams.height = SizeUtils.dp2px(svgaDp);

        ViewGroup.LayoutParams avatarApertureLayoutParamsParams = holder.ivAvatarAperture.getLayoutParams();
        avatarApertureLayoutParamsParams.width = SizeUtils.dp2px(svgaDp);
        avatarApertureLayoutParamsParams.height = SizeUtils.dp2px(svgaDp);

        ViewGroup.LayoutParams avatarParams = holder.ivAvatar.getLayoutParams();
        avatarParams.width = SizeUtils.dp2px(avatarDp);
        avatarParams.height = SizeUtils.dp2px(avatarDp);
    }

    /**
     * 是否显示礼物值
     *
     * @param isShowGiftNum
     */
    public void setShowGiftNum(boolean isShowGiftNum) {
        this.isShowGiftNum = isShowGiftNum;
        notifyItemRangeChanged(0, getData().size(), "isShowGiftNum");
    }

    /**
     * 更新单条数据
     *
     * @param userId
     * @param data
     * @param type   1上麦，2下麦
     */
    public void updateItem(String userId, List<RoomSeatBean> data, int type) {
        if (type == 1) {//上麦
            boolean isRefresh = false;
            for (RoomSeatBean datum : data) {
                String userId1 = datum.getUserId();
                String id1 = datum.getId();
                if (userId.equals(userId1)) {
                    int barleyNum = datum.getBarleyNum();
                    if (barleyNum == 0 && RoomDataManager.getInstance().getRoomDetails().getRoomType() == 4) {
                        isRefresh = true;
                        break;
                    } else {
                        for (int i = 0; i < getData().size(); i++) {
                            String id = getData().get(i).getId();
                            if (id1.equals(id)) {
                                setData(i, datum);
                                break;
                            }
                        }
                    }
                }
            }
            if (isRefresh) {
                for (RoomSeatBean datum : data) {
                    for (int i = 0; i < getData().size(); i++) {
                        if (datum.getId().equals(getData().get(i).getId())) {
                            setData(i, datum);
                        }
                    }
                }
            }
        } else {//下麦
            for (int i = 0; i < getData().size(); i++) {
                int barleyNum = getData().get(i).getBarleyNum();
                if (barleyNum == 0 && RoomDataManager.getInstance().getRoomDetails().getRoomType() == 4) {
                    String id = getData().get(i).getId();
                    for (RoomSeatBean datum : data) {
                        String id1 = datum.getId();
                        if (id.equals(id1)) {
                            setData(i, datum);
                            break;
                        }
                    }
                } else {
                    String userId1 = getData().get(i).getUserId();
                    if (userId.equals(userId1)) {
                        String id = getData().get(i).getId();
                        for (RoomSeatBean datum : data) {
                            String id1 = datum.getId();
                            if (id.equals(id1)) {
                                setData(i, datum);
                                break;
                            }
                        }
                    }
                }
            }
        }
    }

    /**
     * 解，封麦位
     *
     * @param type
     * @param wheatId
     */
    public void updateItem(int type, String wheatId) {
        for (int i = 0; i < getData().size(); i++) {
            RoomSeatBean roomSeatBean = getData().get(i);
            String id = roomSeatBean.getId();
            if (wheatId.equals(id)) {
                roomSeatBean.setIsSeal(type);
                notifyItemChanged(i, "isSealWheat");
                break;
            }
        }
    }

    /**
     * 是否显示光圈
     *
     * @param items
     */
    public void isShowAvatarAperture(ArrayList<TRTCCloudDef.TRTCVolumeInfo> items) {
        for (TRTCCloudDef.TRTCVolumeInfo item : items) {
            String userId = item.userId;
            int volume = item.volume;
            for (int i = 0; i < getData().size(); i++) {
                RoomSeatBean roomSeatBean = getData().get(i);
                if (userId.equals(roomSeatBean.getUserId())) {
                    roomSeatBean.setShowAvatarAperture(volume >= 20);
                    notifyItemChanged(i, "isShowAperture");
                    break;
                }
            }
        }
    }

    public void setMicStatus(String userId, boolean isOpenMic) {
        for (int i = 0; i < getData().size(); i++) {
            RoomSeatBean roomSeatBean = getData().get(i);
            if (userId.equals(roomSeatBean.getUserId())) {
                roomSeatBean.setIsOpen(isOpenMic ? 1 : 0);
                notifyItemChanged(i, "isOpenMic");
                break;
            }
        }
    }

    /**
     * 设为/取消管理员后局部刷新管理角标
     */
    public void setUserIdentity(String userId, int userIdentity) {
        for (int i = 0; i < getData().size(); i++) {
            RoomSeatBean roomSeatBean = getData().get(i);
            if (ObjectUtils.isNotEmpty(roomSeatBean.getUserId()) && userId.equals(roomSeatBean.getUserId())) {
                roomSeatBean.setUserIdentity(userIdentity);
                notifyItemChanged(i, "userIdentity");
                break;
            }
        }
    }

    /**
     * 更新礼物值
     *
     * @param data
     */
    public void setWheatInfo(List<RoomSeatBean> data) {
        for (RoomSeatBean datum : data) {
            String wheatId = datum.getId();
            for (RoomSeatBean dataItem : getData()) {
                String barleyNum = dataItem.getId();
                if (wheatId.equals(barleyNum)) {
                    dataItem.setGiftNum(datum.getGiftNum());
                    dataItem.setBoundExpireTime(datum.getBoundExpireTime());
                    dataItem.setBoundUserId(datum.getBoundUserId());
                    dataItem.setBoundUserName(datum.getBoundUserName());
                    break;
                }
            }
        }
        notifyItemRangeChanged(0, getData().size(), "updateInfo");
    }

    /**
     * 更新pk信息
     *
     * @param seatBean
     * @param viewHolder
     */
    private void updatePkInfo(RoomSeatBean seatBean, BaseViewHolder viewHolder) {
        int teamSign = seatBean.getTeamSign();
        ImageView ivPkTeam = viewHolder.getView(R.id.iv_pk_team_tips);
        RoundedImageView ivAvatar = viewHolder.getView(R.id.iv_avatar);
        ivPkTeam.setVisibility(teamSign >= 0 ? View.VISIBLE : View.GONE);
        if (teamSign == 0) {//红队
            ivPkTeam.setImageResource(R.mipmap.ic_red_tips);
            ivAvatar.setBorderColor(ColorUtils.getColor(R.color.color_CF2121));
            ivAvatar.setBorderWidth(0.75f);
        } else if (teamSign == 1) {//蓝队
            ivPkTeam.setImageResource(R.mipmap.ic_blue_tips);
            ivAvatar.setBorderColor(ColorUtils.getColor(R.color.color_0AB0FF));
            ivAvatar.setBorderWidth(0.75f);
        } else {
            ivAvatar.setBorderWidth(0f);
        }
    }

    /**
     * 音频 PK 时，进度条下方已经分别展示两位主播的头像与各自礼物值，
     * 此处隐藏麦位上重复的房主头像 / 名字 / 礼物总值，避免出现"两份人数、两份礼物"。
     */
    private void applyAudioPkHostHeaderVisibility(HostViewHolder holder) {
        int position = holder.getLayoutPosition();
        if (RoomDataManager.getInstance().getRoomDetails() == null
                || RoomDataManager.getInstance().getRoomDetails().getRoomType() != 2
                || !RoomDataManager.getInstance().isPKMode()) {
            return;
        }
        // 音频 PK 时，双方礼物值统一显示在顶部 PK 条里（我方/对方 礼物X），
        // 麦位上不再重复显示每个麦位的礼物数。这里对所有麦位生效，
        // 不只是房主位，否则对方主播的麦位还会单独露出一个礼物数。
        holder.llGiftNum.setVisibility(View.GONE);
        if (position != 0) {
            return;
        }
        holder.ivAvatar.setVisibility(View.GONE);
        holder.tvUserName.setVisibility(View.GONE);
        holder.ivSvga.setVisibility(View.GONE);
        holder.ivAvatarAperture.setVisibility(View.GONE);
        holder.ivMicStatus.setVisibility(View.GONE);
        holder.ivWheatGif.setVisibility(View.GONE);
        holder.ivUserIdentity.setVisibility(View.GONE);
        holder.ivSex.setVisibility(View.GONE);
        holder.tvNum.setVisibility(View.GONE);
        holder.ivRoomHell.setVisibility(View.GONE);
        holder.getView(R.id.iv_pk_team_tips).setVisibility(View.GONE);
        // 礼物值改为在 PK 进度条里各算各的，这里不再显示总数
        holder.llGiftNum.setVisibility(View.GONE);
    }

    /**
     * Rebind the host row when entering or leaving audio PK.
     */
    public void refreshAudioPkHostHeader() {
        boolean shouldHide = RoomDataManager.getInstance().getRoomDetails() != null
                && RoomDataManager.getInstance().getRoomDetails().getRoomType() == 2
                && RoomDataManager.getInstance().isPKMode();
        if (audioPkHeaderHidden == shouldHide) {
            return;
        }
        audioPkHeaderHidden = shouldHide;
        if (getData() != null && !getData().isEmpty()) {
            notifyItemRangeChanged(0, getData().size());
        }
    }

    public void setWheatAllInfo(List<RoomSeatBean> data) {
        for (RoomSeatBean datum : data) {
            String id1 = datum.getId();
            List<RoomSeatBean> data1 = getData();
            for (int i = 0; i < data1.size(); i++) {
                RoomSeatBean seatBean = data1.get(i);
                String id = seatBean.getId();
                if (id1.equals(id)) {
                    setData(i, datum);
                }
            }
        }
        notifyItemRangeChanged(0, getData().size());
    }

    /**
     * 切换麦位
     *
     * @param from
     * @param to
     */
    public void switchWheat(RoomSeatBean from, RoomSeatBean to) {
        List<RoomSeatBean> data = getData();
        LinkedList<String> wheatGifs = new LinkedList<>();
        for (int i = 0; i < data.size(); i++) {
            wheatGifs = data.get(i).getWheatGifs();
            String id = data.get(i).getId();
            if (id.equals(from.getId())) {
                setData(i, from);
                break;
            }
        }
        for (int i = 0; i < data.size(); i++) {
            String id = data.get(i).getId();
            if (id.equals(to.getId())) {
                to.setWheatGifs(wheatGifs);
                setData(i, to);
                break;
            }
        }
    }

    public void loadGif(RoomSeatBean roomSeatBean, ImageView imageView) {
        String wheatGif = roomSeatBean.getWheatGifs().peek();
        if (ObjectUtils.isNotEmpty(wheatGif)) {
            imageView.setVisibility(View.VISIBLE);
            imageView.measure(0, 0);
            imageView.post(() -> Glide.with(imageView.getContext())
                    .asGif()
                    .skipMemoryCache(true)
                    .diskCacheStrategy(DiskCacheStrategy.AUTOMATIC)
                    .load(wheatGif)
                    .override(imageView.getMeasuredWidth(), imageView.getMeasuredHeight())
                    .listener(new RequestListener<GifDrawable>() {
                        @Override
                        public boolean onLoadFailed(@Nullable GlideException e, @Nullable Object model, @NonNull Target<GifDrawable> target, boolean isFirstResource) {
                            gifPlayEnd(roomSeatBean, imageView);
                            return false;
                        }

                        @Override
                        public boolean onResourceReady(@NonNull GifDrawable resource, @NonNull Object model, Target<GifDrawable> target, @NonNull DataSource dataSource, boolean isFirstResource) {
                            resource.registerAnimationCallback(new Animatable2Compat.AnimationCallback() {
                                @Override
                                public void onAnimationStart(Drawable drawable) {
                                    super.onAnimationStart(drawable);
                                }

                                @Override
                                public void onAnimationEnd(Drawable drawable) {
                                    gifPlayEnd(roomSeatBean, imageView);
                                }
                            });
                            resource.setLoopCount(1);
                            resource.start();
                            return false;
                        }
                    }).into(imageView));
        } else {
            Glide.with(imageView).clear(imageView);
            imageView.setVisibility(View.GONE);
        }
    }

    public void showWheatGif(String gifUrl, String wheatId, String userId) {
        for (int i = 0; i < getData().size(); i++) {
            RoomSeatBean roomSeatBean = getData().get(i);
            String id = roomSeatBean.getId();
            if (wheatId.equals(id) && userId.equals(roomSeatBean.getUserId())) {
                roomSeatBean.addWheatGif(gifUrl);
                if (roomSeatBean.getWheatGifs().size() == 1) {
                    notifyItemChanged(i, "showWheatGif");
                }
                break;
            }
        }
    }

    /**
     * 麦位表情播放结束
     *
     * @param roomSeatBean
     * @param imageView
     */
    private void gifPlayEnd(RoomSeatBean roomSeatBean, ImageView imageView) {
        roomSeatBean.getWheatGifs().poll();
        String gif = roomSeatBean.getWheatGifs().peek();
        if (ObjectUtils.isNotEmpty(gif)) {
            imageView.setVisibility(View.VISIBLE);
            loadGif(roomSeatBean, imageView);
        } else {
            imageView.setImageDrawable(null);
            imageView.setVisibility(View.GONE);
        }
    }

    /**
     * 切换相亲房
     */
    public void switchRoomBlind() {
        if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 7) {
            RoomSeatBean roomSeatBean = new RoomSeatBean();
            roomSeatBean.setId("-1");
            getData().add(1, new RoomSeatBean());
        } else {
            getData().remove(1);
        }
        notifyDataSetChanged();
    }

    /**
     * 设置麦位红蓝方
     *
     * @param directPkUserList
     */
    public void setPkWheatInfo(List<PkInfoBean.DirectPkUserListDTO> directPkUserList) {
        if (ObjectUtils.isNotEmpty(directPkUserList)) {
            for (PkInfoBean.DirectPkUserListDTO directPkUserListDTO : directPkUserList) {
                String positionId = directPkUserListDTO.getPositionId();
                for (int i = 0; i < getData().size(); i++) {
                    String id = getData().get(i).getId();
                    if (id.equals(positionId)) {
                        getData().get(i).setTeamSign(directPkUserListDTO.getTeamSign());
                        LogUtils.e("updatePkInfo" + i);
                        break;
                    }
                }
            }
            notifyDataSetChanged();
        } else {
            for (RoomSeatBean datum : getData()) {
                if (datum.getTeamSign() >= 0) {
                    datum.setTeamSign(-1);
                    notifyItemChanged(getData().indexOf(datum), "updatePkInfo");
                }
            }
        }
    }

    public void setOnWheatClickListener(OnWheatClickListener onWheatClickListener) {
        this.onWheatClickListener = onWheatClickListener;
    }

    public interface OnWheatClickListener {
        void onWheatClick(RoomSeatBean seatBean);

        void onBlindTips(String config);
    }
}
