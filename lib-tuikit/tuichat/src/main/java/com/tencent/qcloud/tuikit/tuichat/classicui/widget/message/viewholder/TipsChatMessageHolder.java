package com.tencent.qcloud.tuikit.tuichat.classicui.widget.message.viewholder;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.tencent.qcloud.tuikit.timcommon.bean.TUIMessageBean;
import com.tencent.qcloud.tuikit.timcommon.classicui.widget.message.MessageBaseHolder;
import com.tencent.qcloud.tuikit.tuichat.R;
import com.tencent.qcloud.tuikit.tuichat.bean.message.TipsChatMessageBean;
import com.tencent.qcloud.tuikit.tuichat.bean.message.TipsCustomMessageBean;

public class TipsChatMessageHolder extends MessageBaseHolder {

    private final TextView tvContent;
    private String content = "";
    private String userId;
    private final LinearLayout llBg;

    public TipsChatMessageHolder(View itemView) {
        super(itemView);
        tvContent = itemView.findViewById(R.id.tv_content);
        llBg = itemView.findViewById(R.id.ll_bg);

    }


    @Override
    public void layoutViews(TUIMessageBean msg, int position) {
        super.layoutViews(msg, position);

        if (msg instanceof TipsChatMessageBean) {
            content = ((TipsChatMessageBean) msg).getContent();
            userId = ((TipsChatMessageBean) msg).getUserId();
            tvContent.setText(content);
        } else if (msg instanceof TipsCustomMessageBean) {
            content = ((TipsCustomMessageBean) msg).getContent();
            userId = msg.getUserId();
            tvContent.setText(content);
        }
    }


    @Override
    public int getVariableLayout() {
        return R.layout.message_tips_chat;
    }
}
