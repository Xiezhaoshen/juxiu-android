package com.benben.room.utils;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.benben.frame.base.bean.UserInfo;
import com.benben.frame.base.manager.AccountManger;
import com.benben.room.R;
import com.blankj.utilcode.util.EncryptUtils;
import com.blankj.utilcode.util.FileUtils;
import com.blankj.utilcode.util.GsonUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SPStaticUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ThreadUtils;
import com.blankj.utilcode.util.ZipUtils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.google.gson.reflect.TypeToken;

import java.io.File;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 公屏 / 装扮动态气泡四角动效（不动 IM）。
 * <p>
 * effects 来源优先级：
 * 1. 显式 {@code imageEffects}（装扮预览）
 * 2. 按消息 {@code bubble} 查本地缓存 {@code image→effects}（换装后历史消息仍能挂对四角）
 * 3. 当前佩戴 {@code chatBubbleImage/Effects} 写入缓存后命中
 * 4. （仅装扮预览开启）由 bubble 图 URL 推导目录
 * <p>
 * CDN 底图与 zip 多为随机哈希文件名，不可做同套 id 比对。
 * 四角约定：{@code L-1} 左上、{@code R-2} 右上、{@code L-3} 左下、{@code R-4} 右下（默认 .webp，兼容旧中文名）。
 * 换无特效气泡时只更新「当前佩戴」与该底图的缓存项，勿清空其它 bubble→effects 映射。
 */
public final class DynamicBubbleEffectsHelper {

    /**
     * 四角约定：L-1 左上、R-2 右上、L-3 左下、R-4 右下（默认 .webp；ASCII 名避免 GBK 解压乱码）。
     * 兼容旧包「左上角.webp」等中文名。
     */
    public static final String CORNER_LT = "L-1.webp";
    public static final String CORNER_RT = "R-2.webp";
    public static final String CORNER_LB = "L-3.webp";
    public static final String CORNER_RB = "R-4.webp";

    private static final String[] CORNER_LT_NAMES = {"L-1.webp", "L-1.png", "L-1.gif", "左上角.webp"};
    private static final String[] CORNER_RT_NAMES = {"R-2.webp", "R-2.png", "R-2.gif", "右上角.webp"};
    private static final String[] CORNER_LB_NAMES = {"L-3.webp", "L-3.png", "L-3.gif", "左下角.webp"};
    private static final String[] CORNER_RB_NAMES = {"R-4.webp", "R-4.png", "R-4.gif", "右下角.webp"};

    /** 与角标负 margin 对齐，计入测量防裁切 */
    private static final int CORNER_HOST_INSET_DP = 12;

    private static final String SP_BUBBLE_EFFECTS_MAP = "dynamic_bubble_effects_map_v1";
    /** 每条映射可能写 URL + 文件名两个 key */
    private static final int MAX_CACHE_ENTRIES = 128;

    @Nullable
    private static LinkedHashMap<String, String> sEffectsByBubble;

    private DynamicBubbleEffectsHelper() {
    }

    public static void clearCorners(
            @Nullable View cornerHost,
            @Nullable ImageView ivLt,
            @Nullable ImageView ivRt,
            @Nullable ImageView ivLb,
            @Nullable ImageView ivRb
    ) {
        clearOne(ivLt);
        clearOne(ivRt);
        clearOne(ivLb);
        clearOne(ivRb);
        applyCornerHostInset(cornerHost, false);
    }

    /** @deprecated 无 host 时无法复位 padding，公屏请用带 cornerHost 重载 */
    @Deprecated
    public static void clearCorners(
            @Nullable ImageView ivLt,
            @Nullable ImageView ivRt,
            @Nullable ImageView ivLb,
            @Nullable ImageView ivRb
    ) {
        clearCorners(null, ivLt, ivRt, ivLb, ivRb);
    }

    /**
     * 公屏：仅本人资料 / 同 bubble 图的 effects；不从 bubble URL 盲推目录。
     */
    public static void bindCorners(
            @NonNull Context context,
            @Nullable String bubbleUrl,
            @Nullable String messageUserId,
            @Nullable String bindKey,
            @Nullable View cornerHost,
            @Nullable ImageView ivLt,
            @Nullable ImageView ivRt,
            @Nullable ImageView ivLb,
            @Nullable ImageView ivRb
    ) {
        bindCorners(context, bubbleUrl, null, messageUserId, bindKey, false,
                cornerHost, ivLt, ivRt, ivLb, ivRb);
    }

    /**
     * @param explicitEffectsUrl    装扮商品 {@code imageEffects}（zip/目录）；公屏可传 null
     * @param allowDeriveFromBubble 为 true 时才 URL 推导四角目录（装扮预览）
     * @param cornerHost            通常为 {@code fl_bubble}；有角时加 padding，无角时清 0
     */
    public static void bindCorners(
            @NonNull Context context,
            @Nullable String bubbleUrl,
            @Nullable String explicitEffectsUrl,
            @Nullable String messageUserId,
            @Nullable String bindKey,
            boolean allowDeriveFromBubble,
            @Nullable View cornerHost,
            @Nullable ImageView ivLt,
            @Nullable ImageView ivRt,
            @Nullable ImageView ivLb,
            @Nullable ImageView ivRb
    ) {
        clearCorners(cornerHost, ivLt, ivRt, ivLb, ivRb);
        if (ObjectUtils.isEmpty(bubbleUrl)
                || ivLt == null || ivRt == null || ivLb == null || ivRb == null) {
            return;
        }
        String effects = null;
        if (ObjectUtils.isNotEmpty(explicitEffectsUrl) && !isSvgaOrVap(explicitEffectsUrl)) {
            effects = explicitEffectsUrl;
            rememberBubbleEffects(bubbleUrl, effects);
        } else {
            effects = resolveEffectsUrl(bubbleUrl, messageUserId);
        }
        if (ObjectUtils.isNotEmpty(effects) && isZipUrl(effects)) {
            applyCornerHostInset(cornerHost, true);
            loadFromZip(context, effects, bindKey, cornerHost, ivLt, ivRt, ivLb, ivRb);
            return;
        }
        String dir = normalizeDirUrl(effects);
        if (ObjectUtils.isEmpty(dir) && allowDeriveFromBubble) {
            dir = deriveCornerDirFromBubble(bubbleUrl);
        }
        if (ObjectUtils.isEmpty(dir)) {
            return;
        }
        applyCornerHostInset(cornerHost, true);
        loadCornerUrls(context, dir, bindKey, cornerHost, ivLt, ivRt, ivLb, ivRb);
    }

    public static void applyCornerHostInset(@Nullable View cornerHost, boolean enabled) {
        if (cornerHost == null) {
            return;
        }
        int inset = enabled ? SizeUtils.dp2px(CORNER_HOST_INSET_DP) : 0;
        if (cornerHost.getPaddingLeft() == inset
                && cornerHost.getPaddingTop() == inset
                && cornerHost.getPaddingRight() == inset
                && cornerHost.getPaddingBottom() == inset) {
            return;
        }
        cornerHost.setPadding(inset, inset, inset, inset);
    }

    /**
     * 记录「气泡底图 → 四角资源」。换装时只改对应 key，保留历史映射。
     * {@code effectsUrl} 空表示该底图无四角（普通气泡）——仅佩戴同步应显式传空；
     * 勿在资料接口偶发缺字段时用空串覆盖已有 zip 映射。
     */
    public static synchronized void rememberBubbleEffects(
            @Nullable String bubbleImageUrl,
            @Nullable String effectsUrl
    ) {
        if (ObjectUtils.isEmpty(bubbleImageUrl)) {
            return;
        }
        String key = stripQuery(bubbleImageUrl);
        String value = (ObjectUtils.isEmpty(effectsUrl) || isSvgaOrVap(effectsUrl)) ? "" : effectsUrl.trim();
        LinkedHashMap<String, String> map = effectsMap();
        boolean changed = !value.equals(map.get(key));
        map.put(key, value);
        String fileName = fileNameOf(key);
        if (ObjectUtils.isNotEmpty(fileName)) {
            changed = changed || !value.equals(map.get(fileName));
            map.put(fileName, value);
        }
        if (changed) {
            persistEffectsMap();
        }
    }

    /**
     * 仅在确认有四角资源时写入；避免 UserInfo 缺 effects 字段时把已有映射刷成空。
     */
    public static void rememberBubbleEffectsIfPresent(
            @Nullable String bubbleImageUrl,
            @Nullable String effectsUrl
    ) {
        if (ObjectUtils.isEmpty(bubbleImageUrl) || ObjectUtils.isEmpty(effectsUrl) || isSvgaOrVap(effectsUrl)) {
            return;
        }
        rememberBubbleEffects(bubbleImageUrl, effectsUrl);
    }

    @Nullable
    static String resolveEffectsUrl(@Nullable String bubbleUrl, @Nullable String messageUserId) {
        if (ObjectUtils.isEmpty(bubbleUrl)) {
            return null;
        }
        // 只把「当前佩戴且有 effects」写入缓存；空 effects 不在此覆盖，防止接口缺字段误杀历史 VIP 映射
        UserInfo info = AccountManger.getInstance().getUserInfo();
        if (info != null && ObjectUtils.isNotEmpty(info.getChatBubbleImage())) {
            rememberBubbleEffectsIfPresent(info.getChatBubbleImage(), info.getChatBubbleEffects());
        }
        String cached = lookupCachedEffects(bubbleUrl);
        if (cached != null) {
            if (ObjectUtils.isNotEmpty(cached) && !isSvgaOrVap(cached)) {
                return cached;
            }
            // 缓存为空串：若当前佩戴同图且有特效，以资料为准（重新戴回动效气泡）
            if (info != null
                    && ObjectUtils.isNotEmpty(info.getChatBubbleEffects())
                    && !isSvgaOrVap(info.getChatBubbleEffects())
                    && ObjectUtils.isNotEmpty(info.getChatBubbleImage())
                    && sameBubbleResource(bubbleUrl, info.getChatBubbleImage())) {
                rememberBubbleEffects(info.getChatBubbleImage(), info.getChatBubbleEffects());
                return info.getChatBubbleEffects();
            }
            return null;
        }
        // 缓存未命中：当前佩戴同图且有 effects
        if (info != null
                && ObjectUtils.isNotEmpty(info.getChatBubbleEffects())
                && !isSvgaOrVap(info.getChatBubbleEffects())
                && ObjectUtils.isNotEmpty(info.getChatBubbleImage())
                && sameBubbleResource(bubbleUrl, info.getChatBubbleImage())) {
            return info.getChatBubbleEffects();
        }
        return null;
    }

    /** 完整 URL（去 query）或文件名相同 */
    private static boolean sameBubbleResource(@Nullable String a, @Nullable String b) {
        if (ObjectUtils.isEmpty(a) || ObjectUtils.isEmpty(b)) {
            return false;
        }
        String pa = stripQuery(a);
        String pb = stripQuery(b);
        if (pa.equals(pb)) {
            return true;
        }
        String na = fileNameOf(pa);
        String nb = fileNameOf(pb);
        return ObjectUtils.isNotEmpty(na) && na.equals(nb);
    }

    /**
     * @return null 表示未缓存；非 null 时空串表示无特效
     */
    @Nullable
    private static String lookupCachedEffects(@NonNull String bubbleUrl) {
        LinkedHashMap<String, String> map = effectsMap();
        String key = stripQuery(bubbleUrl);
        if (map.containsKey(key)) {
            return map.get(key);
        }
        String fileName = fileNameOf(key);
        if (ObjectUtils.isNotEmpty(fileName) && map.containsKey(fileName)) {
            return map.get(fileName);
        }
        return null;
    }

    @NonNull
    private static synchronized LinkedHashMap<String, String> effectsMap() {
        if (sEffectsByBubble != null) {
            return sEffectsByBubble;
        }
        sEffectsByBubble = new LinkedHashMap<String, String>(32, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<String, String> eldest) {
                return size() > MAX_CACHE_ENTRIES;
            }
        };
        try {
            String json = SPStaticUtils.getString(SP_BUBBLE_EFFECTS_MAP, "");
            if (ObjectUtils.isNotEmpty(json)) {
                Type type = new TypeToken<LinkedHashMap<String, String>>() {
                }.getType();
                LinkedHashMap<String, String> loaded = GsonUtils.fromJson(json, type);
                if (loaded != null && !loaded.isEmpty()) {
                    sEffectsByBubble.putAll(loaded);
                }
            }
        } catch (Throwable ignored) {
        }
        return sEffectsByBubble;
    }

    private static synchronized void persistEffectsMap() {
        try {
            if (sEffectsByBubble == null) {
                return;
            }
            SPStaticUtils.put(SP_BUBBLE_EFFECTS_MAP, GsonUtils.toJson(sEffectsByBubble));
        } catch (Throwable ignored) {
        }
    }

    @Nullable
    private static String fileNameOf(@NonNull String path) {
        int slash = path.lastIndexOf('/');
        String name = slash >= 0 ? path.substring(slash + 1) : path;
        return ObjectUtils.isEmpty(name) ? null : name;
    }

    @Nullable
    public static String deriveCornerDirFromBubble(@Nullable String bubbleUrl) {
        if (ObjectUtils.isEmpty(bubbleUrl)) {
            return null;
        }
        String path = stripQuery(bubbleUrl);
        String lower = path.toLowerCase();
        if (lower.endsWith(".9.png")) {
            return path.substring(0, path.length() - ".9.png".length()) + "/";
        }
        if (lower.endsWith(".9.webp")) {
            return path.substring(0, path.length() - ".9.webp".length()) + "/";
        }
        return null;
    }

    private static void loadFromZip(
            @NonNull Context context,
            @NonNull String zipUrl,
            @Nullable String bindKey,
            @Nullable View cornerHost,
            @NonNull ImageView ivLt,
            @NonNull ImageView ivRt,
            @NonNull ImageView ivLb,
            @NonNull ImageView ivRb
    ) {
        tagCorners(ivLt, ivRt, ivLb, ivRb, bindKey);
        ThreadUtils.executeByIo(new ThreadUtils.SimpleTask<File>() {
            @Override
            public File doInBackground() throws Throwable {
                File zipFile = Glide.with(context.getApplicationContext())
                        .asFile()
                        .load(zipUrl)
                        .submit()
                        .get();
                if (zipFile == null || !zipFile.exists()) {
                    return null;
                }
                String key = EncryptUtils.encryptMD5ToString(zipUrl);
                if (ObjectUtils.isEmpty(key)) {
                    key = String.valueOf(zipUrl.hashCode());
                }
                File outDir = new File(context.getCacheDir(), "bubble_effects/" + key);
                if (!hasAllCorners(outDir)) {
                    FileUtils.deleteAllInDir(outDir);
                    FileUtils.createOrExistsDir(outDir);
                    List<File> files = ZipUtils.unzipFile(zipFile, outDir);
                    if (files == null || files.isEmpty()) {
                        return null;
                    }
                }
                return outDir;
            }

            @Override
            public void onSuccess(File outDir) {
                if (!bindKeyMatches(ivLt, bindKey)) {
                    return;
                }
                if (outDir == null) {
                    clearCorners(cornerHost, ivLt, ivRt, ivLb, ivRb);
                    return;
                }
                File lt = findCornerFile(outDir, CORNER_LT);
                File rt = findCornerFile(outDir, CORNER_RT);
                File lb = findCornerFile(outDir, CORNER_LB);
                File rb = findCornerFile(outDir, CORNER_RB);
                if (lt == null || rt == null || lb == null || rb == null) {
                    clearCorners(cornerHost, ivLt, ivRt, ivLb, ivRb);
                    return;
                }
                loadCornerFile(context, lt, ivLt);
                loadCornerFile(context, rt, ivRt);
                loadCornerFile(context, lb, ivLb);
                loadCornerFile(context, rb, ivRb);
            }

            @Override
            public void onFail(Throwable t) {
                if (bindKeyMatches(ivLt, bindKey)) {
                    clearCorners(cornerHost, ivLt, ivRt, ivLb, ivRb);
                }
            }
        });
    }

    private static void loadCornerUrls(
            @NonNull Context context,
            @NonNull String dirUrl,
            @Nullable String bindKey,
            @Nullable View cornerHost,
            @NonNull ImageView ivLt,
            @NonNull ImageView ivRt,
            @NonNull ImageView ivLb,
            @NonNull ImageView ivRb
    ) {
        tagCorners(ivLt, ivRt, ivLb, ivRb, bindKey);
        final int[] failCount = {0};
        loadCornerUrl(context, dirUrl + CORNER_LT, ivLt, bindKey, cornerHost, ivLt, ivRt, ivLb, ivRb, failCount);
        loadCornerUrl(context, dirUrl + CORNER_RT, ivRt, bindKey, cornerHost, ivLt, ivRt, ivLb, ivRb, failCount);
        loadCornerUrl(context, dirUrl + CORNER_LB, ivLb, bindKey, cornerHost, ivLt, ivRt, ivLb, ivRb, failCount);
        loadCornerUrl(context, dirUrl + CORNER_RB, ivRb, bindKey, cornerHost, ivLt, ivRt, ivLb, ivRb, failCount);
    }

    private static void loadCornerUrl(
            @NonNull Context context,
            @NonNull String url,
            @NonNull ImageView iv,
            @Nullable String bindKey,
            @Nullable View cornerHost,
            @NonNull ImageView ivLt,
            @NonNull ImageView ivRt,
            @NonNull ImageView ivLb,
            @NonNull ImageView ivRb,
            @NonNull int[] failCount
    ) {
        iv.setVisibility(View.VISIBLE);
        Context app = context.getApplicationContext();
        Glide.with(app)
                .load(url)
                .diskCacheStrategy(DiskCacheStrategy.DATA)
                .listener(new RequestListener<Drawable>() {
                    @Override
                    public boolean onLoadFailed(
                            @Nullable GlideException e,
                            Object model,
                            Target<Drawable> target,
                            boolean isFirstResource
                    ) {
                        if (!bindKeyMatches(iv, bindKey)) {
                            return false;
                        }
                        iv.setVisibility(View.GONE);
                        if (++failCount[0] >= 4 && bindKeyMatches(ivLt, bindKey)) {
                            applyCornerHostInset(cornerHost, false);
                        }
                        return false;
                    }

                    @Override
                    public boolean onResourceReady(
                            Drawable resource,
                            Object model,
                            Target<Drawable> target,
                            DataSource dataSource,
                            boolean isFirstResource
                    ) {
                        startAnimatable(resource);
                        return false;
                    }
                })
                .into(iv);
    }

    private static void loadCornerFile(@NonNull Context context, @NonNull File file, @NonNull ImageView iv) {
        iv.setVisibility(View.VISIBLE);
        Context app = context.getApplicationContext();
        // skipMemoryCache：避免复用已 pause 的 WebP/Gif Drawable 导致「看得见但不动」
        Glide.with(app)
                .load(file)
                .diskCacheStrategy(DiskCacheStrategy.NONE)
                .skipMemoryCache(true)
                .listener(new RequestListener<Drawable>() {
                    @Override
                    public boolean onLoadFailed(
                            @Nullable GlideException e,
                            Object model,
                            Target<Drawable> target,
                            boolean isFirstResource
                    ) {
                        iv.setVisibility(View.GONE);
                        return false;
                    }

                    @Override
                    public boolean onResourceReady(
                            Drawable resource,
                            Object model,
                            Target<Drawable> target,
                            DataSource dataSource,
                            boolean isFirstResource
                    ) {
                        startAnimatable(resource);
                        return false;
                    }
                })
                .into(iv);
    }

    /** 离开装扮页/换装回房后 WebP 常被 Glide pause，需主动 start */
    public static void restartCornerAnimations(
            @Nullable ImageView ivLt,
            @Nullable ImageView ivRt,
            @Nullable ImageView ivLb,
            @Nullable ImageView ivRb
    ) {
        startAnimatable(ivLt != null ? ivLt.getDrawable() : null);
        startAnimatable(ivRt != null ? ivRt.getDrawable() : null);
        startAnimatable(ivLb != null ? ivLb.getDrawable() : null);
        startAnimatable(ivRb != null ? ivRb.getDrawable() : null);
    }

    private static void startAnimatable(@Nullable Drawable drawable) {
        if (!(drawable instanceof Animatable)) {
            return;
        }
        Animatable animatable = (Animatable) drawable;
        try {
            if (!animatable.isRunning()) {
                animatable.start();
            }
        } catch (Throwable ignored) {
        }
    }

    private static void clearOne(@Nullable ImageView iv) {
        if (iv == null) {
            return;
        }
        Drawable old = iv.getDrawable();
        if (old instanceof Animatable) {
            try {
                ((Animatable) old).stop();
            } catch (Throwable ignored) {
            }
        }
        iv.setTag(R.id.fl_bubble, null);
        try {
            Glide.with(iv.getContext().getApplicationContext()).clear(iv);
        } catch (Throwable ignored) {
        }
        iv.setImageDrawable(null);
        iv.setVisibility(View.GONE);
    }

    private static void tagCorners(
            @NonNull ImageView ivLt,
            @NonNull ImageView ivRt,
            @NonNull ImageView ivLb,
            @NonNull ImageView ivRb,
            @Nullable String bindKey
    ) {
        // 用 keyed tag，避免与 Glide 默认 tag 冲突
        ivLt.setTag(R.id.fl_bubble, bindKey);
        ivRt.setTag(R.id.fl_bubble, bindKey);
        ivLb.setTag(R.id.fl_bubble, bindKey);
        ivRb.setTag(R.id.fl_bubble, bindKey);
    }

    private static boolean bindKeyMatches(@NonNull ImageView iv, @Nullable String bindKey) {
        Object tag = iv.getTag(R.id.fl_bubble);
        if (bindKey == null) {
            return tag == null;
        }
        return bindKey.equals(tag);
    }

    private static boolean hasAllCorners(@NonNull File dir) {
        return findCornerFile(dir, CORNER_LT) != null
                && findCornerFile(dir, CORNER_RT) != null
                && findCornerFile(dir, CORNER_LB) != null
                && findCornerFile(dir, CORNER_RB) != null;
    }

    /**
     * 按约定名找角图：L-1/R-2/L-3/R-4（及扩展名变体）、旧中文名；GBK zip 解压乱码也会还原匹配。
     */
    @Nullable
    private static File findCornerFile(@NonNull File dir, @NonNull String name) {
        String[] candidates = cornerNameCandidates(name);
        for (String candidate : candidates) {
            File direct = new File(dir, candidate);
            if (direct.exists() && direct.isFile()) {
                return direct;
            }
        }
        List<File> files = FileUtils.listFilesInDir(dir, true);
        if (files == null || files.isEmpty()) {
            return null;
        }
        for (File f : files) {
            if (f == null || !f.isFile()) {
                continue;
            }
            if (fileMatchesCorner(f.getName(), candidates)) {
                return f;
            }
        }
        return null;
    }

    @NonNull
    private static String[] cornerNameCandidates(@NonNull String preferred) {
        if (CORNER_LT.equals(preferred)) {
            return CORNER_LT_NAMES;
        }
        if (CORNER_RT.equals(preferred)) {
            return CORNER_RT_NAMES;
        }
        if (CORNER_LB.equals(preferred)) {
            return CORNER_LB_NAMES;
        }
        if (CORNER_RB.equals(preferred)) {
            return CORNER_RB_NAMES;
        }
        return new String[]{preferred};
    }

    private static boolean fileMatchesCorner(@Nullable String fileName, @NonNull String[] candidates) {
        if (ObjectUtils.isEmpty(fileName)) {
            return false;
        }
        if (nameOrStemMatches(fileName, candidates)) {
            return true;
        }
        String recovered = recoverGbkFileName(fileName);
        return ObjectUtils.isNotEmpty(recovered) && nameOrStemMatches(recovered, candidates);
    }

    private static boolean nameOrStemMatches(@NonNull String fileName, @NonNull String[] candidates) {
        for (String candidate : candidates) {
            if (candidate.equals(fileName)) {
                return true;
            }
            String stem = stemOf(candidate);
            if (ObjectUtils.isNotEmpty(stem) && stem.equalsIgnoreCase(stemOf(fileName))) {
                return true;
            }
        }
        return false;
    }

    /**
     * Windows/GBK 打的 zip 无 UTF-8 标记时，条目名常被按 Latin1 解出乱码；还原后再与「左上角.webp」等比对。
     */
    @Nullable
    private static String recoverGbkFileName(@Nullable String fileName) {
        if (ObjectUtils.isEmpty(fileName)) {
            return null;
        }
        try {
            String gbk = new String(fileName.getBytes("ISO-8859-1"), "GBK");
            if (ObjectUtils.isEmpty(gbk) || gbk.equals(fileName)) {
                return null;
            }
            return gbk;
        } catch (Throwable ignored) {
            return null;
        }
    }

    @Nullable
    private static String stemOf(@Nullable String fileName) {
        if (ObjectUtils.isEmpty(fileName)) {
            return null;
        }
        int slash = fileName.lastIndexOf('/');
        String name = slash >= 0 ? fileName.substring(slash + 1) : fileName;
        int dot = name.lastIndexOf('.');
        if (dot > 0) {
            return name.substring(0, dot);
        }
        return name;
    }

    @Nullable
    private static String normalizeDirUrl(@Nullable String effects) {
        if (ObjectUtils.isEmpty(effects) || isZipUrl(effects) || isSvgaOrVap(effects)) {
            return null;
        }
        String path = stripQuery(effects);
        if (path.endsWith("/")) {
            return path;
        }
        // 无扩展名时当作目录
        int slash = path.lastIndexOf('/');
        String last = slash >= 0 ? path.substring(slash + 1) : path;
        if (!last.contains(".")) {
            return path + "/";
        }
        // 误传了某个角图：退到父目录
        if (last.endsWith(".webp") || last.endsWith(".png") || last.endsWith(".gif")) {
            return path.substring(0, slash + 1);
        }
        return null;
    }

    private static boolean isZipUrl(@Nullable String url) {
        if (ObjectUtils.isEmpty(url)) {
            return false;
        }
        String path = stripQuery(url).toLowerCase();
        return path.endsWith(".zip");
    }

    private static boolean isSvgaOrVap(@Nullable String url) {
        if (ObjectUtils.isEmpty(url)) {
            return false;
        }
        String path = stripQuery(url).toLowerCase();
        return path.endsWith(".svga") || path.endsWith(".vap") || path.endsWith(".mp4");
    }

    @NonNull
    private static String stripQuery(@NonNull String url) {
        int q = url.indexOf('?');
        return q >= 0 ? url.substring(0, q) : url;
    }
}
