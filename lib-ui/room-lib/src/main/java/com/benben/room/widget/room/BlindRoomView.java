package com.benben.room.widget.room;

import static com.benben.frame.base.app.BaseRequestApi.URL_HEADER_EFFECTS;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.RoomSeatBean;
import com.benben.bean.SvgaGiftBean;
import com.benben.frame.base.manager.AccountManger;
import com.benben.room.R;
import com.benben.room.bean.OperateWheatBean;
import com.benben.room.bean.UpWheatBean;
import com.benben.room.databinding.ItemRoomBlindWheatBinding;
import com.benben.room.databinding.LayoutBlindBinding;
import com.benben.room.pop.OperateWheatPop;
import com.benben.room.widget.room.interfaces.RoomWheatListener;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.lxj.xpopup.XPopup;
import com.tencent.trtc.TRTCCloudDef;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class BlindRoomView extends FrameLayout {
    private com.benben.room.databinding.LayoutBlindBinding mBinding;
    private Map<Integer, ItemRoomBlindWheatBinding> mWheatViews;
    private RoomWheatListener listener;
    private final int[] wheatId = new int[]{
            R.id.item_wheat_0, R.id.item_wheat_1, R.id.item_wheat_2, R.id.item_wheat_3, R.id.item_wheat_4,
            R.id.item_wheat_5, R.id.item_wheat_6, R.id.item_wheat_7, R.id.item_wheat_8
    };
    private boolean isShowGiftNum = true;

    public BlindRoomView(@NonNull Context context) {
        super(context);
        initView(context);
    }

    public BlindRoomView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        initView(context);
    }

    public BlindRoomView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initView(context);
    }

    public BlindRoomView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        initView(context);
    }

    private void initView(Context context) {
        mWheatViews = new HashMap<>();
        mBinding = LayoutBlindBinding.inflate(LayoutInflater.from(context), this, true);
        mBinding.tipsView.tv1.setOnClickListener(v -> {
            if (listener != null) {
                listener.onBlindTips("selfIntroduce");
            }
        });
        mBinding.tipsView.tv2.setOnClickListener(v -> {
            if (listener != null) {
                listener.onBlindTips("sweetInteraction");
            }
        });
        mBinding.tipsView.tv3.setOnClickListener(v -> {
            if (listener != null) {
                listener.onBlindTips("confessingLove");
            }
        });
        mBinding.tipsView.tv4.setOnClickListener(v -> {
            if (listener != null) {
                listener.onBlindTips("mutualElection");
            }
        });
        findViews();
        initListener();
    }

    private void findViews() {
        View view = mBinding.getRoot();
        for (int i = 0; i < wheatId.length; i++) {
            ItemRoomBlindWheatBinding itemRoomWheatBinding = DataBindingUtil.bind(view.findViewById(wheatId[i]));
            if (itemRoomWheatBinding != null) {
                View content = itemRoomWheatBinding.getRoot();
                int finalI = i;
                content.setOnClickListener(view1 -> {
                    List<RoomSeatBean> roomSeatBeans = RoomDataManager.getInstance().getRoomSeatBeans();
                    RoomSeatBean roomSeatBean = roomSeatBeans.get(finalI);
                    if (roomSeatBean != null) {
                        clickWheat(roomSeatBean);
                    }
                });
                mWheatViews.put(i, itemRoomWheatBinding);
            }
        }
    }

    public void setWheatData(List<RoomSeatBean> data) {
        if (ObjectUtils.isEmpty(mWheatViews)) {
            mWheatViews = new HashMap<>();
            findViews();
        }
        for (int i = 0; i < mWheatViews.size(); i++) {
            for (RoomSeatBean roomSeatBean : data) {
                int barleyNum = roomSeatBean.getBarleyNum();
                if (barleyNum == i) {
                    setBlindWheatData(roomSeatBean, mWheatViews.get(i));
                }
            }
        }
    }

    /**
     * 设置麦位数据
     *
     * @param seatBean
     * @param itemRoomWheatBinding
     */
    private void setBlindWheatData(RoomSeatBean seatBean, ItemRoomBlindWheatBinding itemRoomWheatBinding) {
        if (itemRoomWheatBinding == null) {
            return;
        }
        String userId = seatBean.getUserId();
        //当前麦位没有用户上麦
        if (ObjectUtils.isEmpty(userId)) {
            itemRoomWheatBinding.ivWheatGif.setImageDrawable(null);
            itemRoomWheatBinding.ivWheatGif.setVisibility(View.GONE);
            itemRoomWheatBinding.ivMicStatus.setVisibility(View.GONE);
            itemRoomWheatBinding.ivRoomHell.setVisibility(View.GONE);
            itemRoomWheatBinding.tvNum.setVisibility(View.GONE);
            itemRoomWheatBinding.ivSex.setVisibility(View.GONE);
            int barleyNum = seatBean.getBarleyNum();
            if (barleyNum == 0) {
                itemRoomWheatBinding.tvUserName.setText("主持位");
            } else {
                itemRoomWheatBinding.tvNum.setText(String.format("%s", barleyNum));
                itemRoomWheatBinding.tvUserName.setText(String.format("%s号麦", barleyNum));
            }
            //是否封麦
            int isSeal = seatBean.getIsSeal();
            if (isSeal == 0) {
                itemRoomWheatBinding.ivAvatar.setImageResource(R.mipmap.ic_room_default_wheat);
            } else {
                itemRoomWheatBinding.ivAvatar.setImageResource(R.mipmap.icon_room_lock_wheat);
            }
            itemRoomWheatBinding.llGiftNum.setVisibility(View.INVISIBLE);
            itemRoomWheatBinding.ivSvga.stopPlayAnim();
            itemRoomWheatBinding.ivAvatarAperture.stopPlayAnim();
            itemRoomWheatBinding.ivSvga.setVisibility(View.INVISIBLE);
            itemRoomWheatBinding.ivAvatarAperture.setVisibility(View.INVISIBLE);
        } else {
            itemRoomWheatBinding.ivMicStatus.setVisibility(View.VISIBLE);
            itemRoomWheatBinding.ivMicStatus.setSelected(seatBean.getIsOpen() == 1);
            if (seatBean.getUserIdentity() == 0) {
                boolean b = RoomDataManager.getInstance().getRoomDetails().getDirectType() == 1;
                itemRoomWheatBinding.ivRoomHell.setVisibility(b ? View.VISIBLE : View.GONE);
                itemRoomWheatBinding.tvNum.setVisibility(View.GONE);
            } else {
                int barleyNum = seatBean.getBarleyNum();
                itemRoomWheatBinding.tvNum.setVisibility(View.VISIBLE);
                itemRoomWheatBinding.tvNum.setText(String.format("%s", barleyNum));
                itemRoomWheatBinding.ivRoomHell.setVisibility(View.GONE);
            }
            itemRoomWheatBinding.tvUserName.setText(seatBean.getNickname());
            ImageLoader.loadNetImage(itemRoomWheatBinding.ivAvatar.getContext(), seatBean.getAvatar(), R.mipmap.ava_default, itemRoomWheatBinding.ivAvatar);
            itemRoomWheatBinding.llGiftNum.setVisibility(isShowGiftNum ? View.VISIBLE : View.INVISIBLE);
            itemRoomWheatBinding.tvGiftNum.setText(seatBean.getGiftNum());
            String avatarFrameImage = seatBean.getAvatarFrameEffects();
            String speakStopEffects = seatBean.getSpeakStopEffects();
            if (ObjectUtils.isEmpty(speakStopEffects)) {
                speakStopEffects = URL_HEADER_EFFECTS;
                seatBean.setSpeakStopEffects(speakStopEffects);
            }
            if (ObjectUtils.isNotEmpty(speakStopEffects)) {
                itemRoomWheatBinding.ivAvatarAperture.loadEffect(new SvgaGiftBean(speakStopEffects, ""));
            }
            itemRoomWheatBinding.ivAvatarAperture.setVisibility(View.INVISIBLE);
            if (ObjectUtils.isNotEmpty(avatarFrameImage)) {
                itemRoomWheatBinding.ivSvga.setVisibility(View.VISIBLE);
                itemRoomWheatBinding.ivSvga.loadEffect(new SvgaGiftBean(avatarFrameImage, ""));
            } else {
                itemRoomWheatBinding.ivSvga.setVisibility(View.INVISIBLE);
            }
            int sex = seatBean.getSex();
            itemRoomWheatBinding.ivSex.setVisibility(sex > 0 ? View.VISIBLE : View.GONE);
            itemRoomWheatBinding.ivSex.setImageResource(sex == 1 ? R.mipmap.ic_sex_man : R.mipmap.ic_sex_woman);
            if (ObjectUtils.isNotEmpty(seatBean.getWheatGifs())) {
                loadGif(seatBean, itemRoomWheatBinding.ivWheatGif);
            } else {
                itemRoomWheatBinding.ivWheatGif.setImageDrawable(null);
                itemRoomWheatBinding.ivWheatGif.setVisibility(View.GONE);
            }
        }
        itemRoomWheatBinding.executePendingBindings();
    }

    public void loadGif(RoomSeatBean roomSeatBean, ImageView imageView) {
        String wheatGif = roomSeatBean.getWheatGifs().peek();
        String userId = roomSeatBean.getUserId();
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

    private void initListener() {
        RoomDataManager.getInstance().setLiveRoomListener(new RoomDataManager.LiveRoomListener() {
            @Override
            public void clearAllWheat(List<RoomSeatBean> roomSeatBeans) {

            }

            @Override
            public void upWheat(UpWheatBean upWheatBean) {
                updateItem(upWheatBean.getPosition(), upWheatBean.getWheatList());
            }

            @Override
            public void onDownWheat(UpWheatBean upWheatBean) {
                updateItem(upWheatBean.getPosition(), upWheatBean.getWheatList());
            }

            @Override
            public void onClosedWheat(int type, String wheatId) {
                updateItem(type, wheatId);
            }

            @Override
            public void onShowGiftNum(String showGiftNum) {
                setShowGiftNum("1".equals(showGiftNum));
            }

            @Override
            public void updateWheatData(List<RoomSeatBean> data) {
                setWheatInfo(data);
            }

            @Override
            public void onShowWheatAperture(ArrayList<TRTCCloudDef.TRTCVolumeInfo> userVolumeInfo) {
                isShowAvatarAperture(userVolumeInfo);
            }

            @Override
            public void onMicStatus(String userId, boolean isOpenMic) {
                setMicStatus(userId, isOpenMic);
            }

            @Override
            public void switchWheat(RoomSeatBean from, RoomSeatBean to) {
                BlindRoomView.this.switchWheat(from, to);
            }

            @Override
            public void showWheatGif(String wheatId, String userId, String gifUrl) {
                BlindRoomView.this.showWheatGif(gifUrl, wheatId, userId);
            }
        });
    }

    /**
     * 点击麦位
     *
     * @param item
     */
    private void clickWheat(RoomSeatBean item) {
        int userIdentity = RoomDataManager.getInstance().getRoomDetails().getUserIdentity();
        //用户端点击麦位
        int isSeal = item.getIsSeal();
        //如果麦位已被封闭
        if (userIdentity == 2) {
            RoomSeatBean myRoomSeatBean = RoomDataManager.getInstance().getMyRoomSeatBean();
            if (ObjectUtils.isNotEmpty(myRoomSeatBean)) {
                String id = myRoomSeatBean.getId();
                if (!item.getId().equals(id) && ObjectUtils.isNotEmpty(item.getUserId())) {
                    if (listener != null) {
                        listener.onUserCard(item.getUserId());
                    }
                    return;
                }
            }
            if (isSeal == 1) {
                ToastUtils.showShort("麦位已封闭");
                return;
            }
        }

        List<OperateWheatBean> wheatItem = getWheatItem(item, userIdentity);
        if (ObjectUtils.isEmpty(wheatItem)) {
            //打开名片
            if (listener != null) {
                listener.onUserCard(item.getUserId());
            }
            return;
        }
        OperateWheatPop operateWheatPop = getOperateWheatPop(wheatItem, item);
        new XPopup.Builder(getContext()).enableDrag(false).asCustom(operateWheatPop).show();
    }

    /**
     * 麦位操作弹窗
     *
     * @param wheatItem
     * @param item
     * @return
     */
    private @NonNull OperateWheatPop getOperateWheatPop(List<OperateWheatBean> wheatItem, RoomSeatBean item) {
        OperateWheatPop operateWheatPop = new OperateWheatPop(getContext(), wheatItem);
        operateWheatPop.setListener(bean -> {
            int id = bean.getId();
            switch (id) {
                case 0://申请上麦
                    if (AccountManger.getInstance().getUserInfo().getAdolescentModel() == 1) {
                        ToastUtils.showShort("青少年模式已开启，暂不能使用该功能");
                        return;
                    }
                    if (listener != null) {
                        listener.onUserWheat(item.getBarleyNum());
                        operateWheatPop.dismiss();
                    }
                    break;
                case 1://下麦旁听
                    if (listener != null) {
                        listener.onUserDownWheat(item.getUserId());
                        operateWheatPop.dismiss();
                    }
                    break;
                case 2://解/封麦
                    if (listener != null) {
                        listener.closedSeat(item.getId());
                        operateWheatPop.dismiss();
                    }
                    break;
                case 3://邀请上麦
                    if (listener != null) {
                        int isSeal = item.getIsSeal();
                        if (isSeal == 1) {
                            ToastUtils.showShort("请先解封麦位");
                            return;
                        }
                        listener.onUserInviteWheat(item);
                        operateWheatPop.dismiss();
                    }
                    break;
                case 4://切换麦位
                    if (listener != null) {
                        int isSeal = item.getIsSeal();
                        if (isSeal == 1) {
                            ToastUtils.showShort("该麦位已封闭");
                            return;
                        }
                        AppDialogUtils.showTwoBTDialog("提示", "是否切换到该麦位？", "取消", "确认", () -> {
                            listener.switchWheat(item.getBarleyNum());
                            operateWheatPop.dismiss();
                        });
                    }
                    break;
                case 5://个人名片
                    if (listener != null) {
                        listener.onUserCard(item.getUserId());
                        operateWheatPop.dismiss();
                    }
                    break;
                case 6://清除礼物值
                    if (listener != null) {
                        listener.clearGiftValue(item.getUserId());
                        operateWheatPop.dismiss();
                    }
                    break;
            }
        });
        return operateWheatPop;
    }


    public void showWheatGif(String gifUrl, String wheatId, String userId) {
        List<RoomSeatBean> roomSeatBeans = RoomDataManager.getInstance().getRoomSeatBeans();
        for (int i = 0; i < roomSeatBeans.size(); i++) {
            RoomSeatBean roomSeatBean = roomSeatBeans.get(i);
            String id = roomSeatBean.getId();
            if (wheatId.equals(id) && userId.equals(roomSeatBean.getUserId())) {
                roomSeatBean.addWheatGif(gifUrl);
                ItemRoomBlindWheatBinding itemRoomWheatBinding = mWheatViews.get(roomSeatBean.getBarleyNum());
                if (roomSeatBean.getWheatGifs().size() == 1 && itemRoomWheatBinding != null) {
                    loadGif(roomSeatBean, itemRoomWheatBinding.ivWheatGif);
                }
                break;
            }
        }
    }

    /**
     * 点击麦位效果
     *
     * @param item
     * @param userIdentity
     * @return
     */
    private List<OperateWheatBean> getWheatItem(RoomSeatBean item, int userIdentity) {
        List<OperateWheatBean> data = new ArrayList<>();
        String userId = item.getUserId();
        int isSeal = item.getIsSeal();
        int itemUserIdentity = item.getUserIdentity();
        String automatic = RoomDataManager.getInstance().getRoomDetails().getAutomatic();
        boolean inWheat = RoomDataManager.getInstance().isInWheat();
        int roomType = RoomDataManager.getInstance().getRoomDetails().getRoomType();
        int barleyNum = item.getBarleyNum();
        if (userIdentity == 2) {
            if (ObjectUtils.isEmpty(userId)) {
                if (roomType == 100 && barleyNum == 1) {
                    return data;
                }
                if (!inWheat) {
                    data.add(new OperateWheatBean(0, "1".equals(automatic) ? "上麦" : "申请上麦"));
                }
                if (inWheat && isSeal == 0) {
                    data.add(new OperateWheatBean(4, "切换麦位"));
                }
            } else if (AccountManger.getInstance().getUserInfo().getUserId().equals(userId)) {
                data.add(new OperateWheatBean(1, "下麦旁听"));
            }
        } else if (userIdentity == 1) {
            if (ObjectUtils.isEmpty(userId)) {
                if (roomType == 100 && barleyNum == 1) {
                    return data;
                }
                if (!inWheat) {
                    data.add(new OperateWheatBean(0, "上麦"));
                } else {
                    data.add(new OperateWheatBean(4, "切换麦位"));
                }
                data.add(new OperateWheatBean(2, isSeal == 1 ? "解封此座位" : "封闭此座位", isSeal));
                data.add(new OperateWheatBean(3, "邀请上麦"));
            } else if (AccountManger.getInstance().getUserInfo().getUserId().equals(userId)) {
                data.add(new OperateWheatBean(5, "个人名片"));
                data.add(new OperateWheatBean(6, "清除礼物值"));
                data.add(new OperateWheatBean(1, "下麦旁听"));
            } else if (RoomDataManager.getInstance().getRoomDetails().getUserId().equals(userId)) {
                data.add(new OperateWheatBean(5, "个人名片"));
                data.add(new OperateWheatBean(6, "清除礼物值"));
            }
        } else if (userIdentity == 0) {
            if (ObjectUtils.isEmpty(userId)) {
                if (roomType == 100 && barleyNum == 1) {
                    return data;
                }
                if (!inWheat) {
                    data.add(new OperateWheatBean(0, "上麦"));
                } else {
                    data.add(new OperateWheatBean(4, "切换麦位"));
                }
                data.add(new OperateWheatBean(2, isSeal == 1 ? "解封此座位" : "封闭此座位", isSeal));
                data.add(new OperateWheatBean(3, "邀请上麦"));
            } else if (AccountManger.getInstance().getUserInfo().getUserId().equals(userId)) {
                data.add(new OperateWheatBean(5, "个人名片"));
                data.add(new OperateWheatBean(6, "清除礼物值"));
            } else if (itemUserIdentity == 1) {
                data.add(new OperateWheatBean(5, "个人名片"));
                data.add(new OperateWheatBean(6, "清除礼物值"));
            }
        }
        return data;
    }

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
     * 更新单条数据
     *
     * @param position
     * @param data
     */
    public void updateItem(int position, List<RoomSeatBean> data) {
        for (RoomSeatBean datum : data) {
            int barleyNum1 = datum.getBarleyNum();
            if (barleyNum1 == position) {
                ItemRoomBlindWheatBinding itemRoomWheatBinding = mWheatViews.get(barleyNum1);
                setBlindWheatData(datum, itemRoomWheatBinding);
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
        List<RoomSeatBean> roomSeatBeans = RoomDataManager.getInstance().getRoomSeatBeans();
        for (RoomSeatBean roomSeatBean : roomSeatBeans) {
            String id = roomSeatBean.getId();
            if (wheatId.equals(id)) {
                int barleyNum = roomSeatBean.getBarleyNum();
                ItemRoomBlindWheatBinding itemRoomWheatBinding = mWheatViews.get(barleyNum);
                roomSeatBean.setIsSeal(type);
                if (itemRoomWheatBinding != null) {
                    if (type == 0) {
                        itemRoomWheatBinding.ivAvatar.setImageResource(R.mipmap.ic_room_default_wheat);
                    } else {
                        itemRoomWheatBinding.ivAvatar.setImageResource(R.mipmap.icon_room_lock_wheat);
                    }
                }
                break;
            }
        }
    }

    /**
     * 是否显示礼物值
     *
     * @param isShowGiftNum
     */
    public void setShowGiftNum(boolean isShowGiftNum) {
        this.isShowGiftNum = isShowGiftNum;
        List<RoomSeatBean> roomSeatBeans = RoomDataManager.getInstance().getRoomSeatBeans();
        for (RoomSeatBean roomSeatBean : roomSeatBeans) {
            int barleyNum = roomSeatBean.getBarleyNum();
            ItemRoomBlindWheatBinding mWheatView = mWheatViews.get(barleyNum);
            if (mWheatView != null) {
                String userId = roomSeatBean.getUserId();
                if (ObjectUtils.isEmpty(userId)) {
                    mWheatView.llGiftNum.setVisibility(View.INVISIBLE);
                }else{
                    mWheatView.llGiftNum.setVisibility(isShowGiftNum ? View.VISIBLE : View.INVISIBLE);
                    mWheatView.tvGiftNum.setText(roomSeatBean.getGiftNum());
                }
            }
        }
    }

    /**
     * 更新礼物值
     *
     * @param data
     */
    public void setWheatInfo(List<RoomSeatBean> data) {
        List<RoomSeatBean> roomSeatBeans = RoomDataManager.getInstance().getRoomSeatBeans();
        for (RoomSeatBean dataItem : roomSeatBeans) {
            int barleyNum = dataItem.getBarleyNum();
            ItemRoomBlindWheatBinding mWheatView = mWheatViews.get(barleyNum);
            if (mWheatView != null) {
                mWheatView.tvGiftNum.setText(dataItem.getGiftNum());
            }
        }

    }

    /**
     * 是否显示光圈
     *
     * @param items
     */
    public void isShowAvatarAperture(ArrayList<TRTCCloudDef.TRTCVolumeInfo> items) {
        List<RoomSeatBean> roomSeatBeans = RoomDataManager.getInstance().getRoomSeatBeans();
        for (TRTCCloudDef.TRTCVolumeInfo item : items) {
            String userId = item.userId;
            int volume = item.volume;
            for (RoomSeatBean roomSeatBean : roomSeatBeans) {
                if (userId.equals(roomSeatBean.getUserId())) {
                    int barleyNum = roomSeatBean.getBarleyNum();
                    roomSeatBean.setShowAvatarAperture(volume >= 20);
                    ItemRoomBlindWheatBinding itemRoomWheatBinding = mWheatViews.get(barleyNum);
                    if (itemRoomWheatBinding != null) {
                        String speakStopEffects = roomSeatBean.getSpeakStopEffects();
                        if (ObjectUtils.isNotEmpty(speakStopEffects) && roomSeatBean.isShowAvatarAperture()) {
                            if (itemRoomWheatBinding.ivAvatarAperture.getVisibility() != View.VISIBLE) {
                                itemRoomWheatBinding.ivAvatarAperture.setVisibility(View.VISIBLE);
                                itemRoomWheatBinding.ivAvatarAperture.loadEffect(new SvgaGiftBean(speakStopEffects, ""));
                            }
                        } else {
                            itemRoomWheatBinding.ivAvatarAperture.setVisibility(View.INVISIBLE);
                        }
                        break;
                    }
                }
            }
        }
    }

    public void setMicStatus(String userId, boolean isOpenMic) {
        List<RoomSeatBean> roomSeatBeans = RoomDataManager.getInstance().getRoomSeatBeans();
        for (int i = 0; i < roomSeatBeans.size(); i++) {
            RoomSeatBean roomSeatBean = roomSeatBeans.get(i);
            if (roomSeatBean.getUserId().equals(userId)) {
                ItemRoomBlindWheatBinding itemRoomWheatBinding = mWheatViews.get(roomSeatBean.getBarleyNum());
                if (itemRoomWheatBinding != null) {
                    roomSeatBean.setIsOpen(isOpenMic ? 1 : 0);
                    itemRoomWheatBinding.ivMicStatus.setSelected(roomSeatBean.getIsOpen() == 1);
                    String speakStopEffects = roomSeatBean.getSpeakStopEffects();
                    if (ObjectUtils.isNotEmpty(speakStopEffects) && roomSeatBean.isShowAvatarAperture() && roomSeatBean.getIsOpen() == 1) {
                        if (itemRoomWheatBinding.ivAvatarAperture.getVisibility() != View.VISIBLE) {
                            itemRoomWheatBinding.ivAvatarAperture.setVisibility(View.VISIBLE);
                            itemRoomWheatBinding.ivAvatarAperture.loadEffect(new SvgaGiftBean(speakStopEffects, ""));
                        }
                    } else {
                        itemRoomWheatBinding.ivAvatarAperture.setVisibility(View.INVISIBLE);
                    }
                    break;
                }
            }
        }
    }

    /**
     * 切换麦位
     *
     * @param from
     * @param to
     */
    public void switchWheat(RoomSeatBean from, RoomSeatBean to) {
        List<RoomSeatBean> roomSeatBeans = RoomDataManager.getInstance().getRoomSeatBeans();
        LinkedList<String> wheatGifs = new LinkedList<>();
        for (int i = 0; i < roomSeatBeans.size(); i++) {
            wheatGifs = roomSeatBeans.get(i).getWheatGifs();
            String id = roomSeatBeans.get(i).getId();
            if (id.equals(from.getId())) {
                setBlindWheatData(from, mWheatViews.get(i));
                break;
            }
        }
        for (int i = 0; i < roomSeatBeans.size(); i++) {
            String id = roomSeatBeans.get(i).getId();
            if (id.equals(to.getId())) {
                to.setWheatGifs(wheatGifs);
                setBlindWheatData(to, mWheatViews.get(i));
                break;
            }
        }
    }

    public void setRoomWheatListener(RoomWheatListener listener) {
        this.listener = listener;
    }
}
