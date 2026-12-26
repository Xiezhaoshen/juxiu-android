package com.benben.frame.wallet.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.graphics.Canvas;

import com.benben.frame.wallet.bean.InviteBannerBean;
import com.benben.frame.wallet.databinding.ItemInviteFirendsBinding;
import com.blankj.utilcode.util.ImageUtils;
import com.blankj.utilcode.util.ThreadUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;

import java.util.HashMap;
import java.util.Map;

public class InviteFriendViewHolder {
    private ItemInviteFirendsBinding mBinding;
    private static Map<Integer, InviteFriendViewHolder> sHolderMap = new HashMap<>();

    public InviteFriendViewHolder(ItemInviteFirendsBinding binding) {
        this.mBinding = binding;
    }

    public void onBind(Context context, int position, InviteBannerBean data) {
        sHolderMap.put(position, this);
        com.benben.basecommon.imageload.ImageLoader.loadNetImage(mBinding.ivBanner.getContext(), data.getBannerUrl(), mBinding.ivBanner);
        mBinding.tvInviteCode.setText("邀请码：" + data.getInviteCode());

        // 生成二维码
        String qrContent = data.getInviteCodeImage();
        if (qrContent != null && !qrContent.isEmpty()) {
            mBinding.ivInviteCode.post(() -> {
                int size = Math.min(mBinding.ivInviteCode.getWidth(), mBinding.ivInviteCode.getHeight());
                if (size > 0) {
                    Bitmap qrBitmap = createQRCode(qrContent, size, size);
                    if (qrBitmap != null) {
                        mBinding.ivInviteCode.setImageBitmap(qrBitmap);
                    }
                }
            });
        }
    }

    public void saveImage() {
        // 必须在主线程把 View 画到 Bitmap
        mBinding.llContent.post(() -> {
            Bitmap bitmap = renderCard();
            if (bitmap == null) {
                ToastUtils.showShort("保存失败");
                return;
            }
            ThreadUtils.executeByCached(new ThreadUtils.SimpleTask<Bitmap>() {
                @Override
                public Bitmap doInBackground() throws Throwable {
                    ImageUtils.save2Album(bitmap, Bitmap.CompressFormat.JPEG);
                    return bitmap;
                }

                @Override
                public void onSuccess(Bitmap result) {
                    ToastUtils.showShort("保存成功");
                }
            });
        });
    }

    /**
     * 把整张卡片渲染成 Bitmap。
     *
     * 先 drawColor 铺一层不透明深空黑：卡片背景是半透明色（#8C12221A）且带 18dp 圆角，
     * 直接截图会得到透明像素，而 JPEG 没有 alpha 通道，透明会被压成纯黑 —— 这就是保存后出现黑边的原因。
     */
    private Bitmap renderCard() {
        View content = mBinding.llContent;
        int w = content.getWidth();
        int h = content.getHeight();
        if (w <= 0 || h <= 0) {
            return null;
        }
        Bitmap bitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        // 关键：不透明底色，避免透明像素在 JPEG 里变黑
        canvas.drawColor(COLOR_SAVE_BG);
        content.draw(canvas);
        return bitmap;
    }

    /** 保存图片时垫在底下的不透明颜色（深空黑 #050B08） */
    private static final int COLOR_SAVE_BG = 0xFF050B08;

    public static InviteFriendViewHolder getHolder(int position) {
        return sHolderMap.get(position);
    }

    public static void clearHolders() {
        sHolderMap.clear();
    }

    /**
     * 生成二维码（边框留白最小）
     *
     * @param content 内容
     * @param width   宽度
     * @param height  高度
     * @return 二维码 Bitmap
     */
    public static Bitmap createQRCode(String content, int width, int height) {
        try {
            Map<EncodeHintType, Object> hints = new HashMap<>();
            hints.put(EncodeHintType.CHARACTER_SET, "utf-8");
            hints.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.H);
            hints.put(EncodeHintType.MARGIN, 0);
            BitMatrix bitMatrix = new QRCodeWriter().encode(content, BarcodeFormat.QR_CODE, width, height, hints);
            int[] pixels = new int[width * height];
            for (int y = 0; y < height; y++) {
                for (int x = 0; x < width; x++) {
                    if (bitMatrix.get(x, y)) {
                        pixels[y * width + x] = 0xFF000000;
                    } else {
                        pixels[y * width + x] = 0xFFFFFFFF;
                    }
                }
            }
            Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            bitmap.setPixels(pixels, 0, width, 0, 0, width, height);
            return bitmap;
        } catch (WriterException e) {
            e.printStackTrace();
            return null;
        }
    }
}
