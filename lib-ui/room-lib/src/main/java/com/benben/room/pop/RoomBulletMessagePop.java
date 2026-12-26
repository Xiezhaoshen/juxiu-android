package com.benben.room.pop;

import android.content.Context;

import androidx.annotation.NonNull;

import com.benben.room.R;
import com.benben.room.databinding.PopSendBulletBinding;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.lxj.xpopup.core.CenterPopupView;

/**
 * 喇叭消息弹窗
 */
public class RoomBulletMessagePop extends CenterPopupView {

    private String configValue = "100";
    private com.benben.room.databinding.PopSendBulletBinding mBinding;
    private OnSendBulletListener onSendBulletListener;

    public RoomBulletMessagePop(@NonNull Context context, String configValue) {
        super(context);
        this.configValue = configValue;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_send_bullet;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopSendBulletBinding.bind(getPopupImplView());
        mBinding.cancel.setOnClickListener(v -> dismiss());
        mBinding.sure.setOnClickListener(v -> {
            if (onSendBulletListener != null) {
                String content = mBinding.edContent.getText().toString();
                if (ObjectUtils.isNotEmpty(content)) {
                    onSendBulletListener.onSendBullet(content);
                    dismiss();
                }
            }
        });
        if (ObjectUtils.isEmpty(configValue)) {
            configValue = "100";
        }
        mBinding.tvTitle.setText(String.format("确定花费%s星币发出以下内容", configValue));
    }

    public interface OnSendBulletListener {
        void onSendBullet(String content);
    }

    public void setOnSendBulletListener(OnSendBulletListener onSendBulletListener) {
        this.onSendBulletListener = onSendBulletListener;
    }
}
