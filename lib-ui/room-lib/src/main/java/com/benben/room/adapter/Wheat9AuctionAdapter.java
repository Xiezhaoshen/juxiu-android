package com.benben.room.adapter;

import static com.benben.frame.base.app.BaseRequestApi.URL_HEADER_EFFECTS;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.PatUserBean;
import com.benben.bean.RoomSeatBean;
import com.benben.bean.StartPatBean;
import com.benben.bean.SvgaGiftBean;
import com.benben.room.R;
import com.benben.room.widget.room.RoomDataManager;
import com.benben.widget.effect.EffectSingView;
import com.blankj.utilcode.util.ObjectUtils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.trtc.TRTCCloudDef;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class Wheat9AuctionAdapter extends BaseMultiItemQuickAdapter<RoomSeatBean, BaseViewHolder> {
    public static final int VIEW_TYPE_WHEAT = 1; // 主持位
    public static final int VIEW_TYPE_AUCTION = 2; // 拍卖信息
    private boolean isShowGiftNum = true;
    public OnWheatClickListener onWheatClickListener;

    public Wheat9AuctionAdapter(boolean isShowGiftNum) {
        this.isShowGiftNum = isShowGiftNum;
        addItemType(VIEW_TYPE_WHEAT, R.layout.item_room_wheat);
        addItemType(VIEW_TYPE_AUCTION, R.layout.item_room_auction_details);
    }


    public static class HostViewHolder extends BaseViewHolder {

        private final TextView tvNum;
        private final TextView tvUserName;
        private final RoundedImageView ivAvatar;
        private final LinearLayout llGiftNum;
        private final EffectSingView ivSvga;
        private final EffectSingView ivAvatarAperture;
        private final TextView tvGiftNum;
        private final TextView ivRoomHell;
        private final ImageView ivMicStatus;
        private final ImageView ivSex;
        private final ImageView ivWheatGif;

        public HostViewHolder(@NonNull View viewHolder) {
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
            ivSex = viewHolder.findViewById(R.id.iv_sex);
            ivWheatGif = viewHolder.findViewById(R.id.iv_wheat_gif);
            viewHolder.setBackgroundResource(R.drawable.shape_white50_8radius);
        }
    }

    public static class DetailsViewHolder extends BaseViewHolder {

        private final TextView tvRelaName;
        private final TextView tvRelaTime;
        private final ImageView ivGiftCover;
        private final TextView tvGiftName;
        private final LinearLayout llMoreUser;
        private final RoomUserPatAdapter roomUserPatAdapter;
        private final TextView tv1;
        private final TextView tv2;
        private final TextView tv3;
        private final TextView tv4;
        private final Handler handler = new Handler(Looper.getMainLooper());
        private StartPatBean.PatDetailDTO currentPatDetail;
        private final Runnable countdownRunnable;
        private boolean isCountdownRunning;

        public DetailsViewHolder(@NonNull View view) {
            super(view);
            tvRelaName = view.findViewById(R.id.tv_rela_name);
            tvRelaTime = view.findViewById(R.id.tv_rela_time);
            ivGiftCover = view.findViewById(R.id.iv_gift_cover);
            tvGiftName = view.findViewById(R.id.tv_gift_name);
            RecyclerView rvUserPat = view.findViewById(R.id.rv_user_pat);
            tv1 = view.findViewById(R.id.tv1);
            tv2 = view.findViewById(R.id.tv2);
            tv3 = view.findViewById(R.id.tv3);
            tv4 = view.findViewById(R.id.tv4);
            llMoreUser = view.findViewById(R.id.ll_more_user);
            roomUserPatAdapter = new RoomUserPatAdapter();
            rvUserPat.setAdapter(roomUserPatAdapter);
            countdownRunnable = new Runnable() {
                @Override
                public void run() {
                    if (currentPatDetail != null) {
                        long seconds = currentPatDetail.getRemainingTime();
                        if (seconds > 0) {
                            seconds--;
                            currentPatDetail.setRemainingTime(seconds);
                            formatAndDisplayTime(seconds);
                            handler.postDelayed(this, 1000);
                        }
                    }
                }
            };
        }

        private void formatAndDisplayTime(long totalSeconds) {
            String timeStr = currentPatDetail.formatSecondsToHHMMSS(totalSeconds);
            if (timeStr.length() >= 4) {
                tv1.setText(String.valueOf(timeStr.charAt(0)));
                tv2.setText(String.valueOf(timeStr.charAt(1)));
                tv3.setText(String.valueOf(timeStr.charAt(2)));
                tv4.setText(String.valueOf(timeStr.charAt(3)));
            }
        }

        public void setPatDetail(StartPatBean.PatDetailDTO patDetail) {
            this.currentPatDetail = patDetail;
            if (patDetail != null) {
                String remainSecondsNum = patDetail.getRemainSecondsNum();
                patDetail.setRemainingTime(ObjectUtils.isNotEmpty(remainSecondsNum) ? Long.parseLong(remainSecondsNum) : 0);
                String dayNum = patDetail.getDayNum();
                tvRelaTime.setText(String.format("周期：%s天", dayNum));
                String relationName = patDetail.getRelationName();
                tvRelaName.setText(relationName);
                String giftImage = patDetail.getGiftImage();
                ImageLoader.loadNetImage(ivGiftCover.getContext(), giftImage, ivGiftCover);
                String giftNum = patDetail.getGiftNum();
                String giftName = patDetail.getGiftName();
                tvGiftName.setText(String.format("%sx%s", giftName, giftNum));
                startCountdown();
                List<PatUserBean> patUserBeans = patDetail.getPatUserBeans();
                if (patUserBeans != null) {
                    roomUserPatAdapter.setList(patUserBeans);
                }
            } else {
                tvRelaTime.setText("周期：- 天");
                tvRelaName.setText("-");
                ivGiftCover.setImageDrawable(null);
                tvGiftName.setText("");
                roomUserPatAdapter.setList(new ArrayList<>());
                stopCountdown();
            }
        }

        private void startCountdown() {
            if (!isCountdownRunning && currentPatDetail != null) {
                isCountdownRunning = true;
                handler.post(countdownRunnable);
            }
        }

        private void stopCountdown() {
            handler.removeCallbacks(countdownRunnable); // 移除倒计时任务
            isCountdownRunning = false;
            tv1.setText("0");
            tv2.setText("0");
            tv3.setText("0");
            tv4.setText("0");
        }
    }

    @NonNull
    @Override
    public BaseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == VIEW_TYPE_WHEAT) {
            return new HostViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_room_wheat, parent, false));
        } else {
            return new DetailsViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_room_auction_details, parent, false));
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
        int position = viewHolder.getLayoutPosition();
        int itemViewType = getItemViewType(position);
        if (itemViewType == VIEW_TYPE_WHEAT) {
            HostViewHolder holder = (HostViewHolder) viewHolder;
            String userId = seatBean.getUserId();
            holder.ivAvatar.setOnClickListener(v -> {
                if (onWheatClickListener != null) {
                    onWheatClickListener.onWheatClick(seatBean);
                }
            });
            //当前麦位没有用户上麦
            if (ObjectUtils.isEmpty(userId)) {
                holder.ivWheatGif.setImageDrawable(null);
                holder.ivWheatGif.setVisibility(View.GONE);
                holder.ivMicStatus.setVisibility(View.GONE);
                holder.ivRoomHell.setVisibility(View.GONE);
                holder.tvNum.setVisibility(View.GONE);
                holder.ivSex.setVisibility(View.GONE);
                int barleyNum = seatBean.getBarleyNum();
                holder.tvNum.setText(String.format("%s", barleyNum));
                holder.tvUserName.setText(String.format("%s号麦", barleyNum));
                //是否封麦
                int isSeal = seatBean.getIsSeal();
                if (isSeal == 0) {
                    holder.ivAvatar.setImageResource(R.mipmap.ic_room_default_wheat);
                } else {
                    holder.ivAvatar.setImageResource(R.mipmap.icon_room_lock_wheat);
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
                    holder.ivRoomHell.setVisibility(b ? View.VISIBLE : View.GONE);
                    holder.tvNum.setVisibility(View.GONE);
                } else {
                    int barleyNum = seatBean.getBarleyNum();
                    holder.tvNum.setVisibility(View.VISIBLE);
                    holder.tvNum.setText(String.format("%s", barleyNum));
                    holder.ivRoomHell.setVisibility(View.GONE);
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
        } else if (itemViewType == VIEW_TYPE_AUCTION) {
            DetailsViewHolder holder = (DetailsViewHolder) viewHolder;
            StartPatBean.PatDetailDTO patDetails = seatBean.getPatDetails();
            holder.setPatDetail(patDetails);
            holder.llMoreUser.setOnClickListener(view -> {
                StartPatBean.PatDetailDTO patDetails1 = getItem(holder.getLayoutPosition()).getPatDetails();
                if (onWheatClickListener != null && patDetails1 != null) {
                    onWheatClickListener.onPatUserClick(patDetails1);
                }
            });
        }
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, RoomSeatBean item, @NonNull List<?> payloads) {
        super.convert(holder, item, payloads);
        if (!payloads.isEmpty() && holder instanceof HostViewHolder) {
            if (getItemViewType(holder.getLayoutPosition()) == VIEW_TYPE_WHEAT) {
                if (payloads.contains("isShowGiftNum")) {
                    String userId = item.getUserId();
                    LinearLayout llGiftNum = holder.getView(R.id.ll_gift_num);
                    if (ObjectUtils.isEmpty(userId)) {
                        llGiftNum.setVisibility(View.INVISIBLE);
                        return;
                    }
                    TextView tvGiftNum = holder.getView(R.id.tv_gift_num);
                    llGiftNum.setVisibility(isShowGiftNum ? View.VISIBLE : View.INVISIBLE);
                    tvGiftNum.setText(item.getGiftNum());
                } else if (payloads.contains("isSealWheat")) {
                    RoundedImageView ivAvatar = holder.getView(R.id.iv_avatar);
                    int isSeal = item.getIsSeal();
                    if (isSeal == 0) {
                        ivAvatar.setImageResource(R.mipmap.ic_room_default_wheat);
                    } else {
                        ivAvatar.setImageResource(R.mipmap.icon_room_lock_wheat);
                    }
                } else if (payloads.contains("isShowAperture")) {
                    EffectSingView ivAvatarAperture = holder.getView(R.id.iv_avatar_aperture);
                    String speakStopEffects = item.getSpeakStopEffects();
                    if (ObjectUtils.isNotEmpty(speakStopEffects) && item.isShowAvatarAperture() && item.getIsOpen() == 1) {
                        if (ivAvatarAperture.getVisibility() != View.VISIBLE) {
                            ivAvatarAperture.setVisibility(View.VISIBLE);
                            ivAvatarAperture.loadEffect(new SvgaGiftBean(speakStopEffects, ""));
                        }
                    } else {
                        ivAvatarAperture.setVisibility(View.INVISIBLE);
                    }
                } else if (payloads.contains("isOpenMic")) {
                    ImageView ivMicStatus = holder.getView(R.id.iv_mic_status);
                    ivMicStatus.setSelected(item.getIsOpen() == 1);
                    EffectSingView ivAvatarAperture = holder.getView(R.id.iv_avatar_aperture);
                    String speakStopEffects = item.getSpeakStopEffects();
                    if (ObjectUtils.isNotEmpty(speakStopEffects) && item.isShowAvatarAperture() && item.getIsOpen() == 1) {
                        if (ivAvatarAperture.getVisibility() != View.VISIBLE) {
                            ivAvatarAperture.setVisibility(View.VISIBLE);
                            ivAvatarAperture.loadEffect(new SvgaGiftBean(speakStopEffects, ""));
                        }
                    } else {
                        ivAvatarAperture.setVisibility(View.INVISIBLE);
                    }
                } else if (payloads.contains("updateInfo")) {
                    TextView tvGiftNum = holder.getView(R.id.tv_gift_num);
                    String giftNum = item.getGiftNum();
                    tvGiftNum.setText(giftNum);
                } else if (payloads.contains("showWheatGif")) {
                    loadGif(item, ((HostViewHolder) holder).ivWheatGif);
                }
            }
        } else if (payloads.contains("updatePatUser") && holder instanceof DetailsViewHolder) {
            DetailsViewHolder detailsViewHolder = (DetailsViewHolder) holder;
            StartPatBean.PatDetailDTO patDetails = item.getPatDetails();
            List<PatUserBean> patUserBeans = Collections.emptyList();
            if (patDetails != null) {
                patUserBeans = patDetails.getPatUserBeans() == null ? new ArrayList<>() : patDetails.getPatUserBeans();
            }
            detailsViewHolder.roomUserPatAdapter.setList(patUserBeans);
        } else if (payloads.contains("patDetail") && holder instanceof DetailsViewHolder) {
            DetailsViewHolder detailsViewHolder = (DetailsViewHolder) holder;
            StartPatBean.PatDetailDTO patDetails = item.getPatDetails();
            detailsViewHolder.setPatDetail(patDetails);
            ((DetailsViewHolder) holder).llMoreUser.setOnClickListener(view -> {
                StartPatBean.PatDetailDTO patDetails1 = getItem(holder.getLayoutPosition()).getPatDetails();
                if (onWheatClickListener != null) {
                    onWheatClickListener.onPatUserClick(patDetails1);
                }
            });
        }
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
            for (RoomSeatBean datum : data) {
                String userId1 = datum.getUserId();
                String id1 = datum.getId();
                if (userId.equals(userId1)) {
                    for (int i = 0; i < getData().size(); i++) {
                        String id = getData().get(i).getId();
                        if (id1.equals(id)) {
                            setData(i, datum);
                            break;
                        }
                    }
                }
            }
        } else {//下麦
            for (int i = 0; i < getData().size(); i++) {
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
            if (roomSeatBean.getUserId().equals(userId)) {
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
            int barleyNum = datum.getBarleyNum();
            for (RoomSeatBean dataItem : getData()) {
                int id = dataItem.getBarleyNum();
                if (barleyNum == id) {
                    dataItem.setGiftNum(datum.getGiftNum());
                }
            }
        }
        notifyItemRangeChanged(0, getData().size(), "updateInfo");
    }

    /**
     * 切换麦位
     *
     * @param from
     * @param to
     */
    public void switchWheat(RoomSeatBean from, RoomSeatBean to) {
        List<RoomSeatBean> data = getData();
        for (int i = 0; i < data.size(); i++) {
            String id = data.get(i).getId();
            if (id.equals(from.getId())) {
                setData(i, from);
                break;
            }
        }
        for (int i = 0; i < data.size(); i++) {
            String id = data.get(i).getId();
            if (id.equals(to.getId())) {
                setData(i, to);
                break;
            }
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
     * 更新拍拍排名
     *
     * @param data
     */
    public void setPatUser(List<PatUserBean> data) {
        for (RoomSeatBean datum : getData()) {
            if (datum.getItemType() == VIEW_TYPE_AUCTION) {
                StartPatBean.PatDetailDTO patDetails = datum.getPatDetails();
                if (patDetails != null) {
                    patDetails.setPatUserBeans(data);
                    notifyItemChanged(getData().indexOf(datum), "updatePatUser");
                }
                break;
            }
        }
    }

    public void setPatDetail(StartPatBean.PatDetailDTO patDetail) {
        for (RoomSeatBean datum : getData()) {
            int itemType = datum.getItemType();
            if (itemType == VIEW_TYPE_AUCTION) {
                datum.setPatDetails(patDetail);
                notifyItemChanged(getData().indexOf(datum), "patDetail");
                break;
            }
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

    public void setOnWheatClickListener(OnWheatClickListener onWheatClickListener) {
        this.onWheatClickListener = onWheatClickListener;
    }

    public interface OnWheatClickListener {
        void onWheatClick(RoomSeatBean seatBean);

        void onPatUserClick(StartPatBean.PatDetailDTO patDetailDTO);
    }
}
