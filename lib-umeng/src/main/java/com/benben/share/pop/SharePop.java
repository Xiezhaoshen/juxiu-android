package com.benben.share.pop;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.Gravity;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;

import com.benben.basecommon.BenBenTools;
import com.benben.share.R;
import com.benben.share.events.ShareEvent;
import com.benben.share.utils.WXHelper;
import com.blankj.utilcode.util.ToastUtils;

import org.greenrobot.eventbus.EventBus;


/**
 * @Author : Ben
 * @Time : On 2021/8/5 18:03
 * @Description : SharePop
 */
public class SharePop extends BasePopup implements View.OnClickListener {
    private String url = "";
    private ImageView ivClose;
    private LinearLayout tvWx;
    private LinearLayout tvMoments;
    private LinearLayout llShareLike;
    private int type = 0;//分享的类型

    private String title;
    private String content;
    private String icon;
    private String webUrl;

    private Bitmap bitmap;
    private int sta;

    public SharePop(Activity activity, String url) {
        super(activity, 1);
        this.url = url;
        ivClose = view.findViewById(R.id.iv_share_close);
        tvWx = view.findViewById(R.id.ll_share_wx);
        tvMoments = view.findViewById(R.id.ll_share_moment);
        llShareLike = view.findViewById(R.id.ll_share_like);
        ivClose.setOnClickListener(this);
        tvWx.setOnClickListener(this);
        tvMoments.setOnClickListener(this);
        llShareLike.setOnClickListener(this);
    }

    @Override
    protected int getLayoutId() {
        return R.layout.pop_share;
    }

    /**
     *
     */
    public void show() {
        showAtLocation(mActivity.getWindow().getDecorView(), Gravity.BOTTOM, 0, 0);
    }

    /**
     * 设置分享内容网页
     */
    public void setShareConfig(String title, String content, String icon, String webUrl) {
        this.title = title;
        this.content = content;
        this.icon = icon;
        this.webUrl = webUrl;
        this.type = 0;
    }

    /**
     * 分享图片
     *
     * @param bitmap
     */
    public void setShareBitmap(Bitmap bitmap) {
        this.bitmap = bitmap;
        this.type = 1;
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.iv_share_close) {
            dismiss();
        } else if (id == R.id.ll_share_wx) {
            dismiss();
            if (type == 0) {//微信分享网页
                WXHelper.shareInstance().sendWebMessage(mActivity, title, content, icon, webUrl, 0);
                EventBus.getDefault().post(new ShareEvent());
            } else if (type == 1) {//微信分享图片
                WXHelper.shareInstance().sendImgMessage(mActivity, bitmap, 0);
                EventBus.getDefault().post(new ShareEvent());
            }

        } else if (id == R.id.ll_share_moment) {
            dismiss();
            if (type == 0) {//分享朋友圈网页
                WXHelper.shareInstance().sendWebMessage(mActivity, title, content, icon, webUrl, 1);
                EventBus.getDefault().post(new ShareEvent());
            } else if (type == 1) {//分享朋友圈图片
                WXHelper.shareInstance().sendImgMessage(mActivity, bitmap, 1);
                EventBus.getDefault().post(new ShareEvent());
            }
        } else if (id == R.id.ll_share_like) {
            BenBenTools.copyText(url);
            ToastUtils.showShort("复制成功");
        }
    }
}
