package com.benben.room.adapter

import android.view.LayoutInflater
import android.view.View
import android.widget.TextView
import com.benben.room.R
import com.benben.room.bean.GameRecordsBean
import com.benben.room.databinding.ItemSmallGiftBinding
import com.benben.utils.loadImage
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.google.android.flexbox.FlexboxLayout

class GameRecordsAdapter :
    BaseQuickAdapter<GameRecordsBean, BaseViewHolder>(R.layout.item_game_record) {
    override fun convert(
        holder: BaseViewHolder,
        item: GameRecordsBean
    ) {
        val tvTime = holder.getView<TextView>(R.id.tv_time)
        val fblGifts = holder.getView<FlexboxLayout>(R.id.fbl_gifts)
        tvTime.text = item.time
        val smallGift = getSmallGift(item)
        fblGifts.removeAllViews()
        smallGift?.let {
            fblGifts.addView(smallGift)
        }
    }

    fun getSmallGift(bean: GameRecordsBean): View? {
        bean.let {
            val bind = ItemSmallGiftBinding.bind(
                LayoutInflater.from(context).inflate(R.layout.item_small_gift, null)
            )
            bind.ivGift.loadImage(
                bean.seabedImage,
                R.mipmap.banner_default,
                R.mipmap.banner_default
            )
            bind.tvGiftCount.visibility = View.GONE
            bind.tvGiftName.text = bean.seabedName
            return bind.root
        }
        return null
    }
}