package com.benben.room.widget.room.danmu;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.benben.bean.SvgaGiftBean;
import com.benben.widget.R;
import com.benben.widget.UserDetailsLabelView;
import com.benben.widget.effect.EffectView;
import com.benben.widget.effect.RoomCustomMessage;
import com.blankj.utilcode.util.BarUtils;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/**
 * 弹幕 View。
 * <p>
 * 对齐完整版：真实量宽、按宽度算同轨空闲、动画滚到 {@code -textWidth}、父级不裁剪。
 * 本仓差分：仅处理已有 cmd / 布局（保留 {@code BIG_GIFT_MSG_TWO}、{@code item_bullet} 爵位铭牌等）；
 * 不引入完整版独有类型与布局（如 CP / 加冕 / {@code item_big_gif_bullet}）。
 */
public class DanmuView extends FrameLayout {
    private static final int MAX_TRACKS = 5;
    /**
     * 轨道最短空闲时间（宽度未知或极短弹幕时的兜底）
     */
    private static final long TRACK_IDLE_MS_MIN = 400L;
    /**
     * 同轨两条弹幕之间的最小水平间距
     */
    private static final int TRACK_GAP_DP = 32;
    /**
     * 弹幕横向滚动速度（px/s）
     */
    private static final float DANMU_SPEED_PX_PER_SEC = 150F;
    /**
     * 游戏横幅 message 循环滚动次数（含首次）
     */
    private static final int GAME_SEABED_SCROLL_LOOPS = 3;
    /**
     * 游戏横幅排队上限，超出丢最旧，避免积压
     */
    private static final int GAME_SEABED_QUEUE_MAX = 20;
    /**
     * 固定轨弹幕排队上限（send_big_gift 等），超出丢最旧
     */
    private static final int FIXED_TRACK_QUEUE_MAX = 30;

    private final List<View> danmuList = new ArrayList<>();
    private final List<TrackInfo> trackList = new ArrayList<>();
    private OnDanMuClickListener listener;
    /** 当前固定游戏横幅（胶囊） */
    private View gameSeabedBannerView;
    /** message 文案横滚动画 */
    private ObjectAnimator gameSeabedTextAnimator;
    /** 游戏横幅队列：播放中来新消息先入队，滚完再播下一条 */
    private final Queue<DMBean> gameSeabedQueue = new ArrayDeque<>();
    /** 固定轨 0 排队：不换轨、忙时等待不丢弃 */
    private final ArrayDeque<DMBean> fixedTrackQueue = new ArrayDeque<>();
    /** 固定轨是否正在播 / 等待空闲 */
    private boolean fixedTrackBusy;
    private final Runnable fixedTrackPumpRunnable = this::pumpFixedTrack;

    private static class TrackInfo {
        long lastAddTime;
        int lastTextWidth;
    }

    public DanmuView(Context context) {
        super(context);
        initDanmuContainer();
        setLayoutParams(new LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
        ));
    }

    public DanmuView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        initDanmuContainer();
    }

    public DanmuView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initDanmuContainer();
    }

    public DanmuView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        initDanmuContainer();
    }

    /**
     * 允许子 View 宽于屏幕，滚动时不被裁切
     */
    private void initDanmuContainer() {
        setClipChildren(false);
        setClipToPadding(false);
    }

    /**
     * 文字弹幕：WRAP_CONTENT + UNSPECIFIED，避免被父宽 AT_MOST 截断。
     * 特效 MATCH_PARENT：按父宽测量；WRAP_CONTENT 量宽为 0（layout_effect 内 MATCH_PARENT）时回退父宽。
     */
    @Override
    protected void measureChildWithMargins(View child, int parentWidthMeasureSpec, int widthUsed,
                                           int parentHeightMeasureSpec, int heightUsed) {
        final MarginLayoutParams lp = (MarginLayoutParams) child.getLayoutParams();
        final int horizontalPadding = getPaddingLeft() + getPaddingRight()
                + lp.leftMargin + lp.rightMargin + widthUsed;
        final int childHeightMeasureSpec = getChildMeasureSpec(parentHeightMeasureSpec,
                getPaddingTop() + getPaddingBottom() + lp.topMargin + lp.bottomMargin + heightUsed,
                lp.height);
        if (lp.width == LayoutParams.WRAP_CONTENT) {
            child.measure(MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED), childHeightMeasureSpec);
            if (child.getMeasuredWidth() > 0) {
                return;
            }
            child.measure(getChildMeasureSpec(parentWidthMeasureSpec, horizontalPadding, LayoutParams.MATCH_PARENT),
                    childHeightMeasureSpec);
            return;
        }
        child.measure(getChildMeasureSpec(parentWidthMeasureSpec, horizontalPadding, lp.width),
                childHeightMeasureSpec);
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        initTracks();
    }

    private void initTracks() {
        trackList.clear();
        for (int i = 0; i < MAX_TRACKS; i++) {
            trackList.add(new TrackInfo());
        }
    }

    private void ensureTracks() {
        if (trackList.isEmpty()) {
            initTracks();
        }
    }

    /**
     * 弹幕轨道总数（当前为 5，0 为最上）
     */
    public int getMaxTracks() {
        return MAX_TRACKS;
    }

    /**
     * 指定轨道是否空闲。
     * 同速滚动时，前一条需至少滚过「自身宽度 + 间距」后，新弹幕从右侧入场才不会追上遮挡。
     */
    public boolean isTrackAvailable(int trackIndex) {
        ensureTracks();
        if (trackIndex < 0 || trackIndex >= trackList.size() || getHeight() <= 0) {
            return false;
        }
        TrackInfo track = trackList.get(trackIndex);
        return System.currentTimeMillis() - track.lastAddTime >= getTrackSafeIdleMs(track);
    }

    private long getTrackSafeIdleMs(TrackInfo track) {
        int gapPx = SizeUtils.dp2px(TRACK_GAP_DP);
        int width = track.lastTextWidth > 0 ? track.lastTextWidth : SizeUtils.dp2px(120);
        long ms = (long) ((width + gapPx) / DANMU_SPEED_PX_PER_SEC * 1000L);
        return Math.max(ms, TRACK_IDLE_MS_MIN);
    }

    private int getTrackHeight() {
        int statusBarHeight = BarUtils.getStatusBarHeight();
        int availableHeight = Math.max(0, getHeight() - statusBarHeight);
        return availableHeight / MAX_TRACKS;
    }

    private int measureDanmuWidth(View danmuView) {
        if (danmuView == null) {
            return 0;
        }
        if (danmuView.getWidth() > 0) {
            return danmuView.getWidth();
        }
        danmuView.measure(
                MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED),
                MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED)
        );
        return Math.max(0, danmuView.getMeasuredWidth());
    }

    /**
     * 将轨道下标转为 Y；越界或未布局返回 -1。会刷新该轨 lastAddTime / lastTextWidth。
     */
    private int resolveTrackY(int trackIndex, int textWidth) {
        ensureTracks();
        if (trackIndex < 0 || trackIndex >= trackList.size() || getHeight() <= 0) {
            return -1;
        }
        int trackHeight = getTrackHeight();
        if (trackHeight <= 0) {
            return -1;
        }
        TrackInfo track = trackList.get(trackIndex);
        track.lastAddTime = System.currentTimeMillis();
        if (textWidth > 0) {
            track.lastTextWidth = textWidth;
        }
        return BarUtils.getStatusBarHeight() + trackIndex * trackHeight;
    }

    /**
     * 自动选一条空闲轨道的 Y；无可用轨道返回 -1。
     */
    private int getAvailableTrackY(int textWidth) {
        ensureTracks();
        if (getHeight() <= 0) {
            return -1;
        }
        int trackHeight = getTrackHeight();
        if (trackHeight <= 0) {
            return -1;
        }

        long currentTime = System.currentTimeMillis();
        int bestTrackIndex = -1;
        long maxWaitTime = 0;

        for (int i = 0; i < trackList.size(); i++) {
            TrackInfo track = trackList.get(i);
            long timeSinceLastAdd = currentTime - track.lastAddTime;
            long needIdle = getTrackSafeIdleMs(track);
            if (timeSinceLastAdd >= needIdle && timeSinceLastAdd > maxWaitTime) {
                maxWaitTime = timeSinceLastAdd;
                bestTrackIndex = i;
            }
        }
        if (bestTrackIndex == -1) {
            return -1;
        }
        return resolveTrackY(bestTrackIndex, textWidth);
    }

    /**
     * 添加弹幕（自动分配空闲轨道）。
     * {@code send_big_gift} 无特效时改走 {@link #addFixedTrackText(DMBean)}（文字轨兜底）；
     * 有 {@code effects} 时走 enter_view 横幅特效（同开爵）。
     */
    public void addText(DMBean dmBean) {
        if (dmBean != null
                && RoomCustomMessage.SEND_BIG_GIFT.equals(dmBean.getCmd())
                && ObjectUtils.isEmpty(dmBean.getImageEffects())) {
            addFixedTrackText(dmBean);
            return;
        }
        addText(dmBean, -1, false);
    }

    /**
     * @param trackIndex 轨道下标；{@code -1} 自动选轨。全屏特效类弹幕忽略轨道参数。
     */
    public void addText(DMBean dmBean, int trackIndex) {
        addText(dmBean, trackIndex, false);
    }

    /**
     * 固定最上轨（轨 0）横滚：多条排队不换轨、不因轨忙丢弃（send_big_gift 等）。
     */
    public void addFixedTrackText(DMBean dmBean) {
        if (ObjectUtils.isEmpty(dmBean) || ObjectUtils.isEmpty(dmBean.getCmd())) {
            return;
        }
        if (RoomCustomMessage.SEND_BIG_GIFT.equals(dmBean.getCmd())
                && ObjectUtils.isEmpty(dmBean.getMessage())) {
            LogUtils.e("DanmuView", "send_big_gift message empty, skip");
            return;
        }
        if (ObjectUtils.isEmpty(dmBean.getType())) {
            dmBean.setType("1");
        }
        while (fixedTrackQueue.size() >= FIXED_TRACK_QUEUE_MAX) {
            fixedTrackQueue.poll();
        }
        fixedTrackQueue.offer(dmBean);
        pumpFixedTrack();
    }

    private void pumpFixedTrack() {
        removeCallbacks(fixedTrackPumpRunnable);
        if (fixedTrackBusy) {
            return;
        }
        DMBean next = fixedTrackQueue.peek();
        if (next == null) {
            return;
        }
        if (getHeight() <= 0) {
            if (isAttachedToWindow()) {
                getViewTreeObserver().addOnGlobalLayoutListener(new OnGlobalLayoutListener() {
                    @Override
                    public void onGlobalLayout() {
                        if (getHeight() <= 0) {
                            return;
                        }
                        getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        pumpFixedTrack();
                    }
                });
            }
            return;
        }
        if (!isTrackAvailable(0)) {
            TrackInfo track = trackList.isEmpty() ? null : trackList.get(0);
            long delay = track == null ? TRACK_IDLE_MS_MIN : getTrackSafeIdleMs(track);
            postDelayed(fixedTrackPumpRunnable, Math.max(delay, TRACK_IDLE_MS_MIN));
            return;
        }
        fixedTrackQueue.poll();
        fixedTrackBusy = true;
        boolean accepted = addText(next, 0, false, () -> {
            fixedTrackBusy = false;
            pumpFixedTrack();
        });
        if (!accepted) {
            fixedTrackQueue.addFirst(next);
            fixedTrackBusy = false;
            postDelayed(fixedTrackPumpRunnable, TRACK_IDLE_MS_MIN);
        }
    }

    /**
     * @param trackIndex    指定轨，&lt;0 自动选轨
     * @param forceWhenBusy 指定轨忙时改选其它空闲轨（仍不叠字）
     */
    public void addText(DMBean dmBean, int trackIndex, boolean forceWhenBusy) {
        addText(dmBean, trackIndex, forceWhenBusy, null);
    }

    /**
     * @param onAnimEnd 横滚结束回调（固定轨排队用）；特效/游戏胶囊类不回调
     * @return 是否已接受入轨（忙轨丢弃 / 空数据返回 false）
     */
    private boolean addText(DMBean dmBean, int trackIndex, boolean forceWhenBusy,
                            @Nullable Runnable onAnimEnd) {
        if (ObjectUtils.isEmpty(dmBean) || ObjectUtils.isEmpty(dmBean.getCmd())) {
            if (getChildCount() == 0) {
                setVisibility(GONE);
            }
            return false;
        }
        setVisibility(VISIBLE);

        // 游戏横幅：胶囊固定；仅 message 右→左循环滚 5 次后消失（勿走整条弹幕横滚）
        if (RoomCustomMessage.GAME_SEABED.equals(dmBean.getCmd())) {
            showGameSeabedBanner(dmBean);
            return true;
        }

        // 横幅特效类：进场 / 大礼物 / 开爵 / 赠送大礼物全服通知（本仓另含 BIG_GIFT_MSG_TWO）
        // send_big_gift 挂 top_banner_view：顶部固定、播 3 次、FIT_CENTER 防裁切
        boolean isBannerEffectCmd = RoomCustomMessage.MESSAGE_INTO_ROOM.equals(dmBean.getCmd())
                || RoomCustomMessage.BIG_GIFT_MSG.equals(dmBean.getCmd())
                || RoomCustomMessage.BIG_GIFT_MSG_TWO.equals(dmBean.getCmd())
                || RoomCustomMessage.OPEN_PEERAGE.equals(dmBean.getCmd())
                || RoomCustomMessage.SEND_BIG_GIFT.equals(dmBean.getCmd());
        if (isBannerEffectCmd && ObjectUtils.isNotEmpty(dmBean.getImageEffects())) {
            View inflate = LayoutInflater.from(getContext())
                    .inflate(com.benben.room.R.layout.layout_effect, this, false);
            EffectView effectView = inflate.findViewById(com.benben.room.R.id.effect_view);
            // 填满固定槽；最小化 DecorView 全屏时回退为横幅高度
            ViewGroup.LayoutParams effectLp = effectView.getLayoutParams();
            boolean isSendBigGift = RoomCustomMessage.SEND_BIG_GIFT.equals(dmBean.getCmd());
            // send_big_gift 横幅含翅膀装饰，须高于爵位槽 105dp，避免上下裁切
            int bannerHeight = getResources().getDimensionPixelSize(
                    isSendBigGift ? com.benben.widget.R.dimen.dp_160 : com.benben.widget.R.dimen.dp_105);
            if (getLayoutParams() != null
                    && getLayoutParams().height > 0
                    && getLayoutParams().height != ViewGroup.LayoutParams.MATCH_PARENT) {
                effectLp.width = ViewGroup.LayoutParams.MATCH_PARENT;
                effectLp.height = ViewGroup.LayoutParams.MATCH_PARENT;
            } else {
                effectLp.width = ViewGroup.LayoutParams.MATCH_PARENT;
                effectLp.height = bannerHeight;
            }
            effectView.setLayoutParams(effectLp);
            effectView.setOnPlayEndListener(() -> {
                effectView.setOnClickListener(null);
                removeView(inflate);
                if (getChildCount() == 0) {
                    setVisibility(GONE);
                }
            });
            addView(inflate, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
            TextView tvGoRoom = inflate.findViewById(com.benben.room.R.id.tv_go_room);
            if (isSendBigGift) {
                // 特效异步下载/解码：按钮等 onVideoStart 再显，避免空槽先露出「去围观」
                if (tvGoRoom != null) {
                    tvGoRoom.setVisibility(GONE);
                }
                effectView.setOnPlayStartListener(() -> {
                    effectView.setOnPlayStartListener(null);
                    if (!isAttachedToWindow() || inflate.getParent() == null) {
                        return;
                    }
                    bindGoRoomClick(inflate, tvGoRoom, dmBean);
                });
            } else {
                if (tvGoRoom != null) {
                    tvGoRoom.setVisibility(GONE);
                    tvGoRoom.setOnClickListener(null);
                }
                effectView.setOnClickListener(v -> {
                    if (listener != null) {
                        String directId = dmBean.getDirectId();
                        if (ObjectUtils.isNotEmpty(directId)) {
                            listener.onClick(directId);
                            effectView.setOnClickListener(null);
                        }
                    }
                });
            }
            List<DMBean.GiftUser> toUserList = dmBean.getToUserList();
            if (ObjectUtils.isNotEmpty(toUserList)) {
                for (DMBean.GiftUser giftUser : toUserList) {
                    effectView.addEffect(getSvgaGiftBean(dmBean, giftUser), false);
                }
            } else {
                effectView.addEffect(getSvgaGiftBean(dmBean, new DMBean.GiftUser()), false);
            }
            effectView.setVisibility(View.VISIBLE);
            return true;
        }
        if (isBannerEffectCmd
                && !RoomCustomMessage.SEND_BIG_GIFT.equals(dmBean.getCmd())) {
            // 其它横幅无 imageEffects 则跳过；send_big_gift 无特效可回落文字轨
            LogUtils.e("DanmuView", "effect imageEffects empty, skip cmd=" + dmBean.getCmd());
            if (getChildCount() == 0) {
                setVisibility(GONE);
            }
            return false;
        }

        // 横滚文字
        View inflate;
        if (RoomCustomMessage.SEND_BIG_GIFT.equals(dmBean.getCmd())) {
            // 无 effects 兜底：游戏通知样式文字胶囊，固定轨横滚
            String message = dmBean.getMessage();
            if (ObjectUtils.isEmpty(message)) {
                return false;
            }
            inflate = LayoutInflater.from(getContext())
                    .inflate(com.benben.room.R.layout.item_send_big_gift_banner, this, false);
            TextView tvContent = inflate.findViewById(com.benben.room.R.id.tv_content);
            TextView tvGoRoom = inflate.findViewById(com.benben.room.R.id.tv_go_room);
            tvContent.setText(message);
            tvContent.setSingleLine(true);
            tvContent.setHorizontallyScrolling(true);
            tvContent.setEllipsize(null);
            bindGoRoomClick(inflate, tvGoRoom, dmBean);
        } else if (RoomCustomMessage.TRUMPET_MSG.equals(dmBean.getCmd())
                || RoomCustomMessage.START_SUPER.equals(dmBean.getCmd())
                || RoomCustomMessage.BIG_RED_ENVELOPE.equals(dmBean.getCmd())) {
            SpannableStringBuilder content = getContent(dmBean);
            if (ObjectUtils.isEmpty(content)) {
                return false;
            }
            inflate = LayoutInflater.from(getContext()).inflate(R.layout.item_bullet, this, false);
            TextView tvContent = inflate.findViewById(R.id.tv_content);
            TextView tvGoRoom = inflate.findViewById(R.id.tv_go_room);

            ImageView iv = inflate.findViewById(R.id.iv);
            UserDetailsLabelView userDetailsLabel = inflate.findViewById(R.id.user_details_label);
            tvContent.setText(content);
            tvContent.setSingleLine(true);
            tvContent.setHorizontallyScrolling(true);
            tvContent.setEllipsize(null);
            if (iv != null) {
                iv.setVisibility(VISIBLE);
            }
            bindUserLabels(userDetailsLabel, dmBean);
            bindGoRoomClick(inflate, tvGoRoom, dmBean);
        } else {
            // 其它已有 cmd：通用 item_bullet 文案（不新增布局）
            SpannableStringBuilder content = getContent(dmBean);
            if (ObjectUtils.isEmpty(content)) {
                return false;
            }
            inflate = LayoutInflater.from(getContext()).inflate(R.layout.item_bullet, this, false);
            TextView tvContent = inflate.findViewById(R.id.tv_content);
            TextView tvGoRoom = inflate.findViewById(R.id.tv_go_room);
            UserDetailsLabelView userDetailsLabel = inflate.findViewById(R.id.user_details_label);
            tvContent.setText(content);
            tvContent.setSingleLine(true);
            tvContent.setHorizontallyScrolling(true);
            tvContent.setEllipsize(null);
            bindUserLabels(userDetailsLabel, dmBean);
            bindGoRoomClick(inflate, tvGoRoom, dmBean);
        }

        int screenWidth = getResources().getDisplayMetrics().widthPixels;
        int textWidth = measureDanmuWidth(inflate);
        if (textWidth <= 0) {
            textWidth = SizeUtils.dp2px(120);
        }
        int startY;
        if (trackIndex >= 0) {
            if (isTrackAvailable(trackIndex)) {
                startY = resolveTrackY(trackIndex, textWidth);
            } else if (forceWhenBusy) {
                startY = getAvailableTrackY(textWidth);
            } else {
                return false;
            }
        } else {
            startY = getAvailableTrackY(textWidth);
        }
        if (startY == -1) {
            // 固定轨排队由 pump 重试；普通弹幕 height=0 时挂 layout 再试
            if (onAnimEnd == null && isAttachedToWindow() && getHeight() <= 0) {
                getViewTreeObserver().addOnGlobalLayoutListener(new OnGlobalLayoutListener() {
                    @Override
                    public void onGlobalLayout() {
                        if (getHeight() <= 0) {
                            return;
                        }
                        getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        addText(dmBean, trackIndex, forceWhenBusy);
                    }
                });
            }
            return false;
        }
        inflate.setY(startY);
        // 先移出屏幕再 addView，避免 post 前一帧闪在 x=0
        int containerWidth = Math.max(getWidth(), screenWidth);
        inflate.setTranslationX(containerWidth);
        addView(inflate, new LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        // type=2 进场类 / 固定轨横幅：计入列表，便于 clearRunning 取消动画
        if ("2".equalsIgnoreCase(dmBean.getType())
                || RoomCustomMessage.SEND_BIG_GIFT.equals(dmBean.getCmd())) {
            danmuList.add(inflate);
        }
        View finalInflate = inflate;
        final int finalStartY = startY;
        final int reservedWidth = textWidth;
        final int animContainerWidth = containerWidth;
        inflate.post(() -> {
            int animWidth = finalInflate.getWidth();
            if (animWidth <= 0) {
                animWidth = measureDanmuWidth(finalInflate);
            }
            if (animWidth <= 0) {
                animWidth = reservedWidth > 0 ? reservedWidth : animContainerWidth;
            }
            updateTrackTextWidth(finalStartY, animWidth);
            float startX = animContainerWidth;
            float endX = -animWidth;
            float totalDistance = startX - endX;
            long duration = Math.max(800L,
                    (long) (totalDistance / DANMU_SPEED_PX_PER_SEC * 1000L));
            finalInflate.setTranslationX(startX);
            ObjectAnimator animator = ObjectAnimator.ofFloat(
                    finalInflate, "translationX", startX, endX);
            animator.setDuration(duration);
            animator.setInterpolator(new LinearInterpolator());
            animator.addListener(new AnimatorListenerAdapter() {
                @Override
                public void onAnimationEnd(Animator animation) {
                    removeView(finalInflate);
                    danmuList.remove(finalInflate);
                    if (getChildCount() == 0) {
                        setVisibility(GONE);
                    }
                    if (onAnimEnd != null) {
                        onAnimEnd.run();
                    }
                }
            });
            finalInflate.setTag(animator);
            animator.start();
        });
        return true;
    }

    private void clearFixedTrackAll() {
        removeCallbacks(fixedTrackPumpRunnable);
        fixedTrackQueue.clear();
        fixedTrackBusy = false;
    }

    /**
     * 海洋游戏横幅：胶囊固定；message 默认循环滚 5 次。
     * 播放中来新消息：入队，并令当前这一轮滚完即切下一条（不跑满剩余次数）；
     * 下一条重新计满 5 次。
     */
    private void showGameSeabedBanner(DMBean dmBean) {
        String message = dmBean.getMessage();
        if (ObjectUtils.isEmpty(message)) {
            LogUtils.e("DanmuView", "game_seabed message empty, skip");
            if (gameSeabedBannerView == null && gameSeabedQueue.isEmpty() && getChildCount() == 0) {
                setVisibility(GONE);
            }
            return;
        }
        // 正在播：入队，当前这一轮结束后切下一条
        if (gameSeabedBannerView != null) {
            enqueueGameSeabed(dmBean);
            return;
        }
        playGameSeabedBanner(dmBean);
    }

    private void enqueueGameSeabed(DMBean dmBean) {
        while (gameSeabedQueue.size() >= GAME_SEABED_QUEUE_MAX) {
            gameSeabedQueue.poll();
        }
        gameSeabedQueue.offer(dmBean);
        // 已在滚：把剩余循环砍掉，等本轮 translation 走完 → onAnimationEnd → 切下一条
        ObjectAnimator animator = gameSeabedTextAnimator;
        if (animator != null) {
            animator.setRepeatCount(0);
        }
    }

    private void playGameSeabedBanner(DMBean dmBean) {
        setVisibility(VISIBLE);

        View inflate = LayoutInflater.from(getContext())
                .inflate(com.benben.room.R.layout.item_game_seabed_banner, this, false);
        View flMessage = inflate.findViewById(com.benben.room.R.id.fl_message);
        TextView tvContent = inflate.findViewById(com.benben.room.R.id.tv_content);
        TextView tvGoRoom = inflate.findViewById(com.benben.room.R.id.tv_go_room);
        tvContent.setText(dmBean.getMessage());
        tvContent.setSingleLine(true);
        tvContent.setHorizontallyScrolling(true);
        tvContent.setEllipsize(null);
        // 避免 layout 后、动画启动前文字停在 x=0 闪一帧
        tvContent.setVisibility(INVISIBLE);
        bindGoRoomClick(inflate, tvGoRoom, dmBean);

        LayoutParams lp = new LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.gravity = android.view.Gravity.CENTER_VERTICAL;
        gameSeabedBannerView = inflate;
        addView(inflate, lp);

        inflate.post(() -> {
            if (inflate.getParent() == null || gameSeabedBannerView != inflate) {
                return;
            }
            int clipWidth = flMessage != null ? flMessage.getWidth() : 0;
            if (clipWidth <= 0) {
                clipWidth = Math.max(getWidth() - SizeUtils.dp2px(80), SizeUtils.dp2px(120));
            }
            // 窄槽（如屏宽 0.5）时父级 AT_MOST 会把 TextView 量成裁剪宽，全文画不全；
            // 须按 UNSPECIFIED 量真实文案宽并写回 layoutParams，再做横滚
            tvContent.setMaxWidth(Integer.MAX_VALUE);
            tvContent.measure(
                    MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED),
                    MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED));
            int textWidth = tvContent.getMeasuredWidth();
            if (textWidth <= 0) {
                textWidth = SizeUtils.dp2px(120);
            }
            ViewGroup.LayoutParams tvLp = tvContent.getLayoutParams();
            if (tvLp != null) {
                tvLp.width = textWidth;
                tvContent.setLayoutParams(tvLp);
            } else {
                tvContent.setLayoutParams(new FrameLayout.LayoutParams(textWidth,
                        ViewGroup.LayoutParams.WRAP_CONTENT));
            }
            // 文案从裁剪区右侧进、滚出左侧；无排队则循环 GAME_SEABED_SCROLL_LOOPS 次
            // post 前若已入队：只滚 1 次即切下一条
            float startX = clipWidth;
            float endX = -textWidth;
            float distance = startX - endX;
            long duration = Math.max(1200L,
                    (long) (distance / DANMU_SPEED_PX_PER_SEC * 1000L));
            tvContent.setTranslationX(startX);
            tvContent.setVisibility(VISIBLE);
            ObjectAnimator animator = ObjectAnimator.ofFloat(
                    tvContent, "translationX", startX, endX);
            animator.setDuration(duration);
            animator.setInterpolator(new LinearInterpolator());
            int loops = gameSeabedQueue.isEmpty() ? GAME_SEABED_SCROLL_LOOPS : 1;
            // repeatCount = N-1 → 共播放 N 次
            animator.setRepeatCount(Math.max(0, loops - 1));
            animator.setRepeatMode(ValueAnimator.RESTART);
            animator.addListener(new AnimatorListenerAdapter() {
                @Override
                public void onAnimationEnd(Animator animation) {
                    // 全部循环结束后再下一条；cancel 后部分机型仍可能回调
                    if (gameSeabedBannerView == inflate && animation == gameSeabedTextAnimator) {
                        finishCurrentGameSeabedAndPlayNext();
                    }
                }
            });
            gameSeabedTextAnimator = animator;
            animator.start();
        });
    }

    /** 结束当前横幅 UI，若队列有下一条则继续播 */
    private void finishCurrentGameSeabedAndPlayNext() {
        tearDownCurrentGameSeabed();
        DMBean next = gameSeabedQueue.poll();
        if (next != null) {
            playGameSeabedBanner(next);
            return;
        }
        if (getChildCount() == 0) {
            setVisibility(GONE);
        }
    }

    private void tearDownCurrentGameSeabed() {
        ObjectAnimator animator = gameSeabedTextAnimator;
        gameSeabedTextAnimator = null;
        if (animator != null) {
            animator.removeAllListeners();
            if (animator.isRunning() || animator.isPaused()) {
                animator.cancel();
            }
        }
        View banner = gameSeabedBannerView;
        gameSeabedBannerView = null;
        if (banner != null) {
            removeView(banner);
        }
    }

    /** 切房 / destroy：清当前 + 清空队列 */
    private void clearGameSeabedAll() {
        gameSeabedQueue.clear();
        tearDownCurrentGameSeabed();
        if (getChildCount() == 0) {
            setVisibility(GONE);
        }
    }

    /**
     * 「去围观」：有 directId 时显示按钮；整条 + 按钮均可点。
     * 按下时暂停文案横滚，避免滚动中难点中；跳转依赖 {@link #setOnDanMuClickListener}。
     */
    private void bindGoRoomClick(View inflate, TextView tvGoRoom, DMBean dmBean) {
        String directId = resolveDirectId(dmBean);
        if (ObjectUtils.isEmpty(directId)) {
            if (tvGoRoom != null) {
                tvGoRoom.setVisibility(GONE);
                tvGoRoom.setOnClickListener(null);
                tvGoRoom.setOnTouchListener(null);
            }
            inflate.setOnClickListener(null);
            inflate.setOnTouchListener(null);
            return;
        }
        View.OnClickListener goRoom = v -> {
            if (listener != null) {
                listener.onClick(directId);
            }
            resumeGameOrDanmuAnimator(inflate);
        };
        View.OnTouchListener pauseOnPress = (v, event) -> {
            ObjectAnimator animator = resolveAnimatorForPause(inflate);
            if (animator == null) {
                return false;
            }
            int action = event.getAction();
            if (action == MotionEvent.ACTION_DOWN) {
                if (animator.isRunning()) {
                    animator.pause();
                }
            } else if (action == MotionEvent.ACTION_CANCEL) {
                if (animator.isPaused()) {
                    animator.resume();
                }
            }
            return false;
        };
        if (tvGoRoom != null) {
            tvGoRoom.setVisibility(VISIBLE);
            tvGoRoom.setClickable(true);
            tvGoRoom.setOnClickListener(goRoom);
            tvGoRoom.setOnTouchListener(pauseOnPress);
        }
        inflate.setClickable(true);
        inflate.setOnClickListener(goRoom);
        inflate.setOnTouchListener(pauseOnPress);
    }

    private ObjectAnimator resolveAnimatorForPause(View inflate) {
        if (inflate == gameSeabedBannerView && gameSeabedTextAnimator != null) {
            return gameSeabedTextAnimator;
        }
        Object tag = inflate.getTag();
        if (tag instanceof ObjectAnimator) {
            return (ObjectAnimator) tag;
        }
        return null;
    }

    private void resumeGameOrDanmuAnimator(View inflate) {
        ObjectAnimator animator = resolveAnimatorForPause(inflate);
        if (animator != null && animator.isPaused()) {
            animator.resume();
        }
    }

    /** 兼容 directId / direct_id / roomId 等服务端字段 */
    private static String resolveDirectId(DMBean dmBean) {
        if (dmBean == null) {
            return null;
        }
        if (ObjectUtils.isNotEmpty(dmBean.getDirectId())) {
            return dmBean.getDirectId();
        }
        return null;
    }

    /**
     * 本仓 item_bullet 爵位 / 铭牌角标
     */
    private void bindUserLabels(UserDetailsLabelView userDetailsLabel, DMBean dmBean) {
        if (userDetailsLabel == null) {
            return;
        }
        ArrayList<UserDetailsLabelView.LabelItem> objects = new ArrayList<>();
        String peerageImage = dmBean.getPeerageImage();
        String nameplateImage = dmBean.getNameplateImage();
        if (ObjectUtils.isNotEmpty(peerageImage)) {
            objects.add(new UserDetailsLabelView.LabelItem(false, true, peerageImage));
        } else if (ObjectUtils.isNotEmpty(nameplateImage)) {
            objects.add(new UserDetailsLabelView.LabelItem(false, nameplateImage, dmBean.getNameplateName(),
                    ColorUtils.getColor(R.color.color_FFFFFF), 7, 0, 0));
        }
        if (ObjectUtils.isNotEmpty(objects)) {
            userDetailsLabel.setVisibility(View.VISIBLE);
            userDetailsLabel.refreshItems(objects);
        } else {
            userDetailsLabel.setVisibility(GONE);
        }
    }

    private @NonNull SvgaGiftBean getSvgaGiftBean(DMBean dmBean, DMBean.GiftUser giftUser) {
        String userName = giftUser.getUserName();
        SvgaGiftBean svgaGiftBean = new SvgaGiftBean(dmBean.getImageEffects(), dmBean.getImageMd5());
        svgaGiftBean.setNickName(dmBean.getUserName());
        svgaGiftBean.setUserAvatar(dmBean.getUserAvatar());
        svgaGiftBean.setMessageType(dmBean.getCmd());
        String giftImage = dmBean.getGiftImage();
        // 开通爵位：无 giftImage 时用 peerageImage 作融合徽章
        if (ObjectUtils.isEmpty(giftImage)
                && RoomCustomMessage.OPEN_PEERAGE.equals(dmBean.getCmd())) {
            giftImage = dmBean.getPeerageImage();
        }
        svgaGiftBean.setGiftImage(giftImage);
        svgaGiftBean.setGiftCount(dmBean.getGiftNum());
        svgaGiftBean.setPeerageName(dmBean.getPeerageName());
        svgaGiftBean.setMessage(dmBean.getMessage());
        svgaGiftBean.setToUserNickName(userName);
        svgaGiftBean.setMd5(dmBean.getImageMd5());
        svgaGiftBean.setWealth_image(dmBean.getWealthImage());
        svgaGiftBean.setPeerage_image(dmBean.getPeerageImage());
        // 赠送大礼物全服横幅：循环 3 次后消失
        if (RoomCustomMessage.SEND_BIG_GIFT.equals(dmBean.getCmd())) {
            svgaGiftBean.setPlayLoopCount(3);
        }
        return svgaGiftBean;
    }

    private SpannableStringBuilder getContent(DMBean dmBean) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String userName = ObjectUtils.isEmpty(dmBean.getUserName()) ? dmBean.getNickname() : dmBean.getUserName();
        String content = dmBean.getContent();
        String peerageImage = dmBean.getPeerageImage();
        if (RoomCustomMessage.TRUMPET_MSG.equals(dmBean.getCmd())) {
            spannableStringBuilder.append(ObjectUtils.isEmpty(userName) ? "" : userName)
                    .setSpan(new ForegroundColorSpan(ColorUtils.getColor(R.color.main_color)),
                            0, spannableStringBuilder.length(), SpannableStringBuilder.SPAN_INCLUSIVE_EXCLUSIVE);
            spannableStringBuilder.append("：").append(ObjectUtils.isEmpty(content) ? "" : content);
        } else if (RoomCustomMessage.START_SUPER.equals(dmBean.getCmd())) {
            spannableStringBuilder.append("恭喜").append(dmBean.getTitle()).append("的房间进入“超级矿”模式，快来围观~");
        } else if (RoomCustomMessage.BIG_RED_ENVELOPE.equals(dmBean.getCmd())) {
            spannableStringBuilder.append("“").append(ObjectUtils.isEmpty(userName) ? "" : userName)
                    .append("”").append("正在发布红包，点击去抢红包");
        } else {
            spannableStringBuilder.append(ObjectUtils.isEmpty(userName) ? "" : userName)
                    .append(ObjectUtils.isEmpty(content) ? "" : content);
        }
        if (ObjectUtils.isNotEmpty(peerageImage)) {
            spannableStringBuilder.setSpan(
                    new ForegroundColorSpan(ColorUtils.string2Int("1".equals(dmBean.getType()) ? "#8AC2F3" : "#FF5B6D")),
                    0, spannableStringBuilder.length(), SpannableStringBuilder.SPAN_INCLUSIVE_EXCLUSIVE);
        }
        return spannableStringBuilder;
    }

    public void clearRunning() {
        clearGameSeabedAll();
        clearFixedTrackAll();
        for (int i = 0; i < danmuList.size(); i++) {
            View view = danmuList.get(i);
            ObjectAnimator animator = (ObjectAnimator) view.getTag();
            if (animator != null && animator.isRunning()) {
                animator.cancel();
            }
            removeView(view);
        }
        danmuList.clear();
        trackList.clear();
        if (getChildCount() == 0) {
            setVisibility(GONE);
        }
    }

    public void destroy() {
        clearRunning();
        listener = null;
    }

    private void updateTrackTextWidth(int trackY, int textWidth) {
        if (trackList.isEmpty() || getHeight() <= 0) {
            return;
        }
        int trackHeight = getTrackHeight();
        if (trackHeight <= 0) {
            return;
        }
        int statusBarHeight = BarUtils.getStatusBarHeight();
        int trackIndex = (trackY - statusBarHeight) / trackHeight;
        if (trackIndex >= 0 && trackIndex < trackList.size()) {
            trackList.get(trackIndex).lastTextWidth = textWidth;
        }
    }

    public void setOnDanMuClickListener(OnDanMuClickListener listener) {
        this.listener = listener;
    }

    public interface OnDanMuClickListener {
        void onClick(String text);
    }
}
