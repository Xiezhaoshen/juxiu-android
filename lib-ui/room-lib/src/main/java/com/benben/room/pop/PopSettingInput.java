package com.benben.room.pop;

import android.content.Context;
import android.text.InputFilter;

import androidx.annotation.NonNull;

import com.benben.room.R;
import com.benben.room.databinding.PopInputBinding;
import com.benben.room.inter.LiveRoomListener;
import com.benben.room.widget.room.RoomDataManager;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.core.BottomPopupView;

/**
 * 设置内容
 */
public class PopSettingInput extends BottomPopupView {

    private final int type;//1:房间介绍,2:房间公告
    private final LiveRoomListener listener;
    private com.benben.room.databinding.PopInputBinding mBinding;

    public PopSettingInput(@NonNull Context context, int type, LiveRoomListener listener) {
        super(context);
        this.type = type;
        this.listener = listener;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_input;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopInputBinding.bind(getPopupImplView());
        mBinding.ivClose.setOnClickListener(v -> dismiss());
        mBinding.edContent.setHint("请输入内容");
        int maxLength = 0;

        if (type == 1) {
            mBinding.tvTitle.setText("房间介绍");
            mBinding.edContent.setText(RoomDataManager.getInstance().getRoomDetails().getAnnouncement());
            maxLength = 500;
        } else if (type == 2) {
            mBinding.tvTitle.setText("房间公告");
            mBinding.edContent.setText(RoomDataManager.getInstance().getRoomDetails().getAnnouncement());
            maxLength = 500;
        } else if (type == 4) {
            mBinding.tvTitle.setText("房间标题");
            mBinding.edContent.setText(RoomDataManager.getInstance().getRoomDetails().getTitle());
            maxLength = 10;
        }
        InputFilter[] filters = new InputFilter[]{new InputFilter.LengthFilter(maxLength)};
        mBinding.edContent.setFilters(filters);
        mBinding.tvCreate.setOnClickListener(v -> setInfo());
    }

    private void setInfo() {
        if (ObjectUtils.isEmpty(mBinding.edContent.getText())) {
            ToastUtils.showShort("请输入内容");
            return;
        }
        if (listener != null) {
            listener.onInput(this, type, mBinding.edContent.getText().toString());
        }
    }
}
