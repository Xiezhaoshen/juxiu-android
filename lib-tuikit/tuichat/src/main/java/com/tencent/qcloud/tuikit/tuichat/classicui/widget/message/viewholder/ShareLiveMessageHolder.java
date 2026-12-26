package com.tencent.qcloud.tuikit.tuichat.classicui.widget.message.viewholder;

import android.view.View;
import android.widget.TextView;

import com.benben.basecommon.imageload.ImageLoader;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.qcloud.tuikit.timcommon.classicui.widget.message.MessageContentHolder;
import com.tencent.qcloud.tuikit.tuichat.R;
import com.tencent.qcloud.tuikit.tuichat.bean.message.ShareLiveMessageBean;

public class ShareLiveMessageHolder extends MessageContentHolder<ShareLiveMessageBean> {

    private final RoundedImageView ivCover;
    private final TextView tvToLive;
    private final TextView tvLiveName;

    public ShareLiveMessageHolder(View itemView) {
        super(itemView);
        ivCover = itemView.findViewById(R.id.iv_cover);
        tvToLive = itemView.findViewById(R.id.tv_to_live);
        tvLiveName = itemView.findViewById(R.id.tv_live_name);
    }

    @Override
    public void layoutVariableViews(ShareLiveMessageBean msg, int position) {
        setMessageBubbleBackground(0);
        String liveCover = msg.getLiveCover();
        String roomName = msg.getRoomName();
        ImageLoader.loadNetImage(itemView.getContext(), liveCover, ivCover);
        tvLiveName.setText(roomName);
        tvToLive.setOnClickListener(v -> {
            if (onItemClickListener != null) {
                onItemClickListener.onMessageClick(v, msg);
            }
        });
    }

    @Override
    public int getVariableLayout() {
        return R.layout.custom_share_live_layout;
    }
}
