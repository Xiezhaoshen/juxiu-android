package com.benben.room.adapter

import com.benben.room.R
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder

class ProgramTitleAdapter :
    BaseQuickAdapter<ProgramTitleItem, BaseViewHolder>(R.layout.item_program_title) {
    override fun convert(
        holder: BaseViewHolder,
        item: ProgramTitleItem
    ) {
        holder.setText(R.id.tv_title, item.title)
        holder.itemView.isSelected = item.isSelected
        holder.itemView.setBackgroundResource(if (item.isSelected) R.drawable.shape_main_10_8right else 0)
    }

    override fun convert(holder: BaseViewHolder, item: ProgramTitleItem, payloads: List<Any>) {
        super.convert(holder, item, payloads)
        if (payloads.isNotEmpty()) {
            holder.itemView.isSelected = item.isSelected
            holder.itemView.setBackgroundResource(if (item.isSelected) R.drawable.shape_main_10_8right else 0)
        }
    }

    fun setSelected(position: Int) {
        data.forEach {
            if (it.isSelected) {
                it.isSelected = false
                notifyItemChanged(data.indexOf(it), "update")
                return@forEach
            }
        }
        data[position].isSelected = true
        notifyItemChanged(position, "update")
    }
}

data class ProgramTitleItem(val title: String, var isSelected: Boolean, val id: Int)
