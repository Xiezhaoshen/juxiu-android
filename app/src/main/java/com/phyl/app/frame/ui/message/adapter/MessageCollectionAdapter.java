package com.phyl.app.frame.ui.message.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.basecommon.imageload.ImageLoader;
import com.phyl.app.R;
import com.phyl.app.frame.ui.message.bean.MessageCollectionBaseBean;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/11/1
 * Time: 09:52
 * 项目名称：木火通明
 * 类名称：MessageCollectionAdapter
 */
public class MessageCollectionAdapter extends CommonQuickAdapter<MessageCollectionBaseBean> {
    public MessageCollectionAdapter() {
        super(R.layout.adapter_message_collection);
        addChildClickViewIds(R.id.riv_header,R.id.cover);

    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, MessageCollectionBaseBean bean) {
            holder.setText(R.id.tv_name,bean.messageUserName());
            holder.setText(R.id.tv_state,bean.messageStatusName());
            holder.setText(R.id.tv_time,bean.messageTime());
            holder.setGone(R.id.tv_fans,!bean.messageIsAttention());
        ImageLoader.loadNetImage(getContext(),bean.messageCover(),R.mipmap.ic_default_wide,holder.getView(R.id.cover));
        ImageLoader.loadNetImage(getContext(),bean.messageHeader(),R.mipmap.ic_defalt_header,holder.getView(R.id.riv_header));
    }
}
