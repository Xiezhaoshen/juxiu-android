package com.benben.room.pop

import android.content.Context
import com.benben.room.R
import com.benben.room.databinding.PopChangeRoomTipsBinding
import com.lxj.xpopup.core.BottomPopupView

class RoomChangeTipsPop(context: Context, val roomType: Int, val onSubmit: (p1: Int) -> Unit) :
    BottomPopupView(context) {
    private val mBinding: PopChangeRoomTipsBinding by lazy {
        PopChangeRoomTipsBinding.bind(popupImplView)
    }

    override fun getImplLayoutId(): Int {
        return R.layout.pop_change_room_tips
    }

    override fun onCreate() {
        super.onCreate()
        mBinding.tvCancel.setOnClickListener {
            dismiss()
        }
        mBinding.tvSubmit.setOnClickListener {
            onSubmit.invoke(roomType)
            dismiss()
        }
        mBinding.tvTips.text = when (roomType) {
            2 -> {
                "解散连麦后所有连麦中观众将被移除，是\n" +
                        "否解散？"
            }
            3 -> {
                "玩法开启后，房间将切换至多人小窝模式"
            }

            4 -> {
                "玩法开启后，房间将切换至多人KTV模式"
            }

            else -> {
                ""
            }
        }
        mBinding.tvSubmit.text = if (roomType == 2) {
            "解散连麦"
        } else {
            "确认开启"
        }
    }
}