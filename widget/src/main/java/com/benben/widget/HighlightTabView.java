package com.benben.widget;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.SizeUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * 增强版：支持角标、自定义Tab数量的底部波浪导航栏
 */
public class HighlightTabView extends LinearLayout {

    private int currentTabPosition = 0; // 默认选中第一个 tab
    private int tabCount = 4; // 默认 Tab 数量

    // UI 控件
    private LinearLayout tabContainer; // Tab 容器
    private IndicatorView indicatorView; // 指示器 View

    // 数据存储
    private List<TabItem> tabItemList = new ArrayList<>(); // Tab 配置列表
    private final SparseArray<TabViewHolder> tabViewHolderMap = new SparseArray<>(); // Tab 子视图缓存
    private final SparseArray<AnimatorSet> animatorMap = new SparseArray<>();        // Tab 动画缓存
    private final Paint bottomNavFillPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint bottomNavStrokePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint bottomNavGlowPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Path bottomNavPath = new Path();
    private final Path bottomNavOutlinePath = new Path();

    private static class TabViewHolder {
        ImageView iconView;
        TextView badgeView;
        View underlineView;
    }

    // 回调接口
    private OnTabSelectedListener onTabSelectedListener;

    public interface OnTabSelectedListener {
        void onTabSelected(int position); // position从0开始
    }

    public void setOnTabSelectedListener(OnTabSelectedListener listener) {
        this.onTabSelectedListener = listener;
    }

    // ========== Tab配置实体类 ==========
    public static class TabItem {
        public int iconResId; // 图标资源ID
        public int iconNormalResId; // 图标资源ID
        public String tabText; // Tab文字
        public int badgeNum = 0; // 角标数量（0表示隐藏）

        public TabItem(int iconResId, String tabText) {
            this.iconResId = iconResId;
            this.tabText = tabText;
        }

        public TabItem(int iconResId, int iconNormalResId, String tabText, int badgeNum) {
            this.iconResId = iconResId;
            this.iconNormalResId = iconNormalResId;
            this.tabText = tabText;
            this.badgeNum = badgeNum;
        }

        public TabItem(int iconResId, int iconNormalResId, String tabText) {
            this.iconResId = iconResId;
            this.iconNormalResId = iconNormalResId;
            this.tabText = tabText;
        }
    }

    // ========== 构造方法 ==========
    public HighlightTabView(Context context) {
        super(context);
        initView(context);
    }

    public HighlightTabView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        initView(context);
    }

    public HighlightTabView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initView(context);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0 || tabCount <= 0) {
            return;
        }
        drawBottomNavBackground(canvas, width, height);
    }

    private void drawBottomNavBackground(Canvas canvas, int width, int height) {
        float indicatorHeight = SizeUtils.dp2px(18);
        float baseline = indicatorHeight - SizeUtils.dp2px(3);
        float bottomRadius = SizeUtils.dp2px(22);

        buildSmoothWavePath(bottomNavPath, 0, width, baseline);
        bottomNavPath.lineTo(width, height - bottomRadius);
        bottomNavPath.quadTo(width, height, width - bottomRadius, height);
        bottomNavPath.lineTo(bottomRadius, height);
        bottomNavPath.quadTo(0, height, 0, height - bottomRadius);
        bottomNavPath.close();

        bottomNavFillPaint.setShader(new LinearGradient(
                0, baseline, 0, height,
                Color.parseColor("#0A1712"),
                Color.parseColor("#050B08"),
                Shader.TileMode.CLAMP));
        canvas.drawPath(bottomNavPath, bottomNavFillPaint);

        float strokeInset = bottomNavStrokePaint.getStrokeWidth() / 2f;
        buildSmoothWavePath(bottomNavOutlinePath, strokeInset, width - strokeInset, baseline);
        // 波浪线：高亮绿 → 黄 横向渐变，两端淡出
        LinearGradient waveLineShader = new LinearGradient(
                0, baseline, width, baseline,
                new int[]{
                        Color.parseColor("#0057D975"),
                        Color.parseColor("#FF57D975"),
                        Color.parseColor("#FF8FE86B"),
                        Color.parseColor("#FFC8ED4A"),
                        Color.parseColor("#FFFAEB29"),
                        Color.parseColor("#00FAEB29")
                },
                new float[]{0f, 0.14f, 0.38f, 0.62f, 0.86f, 1f},
                Shader.TileMode.CLAMP);
        bottomNavGlowPaint.setShader(waveLineShader);
        bottomNavGlowPaint.setAlpha(64);
        canvas.drawPath(bottomNavOutlinePath, bottomNavGlowPaint);
        bottomNavStrokePaint.setShader(waveLineShader);
        canvas.drawPath(bottomNavOutlinePath, bottomNavStrokePaint);
    }

    private void buildSmoothWavePath(Path path, float startX, float endX, float baseline) {
        float amplitude = baseline - SizeUtils.dp2px(1);
        float tabWidth = getWidth() / (float) tabCount;
        float centerX = tabWidth * currentTabPosition + tabWidth / 2f;
        float sigma = Math.max(SizeUtils.dp2px(48), tabWidth * 0.50f);
        float step = Math.max(1f, SizeUtils.dp2px(1.5f));

        path.reset();
        float previousX = startX;
        float previousY = smoothWaveY(startX, centerX, baseline, amplitude, sigma);
        path.moveTo(previousX, previousY);
        for (float x = startX + step; x < endX; x += step) {
            float y = smoothWaveY(x, centerX, baseline, amplitude, sigma);
            float middleX = (previousX + x) / 2f;
            float middleY = (previousY + y) / 2f;
            path.quadTo(previousX, previousY, middleX, middleY);
            previousX = x;
            previousY = y;
        }
        path.quadTo(previousX, previousY, endX,
                smoothWaveY(endX, centerX, baseline, amplitude, sigma));
    }

    private float smoothWaveY(float x, float centerX, float baseline, float amplitude, float sigma) {
        float distance = (x - centerX) / sigma;
        return baseline - amplitude * (float) Math.exp(-3f * distance * distance);
    }

    /**
     * 初始化布局和控件
     */
    private void initView(Context context) {
        setOrientation(VERTICAL);
        setClipChildren(false);
        setClipToPadding(false);
        setWillNotDraw(false);
        setLayoutParams(new LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT));
        bottomNavFillPaint.setStyle(Paint.Style.FILL);
        bottomNavStrokePaint.setStyle(Paint.Style.STROKE);
        bottomNavStrokePaint.setStrokeCap(Paint.Cap.ROUND);
        bottomNavStrokePaint.setStrokeJoin(Paint.Join.ROUND);
        bottomNavStrokePaint.setStrokeWidth(SizeUtils.dp2px(1.25f));
        bottomNavStrokePaint.setColor(ColorUtils.getColor(R.color.space_accent));
        bottomNavGlowPaint.setStyle(Paint.Style.STROKE);
        bottomNavGlowPaint.setStrokeCap(Paint.Cap.ROUND);
        bottomNavGlowPaint.setStrokeJoin(Paint.Join.ROUND);
        bottomNavGlowPaint.setStrokeWidth(SizeUtils.dp2px(6f));
        indicatorView = new IndicatorView(context);
        LayoutParams indicatorParams = new LayoutParams(LayoutParams.MATCH_PARENT, SizeUtils.dp2px(18));
        indicatorParams.gravity = Gravity.BOTTOM;
        indicatorView.setBackgroundColor(ColorUtils.getColor(R.color.transparent));
        addView(indicatorView, indicatorParams);
        tabContainer = new LinearLayout(context);
        tabContainer.setClipChildren(false);
        tabContainer.setClipToPadding(false);
        tabContainer.setBackgroundColor(Color.TRANSPARENT);
        tabContainer.setOrientation(LinearLayout.HORIZONTAL);
        LayoutParams tabContainerParams = new LayoutParams(LayoutParams.MATCH_PARENT, SizeUtils.dp2px(60));
        tabContainerParams.gravity = Gravity.BOTTOM;
        addView(tabContainer, tabContainerParams);


    }

    /**
     * 核心方法：设置Tab列表（支持自定义数量）
     *
     * @param tabItems                Tab配置列表
     * @param defaultSelectedPosition 默认选中位置
     */
    public void setTabList(List<TabItem> tabItems, int defaultSelectedPosition) {
        if (tabItems == null || tabItems.isEmpty()) {
            throw new IllegalArgumentException("Tab列表不能为空");
        }

        // 清空原有 Tab
        tabContainer.removeAllViews();
        tabItemList.clear();
        tabViewHolderMap.clear();

        // 更新Tab数量
        tabCount = tabItems.size();
        tabItemList.addAll(tabItems);
        currentTabPosition = Math.max(0, Math.min(defaultSelectedPosition, tabCount - 1));

        // 动态创建Tab
        for (int i = 0; i < tabCount; i++) {
            TabItem tabItem = tabItems.get(i);
            View tabLayout = createTabView(i, tabItem);
            tabContainer.addView(tabLayout);
        }

        // 初始化选中状态（无动画）
        updateTabSelection(currentTabPosition, true, false);
        // 更新指示器位置
        indicatorView.setCurrentTab(currentTabPosition);
        indicatorView.setTabCount(tabCount);
        invalidate();
    }

    /**
     * 动态创建单个 TabView（使用布局文件）
     */
    private View createTabView(int position, TabItem tabItem) {
        Context context = getContext();

        // 使用 LayoutInflater 加载布局
        View tabLayout = LayoutInflater.from(context)
                .inflate(R.layout.item_highlight_tab, tabContainer, false);

        // 设置布局参数
        LayoutParams tabParams = new LayoutParams(0, LayoutParams.MATCH_PARENT);
        tabParams.weight = 1;
        tabLayout.setLayoutParams(tabParams);
        tabLayout.setId(View.generateViewId());

        // 获取子视图
        ImageView iconView = tabLayout.findViewById(R.id.tab_icon);
        TextView textView = tabLayout.findViewById(R.id.tab_text);
        TextView badgeView = tabLayout.findViewById(R.id.badge);
        View underlineView = tabLayout.findViewById(R.id.tab_underline);

        // 设置图标
        iconView.setImageResource(tabItem.iconResId);
        // 统一初始尺寸，后续通过 scale 实现放大动画
        int baseSize = SizeUtils.dp2px(21);
        ViewGroup.MarginLayoutParams iconLp = (ViewGroup.MarginLayoutParams) iconView.getLayoutParams();
        if (iconLp == null) {
            iconLp = new ViewGroup.MarginLayoutParams(baseSize, baseSize);
        } else {
            iconLp.width = baseSize;
            iconLp.height = baseSize;
        }
        iconView.setLayoutParams(iconLp);
        iconView.setScaleX(1.0f);
        iconView.setScaleY(1.0f);

        // 设置文字
        textView.setText(tabItem.tabText);

        // 设置角标
        if (tabItem.badgeNum > 0) {
            badgeView.setVisibility(VISIBLE);
            badgeView.setText(tabItem.badgeNum > 99 ? "99+" : String.valueOf(tabItem.badgeNum));
        } else {
            badgeView.setVisibility(GONE);
        }

        // 缓存子视图
        TabViewHolder holder = new TabViewHolder();
        holder.iconView = iconView;
        holder.badgeView = badgeView;
        holder.underlineView = underlineView;
        tabViewHolderMap.put(position, holder);

        // Tab 点击事件
        tabLayout.setOnClickListener(v -> selectTab(position));

        return tabLayout;
    }

    /**
     * 选中指定Tab
     */
    public void selectTab(int position) {
        if (position < 0 || position >= tabCount || position == currentTabPosition) {
            return;
        }

        // 恢复原选中Tab状态（带动画）
        updateTabSelection(currentTabPosition, false, true);
        // 更新当前选中位置
        currentTabPosition = position;
        // 设置新选中 Tab 状态（带动画）
        updateTabSelection(currentTabPosition, true, true);
        // 更新指示器位置
        indicatorView.setCurrentTab(position);
        invalidate();
        // 回调监听
        if (onTabSelectedListener != null) {
            onTabSelectedListener.onTabSelected(position);
        }
    }

    /**
     * 更新Tab选中/未选中状态
     */
    private void updateTabSelection(int position, boolean isSelected, boolean animate) {
        if (position < 0 || position >= tabContainer.getChildCount() || position >= tabItemList.size()) {
            return;
        }

        TabViewHolder holder = tabViewHolderMap.get(position);
        if (holder == null || holder.iconView == null) {
            return;
        }

        ImageView iconView = holder.iconView;
        TabItem tabItem = tabItemList.get(position);
        iconView.setBackground(null);

        if (isSelected) {
            // 方案 F：左黄 -> 右绿 横向渐变
            Bitmap gradient = buildGradientIcon(tabItem.iconResId);
            if (gradient != null) {
                iconView.setColorFilter(null);
                iconView.setImageBitmap(gradient);
            } else {
                iconView.setColorFilter(new PorterDuffColorFilter(
                        ColorUtils.getColor(R.color.space_accent), PorterDuff.Mode.SRC_IN));
            }
            iconView.setAlpha(1.0f);
            iconView.setElevation(SizeUtils.dp2px(4));
        } else {
            Bitmap normal = buildSingleColorIcon(tabItem.iconResId, Color.parseColor("#5E736A"));
            if (normal != null) {
                iconView.setColorFilter(null);
                iconView.setImageBitmap(normal);
            } else {
                iconView.setColorFilter(new PorterDuffColorFilter(
                        Color.parseColor("#5E736A"), PorterDuff.Mode.SRC_IN));
            }
            iconView.setAlpha(1.0f);
            iconView.setElevation(0f);
        }
        tabContainer.getChildAt(position).setSelected(isSelected);

        // SPACE 选中态：文字下方发光短条随选中态显隐
        if (holder.underlineView != null) {
            holder.underlineView.setVisibility(isSelected ? VISIBLE : GONE);
        }

        // 设置缩放锚点为底部中心，放大时底部固定不动，避免向下侵占文字区域
        // 首次布局时 getWidth()/getHeight() 可能为 0，使用已知的 21dp 尺寸兜底
        int iconSize = SizeUtils.dp2px(21);
        iconView.setPivotX(iconView.getWidth() > 0 ? iconView.getWidth() / 2f : iconSize / 2f);
        iconView.setPivotY(iconView.getHeight() > 0 ? iconView.getHeight() : iconSize);

        float targetScale = 1.0f;
        int targetMargin = SizeUtils.dp2px(10);

        // 取消该位置正在运行的动画
        AnimatorSet running = animatorMap.get(position);
        if (running != null && running.isRunning()) {
            running.cancel();
        }

        if (animate) {
            float currentScale = iconView.getScaleX();
            ViewGroup.MarginLayoutParams lp = (MarginLayoutParams) iconView.getLayoutParams();
            int currentMargin = lp.topMargin;

            // 若已是目标状态，无需动画
            if (Math.abs(currentScale - targetScale) < 0.01f && currentMargin == targetMargin) {
                return;
            }

            ObjectAnimator scaleXAnim = ObjectAnimator.ofFloat(iconView, "scaleX", currentScale, targetScale);
            ObjectAnimator scaleYAnim = ObjectAnimator.ofFloat(iconView, "scaleY", currentScale, targetScale);

            ValueAnimator marginAnim = ValueAnimator.ofInt(currentMargin, targetMargin);
            marginAnim.addUpdateListener(animation -> {
                ViewGroup.MarginLayoutParams params = (MarginLayoutParams) iconView.getLayoutParams();
                params.topMargin = (int) animation.getAnimatedValue();
                iconView.setLayoutParams(params);
            });

            AnimatorSet set = new AnimatorSet();
            set.playTogether(scaleXAnim, scaleYAnim, marginAnim);
            set.setDuration(200);
            set.start();
            animatorMap.put(position, set);
        } else {
            iconView.setScaleX(targetScale);
            iconView.setScaleY(targetScale);
            ViewGroup.MarginLayoutParams lp = (MarginLayoutParams) iconView.getLayoutParams();
            lp.topMargin = targetMargin;
            iconView.setLayoutParams(lp);
        }
    }

    /**
     * 方案 F 渐变：左黄 -> 右绿
     */
    private static final int GRADIENT_START_COLOR = 0xFFFAEB29;
    private static final int GRADIENT_END_COLOR = 0xFF57D975;

    /** 渐变图标缓存，key = 图标资源 id */
    private final SparseArray<Bitmap> gradientIconCache = new SparseArray<>();
    /** 单色图标缓存，key = 图标资源 id */
    private final SparseArray<Bitmap> singleColorIconCache = new SparseArray<>();

    /**
     * 生成横向渐变图标的位图。
     *
     * 做法：先用渐变铺满一块与图标等大的画布，再用原图标的 alpha 通道做 DST_IN 裁剪，
     * 得到「形状不变、颜色是渐变」的图标。setColorFilter 只能染单色，做不到这个效果。
     */
    private Bitmap buildGradientIcon(int resId) {
        Bitmap cached = gradientIconCache.get(resId);
        if (cached != null && !cached.isRecycled()) {
            return cached;
        }
        Bitmap mask = drawIconAlphaMask(resId);
        if (mask == null) {
            return null;
        }

        int size = mask.getWidth();
        Bitmap out = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(out);

        Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        paint.setShader(new LinearGradient(
                0f, 0f, size, 0f,
                GRADIENT_START_COLOR, GRADIENT_END_COLOR,
                Shader.TileMode.CLAMP));
        canvas.drawRect(0f, 0f, size, size, paint);

        paint.setShader(null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        canvas.drawBitmap(mask, 0f, 0f, paint);

        gradientIconCache.put(resId, out);
        return out;
    }

    /**
     * 生成单色图标位图（未选中态用）
     */
    private Bitmap buildSingleColorIcon(int resId, int color) {
        Bitmap cached = singleColorIconCache.get(resId);
        if (cached != null && !cached.isRecycled()) {
            return cached;
        }
        Bitmap mask = drawIconAlphaMask(resId);
        if (mask == null) {
            return null;
        }

        int size = mask.getWidth();
        Bitmap out = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(out);

        Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        paint.setColor(color);
        canvas.drawRect(0f, 0f, size, size, paint);

        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        canvas.drawBitmap(mask, 0f, 0f, paint);

        singleColorIconCache.put(resId, out);
        return out;
    }

    /**
     * 把图标按 21dp 尺寸绘制成一张只含 alpha 的位图，作为染色遮罩
     */
    private Bitmap drawIconAlphaMask(int resId) {
        Drawable drawable = ContextCompat.getDrawable(getContext(), resId);
        if (drawable == null) {
            return null;
        }
        int size = SizeUtils.dp2px(21);
        Bitmap mask = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(mask);
        drawable.setBounds(0, 0, size, size);
        drawable.draw(canvas);
        return mask;
    }

    /**
     * 设置指定 Tab 的角标数量
     */
    public void setBadgeNum(int position, int num) {
        if (position < 0 || position >= tabCount || position >= tabItemList.size()) {
            return;
        }

        TabViewHolder holder = tabViewHolderMap.get(position);
        if (holder != null && holder.badgeView != null) {
            TextView badgeView = holder.badgeView;
            if (num <= 0) {
                badgeView.setVisibility(GONE);
            } else {
                badgeView.setVisibility(VISIBLE);
                badgeView.setText(num > 99 ? "99+" : String.valueOf(num));
            }
        }

        // 更新 TabItem 中的角标数量
        tabItemList.get(position).badgeNum = num;
    }

    /**
     * 自定义指示器 View（内部类）- 绘制在选中 Tab 上方
     */
    public class IndicatorView extends View {
        private int currentTabPosition = 0;  // 当前选中位置
        private int tabCount = 4;     // Tab 数量
        private android.graphics.drawable.Drawable indicatorDrawable;
        private final Paint indicatorOutlinePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Path indicatorOutlinePath = new Path();

        public IndicatorView(Context context) {
            this(context, null);
        }

        public IndicatorView(Context context, @Nullable AttributeSet attrs) {
            this(context, attrs, 0);
        }

        public IndicatorView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
            super(context, attrs, defStyleAttr);
            init();
        }

        private void init() {
            // 加载指示器 drawable
            indicatorDrawable = null;
            // 设置指示器为透明背景，只绘制内容
            setBackgroundColor(Color.TRANSPARENT);
            indicatorOutlinePaint.setStyle(Paint.Style.STROKE);
            indicatorOutlinePaint.setStrokeCap(Paint.Cap.ROUND);
            indicatorOutlinePaint.setStrokeJoin(Paint.Join.ROUND);
            indicatorOutlinePaint.setStrokeWidth(SizeUtils.dp2px(0.75f));
            indicatorOutlinePaint.setColor(Color.parseColor("#B8FFD9"));
        }

        public void setCurrentTab(int position) {
            this.currentTabPosition = position;
            invalidate();
        }

        public void setTabCount(int count) {
            this.tabCount = count;
            invalidate();
        }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            drawIndicator(canvas);
        }

        /**
         * 绘制指示器到选中的 Tab 上方
         */
        private void drawIndicator(Canvas canvas) {
            int width = getWidth();
            int height = getHeight();
            if (width == 0 || tabCount == 0 || indicatorDrawable == null) return;

            int tabWidth = width / tabCount;
            // 计算指示器中心位置（对应选中 Tab 的中心）
            float centerX = tabWidth * currentTabPosition + tabWidth / 2f;

            // 设置 drawable 的边界
            int drawableWidth = SizeUtils.dp2px(64);
            int drawableHeight = SizeUtils.dp2px(12);
            int left = (int) (centerX - drawableWidth / 2f);
            int top = height - SizeUtils.dp2px(12); // 绘制在底部上方
            int right = left + drawableWidth;
            int bottom = top + drawableHeight;

            indicatorDrawable.setBounds(left, top, right, bottom);
            indicatorDrawable.draw(canvas);
            drawIndicatorOutline(canvas, left, top, right, bottom);
        }

        private void drawIndicatorOutline(Canvas canvas, float left, float top, float right, float bottom) {
            float width = right - left;
            float height = bottom - top;
            float inset = indicatorOutlinePaint.getStrokeWidth() / 2f;

            indicatorOutlinePath.reset();
            indicatorOutlinePath.moveTo(left, bottom - inset);
            indicatorOutlinePath.cubicTo(
                    left + width * 0.16f, bottom - inset,
                    left + width * 0.27f, top + height * 0.50f,
                    left + width * 0.42f, top + height * 0.25f);
            indicatorOutlinePath.cubicTo(
                    left + width * 0.53f, top + height * 0.06f,
                    left + width * 0.60f, top + inset,
                    left + width * 0.68f, top + inset);
            indicatorOutlinePath.cubicTo(
                    left + width * 0.77f, top + inset,
                    left + width * 0.86f, top + height * 0.28f,
                    left + width * 0.92f, top + height * 0.47f);
            indicatorOutlinePath.cubicTo(
                    left + width * 0.96f, top + height * 0.62f,
                    left + width * 0.98f, bottom - inset,
                    right, bottom - inset);
            canvas.drawPath(indicatorOutlinePath, indicatorOutlinePaint);
        }
    }

}
