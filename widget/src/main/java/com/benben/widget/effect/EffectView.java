package com.benben.widget.effect;

import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;
import static com.benben.widget.effect.RoomCustomMessage.BIG_GIFT_MSG;
import static com.benben.widget.effect.RoomCustomMessage.BIG_GIFT_MSG_TWO;
import static com.benben.widget.effect.RoomCustomMessage.MESSAGE_INTO_ROOM;
import static com.benben.widget.effect.RoomCustomMessage.OPEN_PEERAGE;
import static com.benben.widget.effect.RoomCustomMessage.SEND_BIG_GIFT;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.FrameLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.benben.bean.SvgaGiftBean;
import com.benben.utils.PlayEffectUtils;
import com.benben.widget.PeerageVapHelper;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.tencent.qgame.animplayer.AnimConfig;
import com.tencent.qgame.animplayer.AnimView;
import com.tencent.qgame.animplayer.inter.IAnimListener;
import com.tencent.qgame.animplayer.inter.IFetchResource;
import com.tencent.qgame.animplayer.mix.Resource;
import com.tencent.qgame.animplayer.util.ScaleType;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

public class EffectView extends FrameLayout implements PlayEffectUtils.onPlayEffectListener, IAnimListener {

    private AnimView animView;
    private PlayEffectUtils playEffectUtils;
    private boolean isShow = true;
    private OnPlayEndListener onPlayEndListener;
    private OnPlayStartListener onPlayStartListener;
    private Set<Bitmap> activeBitmaps =
            Collections.newSetFromMap(new WeakHashMap<Bitmap, Boolean>());
    // 保存 fetchResource 引用以便清理
    private IFetchResource fetchResource;
    /**
     * 融合槽尺寸 tag -> [w, h]，来自 vapc.json
     */
    private final Map<String, int[]> fusionSrcSize = new HashMap<>();
    /**
     * 融合槽适配类型 tag -> fitXY / centerFull
     */
    private final Map<String, String> fusionFitType = new HashMap<>();

    public EffectView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    public EffectView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public EffectView(@NonNull Context context) {
        super(context);
        init();
    }

    private void init() {
        playEffectUtils = new PlayEffectUtils();
        playEffectUtils.setPlayEffectListener(this);
        animView = new AnimView(getContext());
        animView.setScaleType(ScaleType.CENTER_CROP);
        animView.setAnimListener(this);


        addView(animView, MATCH_PARENT, MATCH_PARENT);
    }

    public void setScaleType(ScaleType type) {
        if (animView != null) {
            animView.setScaleType(type);
        }
    }

    @Override
    public void onPlayEffect(SvgaGiftBean bean, File file) {
        activeBitmaps.clear();
        // 必须在 startPlay 前解析：VAP 在 onVideoConfigReady 之前就会同步 fetchImage
        parseFusionSrcMetaFromFile(file);
        if (bean.isSvg()) {
        } else {
            // 清理旧的 fetchResource
            if (fetchResource != null) {
                animView.setFetchResource(null);
            }
            fetchResource = new IFetchResource() {
                @Override
                public void fetchImage(@NonNull Resource res, @NonNull Function1<? super Bitmap, Unit> function1) {
                    String tag = res.getTag();
                    LogUtils.e("fetchImage" + tag);
                    String content = null;
                    if ("03".equals(tag)) {
                        if (MESSAGE_INTO_ROOM.equals(bean.getMessageType())) {
                            if (ObjectUtils.isNotEmpty(bean.getUserAvatar())) {
                                content = bean.getUserAvatar();
                            }
                        } else {
                            content = bean.getUserAvatar();
                        }
                    } else if ("05".equals(tag)) {
                        if (MESSAGE_INTO_ROOM.equals(bean.getMessageType())) {
                            if (ObjectUtils.isNotEmpty(bean.getWealth_image())) {
                                content = bean.getWealth_image();
                            }
                        } else if (OPEN_PEERAGE.equals(bean.getMessageType())) {
                            // 开通爵位：徽章静图进融合槽；VAP 徽章无法当静图融合
                            String peerage = bean.getPeerage_image();
                            if (ObjectUtils.isNotEmpty(peerage) && !PeerageVapHelper.isVapUrl(peerage)) {
                                content = peerage;
                            } else if (ObjectUtils.isNotEmpty(bean.getGiftImage())) {
                                content = bean.getGiftImage();
                            }
                        } else {
                            content = bean.getGiftImage();
                        }
                    } else if ("04".equals(tag)) {
                        if (MESSAGE_INTO_ROOM.equals(bean.getMessageType())
                                || OPEN_PEERAGE.equals(bean.getMessageType())) {
                            // peerageImage 已改为徽章 VAP 时，融合槽无法当静图，跳过
                            String peerage = bean.getPeerage_image();
                            if (ObjectUtils.isNotEmpty(peerage) && !PeerageVapHelper.isVapUrl(peerage)) {
                                content = peerage;
                            } else if (OPEN_PEERAGE.equals(bean.getMessageType())
                                    && ObjectUtils.isNotEmpty(bean.getGiftImage())) {
                                content = bean.getGiftImage();
                            }
                        } else {
                            content = bean.getGiftImage();
                        }
                    }
                    if (ObjectUtils.isNotEmpty(content)) {
                        // 使用 Application Context 避免持有 Activity 引用
                        Glide.with(getContext().getApplicationContext())
                                .asBitmap()
                                .diskCacheStrategy(DiskCacheStrategy.ALL)
                                .load(content).listener(new RequestListener<Bitmap>() {
                                    @Override
                                    public boolean onLoadFailed(@Nullable GlideException e, @Nullable Object model, @NonNull Target<Bitmap> target, boolean isFirstResource) {
                                        function1.invoke(null);
                                        return false;
                                    }

                                    @Override
                                    public boolean onResourceReady(@NonNull Bitmap resource, @NonNull Object model, Target<Bitmap> target, @NonNull DataSource dataSource, boolean isFirstResource) {
                                        Bitmap fitted = resource;
                                        // 仅进场财富等级图标（正方形）按 1:1 处理，避免 fitXY 非方槽拉伸
                                        if (("04".equals(tag) || "05".equals(tag)) && MESSAGE_INTO_ROOM.equals(bean.getMessageType())) {
                                            fitted = fitSquareIconKeep1x1(resource, tag);
                                        }
                                        function1.invoke(fitted);
                                        activeBitmaps.add(fitted);
                                        if (fitted != resource) {
                                            activeBitmaps.add(resource);
                                        }
                                        return false;
                                    }
                                }).submit();

                    } else {
                        function1.invoke(null);
                    }
                }

                @Override
                public void fetchText(@NonNull Resource resource, @NonNull Function1<? super String, Unit> function1) {
                    LogUtils.e("fetchText" + resource.getTag());
                    String tag = resource.getTag();
                    String content = null;
                    if ("01".equals(tag)) {
                        if (MESSAGE_INTO_ROOM.equals(bean.getMessageType())) {
                            if (ObjectUtils.isNotEmpty(bean.getNickName())) {
                                content = bean.getNickName();
                            }
                        } else if (BIG_GIFT_MSG_TWO.equals(bean.getMessageType()) || BIG_GIFT_MSG.equals(bean.getMessageType())) {
                            String nickName = bean.getNickName();
                            String toUserNickName = bean.getToUserNickName();
                            content = nickName + "送给" + toUserNickName;
                        } else if (OPEN_PEERAGE.equals(bean.getMessageType())) {
                            // 服务端已拼接，直接用 message
                            if (ObjectUtils.isNotEmpty(bean.getMessage())) {
                                content = bean.getMessage();
                            }
                        }
                    } else if ("02".equals(tag)) {
                        if (MESSAGE_INTO_ROOM.equals(bean.getMessageType())) {
                            if (ObjectUtils.isNotEmpty(bean.getNickName())) {
                                content = "进入房间";
                            }
                        } else if (OPEN_PEERAGE.equals(bean.getMessageType())
                                || SEND_BIG_GIFT.equals(bean.getMessageType())) {
                            // 文案在其它槽，数量槽留空
                        } else {
                            content = "x" + bean.getGiftCount();
                        }

                    } else if ("07".equals(tag)) {
                        if (OPEN_PEERAGE.equals(bean.getMessageType())) {
                            // 开通爵位横幅无「x数量」槽时可用 07 承接完整 message
                            content = bean.getMessage();
                        }
                    } else if ("08".equals(tag)) {
                        if (SEND_BIG_GIFT.equals(bean.getMessageType())) {
                            // 赠送大礼物横幅：文案融合槽 08
                            if (ObjectUtils.isNotEmpty(bean.getMessage())) {
                                content = bean.getMessage();
                            }
                        }
                    }
                    if (ObjectUtils.isNotEmpty(content)) {
                        function1.invoke(content);
                    } else {
                        function1.invoke(null);
                    }
                }

                @Override
                public void releaseResource(@NonNull List<Resource> list) {
                    for (Resource resource : list) {
                        Bitmap bitmap = resource.getBitmap();
                        if (bitmap != null && !activeBitmaps.contains(bitmap)) {
                            bitmap.recycle();
                        }
                    }
                }
            };
            animView.setFetchResource(fetchResource);
            // send_big_gift 等顶部横幅：完整显示不裁切；其它保持 CENTER_CROP
            if (SEND_BIG_GIFT.equals(bean.getMessageType())) {
                animView.setScaleType(ScaleType.FIT_CENTER);
            } else {
                animView.setScaleType(ScaleType.CENTER_CROP);
            }
            int loop = bean.getPlayLoopCount();
            animView.setLoop(loop > 0 ? loop : 1);
            animView.startPlay(file);
        }
    }

    @Override
    public void onFailed(int i, @Nullable String s) {
        LogUtils.e("错误编码" + i, s);
    }

    @Override
    public boolean onVideoConfigReady(@NonNull AnimConfig animConfig) {
        parseFusionSrcMeta(animConfig);
        return true;
    }

    @Override
    public void onVideoStart() {
        if (onPlayStartListener != null && isAttachedToWindow()) {
            post(() -> {
                if (onPlayStartListener != null && isAttachedToWindow()) {
                    onPlayStartListener.onPlayStart();
                }
            });
        }
    }

    @Override
    public void onVideoRender(int i, @Nullable AnimConfig animConfig) {

    }

    @Override
    public void onVideoComplete() {
        playEffectUtils.removeEffect();
        playEffectUtils.playEffect();
    }

    @Override
    public void onVideoDestroy() {

    }

    public void addEffect(SvgaGiftBean bean, boolean isEnter) {
        if (isShow) {
            playEffectUtils.addEffect(bean, isEnter);
        }
    }

    public void setEffectMute(boolean isMute) {
        animView.setMute(isMute);
    }

    public void setShowEffectSwitch(boolean isShow) {
        this.isShow = isShow;
        if (!isShow) {
            animView.setVisibility(GONE);
            animView.stopPlay();
            playEffectUtils.removeAllEffect();
        } else {
            animView.setVisibility(VISIBLE);
        }
    }

    @Override
    public void onEffectEnd() {
        // 检查视图是否仍然附着，避免内存泄漏
        if (isAttachedToWindow()) {
            post(() -> {
                if (onPlayEndListener != null && isAttachedToWindow()) {
                    onPlayEndListener.onPlayEnd();
                }
            });
        }
    }


    @Override
    protected void onDetachedFromWindow() {
        // 停止动画播放
        if (animView != null) {
            animView.stopPlay();
            // 清理 fetchResource 回调，防止内存泄漏
            animView.setFetchResource(null);
        }
        // 清理 playEffectUtils 监听
        if (playEffectUtils != null) {
            playEffectUtils.setPlayEffectListener(null);
            playEffectUtils.onDestroy();
        }
        // 清理 Bitmap 资源
        if (activeBitmaps != null) {
            activeBitmaps.clear();
        }
        // 清理回调引用
        fetchResource = null;
        onPlayEndListener = null;
        onPlayStartListener = null;
        fusionSrcSize.clear();
        fusionFitType.clear();
        super.onDetachedFromWindow();
    }

    public void setOnPlayEndListener(OnPlayEndListener listener) {
        this.onPlayEndListener = listener;
    }

    public void setOnPlayStartListener(OnPlayStartListener listener) {
        this.onPlayStartListener = listener;
    }

    private void parseFusionSrcMeta(@Nullable AnimConfig animConfig) {
        if (animConfig == null) {
            return;
        }
        applyFusionSrcMeta(animConfig.getJsonConfig());
    }

    /**
     * 从 mp4 的 vapc box 预解析融合槽元数据。
     * VAP 时序：parseConfig → onConfigCreate/fetchImage → 之后才 onVideoConfigReady，
     * 故不能依赖 onVideoConfigReady 再读尺寸。
     */
    private void parseFusionSrcMetaFromFile(@Nullable File file) {
        fusionSrcSize.clear();
        fusionFitType.clear();
        if (file == null || !file.exists()) {
            return;
        }
        RandomAccessFile raf = null;
        try {
            raf = new RandomAccessFile(file, "r");
            byte[] boxHead = new byte[8];
            while (raf.read(boxHead) == 8) {
                int length = ((boxHead[0] & 0xff) << 24)
                        | ((boxHead[1] & 0xff) << 16)
                        | ((boxHead[2] & 0xff) << 8)
                        | (boxHead[3] & 0xff);
                if (length < 8) {
                    break;
                }
                String type = new String(boxHead, 4, 4, Charset.forName("US-ASCII"));
                if ("vapc".equals(type)) {
                    int payload = length - 8;
                    if (payload <= 0 || payload > 8 * 1024 * 1024) {
                        return;
                    }
                    byte[] buf = new byte[payload];
                    raf.readFully(buf);
                    applyFusionSrcMeta(new JSONObject(new String(buf, Charset.forName("UTF-8"))));
                    return;
                }
                raf.seek(raf.getFilePointer() + (length - 8L));
            }
        } catch (Exception e) {
            LogUtils.e("parseFusionSrcMetaFromFile", e);
        } finally {
            if (raf != null) {
                try {
                    raf.close();
                } catch (Exception ignored) {
                }
            }
        }
    }

    private void applyFusionSrcMeta(@Nullable JSONObject json) {
        if (json == null) {
            return;
        }
        try {
            JSONArray srcArr = json.optJSONArray("src");
            if (srcArr == null) {
                return;
            }
            for (int i = 0; i < srcArr.length(); i++) {
                JSONObject src = srcArr.optJSONObject(i);
                if (src == null) {
                    continue;
                }
                String tag = src.optString("srcTag", "");
                if (ObjectUtils.isEmpty(tag)) {
                    continue;
                }
                int w = src.optInt("w", 0);
                int h = src.optInt("h", 0);
                if (w > 0 && h > 0) {
                    fusionSrcSize.put(tag, new int[]{w, h});
                }
                fusionFitType.put(tag, src.optString("fitType", "fitXY"));
            }
        } catch (Exception e) {
            LogUtils.e("applyFusionSrcMeta", e);
        }
    }

    /**
     * 等级图标保持 1:1：先裁成正方形；若槽位 fitXY 且非方形，则画到槽位尺寸画布居中，避免被拉伸。
     */
    @NonNull
    private Bitmap fitSquareIconKeep1x1(@NonNull Bitmap src, @NonNull String tag) {
        Bitmap square = centerCropSquare(src);
        int[] wh = fusionSrcSize.get(tag);
        if (wh == null || wh[0] <= 0 || wh[1] <= 0) {
            LogUtils.e("fitSquareIconKeep1x1 missing slot size, tag=" + tag
                    + " metaSize=" + fusionSrcSize.size());
            return square;
        }
        String fit = fusionFitType.get(tag);
        if ("centerFull".equals(fit)) {
            // SDK 已按等比适配，直接给正方形即可
            return square;
        }
        int slotW = wh[0];
        int slotH = wh[1];
        LogUtils.e("fitSquareIconKeep1x1 tag=" + tag + " slot=" + slotW + "x" + slotH
                + " fit=" + fit + " src=" + square.getWidth() + "x" + square.getHeight());
        if (slotW == slotH) {
            // 槽位已是 1:1，缩放到槽位边长即可
            if (square.getWidth() == slotW && square.getHeight() == slotH) {
                return square;
            }
            try {
                return Bitmap.createScaledBitmap(square, slotW, slotH, true);
            } catch (Exception e) {
                return square;
            }
        }
        // fitXY + 非方槽：在槽位画布上居中绘制 1:1 图标，四周透明
        return letterboxCenter(square, slotW, slotH);
    }

    @NonNull
    private static Bitmap centerCropSquare(@NonNull Bitmap src) {
        int w = src.getWidth();
        int h = src.getHeight();
        if (w <= 0 || h <= 0 || w == h) {
            return src;
        }
        int size = Math.min(w, h);
        int x = (w - size) / 2;
        int y = (h - size) / 2;
        try {
            return Bitmap.createBitmap(src, x, y, size, size);
        } catch (Exception e) {
            return src;
        }
    }

    @NonNull
    private static Bitmap letterboxCenter(@NonNull Bitmap square, int slotW, int slotH) {
        try {
            Bitmap out = Bitmap.createBitmap(slotW, slotH, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(out);
            int size = Math.min(slotW, slotH);
            int left = (slotW - size) / 2;
            int top = (slotH - size) / 2;
            Rect dst = new Rect(left, top, left + size, top + size);
            canvas.drawBitmap(square, null, dst, null);
            return out;
        } catch (Exception e) {
            return square;
        }
    }

    public interface OnPlayEndListener {
        void onPlayEnd();
    }

    public interface OnPlayStartListener {
        void onPlayStart();
    }
}
