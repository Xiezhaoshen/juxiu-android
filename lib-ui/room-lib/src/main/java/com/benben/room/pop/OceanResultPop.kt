package com.benben.room.pop

import android.content.Context
import android.text.SpannableStringBuilder
import android.text.Spanned
import android.text.style.AbsoluteSizeSpan
import com.benben.room.R
import com.benben.room.bean.Seabed
import com.benben.room.databinding.PopOneanResultBinding
import com.benben.utils.cancelCountDown
import com.benben.utils.loadImage
import com.benben.utils.startCountDown
import com.lxj.xpopup.core.CenterPopupView

class OceanResultPop(context: Context, var data: Seabed?, val dewdropToDiamond: Long) :
    CenterPopupView(context) {
    private val mBinding: PopOneanResultBinding by lazy {
        PopOneanResultBinding.bind(popupImplView)
    }

    override fun getImplLayoutId(): Int {
        return R.layout.pop_onean_result
    }

    override fun onCreate() {
        super.onCreate()
        data?.let {
            mBinding.tvName.text = it.name
            mBinding.ivCover.loadImage(it.image, R.mipmap.banner_default, R.mipmap.banner_default)
            mBinding.ivTitle.isSelected = it.userBetDewNum > 0
            // 用 Long 计算，避免 Int 中间溢出；汇率为 0 时至少展示 0 而非异常
            val totalPrice = (it.userBetDewNum.toLong() * it.multiple * dewdropToDiamond).toString()
            val totalPriceSpannable = SpannableStringBuilder.valueOf(totalPrice)
            totalPriceSpannable.setSpan(
                AbsoluteSizeSpan(20,true),
                0,
                totalPrice.length,
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
            )
            totalPriceSpannable.append("星币礼物")
            mBinding.tvGiftTotalPrice.text = totalPriceSpannable

        }
        mBinding.tvSubmit.setOnClickListener {
            dismiss()
        }
        mBinding.tvSubmit.startCountDown(5, onTick = { _, _ ->
        }, onFinish = {
            dismiss()
        })
    }

    override fun onDismiss() {
        mBinding.tvSubmit.cancelCountDown()
        super.onDismiss()
    }
}