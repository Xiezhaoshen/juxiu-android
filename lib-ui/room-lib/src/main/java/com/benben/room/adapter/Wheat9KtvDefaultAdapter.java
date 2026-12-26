package com.benben.room.adapter;

import static android.view.View.GONE;
import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;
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
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;

import com.allen.library.helper.ShapeBuilder;
import com.allen.library.shape.ShapeFrameLayout;
import com.benben.bean.RoomSeatBean;
import com.benben.bean.SvgaGiftBean;
import com.benben.room.R;
import com.benben.room.bean.PkInfoBean;
import com.benben.room.widget.room.RoomDataManager;
import com.benben.widget.effect.EffectSingView;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ScreenUtils;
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
import com.tencent.qcloud.tuikit.tuicallkit.utils.ImageLoader;
import com.tencent.trtc.TRTCCloudDef;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Wheat9KtvDefaultAdapter extends BaseQuickAdapter<RoomSeatBean, BaseViewHolder> {
    private static final int VIEW_TYPE_HOST = 1; // 主持位
    private static final int VIEW_TYPE_NORMAL = 2; // 普通麦位
    private static final int VIEW_TYPE_SPECIAL = 3; // 双麦位特殊类型
    private boolean isShowGiftNum = true;
    private boolean isBig;
    private OnWheatClickListener onWheatClickListener;

    public Wheat9KtvDefaultAdapter(boolean isShowGiftNum, boolean isBig) {
        super(R.layout.item_room_wheat_default);
        this.isShowGiftNum = isShowGiftNum;
        this.isBig = isBig;
    }

    @Override
    public int getItemViewType(int position) {
        int size = getData().size();
        if (size == 2 || size == 3) {
            return VIEW_TYPE_HOST;
        } else if (position == 0) {
            return VIEW_TYPE_HOST;
        } else {
            return VIEW_TYPE_NORMAL;
        }
    }

    @NonNull
    @Override
    public BaseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        BaseViewHolder viewHolder;
        switch (viewType) {
            default:
                View inflate1 = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_room_wheat_ktv_default, parent, false);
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
        private final RoundedImageView ivAvatar;
        private final ShapeFrameLayout flShapeView;
        private final TextView tvBarleyNum;
        private final TextView tvBarleyType;
        private final TextView tvGiftNum;
        private final TextView tvUserName;
        private final LinearLayout llGiftNum;
        private final EffectSingView ivSvga;
        private final EffectSingView ivAvatarAperture;
        private final ImageView ivMicStatus;

        public HostViewHolder(@NonNull View viewHolder, int viewType) {
            super(viewHolder);
            ivAvatar = viewHolder.findViewById(R.id.iv_avatar);
            flShapeView = viewHolder.findViewById(R.id.flShapeView);
            tvBarleyNum = viewHolder.findViewById(R.id.tv_barley_num);
            tvBarleyType = viewHolder.findViewById(R.id.tv_barley_type);
            tvUserName = viewHolder.findViewById(R.id.tv_user_name);
            llGiftNum = viewHolder.findViewById(R.id.ll_gift_num);
            tvGiftNum = viewHolder.findViewById(R.id.tv_gift_num);
            ivSvga = viewHolder.findViewById(R.id.iv_svga);
            ivAvatarAperture = viewHolder.findViewById(R.id.iv_avatar_aperture);
            ivMicStatus = viewHolder.findViewById(R.id.iv_mic_status);
            int screenWidth = ScreenUtils.getScreenWidth();
            if (!isBig) {
                screenWidth = screenWidth - SizeUtils.dp2px(64);
            }
            ViewGroup.LayoutParams layoutParams = viewHolder.getLayoutParams();
            if (viewType == VIEW_TYPE_HOST) {
                layoutParams.width = screenWidth / 2;
            } else {
                layoutParams.width = screenWidth / 4;
            }
            viewHolder.setLayoutParams(layoutParams);
        }

        public void bindData(HostViewHolder viewHolder, RoomSeatBean seatBean) {
            String userId = seatBean.getUserId();
            if (ObjectUtils.isNotEmpty(userId)) {
                String avatar = seatBean.getAvatar();
                ImageLoader.loadImage(viewHolder.ivAvatar.getContext(), viewHolder.ivAvatar, avatar, R.mipmap.ava_default);
                llGiftNum.setVisibility(isShowGiftNum ? VISIBLE : INVISIBLE);
                tvGiftNum.setText(seatBean.getGiftNum());

                String avatarFrameImage = seatBean.getAvatarFrameEffects();
                String speakStopEffects = seatBean.getSpeakStopEffects();
                if (ObjectUtils.isEmpty(speakStopEffects)) {
                    speakStopEffects = URL_HEADER_EFFECTS;
                    seatBean.setSpeakStopEffects(speakStopEffects);
                }
                if (ObjectUtils.isNotEmpty(speakStopEffects)) {
                    viewHolder.ivAvatarAperture.loadEffect(new SvgaGiftBean(speakStopEffects, ""));
                }
                viewHolder.ivAvatarAperture.setVisibility(INVISIBLE);
                if (ObjectUtils.isNotEmpty(avatarFrameImage)) {
                    viewHolder.ivSvga.setVisibility(View.VISIBLE);
                    viewHolder.ivSvga.loadEffect(new SvgaGiftBean(avatarFrameImage, ""));
                } else {
                    viewHolder.ivSvga.setVisibility(INVISIBLE);
                }
                viewHolder.ivMicStatus.setVisibility(View.VISIBLE);
                viewHolder.ivMicStatus.setSelected(seatBean.getIsOpen() == 1);

            } else {
                ivMicStatus.setVisibility(View.GONE);
                llGiftNum.setVisibility(INVISIBLE);
                int isSeal = seatBean.getIsSeal();
                if (isSeal == 0) {
                    viewHolder.ivAvatar.setImageResource(R.mipmap.ic_room_default_wheat);
                } else {
                    viewHolder.ivAvatar.setImageResource(R.mipmap.icon_room_lock_wheat);
                }
                viewHolder.ivSvga.stopPlayAnim();
                viewHolder.ivAvatarAperture.stopPlayAnim();
                viewHolder.ivSvga.setVisibility(INVISIBLE);
                viewHolder.ivAvatarAperture.setVisibility(INVISIBLE);
            }
            tvBarleyType.setVisibility(GONE);
            tvUserName.setVisibility(GONE);
            int layoutPosition = viewHolder.getLayoutPosition();
            if (!isBig) {
                if (layoutPosition == 0) {
                    ((HostViewHolder) viewHolder).tvBarleyType.setVisibility(VISIBLE);
                    ((HostViewHolder) viewHolder).tvBarleyType.setText("主播");
                }
            } else {
                if (ObjectUtils.isNotEmpty(userId)) {

                    int userIdentity = seatBean.getUserIdentity();
                    tvBarleyType.setVisibility(userIdentity == 0 ? VISIBLE : GONE);
                    tvBarleyType.setText(userIdentity == 0 ? "主播" : "");
                    tvUserName.setTextSize(userIdentity != 0 ? 8 : 12);
                    tvUserName.setVisibility(VISIBLE);
                    tvUserName.setText(seatBean.getNickname());
                    ViewGroup.LayoutParams layoutParams1 = ivMicStatus.getLayoutParams();
                    layoutParams1.height = SizeUtils.dp2px(userIdentity != 0 ? 12 : 20);
                    layoutParams1.width = SizeUtils.dp2px(userIdentity != 0 ? 12 : 20);
                    ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) llGiftNum.getLayoutParams();
//                    if (layoutPosition == 0) {
//                        layoutParams.topToTop = ConstraintLayout.LayoutParams.PARENT_ID;
//                        layoutParams.bottomToBottom = ConstraintLayout.LayoutParams.UNSET;
//                        layoutParams.topMargin = SizeUtils.dp2px(4);
//                    } else {
                    layoutParams.startToStart = ConstraintLayout.LayoutParams.PARENT_ID;
                    layoutParams.topToTop = ConstraintLayout.LayoutParams.UNSET;
                    layoutParams.bottomToBottom = ConstraintLayout.LayoutParams.PARENT_ID;
                    layoutParams.bottomMargin = SizeUtils.dp2px(4);
//                    }
                    llGiftNum.setLayoutParams(layoutParams);
                }
            }
            viewHolder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (onWheatClickListener != null) {
                        onWheatClickListener.onWheatClick(seatBean);
                    }
                }
            });
        }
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
        int layoutPosition = viewHolder.getLayoutPosition();
        int size = getData().size();
        int barleyNum = seatBean.getBarleyNum() + 1;
        ((HostViewHolder) viewHolder).tvBarleyNum.setText(barleyNum + "号");
        ShapeBuilder shapeBuilder = ((HostViewHolder) viewHolder).flShapeView.getShapeBuilder();
        ((HostViewHolder) viewHolder).tvBarleyType.setVisibility(GONE);
        if (size == 2) {
            if (layoutPosition == 0) {
                shapeBuilder.setShapeCornersTopLeftRadius(SizeUtils.dp2px(12));
                shapeBuilder.setShapeCornersBottomLeftRadius(SizeUtils.dp2px(12));
                shapeBuilder.setShapeCornersTopRightRadius(0);
                shapeBuilder.setShapeCornersBottomRightRadius(0);
            } else if (layoutPosition == 1) {
                shapeBuilder.setShapeCornersTopLeftRadius(0);
                shapeBuilder.setShapeCornersBottomLeftRadius(0);
                shapeBuilder.setShapeCornersTopRightRadius(SizeUtils.dp2px(12));
                shapeBuilder.setShapeCornersBottomRightRadius(SizeUtils.dp2px(12));
            }
        } else {
            if (layoutPosition == 0) {
                shapeBuilder.setShapeCornersTopLeftRadius(SizeUtils.dp2px(12));
                shapeBuilder.setShapeCornersBottomLeftRadius(SizeUtils.dp2px(12));
                shapeBuilder.setShapeCornersTopRightRadius(0);
                shapeBuilder.setShapeCornersBottomRightRadius(0);
            } else if (layoutPosition == 4) {
                shapeBuilder.setShapeCornersTopLeftRadius(0);
                shapeBuilder.setShapeCornersBottomLeftRadius(0);
                shapeBuilder.setShapeCornersTopRightRadius(SizeUtils.dp2px(12));
                shapeBuilder.setShapeCornersBottomRightRadius(0);
            } else if (layoutPosition == 6) {
                shapeBuilder.setShapeCornersTopLeftRadius(0);
                shapeBuilder.setShapeCornersBottomLeftRadius(0);
                shapeBuilder.setShapeCornersTopRightRadius(0);
                shapeBuilder.setShapeCornersBottomRightRadius(SizeUtils.dp2px(12));
            }
        }
        shapeBuilder.into(((HostViewHolder) viewHolder).flShapeView);
        ((HostViewHolder) viewHolder).bindData((HostViewHolder) viewHolder, seatBean);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, RoomSeatBean item, @NonNull List<?> payloads) {
        super.convert(holder, item, payloads);
        if (payloads.contains("isSealWheat")) {
            int isSeal = item.getIsSeal();
            if (isSeal == 0) {
                ((HostViewHolder) holder).ivAvatar.setImageResource(R.mipmap.ic_room_default_wheat);
            } else {
                ((HostViewHolder) holder).ivAvatar.setImageResource(R.mipmap.icon_room_lock_wheat);
            }
        } else if (payloads.contains("updateInfo")) {
            String giftNum = item.getGiftNum();
            ((HostViewHolder) holder).tvGiftNum.setText(giftNum);
        } else if (payloads.contains("isShowAperture")) {
            String speakStopEffects = item.getSpeakStopEffects();
            if (ObjectUtils.isNotEmpty(speakStopEffects) && item.isShowAvatarAperture() && item.getIsOpen() == 1) {
                if (((HostViewHolder) holder).ivAvatarAperture.getVisibility() != View.VISIBLE) {
                    ((HostViewHolder) holder).ivAvatarAperture.setVisibility(View.VISIBLE);
                    ((HostViewHolder) holder).ivAvatarAperture.loadEffect(new SvgaGiftBean(speakStopEffects, ""));
                }
            } else {
                ((HostViewHolder) holder).ivAvatarAperture.setVisibility(INVISIBLE);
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
                ((HostViewHolder) holder).ivAvatarAperture.setVisibility(INVISIBLE);
            }
        } else if (payloads.contains("isShowGiftNum")) {
            String userId = item.getUserId();
            if (ObjectUtils.isEmpty(userId)) {
                ((HostViewHolder) holder).llGiftNum.setVisibility(INVISIBLE);
            } else {
                ((HostViewHolder) holder).llGiftNum.setVisibility(isShowGiftNum ? View.VISIBLE : INVISIBLE);
                ((HostViewHolder) holder).tvGiftNum.setText(item.getGiftNum());
            }
        }
    }

    private void initHostView(HostViewHolder viewHolder) {
        // 主持位特有配置
        setViewSize(viewHolder, isBig ? 120 : 77, isBig ? 96 : 77);
    }

    private void initSpecialView(HostViewHolder viewHolder) {
        // 双麦位配置
        setViewSize(viewHolder, 113, 90);
    }

    private void initNormalView(HostViewHolder viewHolder) {
        //普通麦位
        setViewSize(viewHolder, isBig ? 58 : 22, isBig ? 46 : 22);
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
        notifyDataSetChanged();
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
     * 更新礼物值
     *
     * @param data
     */
    public void setWheatInfo(List<RoomSeatBean> data) {
        for (RoomSeatBean datum : data) {
            String barleyNum1 = datum.getId();
            for (RoomSeatBean dataItem : getData()) {
                String barleyNum = dataItem.getId();
                if (barleyNum1.equals(barleyNum)) {
                    dataItem.setGiftNum(datum.getGiftNum());
                    dataItem.setBoundExpireTime(datum.getBoundExpireTime());
                    dataItem.setBoundUserId(datum.getBoundUserId());
                    dataItem.setBoundUserName(datum.getBoundUserName());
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
        ivPkTeam.setVisibility(teamSign >= 0 ? VISIBLE : GONE);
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
            imageView.setVisibility(VISIBLE);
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
            imageView.setVisibility(GONE);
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
            imageView.setVisibility(VISIBLE);
            loadGif(roomSeatBean, imageView);
        } else {
            imageView.setImageDrawable(null);
            imageView.setVisibility(GONE);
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
