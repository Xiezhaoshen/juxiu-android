package com.phyl.app.frame.ui.message.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.basecommon.imageload.ImageLoader;
import com.phyl.app.R;
import com.phyl.app.frame.ui.message.bean.MessageCommentBaseBean;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/11/1
 * Time: 11:31
 * 项目名称：木火通明
 * 类名称：MessageCommentAdapter
 */
public class MessageCommentAdapter extends CommonQuickAdapter<MessageCommentBaseBean> {
    public MessageCommentAdapter() {
        super(R.layout.adapter_message_comment);
        addChildClickViewIds(R.id.reply,R.id.riv_header,R.id.cover);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, MessageCommentBaseBean bean) {
        holder.setText(R.id.tv_name,bean.messageUserName());
        holder.setText(R.id.tv_time,bean.messageTime());
        holder.setText(R.id.content,bean.messageContent());
        ImageLoader.loadNetImage(getContext(),bean.messageCover(),R.mipmap.ic_default_wide,holder.getView(R.id.cover));
        ImageLoader.loadNetImage(getContext(),bean.messageHeader(),R.mipmap.ic_defalt_header,holder.getView(R.id.riv_header));
    }
}
