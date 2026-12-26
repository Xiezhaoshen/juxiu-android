package com.tencent.qcloud.tuikit.tuichat.classicui.widget.message.viewholder;

import android.view.View;
import android.widget.TextView;

import com.tencent.qcloud.tuikit.timcommon.classicui.widget.message.MessageBaseHolder;
import com.tencent.qcloud.tuikit.tuichat.R;
import com.tencent.qcloud.tuikit.tuichat.bean.message.FriendApplyBean;

public class FriendApplyHolder extends MessageBaseHolder<FriendApplyBean> {

    private final TextView tv_content;

    public FriendApplyHolder(View itemView) {
        super(itemView);
        tv_content = itemView.findViewById(R.id.tv_content);
    }

    @Override
    public void layoutViews(FriendApplyBean msg, int position) {
        super.layoutViews(msg, position);
        String relationName = msg.getRelationName();
        tv_content.setText(String.format("双方已成为%s", relationName));
    }

    @Override
    public int getVariableLayout() {
        return R.layout.message_tips_chat;
    }
}
