package com.benben.room.widget.room.adapter

import com.benben.room.R
import com.benben.room.bean.PkInfoBean
import com.benben.utils.loadImage
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.makeramen.roundedimageview.RoundedImageView

class PkSendGiftUserAdapter: BaseQuickAdapter<PkInfoBean.PkSendUser, BaseViewHolder>(R.layout.item_pk_gift_user) {
    override fun convert(
        holder: BaseViewHolder,
        item: PkInfoBean.PkSendUser
    ) {
        val ivAvatar = holder.getView<RoundedImageView>(R.id.iv_avatar)
        ivAvatar.loadImage(item.avatar,R.mipmap.ava_default,R.mipmap.ava_default)
        holder.setText(R.id.tv_pk_contingent,item.integralNum)
    }
}