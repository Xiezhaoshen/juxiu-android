package com.phyl.app.frame.ui.message.adapter;

import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.basecommon.imageload.ImageLoader;
import com.phyl.app.R;
import com.phyl.app.frame.ui.message.bean.MessageAttentionBaseBean;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/11/1
 * Time: 10:35
 * 项目名称：木火通明
 * 类名称：MessageAttentionAdapter
 */
public class MessageAttentionAdapter extends CommonQuickAdapter<MessageAttentionBaseBean> {
    public MessageAttentionAdapter() {
        super(R.layout.adapter_message_attention);
        addChildClickViewIds(R.id.tv_attention, R.id.mutual);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, MessageAttentionBaseBean bean) {
        holder.setText(R.id.tv_name, bean.messageName());
        holder.setText(R.id.tv_time, bean.messageTime());
        holder.setGone(R.id.mutual, !bean.isAttention());
        holder.setGone(R.id.tv_attention, bean.isAttention());
        SpannableString spannableString = new SpannableString("开始关注你了 ");
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(getContext(), R.color.c_2ba5ff)),
                2, 4, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
        holder.setText(R.id.tv_state, spannableString);

        ImageLoader.loadNetImage(getContext(), bean.messageHeader(), R.mipmap.ic_defalt_header, holder.getView(R.id.riv_header));
    }
}
