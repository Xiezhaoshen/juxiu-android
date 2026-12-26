package com.benben.room.pop;

import android.content.Context;

import androidx.annotation.NonNull;

import com.benben.room.R;
import com.benben.room.databinding.PopRoomPasswordBinding;
import com.benben.room.inter.LiveRoomListener;
import com.blankj.utilcode.util.ObjectUtils;
import com.lxj.xpopup.core.CenterPopupView;

/**
 * 房间密码修改
 */
public class RoomPasswordPop extends CenterPopupView {

    private com.benben.room.databinding.PopRoomPasswordBinding mBinding;
    private LiveRoomListener listener;

    public RoomPasswordPop(@NonNull Context context, LiveRoomListener listener) {
        super(context);
        this.listener = listener;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_room_password;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopRoomPasswordBinding.bind(getPopupImplView());
        mBinding.cancel.setOnClickListener(v -> dismiss());
        mBinding.sure.setOnClickListener(v -> {
            if (listener != null) {
                String password = mBinding.edPassword.getText().toString();
                listener.onInput(this,3, ObjectUtils.isEmpty(password) ? "" : password);
            }
        });
    }
}
