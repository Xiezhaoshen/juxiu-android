package com.benben.room.pop;

import android.content.Context;

import androidx.annotation.NonNull;

import com.benben.room.R;
import com.benben.room.databinding.PopRoomNoticeBinding;
import com.benben.room.widget.room.RoomDataManager;
import com.lxj.xpopup.core.CenterPopupView;

/**
 * 房间公告
 */
public class RoomNoticePop extends CenterPopupView {
    public RoomNoticePop(@NonNull Context context) {
        super(context);
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_room_notice;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        PopRoomNoticeBinding mBinding = PopRoomNoticeBinding.bind(getPopupImplView());
        mBinding.ivClose.setOnClickListener(v -> dismiss());
        String announcement = RoomDataManager.getInstance().getRoomDetails().getAnnouncement();
        mBinding.tvContent.setText(announcement);
    }
}
