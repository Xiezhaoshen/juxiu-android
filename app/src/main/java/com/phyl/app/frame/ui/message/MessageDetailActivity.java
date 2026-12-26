package com.phyl.app.frame.ui.message;

import android.content.Context;
import android.content.Intent;
import android.text.Html;

import com.phyl.app.R;
import com.phyl.app.databinding.ActivityMessageDetailBinding;
import com.phyl.app.frame.intercept.IMessageView;
import com.phyl.app.frame.ui.message.bean.MessageBean;
import com.phyl.app.frame.ui.message.bean.SystemMessageBean;
import com.benben.mvp.BaseMVPActivity;

import java.util.List;


/**
 * Created by Android Studio.
 * User: yj
 * Date: 2022/4/27
 * Time: 10:45
 * 项目名称：base-demo
 * 类名称：咨讯详情
 */
public class MessageDetailActivity extends BaseMVPActivity< ActivityMessageDetailBinding>
        implements IMessageView {
    String id;
    public static void toIntent(Context context, String id) {
        Intent intent = new Intent(context, MessageDetailActivity.class);
        intent.putExtra("id",id );
        context.startActivity(intent);
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_message_detail;
    }

    @Override
    protected void onInitView() {
        SystemMessageBean.Records records = (SystemMessageBean.Records) getIntent().getSerializableExtra("message");

        mBinding.tvTitle.setText(records.getTitle());
        mBinding.tvTime.setText(records.getCreateTime());
        mBinding.tvContent.setText(Html.fromHtml(records.getContent()));
        setCenterTitle("详情");
    }

    @Override
    protected void onEvent() {

    }

    @Override
    public void setDataList(List<MessageBean> records) {

    }

    @Override
    public void setData(MessageBean response) {
        mBinding.tvTitle.setText(response.getTitle());
        mBinding.tvTime.setText(response.getCreateTime());
        mBinding.tvContent.setText(Html.fromHtml(response.getContent()));
    }
}
