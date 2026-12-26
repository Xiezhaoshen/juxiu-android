package com.benben.room.adapter;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;
import static com.benben.widget.effect.RoomCustomMessage.MESSAGE_INTO_ROOM;
import static com.benben.widget.effect.RoomCustomMessage.MESSAGE_INTO_ROOM_FOLLOW;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.room.R;
import com.benben.room.bean.CustomChatMsgBean;
import com.benben.room.utils.CenterAlignImageSpan;
import com.benben.room.utils.DynamicBubbleEffectsHelper;
import com.benben.room.utils.NinePatchDrawableFactory;
import com.benben.widget.UserDetailsLabelView;
import com.benben.widget.effect.RoomCustomMessage;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ThreadUtils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

public class RoomChatMessageAdapter extends BaseQuickAdapter<CustomChatMsgBean.ChatMsgBean, BaseViewHolder> {
    private OnClickMessageUserListener mOnClickMessageUserListener;

    public RoomChatMessageAdapter() {
        super(R.layout.item_room_message);
        addChildClickViewIds(R.id.iv_message_image, R.id.tv_user_name, R.id.iv_avatar, R.id.tv_name);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, CustomChatMsgBean.ChatMsgBean chatMsgBean) {
        viewHolder.getView(R.id.user_details_label).setVisibility(GONE);
        viewHolder.getView(R.id.iv_frame).setVisibility(GONE);
        viewHolder.getView(R.id.iv_avatar).setVisibility(GONE);
        viewHolder.getView(R.id.tv_msg).setVisibility(VISIBLE);
        viewHolder.getView(R.id.iv_message_image).setVisibility(GONE);
        TextView tvMsg = viewHolder.getView(R.id.tv_msg);
        TextView tvName = viewHolder.getView(R.id.tv_name);
        ConstraintLayout rlBack = viewHolder.getView(R.id.rl_back);
        View flBubble = viewHolder.getView(R.id.fl_bubble);
        ImageView ivBubbleLt = viewHolder.getView(R.id.iv_bubble_lt);
        ImageView ivBubbleRt = viewHolder.getView(R.id.iv_bubble_rt);
        ImageView ivBubbleLb = viewHolder.getView(R.id.iv_bubble_lb);
        ImageView ivBubbleRb = viewHolder.getView(R.id.iv_bubble_rb);
        // 先清空，作废复用前未完成的 Glide 回写
        tvMsg.setTag(R.id.tv_name, null);
        tvName.setVisibility(GONE);
        String messageType = chatMsgBean.getMessage_type();
        String bubble = chatMsgBean.getBubble();
        // 气泡底图/四角仅用户聊天；系统/进房/礼物传入 null 强制复位，防复用残留
        boolean userChat = isUserChatBubbleMessage(messageType);
        String bubbleForUi = userChat ? bubble : null;
        applyBubbleBackground(tvMsg, rlBack, bubbleForUi, messageType);
        if (userChat && ObjectUtils.isNotEmpty(bubbleForUi)) {
            DynamicBubbleEffectsHelper.bindCorners(
                    getContext(),
                    bubbleForUi,
                    chatMsgBean.getUserId(),
                    bubbleForUi,
                    flBubble,
                    ivBubbleLt,
                    ivBubbleRt,
                    ivBubbleLb,
                    ivBubbleRb
            );
        } else {
            DynamicBubbleEffectsHelper.clearCorners(
                    flBubble,
                    ivBubbleLt,
                    ivBubbleRt,
                    ivBubbleLb,
                    ivBubbleRb
            );
        }
        if (RoomCustomMessage.MESSAGE_INTO_ROOM.equals(messageType)) {
            rlBack.setBackgroundResource(R.drawable.shape_main_tran_12);
        } else if (ObjectUtils.isEmpty(bubbleForUi)) {
            rlBack.setBackgroundResource(R.drawable.shape_30_000_8);
        }
        UserDetailsLabelView userDetailsLabelView = viewHolder.getView(R.id.user_details_label);
        ImageView ivFrame = viewHolder.getView(R.id.iv_frame);
        RoundedImageView ivAvatar = viewHolder.getView(R.id.iv_avatar);

        switch (messageType) {

            case RoomCustomMessage.SEND_GIFT:
            case RoomCustomMessage.ROOM_NOTIFY:
            case RoomCustomMessage.MESSAGE_INTO_ROOM_FOLLOW:
            case RoomCustomMessage.ROOM_NOTIFY_ANNOUNCEMENT:
            case RoomCustomMessage.ATTENTION_USER:
                userDetailsLabelView.setVisibility(GONE);
                ivFrame.setVisibility(GONE);
                ivAvatar.setVisibility(GONE);
                break;
            case RoomCustomMessage.MESSAGE_INTO_ROOM:
                userDetailsLabelView.setVisibility(VISIBLE);
                ivFrame.setVisibility(GONE);
                ivAvatar.setVisibility(GONE);
                ArrayList<UserDetailsLabelView.LabelItem> itemArrayList = new ArrayList<>();
//
//                if ("1".equals(chatMsgBean.getUserIdentity())) {
//                    UserDetailsLabelView.LabelItem labelItem = new UserDetailsLabelView.LabelItem(true, true, "");
//                    labelItem.setImageRes(R.mipmap.ic_room_user_identity);
//                    itemArrayList.add(labelItem);
//                }
//                //爵位
//                if (ObjectUtils.isNotEmpty(chatMsgBean.getPeerageImage())) {
//                    String peerageImage = chatMsgBean.getPeerageImage();
//                    itemArrayList.add(new UserDetailsLabelView.LabelItem(true, true, peerageImage));
//                }
//                //财富等级
//                if (ObjectUtils.isNotEmpty(chatMsgBean.getWealthImage())) {
//                    String consumeImage = chatMsgBean.getWealthImage();
//                    itemArrayList.add(new UserDetailsLabelView.LabelItem(false, true, consumeImage));
//                }
//                //魅力等级
//                if (ObjectUtils.isNotEmpty(chatMsgBean.getCharmImage())) {
//                    String consumeImage = chatMsgBean.getCharmImage();
//                    itemArrayList.add(new UserDetailsLabelView.LabelItem(false, true, consumeImage));
//                }
//                //铭牌
//                if (ObjectUtils.isNotEmpty(chatMsgBean.getNameplateName())) {
//                    String nameplateImage = chatMsgBean.getNameplateImage();
//                    String nameplateName = chatMsgBean.getNameplateName();
//                    itemArrayList.add(new UserDetailsLabelView.LabelItem(false, nameplateImage, nameplateName,
//                            ColorUtils.getColor(R.color.color_FFFFFF), 7, 0, 0));
//                }
                String name = chatMsgBean.getUserName();
                SpannableStringBuilder spannableStringBuilder = SpannableStringBuilder.valueOf("欢迎  ");
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append(name).setSpan(new ForegroundColorSpan(ColorUtils.getColor(R.color.main_color)), length, spannableStringBuilder.length(), SpannableStringBuilder.SPAN_INCLUSIVE_EXCLUSIVE);
                spannableStringBuilder.append("  ").append("进入房间").setSpan(new ForegroundColorSpan(ColorUtils.getColor(R.color.white)), spannableStringBuilder.length() - 2, spannableStringBuilder.length(), SpannableStringBuilder.SPAN_INCLUSIVE_EXCLUSIVE);
                UserDetailsLabelView.LabelItem labelItem = new UserDetailsLabelView.LabelItem(true, false, "", null,
                        ColorUtils.getColor(R.color.color_FFFFFF), 16, 4, 4);
                labelItem.setBuilder(spannableStringBuilder);
                itemArrayList.add(labelItem);
                if (ObjectUtils.isNotEmpty(itemArrayList)) {
                    userDetailsLabelView.refreshItems(itemArrayList);
                    userDetailsLabelView.setVisibility(VISIBLE);
                    userDetailsLabelView.setOnItemListener(item -> {
                        String userId = chatMsgBean.getUserId();
                        mOnClickMessageUserListener.clickMessageUser(userId);
                    });
                }
                break;
            case RoomCustomMessage.CHAT_MSG:
            case RoomCustomMessage.CHAT_MSG_IMG:
            case RoomCustomMessage.CHAT_MSG_AT:
                String userAvatar = chatMsgBean.getUserAvatar();
                String avatarFrameImage = chatMsgBean.getAvatarFrameImage();
                String userName = chatMsgBean.getUserName();
                tvName.setVisibility(VISIBLE);
                tvName.setText(userName);
                ImageLoader.loadNetImage(ivAvatar.getContext(), userAvatar, R.mipmap.ava_default, ivAvatar);
                if (ObjectUtils.isNotEmpty(avatarFrameImage)) {
                    ivFrame.setVisibility(VISIBLE);
                    ImageLoader.loadNetImage(ivAvatar.getContext(), avatarFrameImage, R.mipmap.ava_default, ivFrame);
                } else {
                    ivFrame.setVisibility(View.INVISIBLE);
                }
                ivAvatar.setVisibility(VISIBLE);
                ArrayList<UserDetailsLabelView.LabelItem> imageList = new ArrayList<>();
                if ("1".equals(chatMsgBean.getUserIdentity())) {
                    UserDetailsLabelView.LabelItem labelItem1 = new UserDetailsLabelView.LabelItem(true, true, "");
                    labelItem1.setImageRes(R.mipmap.ic_room_user_identity);
                    imageList.add(labelItem1);
                }
                //爵位
                if (ObjectUtils.isNotEmpty(chatMsgBean.getPeerageImage())) {
                    String peerageImage = chatMsgBean.getPeerageImage();
                    imageList.add(new UserDetailsLabelView.LabelItem(true, true, peerageImage));
                }
                //财富等级
                if (ObjectUtils.isNotEmpty(chatMsgBean.getWealthImage())) {
                    String consumeImage = chatMsgBean.getWealthImage();
                    imageList.add(new UserDetailsLabelView.LabelItem(false, true, consumeImage));
                }
                //魅力等级
                if (ObjectUtils.isNotEmpty(chatMsgBean.getCharmImage())) {
                    String consumeImage = chatMsgBean.getCharmImage();
                    imageList.add(new UserDetailsLabelView.LabelItem(false, true, consumeImage));
                }
                //铭牌
                if (ObjectUtils.isNotEmpty(chatMsgBean.getNameplateName())) {
                    String nameplateImage = chatMsgBean.getNameplateImage();
                    String nameplateName = chatMsgBean.getNameplateName();
                    imageList.add(new UserDetailsLabelView.LabelItem(false, nameplateImage, nameplateName,
                            ColorUtils.getColor(R.color.color_FFFFFF), 7, 0, 0));
                }
                if (ObjectUtils.isNotEmpty(imageList)) {
                    userDetailsLabelView.refreshItems(imageList);
                    userDetailsLabelView.setVisibility(VISIBLE);
                    userDetailsLabelView.setOnItemListener(item -> {
                        String userId = chatMsgBean.getUserId();
                        mOnClickMessageUserListener.clickMessageUser(userId);
                    });
                } else {
                    userDetailsLabelView.setVisibility(GONE);
                }
                break;
        }
        SpannableStringBuilder message = getMessage(chatMsgBean, tvMsg);
        if (RoomCustomMessage.MESSAGE_INTO_ROOM.equals(chatMsgBean.getMessage_type())) {
            tvMsg.setVisibility(GONE);
            tvMsg.setTag(R.id.tv_name, null);
        } else {
            if (ObjectUtils.isEmpty(message)) {
                tvMsg.setVisibility(GONE);
                tvMsg.setTag(R.id.tv_name, null);
            } else {
                tvMsg.setVisibility(VISIBLE);
                // 与 appendNetworkIcon 回调中的 tag 校验对应；未设置则网络图永远无法回写
                tvMsg.setTag(R.id.tv_name, message);
                tvMsg.setText(message);
            }
        }

        tvMsg.setMovementMethod(LinkMovementMethod.getInstance());
        String imgUrl = chatMsgBean.getImgUrl();
        ImageView ivMessageImage = viewHolder.getView(R.id.iv_message_image);
        if (ObjectUtils.isNotEmpty(imgUrl)) {
            if (isGif(imgUrl)) {
                Glide.with(ivMessageImage.getContext())
                        .asGif()
                        .skipMemoryCache(true)
                        .diskCacheStrategy(DiskCacheStrategy.AUTOMATIC)
                        .load(imgUrl)
                        .override(SizeUtils.dp2px(52), SizeUtils.dp2px(52))
                        .placeholder(com.benben.picture.R.mipmap.banner_default)
                        .into(ivMessageImage);
            } else {
                ImageLoader.loadNetImage(ivMessageImage.getContext(), imgUrl, R.mipmap.banner_default, ivMessageImage);
            }
            ivMessageImage.setVisibility(VISIBLE);
        } else {
            ivMessageImage.setVisibility(GONE);
        }
    }

    public void addItem(CustomChatMsgBean.ChatMsgBean chatMsgBean) {
        addData(chatMsgBean);
        getRecyclerView().post(() -> {
            LinearLayoutManager layoutManager = (LinearLayoutManager) getRecyclerView().getLayoutManager();
            if (layoutManager != null) {
//                getRecyclerView().scrollBy(0, Integer.MAX_VALUE);
                layoutManager.scrollToPositionWithOffset(getData().size() - 1, 0);
            }
        });
    }

    public void setChatData(List<CustomChatMsgBean.ChatMsgBean> chatMsgBeans) {
        setList(chatMsgBeans);
        getRecyclerView().postDelayed(() -> {
            LinearLayoutManager layoutManager = (LinearLayoutManager) getRecyclerView().getLayoutManager();
            if (layoutManager != null) {
                layoutManager.scrollToPositionWithOffset(getData().size() - 1, 0);
            }
        }, 800);
    }

    private SpannableStringBuilder getMessage(CustomChatMsgBean.ChatMsgBean chatMsgBean, TextView tvMsg) {
        String messageType = chatMsgBean.getMessage_type();
        List<MsgInfo> msgInfoList = new ArrayList<>();
        switch (messageType) {
            case RoomCustomMessage.ROOM_NOTIFY:
                MsgInfo msgInfo = new MsgInfo();
                msgInfo.setContentColor(R.color.color_52C8F7);
                msgInfo.setContent(chatMsgBean.getContent());
                msgInfoList.add(msgInfo);
                break;
            case RoomCustomMessage.ROOM_NOTIFY_ANNOUNCEMENT:
                MsgInfo msgInfo1 = new MsgInfo();
                msgInfo1.setContentColor(R.color.color_FFBF6D);
                msgInfo1.setContent(chatMsgBean.getContent());
                msgInfoList.add(msgInfo1);
                break;
            case RoomCustomMessage.CHAT_MSG:
                MsgInfo msgContent = new MsgInfo();
                msgContent.setContent(chatMsgBean.getContent());
                msgInfoList.add(msgContent);
                break;

            case RoomCustomMessage.CHAT_MSG_AT:
                MsgInfo atMsgTargetName = new MsgInfo();
                atMsgTargetName.setContent("@" + chatMsgBean.getTargetUserName());
                atMsgTargetName.setClickId(chatMsgBean.getTargetUserId());
                atMsgTargetName.setClicked(true);
                atMsgTargetName.setContentColor(R.color.main_color);
                msgInfoList.add(atMsgTargetName);

                MsgInfo atMsgContent = new MsgInfo();
                atMsgContent.setContent(chatMsgBean.getContent());
                msgInfoList.add(atMsgContent);
                break;
            case RoomCustomMessage.SEND_GIFT:
            case RoomCustomMessage.SEND_GIFT_PAOPAO:
                MsgInfo giftMsgName = new MsgInfo();
                giftMsgName.setClickId(chatMsgBean.getUserId());
                giftMsgName.setContent(chatMsgBean.getUserName() + " ");
                giftMsgName.setClicked(true);
                giftMsgName.setContentColor(R.color.main_color);
                msgInfoList.add(giftMsgName);

                MsgInfo giftMsg = new MsgInfo();
                giftMsg.setContent("赠送给");
                msgInfoList.add(giftMsg);

                MsgInfo giftMsgTargetName = new MsgInfo();
                giftMsgTargetName.setClickId(chatMsgBean.getReceiveUserId());
                giftMsgTargetName.setContent(" " + chatMsgBean.getReceiveName() + " ");
                giftMsgTargetName.setClicked(true);
                giftMsgTargetName.setContentColor(R.color.color_F45047);
                msgInfoList.add(giftMsgTargetName);
                MsgInfo giftImageMsg = new MsgInfo();
                giftImageMsg.setImgUrl(chatMsgBean.getGiftImage());
                msgInfoList.add(giftImageMsg);
                MsgInfo giftNameMsg = new MsgInfo();
                giftNameMsg.setContent(chatMsgBean.getGiftName() + " x" + chatMsgBean.getGiftNumber());
                giftNameMsg.setContentColor(R.color.color_FF8F00);
                msgInfoList.add(giftNameMsg);
                break;
            case MESSAGE_INTO_ROOM:
                MsgInfo into = new MsgInfo();
                into.setContent("欢迎 ");
                MsgInfo intoRoomMsg = new MsgInfo();
                intoRoomMsg.setClickId(chatMsgBean.getUserId());
                intoRoomMsg.setClicked(true);
                intoRoomMsg.setContent(chatMsgBean.getUserName() + " ");
                intoRoomMsg.setContentColor(R.color.main_color);
                msgInfoList.add(intoRoomMsg);

                MsgInfo intoRoomMsg1 = new MsgInfo();
                intoRoomMsg1.setContent("进入房间");
                intoRoomMsg1.setContentColor(R.color.color_FFFFFF_50);
                msgInfoList.add(intoRoomMsg1);
                break;
            case MESSAGE_INTO_ROOM_FOLLOW:
                MsgInfo intoRoomFollowMsg = new MsgInfo();
                intoRoomFollowMsg.setClicked(true);
                intoRoomFollowMsg.setClickId(chatMsgBean.getUserId());
                intoRoomFollowMsg.setContent(chatMsgBean.getUserName());
                intoRoomFollowMsg.setContentColor(R.color.main_color);
                msgInfoList.add(intoRoomFollowMsg);

                MsgInfo intoRoomFollowMsg1 = new MsgInfo();
                intoRoomFollowMsg1.setContent(" 跟随 ");
                intoRoomFollowMsg1.setContentColor(R.color.color_FFFFFF);
                msgInfoList.add(intoRoomFollowMsg1);

                MsgInfo intoRoomFollowUserMsg = new MsgInfo();
                intoRoomFollowUserMsg.setClickId(chatMsgBean.getReceiveUserId());
                intoRoomFollowUserMsg.setClicked(true);
                intoRoomFollowUserMsg.setContent(chatMsgBean.getReceiveName());
                intoRoomFollowUserMsg.setContentColor(R.color.color_F45047);
                msgInfoList.add(intoRoomFollowUserMsg);

                MsgInfo intoRoomFollowContentMsg = new MsgInfo();
                intoRoomFollowContentMsg.setContent(" 来了");
                intoRoomFollowContentMsg.setContentColor(R.color.color_FFFFFF_50);
                msgInfoList.add(intoRoomFollowContentMsg);
                break;
            case RoomCustomMessage.ATTENTION_USER:
                MsgInfo attentionUser = new MsgInfo();
                attentionUser.setClicked(true);
                attentionUser.setClickId(chatMsgBean.getUserId());
                attentionUser.setContent(chatMsgBean.getUserName());
                attentionUser.setContentColor(R.color.main_color);
                msgInfoList.add(attentionUser);

                MsgInfo attentionAction = new MsgInfo();
                attentionAction.setContent(" 关注了主播 ");
                attentionAction.setContentColor(R.color.color_FFFFFF);
                msgInfoList.add(attentionAction);

                MsgInfo attentionAnchor = new MsgInfo();
                attentionAnchor.setClicked(true);
                attentionAnchor.setClickId(chatMsgBean.getReceiveUserId());
                attentionAnchor.setContent(chatMsgBean.getReceiveName());
                attentionAnchor.setContentColor(R.color.color_F45047);
                msgInfoList.add(attentionAnchor);
                break;
        }
        return buildMsgInfoList(msgInfoList, tvMsg);
    }

    private SpannableStringBuilder buildMsgInfoList(List<MsgInfo> msgInfoList, TextView tvMsg) {
        SpannableStringBuilder style = new SpannableStringBuilder();
        // 必须在 Glide 发起前绑定：内存缓存命中时 onResourceReady 可能同步回调
        if (tvMsg != null) {
            tvMsg.setTag(R.id.tv_name, style);
        }
        if (ObjectUtils.isNotEmpty(msgInfoList)) {

            for (MsgInfo msgInfo : msgInfoList) {
                if (ObjectUtils.isNotEmpty(msgInfo.getContent())) {
                    SpannableString spannableString = new SpannableString(msgInfo.getContent());
                    if (msgInfo.getContentColor() != -1) {
                        spannableString.setSpan(new ForegroundColorSpan(ColorUtils.getColor(msgInfo.getContentColor())), 0, spannableString.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                    }
                    if (msgInfo.isClicked()) {
                        spannableString.setSpan(new ClickableSpan() {
                            @Override
                            public void onClick(@NonNull View widget) {
                                if (!msgInfo.getClickId().equals("-1")) {
                                    mOnClickMessageUserListener.clickMessageUser(msgInfo.getClickId());
                                }
                            }

                            @Override
                            public void updateDrawState(@NonNull TextPaint ds) {
                                super.updateDrawState(ds);
                                ds.setUnderlineText(false);
                                ds.setColor(ColorUtils.getColor(msgInfo.getContentColor()));
                            }
                        }, 0, spannableString.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
                    }
                    style.append(spannableString);
                }
                if (ObjectUtils.isNotEmpty(msgInfo.getImgUrl()) && tvMsg != null) {
                    appendNetworkIcon(style, msgInfo.getImgUrl(), tvMsg);
                }
                if (msgInfo.getImgRes() != 0) {
                    appendImageResSpan(style, msgInfo.getImgRes());
                }
            }
        }
        return style;
    }

    /**
     * 将网络图片以居中 ImageSpan 追加到公屏文案；异步加载完成后回写当前 TextView。
     */
    private void appendNetworkIcon(
            @NonNull SpannableStringBuilder style,
            @NonNull String imgUrl,
            @NonNull TextView tvMsg
    ) {
        final int size = SizeUtils.dp2px(20);
        final String placeholderChar = "\uFFFC";
        final int start = style.length();
        SpannableString imageSpanStr = new SpannableString(placeholderChar);
        Drawable placeholder = ContextCompat.getDrawable(tvMsg.getContext(), R.mipmap.banner_default);
        if (placeholder == null) {
            placeholder = ContextCompat.getDrawable(tvMsg.getContext(), android.R.color.transparent);
        }
        if (placeholder != null) {
            placeholder = placeholder.mutate();
            placeholder.setBounds(0, 0, size, size);
            imageSpanStr.setSpan(
                    new CenterAlignImageSpan(placeholder),
                    0,
                    placeholderChar.length(),
                    Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
            );
        }
        style.append(imageSpanStr);
        final int end = style.length();
        final SpannableStringBuilder builder = style;

        Glide.with(tvMsg.getContext())
                .asBitmap()
                .load(imgUrl)
                .override(size, size)
                .into(new CustomTarget<Bitmap>(size, size) {
                    @Override
                    public void onResourceReady(
                            @NonNull Bitmap resource,
                            @Nullable Transition<? super Bitmap> transition
                    ) {
                        if (tvMsg.getTag(R.id.tv_name) != builder) {
                            return;
                        }
                        BitmapDrawable drawable = new BitmapDrawable(tvMsg.getResources(), resource);
                        drawable.setBounds(0, 0, size, size);
                        builder.setSpan(
                                new CenterAlignImageSpan(drawable),
                                start,
                                end,
                                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
                        );
                        tvMsg.setText(builder);
                        reapplyBubbleTextColorIfReady(tvMsg);
                    }

                    @Override
                    public void onLoadCleared(@Nullable Drawable placeholder) {
                    }
                });
    }

    private void appendImageResSpan(SpannableStringBuilder style, int imgRes) {
        Drawable drawable = ContextCompat.getDrawable(getContext(), imgRes);
        if (drawable == null) {
            return;
        }
        drawable = drawable.mutate();
        int imageHeight = SizeUtils.sp2px(14);
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        int imageWidth = imageHeight;
        if (intrinsicWidth > 0 && intrinsicHeight > 0) {
            imageWidth = intrinsicWidth * imageHeight / intrinsicHeight;
        }
        drawable.setBounds(0, 0, imageWidth, imageHeight);
        int start = style.length();
        style.append("\uFFFC");
        style.setSpan(new CenterAlignImageSpan(drawable), start, start + 1, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
    }

    @Override
    public void onViewAttachedToWindow(@NonNull BaseViewHolder holder) {
        super.onViewAttachedToWindow(holder);
        // 从装扮页返回 / 换装后 Glide 会 pause WebP，可见条目需主动恢复播放
        DynamicBubbleEffectsHelper.restartCornerAnimations(
                holder.getViewOrNull(R.id.iv_bubble_lt),
                holder.getViewOrNull(R.id.iv_bubble_rt),
                holder.getViewOrNull(R.id.iv_bubble_lb),
                holder.getViewOrNull(R.id.iv_bubble_rb)
        );
    }

    @Override
    public void onViewRecycled(@NonNull BaseViewHolder holder) {
        super.onViewRecycled(holder);
        DynamicBubbleEffectsHelper.clearCorners(
                holder.getViewOrNull(R.id.fl_bubble),
                holder.getViewOrNull(R.id.iv_bubble_lt),
                holder.getViewOrNull(R.id.iv_bubble_rt),
                holder.getViewOrNull(R.id.iv_bubble_lb),
                holder.getViewOrNull(R.id.iv_bubble_rb)
        );
        TextView tvMsg = holder.getViewOrNull(R.id.tv_msg);
        if (tvMsg != null) {
            tvMsg.setTag(R.id.tv_msg, null);
            tvMsg.setTag(R.id.tv_name, null);
        }
    }

    private boolean isGif(String url) {
        return url != null && url.toLowerCase().endsWith(".gif");
    }

    /** 公屏用户聊天（含图/@）；系统/礼物/进房等不挂动态气泡四角 */
    private static boolean isUserChatBubbleMessage(@Nullable String messageType) {
        return RoomCustomMessage.CHAT_MSG.equals(messageType)
                || RoomCustomMessage.CHAT_MSG_AT.equals(messageType)
                || RoomCustomMessage.CHAT_MSG_IMG.equals(messageType);
    }

    /**
     * 公屏气泡：网络图 → 九宫格背景；有气泡时去掉整条灰底，避免双层。
     * 亮底黑字 / 暗底白字。
     */
    private void applyBubbleBackground(
            @NonNull TextView tvMsg,
            @NonNull ConstraintLayout rlBack,
            @Nullable String bubbleUrl,
            @Nullable String messageType
    ) {
        final int emptyPadH = SizeUtils.dp2px(9);
        final int emptyPadV = SizeUtils.dp2px(8);
        // 与历史公屏内边距对齐，避免所有旧气泡被拉大 padding
        final int bubblePadL = emptyPadH;
        final int bubblePadT = emptyPadV;
        final int bubblePadR = emptyPadH;
        final int bubblePadB = emptyPadV;
        final BubbleBindTag bindTag = new BubbleBindTag(bubbleUrl);
        tvMsg.setTag(R.id.tv_msg, bindTag);

        if (ObjectUtils.isEmpty(bubbleUrl)) {
            tvMsg.setBackground(null);
            tvMsg.setPadding(emptyPadH, emptyPadV, emptyPadH, emptyPadV);
            // 复位亮底黑字残留，避免复用到公告/无气泡聊天时正文发黑
            applyBubbleTextColor(tvMsg, false);
            return;
        }

        tvMsg.setBackground(null);
        tvMsg.setPadding(bubblePadL, bubblePadT, bubblePadR, bubblePadB);
        if (!MESSAGE_INTO_ROOM.equals(messageType)) {
            rlBack.setBackgroundResource(0);
        }

        Glide.with(tvMsg.getContext())
                .asFile()
                .load(bubbleUrl)
                .into(new CustomTarget<File>() {
                    @Override
                    public void onResourceReady(
                            @NonNull File resource,
                            @Nullable Transition<? super File> transition
                    ) {
                        final String requestUrl = bubbleUrl;
                        ThreadUtils.executeByIo(new ThreadUtils.SimpleTask<BubbleBgResult>() {
                            @Override
                            public BubbleBgResult doInBackground() {
                                FileInputStream inputStream = null;
                                try {
                                    inputStream = new FileInputStream(resource);
                                    BitmapFactory.Options options = new BitmapFactory.Options();
                                    options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                    Bitmap bitmap = BitmapFactory.decodeStream(inputStream, null, options);
                                    if (bitmap == null) {
                                        return null;
                                    }
                                    NinePatchDrawableFactory.BubbleBackgroundMeta meta =
                                            NinePatchDrawableFactory.createBubbleBackgroundMeta(
                                                    getContext().getResources(), bitmap);
                                    return new BubbleBgResult(meta.drawable, meta.isLight);
                                } catch (Throwable t) {
                                    return null;
                                } finally {
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (Throwable ignored) {
                                        }
                                    }
                                }
                            }

                            @Override
                            public void onSuccess(BubbleBgResult result) {
                                if (result == null || result.drawable == null) {
                                    return;
                                }
                                Object tag = tvMsg.getTag(R.id.tv_msg);
                                if (!(tag instanceof BubbleBindTag)
                                        || !requestUrlEquals((BubbleBindTag) tag, requestUrl)) {
                                    return;
                                }
                                BubbleBindTag bind = (BubbleBindTag) tag;
                                bind.light = result.light;
                                tvMsg.setBackground(result.drawable);
                                Rect patchPad = new Rect();
                                if (result.drawable.getPadding(patchPad)) {
                                    tvMsg.setPadding(
                                            Math.max(patchPad.left, bubblePadL),
                                            Math.max(patchPad.top, bubblePadT),
                                            Math.max(patchPad.right, bubblePadR),
                                            Math.max(patchPad.bottom, bubblePadB));
                                } else {
                                    tvMsg.setPadding(bubblePadL, bubblePadT, bubblePadR, bubblePadB);
                                }
                                applyBubbleTextColor(tvMsg, result.light);
                            }
                        });
                    }

                    @Override
                    public void onLoadCleared(@Nullable Drawable placeholder) {
                    }

                    @Override
                    public void onLoadFailed(@Nullable Drawable errorDrawable) {
                        Object tag = tvMsg.getTag(R.id.tv_msg);
                        if (tag instanceof BubbleBindTag
                                && requestUrlEquals((BubbleBindTag) tag, bubbleUrl)) {
                            ((BubbleBindTag) tag).light = false;
                            tvMsg.setBackground(null);
                            tvMsg.setPadding(emptyPadH, emptyPadV, emptyPadH, emptyPadV);
                            applyBubbleTextColor(tvMsg, false);
                        }
                    }
                });
    }

    private void reapplyBubbleTextColorIfReady(@NonNull TextView tvMsg) {
        Object tag = tvMsg.getTag(R.id.tv_msg);
        if (!(tag instanceof BubbleBindTag)) {
            return;
        }
        Boolean light = ((BubbleBindTag) tag).light;
        if (light == null) {
            return;
        }
        applyBubbleTextColor(tvMsg, light);
    }

    /**
     * 亮底黑字 / 暗底白字。只改白/黑正文 span，保留 main_color 等强调色。
     */
    private void applyBubbleTextColor(@NonNull TextView tvMsg, boolean lightBubble) {
        final int target = lightBubble ? Color.BLACK : Color.WHITE;
        tvMsg.setTextColor(target);
        CharSequence text = tvMsg.getText();
        if (!(text instanceof Spannable)) {
            return;
        }
        Spannable spannable = (Spannable) text;
        ForegroundColorSpan[] spans = spannable.getSpans(0, spannable.length(), ForegroundColorSpan.class);
        if (spans == null || spans.length == 0) {
            return;
        }
        for (ForegroundColorSpan span : spans) {
            if (!isAdaptiveBubbleBodyColor(span.getForegroundColor())) {
                continue;
            }
            int start = spannable.getSpanStart(span);
            int end = spannable.getSpanEnd(span);
            int flags = spannable.getSpanFlags(span);
            if (start < 0 || end < start) {
                continue;
            }
            spannable.removeSpan(span);
            spannable.setSpan(new ForegroundColorSpan(target), start, end, flags);
        }
    }

    /**
     * 默认可随气泡明暗切换的正文色（白/近白、黑/近黑）
     */
    private static boolean isAdaptiveBubbleBodyColor(int color) {
        int r = Color.red(color);
        int g = Color.green(color);
        int b = Color.blue(color);
        boolean nearWhite = r > 240 && g > 240 && b > 240;
        boolean nearBlack = r < 25 && g < 25 && b < 25;
        return nearWhite || nearBlack;
    }

    private static boolean requestUrlEquals(@Nullable BubbleBindTag tag, @Nullable String url) {
        return tag != null && url != null && url.equals(tag.url);
    }

    private static final class BubbleBindTag {
        final String url;
        /**
         * null=尚未解码；true=亮底；false=暗底
         */
        @Nullable
        Boolean light;

        BubbleBindTag(@Nullable String url) {
            this.url = url;
        }
    }

    private static final class BubbleBgResult {
        final Drawable drawable;
        final boolean light;

        BubbleBgResult(Drawable drawable, boolean light) {
            this.drawable = drawable;
            this.light = light;
        }
    }

    public interface OnClickMessageUserListener {
        void clickMessageUser(String userId);
    }

    public void setClickMessageUserListener(OnClickMessageUserListener mOnClickMessageUserListener) {
        this.mOnClickMessageUserListener = mOnClickMessageUserListener;
    }

    public static class MsgInfo {
        private String content = "";
        private String clickId = "";
        private boolean clicked = false;
        private String imgUrl;
        private int imgRes;
        private int start = 0;
        private int end = 0;
        private String logo = "";
        private String gift = "";
        private int contentColor = R.color.color_FFFFFF;
        private int sex;

        public int getImgRes() {
            return imgRes;
        }

        public void setImgRes(int imgRes) {
            this.imgRes = imgRes;
        }

        public String getImgUrl() {
            return imgUrl;
        }

        public void setImgUrl(String imgUrl) {
            this.imgUrl = imgUrl;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public void setClickId(String clickId) {
            this.clickId = clickId;
        }

        public void setClicked(boolean clicked) {
            this.clicked = clicked;
        }

        public void setStart(int start) {
            this.start = start;
        }

        public void setEnd(int end) {
            this.end = end;
        }

        public void setLogo(String logo) {
            this.logo = logo;
        }

        public void setGift(String gift) {
            this.gift = gift;
        }

        public int getSex() {
            return sex;
        }

        public void setSex(int sex) {
            this.sex = sex;
        }

        public int getContentColor() {
            return contentColor;
        }

        public void setContentColor(int contentColor) {
            this.contentColor = contentColor;
        }

        public String getGift() {
            return gift;
        }


        public String getLogo() {
            return logo;
        }

        public String getContent() {
            return content;
        }

        public String getClickId() {
            return clickId;
        }

        public boolean isClicked() {
            return clicked;
        }

        public int getStart() {
            return start;
        }

        public int getEnd() {
            return end;
        }
    }
}
