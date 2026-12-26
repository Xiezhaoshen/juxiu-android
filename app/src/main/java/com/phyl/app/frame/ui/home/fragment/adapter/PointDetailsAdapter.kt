package com.phyl.app.frame.ui.home.fragment.adapter

import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.phyl.app.frame.bean.PointsDetailsBean
import com.phyl.app.R

class PointDetailsAdapter :
    BaseQuickAdapter<PointsDetailsBean, BaseViewHolder>(R.layout.item_withdraw_details) {
    override fun convert(holder: BaseViewHolder, item: PointsDetailsBean) {
        holder.apply {
            setText(R.id.tv_title, item.message)
            setText(R.id.tv_time, item.createTime)
            setText(
                R.id.tv_money, if (item.inOut == 1) {
                    "+${item.integralNum}"
                } else {
                    "-${item.integralNum}"
                }
            )
        }
    }
}