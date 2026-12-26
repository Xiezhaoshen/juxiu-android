package com.phyl.app.frame.ui.message;

import android.content.Context;
import android.content.Intent;
import android.view.View;

import com.phyl.app.R;
import com.phyl.app.databinding.ActivityMyMessageBinding;
import com.phyl.app.frame.intercept.IMyMessageView;
import com.phyl.app.frame.ui.message.fragment.MessageAttentionActivity;
import com.benben.mvp.BaseMVPActivity;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/10/31
 * Time: 19:30
 * 项目名称：木火通明
 * 类名称：MyMessageActivity
 */
public class MyMessageActivity extends BaseMVPActivity< ActivityMyMessageBinding> implements IMyMessageView {

    public static void toIntent(Context context) {
        Intent intent = new Intent(context, MyMessageActivity.class);
        context.startActivity(intent);
    }


    @Override
    protected int onLayoutId() {
        return R.layout.activity_my_message;
    }

    @Override
    protected void onInitView() {
        setCenterTitle("我的消息");
    }

    @Override
    protected void onEvent() {

        click(mBinding.llAttention, o -> {
            mBinding.tvAttentionRed.setVisibility(View.GONE);
            openActivity(MessageAttentionActivity.class);
        });

        click(mBinding.llCollection, o -> {
            mBinding.tvCollectionRed.setVisibility(View.GONE);
            openActivity(MessageCollectionActivity.class);
        });

        click(mBinding.llComment, o -> {
            mBinding.tvCommentRed.setVisibility(View.GONE);
            openActivity(MessageCommentActivity.class);
        });

        click(mBinding.llSystem, o -> {
            mBinding.tvSystemRed.setVisibility(View.GONE);
            openActivity(SystemMessageActivity.class);
        });
    }

}
