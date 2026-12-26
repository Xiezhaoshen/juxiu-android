package com.benben.frame.user.pop;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;

import com.benben.frame.base.databinding.PopInviteCodeBinding;
import com.benben.frame.base.pop.BasePopup;
import com.benben.bean.UserDetailsBean;
import com.benben.frame.user.utils.CommonUtil;
import com.benben.picture.selectgvimage.picture.ImageLoaderUtils;
import com.benben.share.utils.WXHelper;
import com.benben.utils.PermissionToolUtils;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ImageUtils;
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

public class InviteCodePop extends BasePopup {


    private PopInviteCodeBinding mBinding;
    private UserDetailsBean userDetailsBean;

    public InviteCodePop(Context context, UserDetailsBean bean) {
        super(context);
        this.userDetailsBean = bean;

        setPopupGravity(Gravity.BOTTOM);
        setContentView(createPopupById(com.benben.frame.base.R.layout.pop_invite_code));
    }

    @Override
    public void onViewCreated(@NonNull View contentView) {
        super.onViewCreated(contentView);

        mBinding = DataBindingUtil.bind(getContentView());


        ImageLoaderUtils.display(getContext(), mBinding.rivHeader, userDetailsBean.getAvatar());
        mBinding.tvName.setText(userDetailsBean.getNickname());
        mBinding.tvInviteCode.setText("邀请码：" + userDetailsBean.getInviteCode());


        String url = userDetailsBean.getShareCodeUrl();
        Bitmap qrCodeBitmap = createQRCode(url, 180, 180);
        mBinding.ivCode.setImageBitmap(qrCodeBitmap);

        mBinding.tvCancel.setOnClickListener(v -> {
            dismiss();
        });

        mBinding.tvSave.setOnClickListener(v -> {

            PermissionToolUtils.getInstance().requestPicture(getContext(), SelectMimeType.TYPE_IMAGE, new OnPermissionCallback() {
                @Override
                public void onGranted(@NonNull List<String> permissions, boolean allGranted) {
                    ImageUtils.save2Album(ImageUtils.view2Bitmap(mBinding.rlInfo), Bitmap.CompressFormat.JPEG);
                    ToastUtils.showShort("保存成功");
                }
            });

        });


        mBinding.tvCopy.setOnClickListener(v -> {
            if (TextUtils.isEmpty(userDetailsBean.getInviteCode())) {
                return;
            }
            CommonUtil.copy((AppCompatActivity) ActivityUtils.getTopActivity(), userDetailsBean.getInviteCode());
            ToastUtils.showShort("复制成功");
        });


        mBinding.tvWx.setOnClickListener(v -> {
            Bitmap bitmap = ImageUtils.view2Bitmap(mBinding.rlInfo);

            WXHelper.shareInstance().sendImgMessage(ActivityUtils.getTopActivity(),bitmap,0);

        });
    }


    public Bitmap createQRCode(String url, int width, int height) {
        try {
            Hashtable<EncodeHintType, Object> hints = new Hashtable<EncodeHintType, Object>();
            hints.put(EncodeHintType.CHARACTER_SET, "utf-8");
            hints.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.L);
            hints.put(EncodeHintType.MARGIN, 1);
            BitMatrix matrix = new QRCodeWriter().encode(url, BarcodeFormat.QR_CODE, width, height);
            //matrix = deleteWhite(matrix);//删除白边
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
