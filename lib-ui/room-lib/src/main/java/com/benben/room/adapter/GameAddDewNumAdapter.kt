package com.benben.room.adapter

import android.widget.TextView
import com.benben.room.R
import com.benben.room.bean.GameAddDewNumBean
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder

class GameAddDewNumAdapter :
    BaseQuickAdapter<GameAddDewNumBean, BaseViewHolder>(R.layout.item_ocean_count) {
    override fun convert(
        holder: BaseViewHolder,
        item: GameAddDewNumBean
    ) {
        val tvCount = holder.getView<TextView>(R.id.tv_count)
        val id = item.id
        if ("-1" == id) {
            tvCount.text = "其他数量"
        } else {
            tvCount.text = "${item.dewNum}"
        }
        tvCount.isSelected = item.isSelect

    }

    override fun convert(holder: BaseViewHolder, item: GameAddDewNumBean, payloads: List<Any>) {
        super.convert(holder, item, payloads)
        if (payloads.contains("isSelect")) {
            val tvCount = holder.getView<TextView>(R.id.tv_count)
            tvCount.isSelected = item.isSelect
            if ("-1" == item.id) {
                tvCount.text = "${item.dewNum}"
            }
        }
    }

    fun setSelect(position: Int): GameAddDewNumBean {
        data.forEachIndexed { index, bean ->
            if (bean.isSelect) {
                bean.isSelect = false
                notifyItemChanged(index, "isSelect")
                return@forEachIndexed
            }
        }
        data[position].isSelect = true
        notifyItemChanged(position, "isSelect")
        return data[position]
    }

    fun setSelect(position: Int, dewNum: Int): GameAddDewNumBean {
        data.forEachIndexed { index, bean ->
            if (bean.isSelect) {
                bean.isSelect = false
                notifyItemChanged(index, "isSelect")
                return@forEachIndexed
            }
        }
        data[position].isSelect = true
        data[position].dewNum = dewNum
        notifyItemChanged(position, "isSelect")
        return data[position]
    }

    fun getSelect(): GameAddDewNumBean? {
        data.forEach { bean ->
            if (bean.isSelect) {
                return bean
            }
        }
        return null
    }
}