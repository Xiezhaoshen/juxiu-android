package com.benben.frame.user.adapter

import android.widget.TextView
import com.benben.basecommon.common.DateUtils
import com.benben.frame.user.R
import com.benben.frame.user.bean.Record
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder

class RoomRecordsAdapter : BaseMultiItemQuickAdapter<Record, BaseViewHolder>() {
    init {
        addItemType(0, R.layout.item_room_records_title)
        addItemType(1, R.layout.item_room_records_content)
    }

    override fun convert(
        holder: BaseViewHolder,
        item: Record
    ) {
        when (holder.itemViewType) {
            0 -> {
                val tvDayTime = holder.getView<TextView>(R.id.tv_title)
                tvDayTime.text = item.dayDate
            }

            1 -> {
                val tvDayTime = holder.getView<TextView>(R.id.tv_time)
                val tvTotalTime = holder.getView<TextView>(R.id.tv_total_time)
                val tvTotalPeople = holder.getView<TextView>(R.id.tv_total_people)
                val tvTotalNewFans = holder.getView<TextView>(R.id.tv_total_new_fans)
                val tvTotalRevenue = holder.getView<TextView>(R.id.tv_total_revenue)
                tvDayTime.text =
                    "${getDurationStr(item.airTime)}-${getDurationStr(item.sowingTime)}"
                tvTotalTime.text = "直播时长   ${item.durationStr}"
                tvTotalPeople.text = "在线人数   ${item.onlineNumber}人"
                tvTotalNewFans.text = "新粉丝   ${item.newFans}人"
                tvTotalRevenue.text = "直播收益   ${item.gold}星钻"
            }
        }
    }

    private fun getDurationStr(duration: String): String {
        return DateUtils.dateFormat(duration, "HH:mm:ss")
    }
}