package com.benben.frame.wallet.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;

import androidx.annotation.NonNull;

import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.databinding.ActivityInviteFriendsBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.BuildConfig;
import com.benben.share.pop.SharePop;
import com.benben.utils.PermissionToolUtils;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ImageUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.hjq.permissions.OnPermissionCallback;
import com.luck.picture.lib.config.SelectMimeType;

import java.util.Hashtable;
import java.util.List;

/**
 * 邀请好友
 */
public class InviteFriendsActivity extends BaseMVPActivity<ActivityInviteFriendsBinding> {
    public static void start(Context context) {
        Intent starter = new Intent(context, InviteFriendsActivity.class);
        context.startActivity(starter);
    }

    private String url = "";

    @Override
    protected int onLayoutId() {
        return R.layout.activity_invite_friends;
    }

    @Override
    protected void onInitView() {
        mBinding.bar.setTitleText("邀请好友");
        if (ObjectUtils.isNotEmpty(AccountManger.getInstance().getUserInfo().getInviteCode())) {
            String inviteCode = AccountManger.getInstance().getUserInfo().getInviteCode();
            mBinding.tvShareCode.setText(String.format("邀请码：%s", inviteCode));
            url = String.format(BuildConfig.HOST+"share/h5/#/pages/register/index?code=%s&invite_code=%s", inviteCode, inviteCode);
            mBinding.ivCode.setImageBitmap(createQRCode(url, 120, 120));
        }
    }

    @Override
    protected void onEvent() {
        mBinding.tvSave.setOnClickListener(v -> {
            PermissionToolUtils.getInstance().requestPicture(InviteFriendsActivity.this, SelectMimeType.TYPE_IMAGE, new OnPermissionCallback() {
                @Override
                public void onGranted(@NonNull List<String> permissions, boolean allGranted) {
                    ImageUtils.save2Album(ImageUtils.view2Bitmap(mBinding.clShareImg), Bitmap.CompressFormat.PNG);
                    ToastUtils.showShort("保存成功");
                }
            });
        });

        mBinding.tvShare.setOnClickListener(v -> {
            Bitmap bitmap = ConvertUtils.view2Bitmap(mBinding.clShareImg);
            SharePop sharePop = new SharePop(InviteFriendsActivity.this, url);
            sharePop.setShareBitmap(bitmap);
            sharePop.show();
        });
    }

    public Bitmap createQRCode(String url, int width, int height) {
        try {
            Hashtable<EncodeHintType, Object> hints = new Hashtable<EncodeHintType, Object>();
            hints.put(EncodeHintType.CHARACTER_SET, "utf-8");
            hints.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.L);
            hints.put(EncodeHintType.MARGIN, 1);
            BitMatrix matrix = new QRCodeWriter().encode(url, BarcodeFormat.QR_CODE, width, height, hints);
//            matrix = deleteWhite(matrix);//删除白边
            width = matrix.getWidth();
            height = matrix.getHeight();
            int[] pixels = new int[width * height];
            for (int y = 0; y < height; y++) {
                for (int x = 0; x < width; x++) {
                    if (matrix.get(x, y)) {
                        pixels[y * width + x] = Color.BLACK;
                    } else {
                        pixels[y * width + x] = Color.WHITE;
                    }
                }
            }
            Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            bitmap.setPixels(pixels, 0, width, 0, 0, width, height);
            return bitmap;
        } catch (Exception e) {
            return null;
        }
    }
}