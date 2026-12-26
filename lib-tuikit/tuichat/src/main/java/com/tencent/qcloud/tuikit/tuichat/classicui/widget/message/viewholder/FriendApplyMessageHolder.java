package com.tencent.qcloud.tuikit.tuichat.classicui.widget.message.viewholder;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.benben.basecommon.imageload.ImageLoader;
import com.tencent.qcloud.tuikit.timcommon.classicui.widget.message.MessageBaseHolder;
import com.tencent.qcloud.tuikit.timcommon.classicui.widget.message.MessageContentHolder;
import com.tencent.qcloud.tuikit.tuichat.R;
import com.tencent.qcloud.tuikit.tuichat.bean.message.FriendApplyMessageBean;

public class FriendApplyMessageHolder extends MessageContentHolder<FriendApplyMessageBean> {

    private final ImageView ivBg;
    private final TextView tvFriendName;

    public FriendApplyMessageHolder(View itemView) {
        super(itemView);
        ivBg = itemView.findViewById(R.id.iv_bg);
        tvFriendName = itemView.findViewById(R.id.tv_friend_name);

    }

    @Override
    public void layoutVariableViews(FriendApplyMessageBean msg, int position) {
        setMessageBubbleBackground(0);
        ImageLoader.loadNetImage(itemView.getContext(), msg.getRelationBackground(), ivBg);
        tvFriendName.setText(String.format("对方申请和你绑定\n%s关系", msg.getRelationName()));
        ivBg.setOnClickListener(v -> {
            if (onItemClickListener != null) {
                onItemClickListener.onMessageClick(v, msg);
            }
        });
    }

    @Override
    public int getVariableLayout() {
        return R.layout.custom_friend_apply_layout;
    }
}
