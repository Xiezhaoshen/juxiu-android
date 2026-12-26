package com.benben.frame.dynamic.adapter;

import android.text.TextUtils;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.frame.dynamic.R;
import com.benben.frame.dynamic.bean.DynamicCommentBean;
import com.benben.frame.dynamic.util.DynamicTimeUtils;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class SecondCommentAdapter extends CommonQuickAdapter<DynamicCommentBean.Records> {

    public SecondCommentAdapter() {
        super(R.layout.item_second_comment);
    }


    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, DynamicCommentBean.Records records) {
        baseViewHolder.setText(R.id.tv_publish, records.getNickName()+":");
//        baseViewHolder.setText(R.id.tv_reply,records.get());
        baseViewHolder.setText(R.id.tv_reply_content, records.getContent().trim().replaceAll("[\n\r]+$", ""));
        baseViewHolder.setText(R.id.tv_second_time,
                DynamicTimeUtils.format(records.getCreateTime(), records.getCreateTimeStr()));

        if (TextUtils.isEmpty(records.getReplyName())) {
            baseViewHolder.setGone(R.id.tv_reply_text, true);
            baseViewHolder.setGone(R.id.tv_reply, true);
        } else {
            baseViewHolder.setVisible(R.id.tv_reply_text, true);
            baseViewHolder.setVisible(R.id.tv_reply, true);
            baseViewHolder.setText(R.id.tv_reply, records.getReplyName() + ":");
        }
    }
}
