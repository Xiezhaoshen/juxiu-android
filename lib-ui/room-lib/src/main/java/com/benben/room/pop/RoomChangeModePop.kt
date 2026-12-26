package com.benben.room.pop

import android.content.Context
import androidx.core.content.ContextCompat
import androidx.lifecycle.MutableLiveData
import com.benben.frame.base.app.BaseRequestApi
import com.benben.network.ProRequest
import com.benben.network.noHttp.core.ICallback
import com.benben.room.R
import com.benben.room.databinding.PopRoomChangeModeBinding
import com.benben.room.widget.room.RoomDataManager
import com.blankj.utilcode.util.ToastUtils
import com.lxj.xpopup.XPopup
import com.lxj.xpopup.core.BottomPopupView

/**
 * 房间模式切换弹窗
 */
class RoomChangeModePop(context: Context) : BottomPopupView(context) {
    private val mBinding: PopRoomChangeModeBinding by lazy {
        PopRoomChangeModeBinding.bind(popupImplView)
    }
    private val modeState: MutableLiveData<Int> =
        MutableLiveData(RoomDataManager.getInstance().roomDetails.roomType)
    private var isFirstObserve = true
    override fun getImplLayoutId(): Int {
        return R.layout.pop_room_change_mode
    }

    override fun onCreate() {
        super.onCreate()
        val roomType = RoomDataManager.getInstance().roomDetails.roomType
        mBinding.ivClose.setOnClickListener {
            dismiss()
        }
        mBinding.llMode1.setOnClickListener {
            modeState.value = 2
        }
        mBinding.llMode2.setOnClickListener {
            modeState.value = 4
        }
        mBinding.llMode3.setOnClickListener {
            modeState.value = 3
        }
        modeState.observe(this) {
            mBinding.ivCheck1.visibility = if (it == 2) VISIBLE else GONE
            mBinding.ivCheck2.visibility = if (it == 4) VISIBLE else GONE
            mBinding.ivCheck3.visibility = if (it == 3) VISIBLE else GONE
            mBinding.ivMode1.borderColor = ContextCompat.getColor(
                this@RoomChangeModePop.context,
                if (it == 2) R.color.main_color else R.color.transparent
            )
            mBinding.ivMode2.borderColor = ContextCompat.getColor(
                this@RoomChangeModePop.context,
                if (it == 4) R.color.main_color else R.color.transparent
            )
            mBinding.ivMode3.borderColor = ContextCompat.getColor(
                this@RoomChangeModePop.context,
                if (it == 3) R.color.main_color else R.color.transparent
            )
            if (isFirstObserve) {
                isFirstObserve = false
                return@observe
            }
            if (roomType == it) {
                return@observe
            }
            val roomChangeModePop = RoomChangeTipsPop(
                context,
                it,
                object : (Int) -> Unit {
                    override fun invoke(p1: Int) {
                        changeRoomType(p1.toString())
                    }
                })
            XPopup.Builder(context).asCustom(roomChangeModePop).show()
        }
    }

    private fun changeRoomType(roomType: String?) {
        ProRequest.get(activity)
            .addParam("directId", RoomDataManager.getInstance().getRoomDetails().id)
            .addParam("typeId", roomType)
            .setUrl(BaseRequestApi.URL_ROOM_CHANGE_TYPE)
            .build()
            .getAsync(object : ICallback<Any?>() {
                override fun onSuccess(response: Any?) {
                    ToastUtils.showShort("更换成功")
                    dismiss()
                }

                override fun onFail(errorCode: String?, errorMsg: String?) {
                }
            })
    }
}