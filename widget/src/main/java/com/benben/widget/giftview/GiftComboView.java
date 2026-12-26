package com.benben.widget.giftview;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.TypefaceSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.widget.R;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 礼物连击控件
 * 3s 内同 key（送礼人_礼物_接收人）累加连击；每条横幅独立 5s 消失；同时最多 5 条。
 */
public class GiftComboView extends FrameLayout {

    private static final long COMBO_WINDOW_MILLIS = 3000;
    private static final long DISPLAY_DURATION_MILLIS = 5000;
    private static final int MAX_VISIBLE_COMBOS = 5;

    private ScrollView scrollView;
    private LinearLayout containerLayout;
    /** 保序，便于淘汰最旧 */
    private final LinkedHashMap<String, GiftComboBean> comboMap = new LinkedHashMap<>();
    private final LinkedHashMap<String, View> viewMap = new LinkedHashMap<>();
    private final Map<String, Runnable> removeRunnableMap = new HashMap<>();

    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private volatile boolean isCleaningUp = false;

    private Animation inAnim;
    private Animation outAnim;
    /** 防止 animateOut 与 animateIn 竞态 */
    private int animationGeneration = 0;

    public GiftComboView(Context context) {
        super(context);
        init();
    }

    public GiftComboView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public GiftComboView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        Context context = getContext();
        if (context != null) {
            inAnim = AnimationUtils.loadAnimation(context, R.anim.left_in);
            outAnim = AnimationUtils.loadAnimation(context, R.anim.left_out);
        }

        int margin = getResources().getDimensionPixelSize(R.dimen.dp_16);
        int maxHeight = getResources().getDimensionPixelSize(R.dimen.dp_300);

        scrollView = new ScrollView(context);
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.setOverScrollMode(View.OVER_SCROLL_NEVER);
        scrollView.setLayoutParams(new LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                maxHeight
        ));

        containerLayout = new LinearLayout(context);
        containerLayout.setOrientation(LinearLayout.VERTICAL);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(margin, margin, margin, margin);
        containerLayout.setLayoutParams(params);
        scrollView.addView(containerLayout);
        addView(scrollView);
    }

    /**
     * 添加礼物记录（必须在主线程改 View；非主线程自动 post）
     */
    public void addGift(GiftComboBean giftBean) {
        if (giftBean == null || isCleaningUp) return;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            mainHandler.post(() -> addGift(giftBean));
            return;
        }
        if (isCleaningUp) return;

        String comboKey = generateComboKey(giftBean.getUserId(), giftBean.getGiftId(), giftBean.getRevicedUserId());
        long currentTime = System.currentTimeMillis();
        int giftNum = Math.max(1, giftBean.getGiftNum());

        boolean isNewCombo = false;
        GiftComboBean existingCombo = comboMap.get(comboKey);
        if (existingCombo != null) {
            if (currentTime - existingCombo.getLastGiftTime() <= COMBO_WINDOW_MILLIS) {
                existingCombo.incrementComboCount(giftNum);
                existingCombo.setLastGiftTime(currentTime);
                updateComboView(comboKey, existingCombo);
            } else {
                isNewCombo = true;
                removeComboView(comboKey, false);
                giftBean.setComboCount(giftNum);
                giftBean.setLastGiftTime(currentTime);
                comboMap.put(comboKey, giftBean);
            }
        } else {
            isNewCombo = true;
            giftBean.setComboCount(giftNum);
            giftBean.setLastGiftTime(currentTime);
            comboMap.put(comboKey, giftBean);
        }

        if (isNewCombo) {
            trimToMaxVisible(comboKey);
            GiftComboBean combo = comboMap.get(comboKey);
            if (combo != null) {
                addNewGiftView(comboKey, combo);
            }
        }

        scheduleRemoveForCombo(comboKey);
    }

    private String generateComboKey(String userId, String giftId, String revicedUserId) {
        return userId + "_" + giftId + "_" + revicedUserId;
    }

    private static String formatComboCount(int count) {
        return "x" + count;
    }

    /**
     * 超出上限时淘汰最旧（保留刚插入的 comboKey）
     */
    private void trimToMaxVisible(String keepKey) {
        while (comboMap.size() > MAX_VISIBLE_COMBOS) {
            Iterator<String> it = comboMap.keySet().iterator();
            if (!it.hasNext()) break;
            String oldestKey = it.next();
            if (oldestKey.equals(keepKey)) {
                // 理论上最新在尾部；若仅此一条则停止
                break;
            }
            cancelRemoveRunnable(oldestKey);
            removeComboView(oldestKey, false);
        }
    }

    private void updateComboView(String comboKey, GiftComboBean combo) {
        if (isCleaningUp) return;
        View giftView = viewMap.get(comboKey);
        if (giftView == null) return;

        ComboViewHolder holder = (ComboViewHolder) giftView.getTag();
        TextView comboCountView = holder != null ? holder.comboCountView
                : giftView.findViewById(R.id.tv_combo_count);
        if (comboCountView == null) return;

        comboCountView.setText(formatComboCount(combo.getComboCount()));
        comboCountView.animate()
                .scaleX(1.3f)
                .scaleY(1.3f)
                .setDuration(100)
                .withEndAction(() -> {
                    if (!isCleaningUp && comboCountView.isAttachedToWindow()) {
                        comboCountView.animate()
                                .scaleX(1.0f)
                                .scaleY(1.0f)
                                .setDuration(100)
                                .start();
                    }
                })
                .start();
    }

    private void addNewGiftView(String comboKey, GiftComboBean combo) {
        if (containerLayout == null || isCleaningUp) return;

        boolean wasEmpty = containerLayout.getChildCount() == 0;
        View giftView = createGiftView(combo);
        if (giftView == null) return;

        viewMap.put(comboKey, giftView);
        containerLayout.addView(giftView);

        if (wasEmpty) {
            animateIn();
        }
        scrollToBottom();
    }

    private void scrollToBottom() {
        if (scrollView == null || !scrollView.isAttachedToWindow()) return;
        scrollView.post(() -> {
            if (scrollView != null && scrollView.isAttachedToWindow()) {
                scrollView.fullScroll(View.FOCUS_DOWN);
            }
        });
    }

    private View createGiftView(GiftComboBean combo) {
        Context ctx = getContext();
        if (ctx == null || containerLayout == null) return null;

        View giftView = LayoutInflater.from(ctx).inflate(R.layout.item_gift_combo, containerLayout, false);
        if (giftView == null) return null;

        ComboViewHolder holder = new ComboViewHolder();
        holder.avatarView = giftView.findViewById(R.id.iv_avatar);
        holder.userNameView = giftView.findViewById(R.id.tv_user_name);
        holder.giftImageView = giftView.findViewById(R.id.iv_gift_image);
        holder.comboCountView = giftView.findViewById(R.id.tv_combo_count);
        holder.tvReciveName = giftView.findViewById(R.id.tv_recive_name);
        giftView.setTag(holder);

        if (holder.userNameView != null) {
            holder.userNameView.setText(combo.getUserName());
        }
        if (holder.comboCountView != null) {
            holder.comboCountView.setText(formatComboCount(combo.getComboCount()));
        }

        if (holder.avatarView != null) {
            int secretResId = ctx.getResources().getIdentifier("ic_secret_man", "mipmap", ctx.getPackageName());
            if (combo.getIsMystery() == 1 && secretResId != 0) {
                holder.avatarView.setImageResource(secretResId);
            } else {
                ImageLoader.loadNetImage(ctx, combo.getUserAvatar(), holder.avatarView);
            }
        }
        if (holder.giftImageView != null) {
            ImageLoader.loadNetImage(ctx, combo.getGiftImage(), holder.giftImageView);
        }

        if (holder.tvReciveName != null) {
            String prefix = ctx.getString(R.string.gift_combo_send_to);
            SpannableStringBuilder fromName = SpannableStringBuilder.valueOf(prefix);
            int startLength = fromName.length();
            String receiveName = combo.getRevicedUserName() != null ? combo.getRevicedUserName() : "";
            fromName.append(receiveName);
            fromName.setSpan(new TypefaceSpan(Typeface.DEFAULT_BOLD), startLength, fromName.length(),
                    SpannableStringBuilder.SPAN_INCLUSIVE_EXCLUSIVE);
            int sizePx = getResources().getDimensionPixelSize(R.dimen.sp_14);
            fromName.setSpan(new AbsoluteSizeSpan(sizePx), startLength, fromName.length(),
                    SpannableStringBuilder.SPAN_INCLUSIVE_EXCLUSIVE);
            holder.tvReciveName.setText(fromName);
        }

        return giftView;
    }

    private void scheduleRemoveForCombo(String comboKey) {
        cancelRemoveRunnable(comboKey);
        Runnable removeRunnable = () -> {
            removeRunnableMap.remove(comboKey);
            removeComboView(comboKey, true);
        };
        removeRunnableMap.put(comboKey, removeRunnable);
        mainHandler.postDelayed(removeRunnable, DISPLAY_DURATION_MILLIS);
    }

    private void cancelRemoveRunnable(String comboKey) {
        Runnable old = removeRunnableMap.remove(comboKey);
        if (old != null) {
            mainHandler.removeCallbacks(old);
        }
    }

    /**
     * @param mayAnimateOut 是否在全部清空时播放整体退出动画
     */
    private void removeComboView(String comboKey, boolean mayAnimateOut) {
        if (isCleaningUp || containerLayout == null) return;

        comboMap.remove(comboKey);
        View viewToRemove = viewMap.remove(comboKey);
        if (viewToRemove != null && viewToRemove.getParent() == containerLayout) {
            containerLayout.removeView(viewToRemove);
        }

        if (mayAnimateOut && comboMap.isEmpty() && containerLayout.getChildCount() == 0) {
            animateOut();
        }
    }

    private void animateIn() {
        animationGeneration++;
        setVisibility(View.VISIBLE);
        if (inAnim != null) {
            clearAnimation();
            startAnimation(inAnim);
        }
    }

    private void animateOut() {
        if (isCleaningUp) return;
        final int currentGen = animationGeneration;
        if (outAnim == null) {
            setVisibility(View.GONE);
            clearItemViews();
            return;
        }
        outAnim.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {
            }

            @Override
            public void onAnimationRepeat(Animation animation) {
            }

            @Override
            public void onAnimationEnd(Animation animation) {
                if (isCleaningUp || currentGen != animationGeneration) return;
                setVisibility(View.GONE);
                clearItemViews();
                outAnim.setAnimationListener(null);
            }
        });
        startAnimation(outAnim);
    }

    private void clearItemViews() {
        if (containerLayout != null) {
            containerLayout.removeAllViews();
        }
        viewMap.clear();
        comboMap.clear();
    }

    /**
     * 清理资源：取消全部回调、清 item、隐藏；保留 ScrollView 结构以便复用
     */
    public void cleanup() {
        isCleaningUp = true;

        for (Runnable runnable : removeRunnableMap.values()) {
            mainHandler.removeCallbacks(runnable);
        }
        removeRunnableMap.clear();
        mainHandler.removeCallbacksAndMessages(null);

        if (outAnim != null) {
            outAnim.setAnimationListener(null);
        }
        clearAnimation();

        clearItemViews();
        setVisibility(View.GONE);

        isCleaningUp = false;
    }

    @Override
    protected void onDetachedFromWindow() {
        cleanup();
        super.onDetachedFromWindow();
    }

    private static class ComboViewHolder {
        ImageView avatarView;
        TextView userNameView;
        ImageView giftImageView;
        TextView comboCountView;
        TextView tvReciveName;
    }
}
