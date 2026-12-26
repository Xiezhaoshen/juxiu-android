package com.benben.frame.user.adapter

import android.view.View
import android.widget.TextView
import com.benben.frame.user.R
import com.benben.frame.user.bean.InviteRecordsListBean
import com.benben.utils.loadImage
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder

/**
 * 邀请记录 Adapter（推广中心 ViewPager 内使用）
 * 显示：头像、昵称、手机号、ID、时间、贡献收益(星钻)
 */
class InviteRecordNewAdapter(val type: Int) :
    BaseQuickAdapter<InviteRecordsListBean, BaseViewHolder>(R.layout.item_invite_record_new) {

    override fun convert(holder: BaseViewHolder, item: InviteRecordsListBean) {
        // 头像
        holder.getView<com.makeramen.roundedimageview.RoundedImageView>(R.id.iv_avatar)
            .loadImage(item.userAvatar)

        // 昵称
        holder.setText(R.id.tv_nickname, item.userName)

        // 手机号
        holder.setText(R.id.tv_phone, item.userMobile)

        // ID
        holder.setText(R.id.tv_id, "ID: ${item.userShowId}")

        // 时间
        holder.setText(R.id.tv_date, item.createTime)

        // 贡献收益
        val tvMoney = holder.getView<TextView>(R.id.tv_money)
        val tvMoneyLabel = holder.getView<TextView>(R.id.tv_money_label)

        tvMoneyLabel.visibility = if (type == 1) View.VISIBLE else View.INVISIBLE
        tvMoney.text = "${if (type == 2) "+" else ""}${item.userMoney}"
    }
}
