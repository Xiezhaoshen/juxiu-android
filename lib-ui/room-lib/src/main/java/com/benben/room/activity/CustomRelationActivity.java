package com.benben.room.activity;

import android.content.Context;
import android.content.Intent;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;

import com.benben.basecommon.bean.MessageEvent;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.databinding.ActivityCustomRelationBinding;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;

import org.greenrobot.eventbus.EventBus;

/**
 * 添加自定义关系
 */
public class CustomRelationActivity extends BaseMVPActivity<ActivityCustomRelationBinding> {
    public static void start(Context context) {
        Intent starter = new Intent(context, CustomRelationActivity.class);
        context.startActivity(starter);
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_custom_relation;
    }

    @Override
    protected void onInitView() {
        mBinding.edRelation.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                int length = editable.length();
                mBinding.tvCount.setText(String.format("%d/4", length));
            }
        });
        mBinding.tvAddRelation.setOnClickListener(view -> saveRelation());
    }

    @Override
    protected void onEvent() {

    }

    private void saveRelation() {
        String name = mBinding.edRelation.getText().toString().trim();
        if (ObjectUtils.isEmpty(name)) {
            ToastUtils.showShort("请输入关系名称");
            return;
        }
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("name", name)
                .addParam("type", 2)
                .setUrl(BaseRequestApi.URL_SAVE_RELATION)
                .build()
                .getAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("添加成功");
                        EventBus.getDefault().post(new MessageEvent(MessageEvent.REFRESH_RELATION));
                        finish();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });
    }
}
