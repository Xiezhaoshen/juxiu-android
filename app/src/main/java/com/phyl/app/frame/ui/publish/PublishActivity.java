package com.phyl.app.frame.ui.publish;

import android.content.Context;
import android.content.Intent;
import android.view.View;

import androidx.annotation.Nullable;

import com.benben.bean.BaseSelectorStringBean;
import com.benben.dialog.SelectorTableDialog;
import com.phyl.app.R;
import com.phyl.app.databinding.ActiviytPublishBinding;
import com.benben.mvp.BaseMVPActivity;

import java.util.List;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/3/17
 * Time: 2:23 下午
 * 项目名称：base-demo
 * 类名称：PublishActivity
 */
public class PublishActivity extends BaseMVPActivity<ActiviytPublishBinding> {

    public static void toIntent(Context context,int type){
        Intent intent = new Intent(context,PublishActivity.class);
        intent.putExtra("type",type);
        context.startActivity(intent);
    }


    @Override
    protected int onLayoutId() {
        return R.layout.activiyt_publish;
    }

    @Override
    protected void onInitView() {
        mBinding.tvType.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showTypeDialog();
            }
        });
    }

    private void showTypeDialog() {
        SelectorTableDialog dialog = new SelectorTableDialog(this);
        dialog.setSelectorListener(new SelectorTableDialog.SelectorListener() {
            @Override
            public void cancel() {

            }

            @Override
            public void sure(List<BaseSelectorStringBean> list) {

            }
        });
        dialog.show();
    }

    @Override
    protected void onEvent() {

    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

    }
}
