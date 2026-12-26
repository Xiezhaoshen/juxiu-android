package com.benben.room.adapter

import android.widget.TextView
import com.benben.room.R
import com.benben.room.bean.RoomHourDataBean
import com.benben.utils.loadImage
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.makeramen.roundedimageview.RoundedImageView

class RoomHourRankAdapter :
    BaseQuickAdapter<RoomHourDataBean, BaseViewHolder>(R.layout.item_hour_rank_child) {
    override fun convert(
        holder: BaseViewHolder,
        item: RoomHourDataBean
    ) {
        val tvNum = holder.getView<TextView>(R.id.tv_num)
        val tvName = holder.getView<TextView>(R.id.tv_name)
        val tvValue = holder.getView<TextView>(R.id.tv_value)
        val imgHeader = holder.getView<RoundedImageView>(R.id.img_header)
        tvNum.text = item.rank
        tvName.text = item.directUserName
        imgHeader.loadImage(item.directUserAvatar, R.mipmap.ava_default, R.mipmap.ava_default)
        tvValue.text=item.integralNum
    }
}