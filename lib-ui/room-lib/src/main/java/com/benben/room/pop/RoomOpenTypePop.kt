package com.benben.room.pop

import android.content.Context
import android.view.View
import androidx.core.view.isVisible
import com.benben.room.R
import com.benben.room.databinding.PopRoomOpenTypeBinding
import com.lxj.xpopup.core.BottomPopupView

class RoomOpenTypePop(
    context: Context,
    var password: String?,
    private val listener: OnRoomOpenTypeListener?
) :
    BottomPopupView(context) {
    private val mBinding: PopRoomOpenTypeBinding by lazy {
        PopRoomOpenTypeBinding.bind(popupImplView)
    }

    override fun getImplLayoutId(): Int {
        return R.layout.pop_room_open_type
    }

    override fun onCreate() {
        super.onCreate()
        mBinding.tvCancel.setOnClickListener {
            dismiss()
        }
        mBinding.llOpenPublic.setOnClickListener { view ->
            setSelectType(view)
        }
        mBinding.llOpenPrivate.setOnClickListener { view ->
            setSelectType(view)
        }
        val view = if (password.isNullOrEmpty()) mBinding.llOpenPublic else mBinding.llOpenPrivate
        setSelectType(view = view)
        password?.let {
            mBinding.edInput.setText(it)
        }
        mBinding.tvSubmit.setOnClickListener {
            if (mBinding.ivOpenPrivate.isVisible) {
                if (mBinding.edInput.text.toString().isEmpty()) {
                    mBinding.edInput.error = "请输入密码"
                    return@setOnClickListener
                }
            }
            listener?.onRoomOpenType(
                if (mBinding.llOpenPublic.isSelected) 0 else 1,
                mBinding.edInput.text.toString()
            )
            dismiss()
        }
    }

    private fun setSelectType(view: View) {
        mBinding.llOpenPublic.isSelected = view == mBinding.llOpenPublic
        mBinding.llOpenPrivate.isSelected = view == mBinding.llOpenPrivate
        mBinding.ivOpenPublic.visibility = if (view == mBinding.llOpenPublic) {
            VISIBLE
        } else {
            GONE
        }
        mBinding.ivOpenPrivate.visibility = if (view == mBinding.llOpenPrivate) {
            VISIBLE
        } else {
            GONE
        }
        mBinding.edInput.visibility = if (view == mBinding.llOpenPrivate) {
            VISIBLE
        } else {
            GONE
        }
    }

    interface OnRoomOpenTypeListener {
        fun onRoomOpenType(type: Int, password: String)
    }
}