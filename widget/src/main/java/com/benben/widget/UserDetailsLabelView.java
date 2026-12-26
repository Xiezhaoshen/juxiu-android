package com.benben.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.benben.basecommon.imageload.ImageLoader;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.google.android.flexbox.AlignItems;
import com.google.android.flexbox.FlexWrap;
import com.google.android.flexbox.FlexboxLayout;

import java.util.List;

/**
 * 消息/资料卡内徽章条（爵位、靓号、性别年龄、铭牌、等级图标等）。
 * <p>
 * 左右间距：子项 {@link #margin}；换行上下间距：{@link #lineSpacingDp}（Flex 行间 divider）。
 * <p>
 * 本仓约定：{@link LabelItem} 的 padding 字段为 <b>px</b>（调用方可用 {@code SizeUtils.dp2px}），
 * 与趣赴约「传 dp 再内部转换」不同，避免已有调用双重换算。
 */
public class UserDetailsLabelView extends FlexboxLayout {

    private Context context;
    private LayoutInflater inflater;
    /**
     * 同一行内徽章左右间距
     */
    private final int margin = SizeUtils.dp2px(2);
    /**
     * 换行后行与行之间的上下间距（dp）
     */
    private int lineSpacingDp = 4;
    private OnItemListener listener;

    public UserDetailsLabelView(Context context) {
        super(context);
        init(context, true);
    }

    public UserDetailsLabelView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init(context, false);
    }

    public UserDetailsLabelView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context, false);
    }

    private void init(Context context, boolean fromCode) {
        this.context = context;
        // XML inflate 后会覆盖 LayoutParams；仅代码 new 时需要默认宽高
        if (fromCode) {
            setLayoutParams(new LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT));
        }
        inflater = LayoutInflater.from(context);
        setFlexWrap(FlexWrap.WRAP);
        setAlignItems(AlignItems.CENTER);
        applyLineSpacing();
    }

    /**
     * 调整换行后的上下行距，单位 dp。例如 {@code setLineSpacingDp(6)}。
     */
    public void setLineSpacingDp(int lineSpacingDp) {
        this.lineSpacingDp = Math.max(0, lineSpacingDp);
        applyLineSpacing();
        requestLayout();
    }

    public int getLineSpacingDp() {
        return lineSpacingDp;
    }

    private void applyLineSpacing() {
        if (lineSpacingDp <= 0) {
            setDividerDrawableHorizontal(null);
            setShowDividerHorizontal(SHOW_DIVIDER_NONE);
            return;
        }
        GradientDrawable divider = new GradientDrawable();
        divider.setColor(Color.TRANSPARENT);
        divider.setSize(0, SizeUtils.dp2px(lineSpacingDp));
        setDividerDrawableHorizontal(divider);
        // 仅在「行与行之间」插入间距，首尾不加
        setShowDividerHorizontal(SHOW_DIVIDER_MIDDLE);
    }

    /**
     * 添加图片徽章（等级图标、身份标、爵位等）。
     * <p>
     * 爵位：有 {@link LabelItem#getEffectUrl()} 时走 {@link PeerageBadgeView#bindEffects}；
     * 否则按 {@code imageUrl} 后缀分流 VAP / 静图。
     */
    public void addImageItem(LabelItem item) {
        if (item == null) {
            return;
        }
        String imageUrl = item.getImageUrl();
        String effectUrl = item.getEffectUrl();
        boolean usePeerageBadge = ObjectUtils.isNotEmpty(effectUrl)
                || PeerageVapHelper.shouldPlayVap(imageUrl);
        if (usePeerageBadge) {
            PeerageBadgeView badgeView = new PeerageBadgeView(context);
            int heightPx = SizeUtils.dp2px(20);
            int widthPx = SizeUtils.dp2px(40);
            MarginLayoutParams lp = createChildLayoutParams(heightPx);
            lp.width = widthPx;
            badgeView.setLayoutParams(lp);
            if (ObjectUtils.isNotEmpty(effectUrl)) {
                badgeView.bindEffects(effectUrl, imageUrl, true);
            } else {
                badgeView.bind(imageUrl, true);
            }
            bindClick(badgeView, item);
            addView(badgeView);
            return;
        }
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setLayoutParams(createChildLayoutParams(SizeUtils.dp2px(20)));
        if (ObjectUtils.isEmpty(imageUrl)) {
            if (item.getImageRes() != 0) {
                imageView.setImageResource(item.getImageRes());
            }
        } else {
            ImageLoader.loadNetImage(context, imageUrl, imageView);
        }
        bindClick(imageView, item);
        addView(imageView);
    }

    /**
     * 靓号布局：网络图加载完成后设为 {@code tvVipNumberText} 背景
     */
    public void addVipNum(String url, String content) {
        View inflate = inflater.inflate(R.layout.layout_vip_number, this, false);
        TextView tvVipNumberText = inflate.findViewById(R.id.tv_vip_number_text);
        tvVipNumberText.setText(content);
        if (ObjectUtils.isNotEmpty(url)) {
            try {
                Glide.with(context)
                        .load(ImageLoader.getOSSURL(url))
                        .into(new CustomTarget<Drawable>() {
                            @Override
                            public void onResourceReady(@NonNull Drawable resource,
                                                        @Nullable Transition<? super Drawable> transition) {
                                tvVipNumberText.setBackground(resource);
                            }

                            @Override
                            public void onLoadCleared(@Nullable Drawable placeholder) {
                            }
                        });
            } catch (Exception ignored) {
            }
        }
        inflate.setLayoutParams(createChildLayoutParams(LayoutParams.WRAP_CONTENT));
        addView(inflate);
    }

    public void addTextItem(LabelItem item) {
        if (item == null) {
            return;
        }
        View inflate;
        TextView textView = null;
        if (ObjectUtils.isNotEmpty(item.imageUrl)) {
            // 本仓铭牌：图为底板、文案叠字（layout_name_plate），勿改成趣赴约横向 icon+文
            inflate = inflater.inflate(R.layout.layout_name_plate, this, false);
            textView = inflate.findViewById(R.id.tv_name_plate);
            ImageView ivNamePlate = inflate.findViewById(R.id.iv_name_plate);
            ivNamePlate.setVisibility(View.VISIBLE);
            ImageLoader.loadNetImage(context, item.imageUrl, ivNamePlate);
        } else if (item.type == -1) {
            inflate = inflater.inflate(R.layout.layout_sex, this, false);
            TextView tvAge = inflate.findViewById(R.id.tv_age);
            ImageView ivSex = inflate.findViewById(R.id.iv_sex_bg);
            tvAge.setText(item.age);
            ivSex.setBackgroundResource("1".equals(item.sex) ? R.mipmap.ic_sex_man_bg : R.mipmap.ic_sex_women_bg);
        } else {
            inflate = inflater.inflate(R.layout.layout_name, this, false);
            textView = inflate.findViewById(R.id.tv_name_plate);
            if (item.bgRes != 0) {
                textView.setBackgroundResource(item.bgRes);
            }
        }
        if (textView != null) {
            applyTextColor(textView, item.getTextColor());
            if (item.getTextSize() > 0) {
                textView.setTextSize(TypedValue.COMPLEX_UNIT_SP, item.getTextSize());
            }
            applyTextPadding(textView, item);
            if (ObjectUtils.isNotEmpty(item.content)) {
                textView.setText(item.content);
            } else if (item.builder != null) {
                textView.setText(item.builder);
            }
        }
        inflate.setLayoutParams(createChildLayoutParams(LayoutParams.WRAP_CONTENT));
        bindClick(inflate, item);
        addView(inflate);
    }

    public void clearAllItems() {
        stopPeerageBadges();
        removeAllViews();
    }

    public void refreshItems(List<LabelItem> items) {
        stopPeerageBadges();
        removeAllViews();
        if (ObjectUtils.isEmpty(items)) {
            return;
        }
        for (LabelItem item : items) {
            if (item == null) {
                continue;
            }
            if (item.isImage()) {
                addImageItem(item);
            } else if (item.isVipNum()) {
                addVipNum(item.getImageUrl(), item.getContent());
            } else {
                addTextItem(item);
            }
        }
    }

    public void setOnItemListener(OnItemListener listener) {
        this.listener = listener;
    }

    private MarginLayoutParams createChildLayoutParams(int heightPx) {
        MarginLayoutParams lp = new MarginLayoutParams(LayoutParams.WRAP_CONTENT, heightPx);
        if (margin > 0) {
            lp.rightMargin = margin;
        }
        return lp;
    }

    /** 复用前先停爵位 VAP，避免列表快速滑动残留播放 */
    private void stopPeerageBadges() {
        for (int i = 0; i < getChildCount(); i++) {
            View child = getChildAt(i);
            if (child instanceof PeerageBadgeView) {
                ((PeerageBadgeView) child).clear();
            }
        }
    }

    private void bindClick(View view, LabelItem item) {
        if (!item.isClick) {
            return;
        }
        view.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(item);
            }
        });
    }

    /**
     * 兼容两种传参：{@code R.color.xxx} 资源 id，或已解析的 ARGB 色值。
     */
    private static void applyTextColor(TextView textView, int colorOrRes) {
        if (colorOrRes == 0) {
            return;
        }
        // App/库资源 id 多为 0x7fxxxxxx；ARGB 色值 alpha 字节常为 0xff / 其它非 0x7f
        if ((colorOrRes & 0xff000000) == 0x7f000000) {
            textView.setTextColor(ColorUtils.getColor(colorOrRes));
        } else {
            textView.setTextColor(colorOrRes);
        }
    }

    /**
     * 本仓 LabelItem.padding* 为 px，直接 setPadding，不做 dp2px。
     */
    private static void applyTextPadding(TextView textView, LabelItem item) {
        int paddingLeft = item.getPaddingLeft();
        int paddingRight = item.getPaddingRight();
        int paddingTop = item.getPaddingTop();
        int paddingBottom = item.getPaddingBottom();
        if (paddingLeft <= 0 && paddingRight <= 0 && paddingTop <= 0 && paddingBottom <= 0) {
            return;
        }
        textView.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
    }

    public interface OnItemListener {
        void onItemClick(LabelItem item);
    }

    public static class LabelItem {
        private boolean isImage;
        private boolean isVipNum;
        private String imageUrl;
        /** 爵位动效 URL（peerageImageEffects）；非空时优先 VAP */
        private String effectUrl;
        private String content;
        private int bgRes = 0;
        private int textColor;
        private int textSize;
        private int paddingLeft;
        private int paddingRight;
        private int paddingTop;
        private int paddingBottom;
        private boolean isClick;
        private SpannableStringBuilder builder;
        private int imageRes;
        private String age;
        private String sex;
        private int type;

        public boolean isVipNum() {
            return isVipNum;
        }

        public void setVipNum(boolean vipNum) {
            isVipNum = vipNum;
        }

        public LabelItem() {
        }

        public LabelItem(boolean isClick, boolean isImage, String imageUrl, String content) {
            this.isClick = isClick;
            this.isImage = isImage;
            this.imageUrl = imageUrl;
            this.content = content;
        }

        public LabelItem(boolean isClick, boolean isImage, String imageUrl) {
            this.isClick = isClick;
            this.isImage = isImage;
            this.imageUrl = imageUrl;
        }

        public LabelItem(boolean isClick, boolean isImage,
                         String content, int textColor, int textSize,
                         int paddingLeft, int paddingRight, int bgRes, int paddingBottom, int paddingTop) {
            this.isClick = isClick;
            this.isImage = isImage;
            this.content = content;
            this.textColor = textColor;
            this.textSize = textSize;
            this.paddingLeft = paddingLeft;
            this.paddingRight = paddingRight;
            this.paddingBottom = paddingBottom;
            this.paddingTop = paddingTop;
            this.bgRes = bgRes;
        }

        public LabelItem(boolean isImage,
                         String content, int textColor, int textSize,
                         int paddingLeft, int paddingRight, int bgRes, int paddingBottom, int paddingTop) {
            this.isImage = isImage;
            this.content = content;
            this.textColor = textColor;
            this.textSize = textSize;
            this.paddingLeft = paddingLeft;
            this.paddingRight = paddingRight;
            this.paddingBottom = paddingBottom;
            this.paddingTop = paddingTop;
            this.bgRes = bgRes;
        }

        public LabelItem(boolean isClick, boolean isImage, String imageUrl,
                         String content, int textColor, int textSize,
                         int paddingLeft, int paddingRight) {
            this.isClick = isClick;
            this.isImage = isImage;
            this.imageUrl = imageUrl;
            this.content = content;
            this.textColor = textColor;
            this.textSize = textSize;
            this.paddingLeft = paddingLeft;
            this.paddingRight = paddingRight;
        }

        public LabelItem(boolean isImage, String imageUrl,
                         String content, int textColor, int textSize,
                         int paddingLeft, int paddingRight) {
            this.isImage = isImage;
            this.imageUrl = imageUrl;
            this.content = content;
            this.textColor = textColor;
            this.textSize = textSize;
            this.paddingLeft = paddingLeft;
            this.paddingRight = paddingRight;
        }

        public int getImageRes() {
            return imageRes;
        }

        public void setImageRes(int imageRes) {
            this.imageRes = imageRes;
        }

        public int getPaddingTop() {
            return paddingTop;
        }

        public void setPaddingTop(int paddingTop) {
            this.paddingTop = paddingTop;
        }

        public int getPaddingBottom() {
            return paddingBottom;
        }

        public void setPaddingBottom(int paddingBottom) {
            this.paddingBottom = paddingBottom;
        }

        public int getPaddingLeft() {
            return paddingLeft;
        }

        public void setPaddingLeft(int paddingLeft) {
            this.paddingLeft = paddingLeft;
        }

        public int getPaddingRight() {
            return paddingRight;
        }

        public void setPaddingRight(int paddingRight) {
            this.paddingRight = paddingRight;
        }

        public boolean isImage() {
            return isImage;
        }

        public void setImage(boolean image) {
            isImage = image;
        }

        public String getImageUrl() {
            return imageUrl;
        }

        public void setImageUrl(String imageUrl) {
            this.imageUrl = imageUrl;
        }

        public String getEffectUrl() {
            return effectUrl;
        }

        public void setEffectUrl(String effectUrl) {
            this.effectUrl = effectUrl;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public int getBgRes() {
            return bgRes;
        }

        public void setBgRes(int bgRes) {
            this.bgRes = bgRes;
        }

        public int getTextColor() {
            return textColor;
        }

        public void setTextColor(int textColor) {
            this.textColor = textColor;
        }

        public int getTextSize() {
            return textSize;
        }

        public void setTextSize(int textSize) {
            this.textSize = textSize;
        }

        public SpannableStringBuilder getBuilder() {
            return builder;
        }

        public void setBuilder(SpannableStringBuilder builder) {
            this.builder = builder;
        }

        public String getAge() {
            return age;
        }

        public void setAge(String age) {
            this.age = age;
        }

        public String getSex() {
            return sex;
        }

        public void setSex(String sex) {
            this.sex = sex;
            this.type = -1;
        }

        public int getType() {
            return type;
        }

        public void setType(int type) {
            this.type = type;
        }

        public boolean isClick() {
            return isClick;
        }

        public void setClick(boolean click) {
            isClick = click;
        }
    }
}
