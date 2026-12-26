package com.tencent.qcloud.tuikit.tuichat.classicui.widget.message.viewholder;

import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.benben.picture.selectgvimage.picture.ImageLoaderUtils;
import com.blankj.utilcode.util.ActivityUtils;
import com.tencent.qcloud.tuikit.timcommon.bean.TUIMessageBean;
import com.tencent.qcloud.tuikit.timcommon.classicui.widget.message.MessageBaseHolder;
import com.tencent.qcloud.tuikit.tuichat.R;
import com.tencent.qcloud.tuikit.tuichat.bean.message.SendGiftMessageBean;

public class SendGiftMessageHolder extends MessageBaseHolder {

    private final ImageView ivImage;
    private final TextView tvSend;
    private final TextView tvName;
    private final LinearLayout llBg;
    private final ImageView ivImageRight;

    public SendGiftMessageHolder(View itemView) {
        super(itemView);
        ivImage = itemView.findViewById(R.id.iv_image);
        tvSend = itemView.findViewById(R.id.tv_send);
        tvName = itemView.findViewById(R.id.tv_name);
        llBg = itemView.findViewById(R.id.ll_bg);
        ivImageRight = itemView.findViewById(R.id.iv_image_right);
    }

    @Override
    public int getVariableLayout() {
        return R.layout.message_send_gift_custom;
    }

    @Override
    public void layoutViews(TUIMessageBean msg, int position) {
        super.layoutViews(msg, position);
        String giftImg = "";
        String giftName = "";
        String giftNum = "";
        String receiveUserId = "";
        if (msg instanceof SendGiftMessageBean) {
            giftImg = ((SendGiftMessageBean) msg).getGiftImg();
            giftName = ((SendGiftMessageBean) msg).getGiftName();
            giftNum = ((SendGiftMessageBean) msg).getGiftNum();
            receiveUserId = ((SendGiftMessageBean) msg).getRecieverId();
        }

//        if (msg.isSelf()){
//            mIvBg.setImageResource(R.drawable.img_red_bg_right);
//        }else{
//            mIvBg.setImageResource(R.drawable.img_red_bg_left);
//        }


        tvName.setText(giftName + " x" + giftNum);

        Log.e("ywh", " msg.getId()---" + msg.getId() + "   " + receiveUserId);

//        msgArea.setBackground(null);
//        msgArea.setPadding(0, 0, 0, 0);

        if (msg.isSelf()) {
            tvSend.setText("你送出  ");
            ImageLoaderUtils.display(ActivityUtils.getTopActivity(), ivImage, giftImg);
            //  ivImage.setVisibility(View.VISIBLE);
            ivImageRight.setVisibility(View.GONE);
        } else {
            ivImage.setVisibility(View.GONE);
            tvSend.setText("收到  ");
            //  ivImageRight.setVisibility(View.VISIBLE);
            ImageLoaderUtils.display(ActivityUtils.getTopActivity(), ivImageRight, giftImg);
        }


    }
}
