package com.benben.frame.user.adapter

import android.view.View
import android.view.View.GONE
import android.widget.TextView
import com.benben.frame.user.R
import com.benben.frame.user.bean.InviteRecordsListBean
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder

class InviteRecordsListAdapter :
    BaseQuickAdapter<InviteRecordsListBean, BaseViewHolder>(R.layout.item_invite_records) {
    override fun convert(
        holder: BaseViewHolder,
        item: InviteRecordsListBean
    ) {
        holder.setText(R.id.tv_nickname, item.userName)
        holder.setText(R.id.tv_time, item.createTime)
        holder.setText(R.id.tv_id, "ID：${item.userId}")
        holder.setText(R.id.tv_phone, item.userMobile)
        val tvMoney = holder.getView<TextView>(R.id.tv_money)
        tvMoney.visibility = GONE
        item.userMoney?.let {
            holder.setText(R.id.tv_money, "+${item.userMoney}")
            tvMoney.visibility = View.VISIBLE
        }
    }
}