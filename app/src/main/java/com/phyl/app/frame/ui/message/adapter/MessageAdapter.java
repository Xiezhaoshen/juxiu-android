package com.phyl.app.frame.ui.message.adapter;

import android.text.TextUtils;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.basecommon.imageload.ImageLoader;
import com.phyl.app.R;
import com.phyl.app.frame.ui.message.bean.SystemMessageBean;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2022/4/27
 * Time: 10:25
 * 项目名称：base-demo
 * 类名称：MessageAdapter
 */
public class MessageAdapter extends CommonQuickAdapter<SystemMessageBean.Records> {
    public MessageAdapter() {
        super(R.layout.item_message);
        addChildClickViewIds(R.id.tv_submit, R.id.tv_refuse);
    }


    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, SystemMessageBean.Records records) {
        baseViewHolder.setText(R.id.tv_title, records.getTitle());
        baseViewHolder.setText(R.id.tv_content, records.getSubtitle());
        baseViewHolder.setText(R.id.tv_time, records.getCreateTime());
        baseViewHolder.setGone(R.id.cover, TextUtils.isEmpty(records.getImgUrl()));
        ImageLoader.loadNetImage(getContext(), records.getImgUrl(), R.mipmap.ic_default_wide, baseViewHolder.getView(R.id.cover));

        if (records.getSkipType() != 1) {
            baseViewHolder.setGone(R.id.view_line, true);
            baseViewHolder.setGone(R.id.ll_family_apply, true);
            return;
        }
        baseViewHolder.setVisible(R.id.view_line, true);
        baseViewHolder.setVisible(R.id.ll_family_apply, true);


        String title = records.getTitle() == null ? "" : records.getTitle();
        // 只有"需要本人处理"的消息才显示同意/拒绝按钮：
        // 入会申请、公会邀请、解约申请。
        // 审核结果类（审核通过/未通过/已提交/已解除合作）只显示状态，不能给按钮，
        // 否则用户会对一条已经审完的消息再点一次"同意"。
        boolean needHandle = (title.contains("申请") || title.contains("邀请"))
                && !title.contains("通过")
                && !title.contains("未通过")
                && !title.contains("已提交")
                && !title.contains("解除");

        if (!needHandle) {
            baseViewHolder.setGone(R.id.tv_submit, true);
            baseViewHolder.setGone(R.id.tv_refuse, true);
            boolean handled = title.contains("通过") || title.contains("已同意") || title.contains("解除");
            if (handled) {
                baseViewHolder.setVisible(R.id.tv_state, true);
                String state = title.contains("未通过") || title.contains("拒绝")
                        ? "已拒绝"
                        : (title.contains("解除") ? "已解除" : "已同意");
                baseViewHolder.setText(R.id.tv_state, state);
            } else {
                baseViewHolder.setGone(R.id.tv_state, true);
            }
            return;
        }

        // 申请状态（0.申请中，1.已同意，2.已拒绝）
        switch (records.getApplyStatus()) {
            case 0:
                baseViewHolder.setVisible(R.id.tv_submit, true);
                baseViewHolder.setVisible(R.id.tv_refuse, true);
                baseViewHolder.setGone(R.id.tv_state, true);
                break;
            case 1:
                baseViewHolder.setGone(R.id.tv_submit, true);
                baseViewHolder.setGone(R.id.tv_refuse, true);

                baseViewHolder.setVisible(R.id.tv_state, true);
                baseViewHolder.setText(R.id.tv_state, "已同意");
                break;
            case 2:
                baseViewHolder.setGone(R.id.tv_submit, true);
                baseViewHolder.setGone(R.id.tv_refuse, true);

                baseViewHolder.setVisible(R.id.tv_state, true);
                baseViewHolder.setText(R.id.tv_state, "已拒绝");
                break;
            default:
                baseViewHolder.setVisible(R.id.tv_submit, true);
                baseViewHolder.setVisible(R.id.tv_refuse, true);
                baseViewHolder.setGone(R.id.tv_state, true);
                break;
        }
    }
}
