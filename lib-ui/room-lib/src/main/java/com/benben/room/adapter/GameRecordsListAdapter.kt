package com.benben.room.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.View.GONE
import android.view.View.VISIBLE
import android.widget.TextView
import com.benben.room.R
import com.benben.room.bean.GameRecordListBean
import com.benben.room.bean.RewardGoods
import com.benben.room.databinding.ItemSmallGiftBinding
import com.benben.utils.loadImage
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.google.android.flexbox.FlexboxLayout

class GameRecordsListAdapter :
    BaseQuickAdapter<GameRecordListBean, BaseViewHolder>(R.layout.item_ocean_record) {
    override fun convert(
        holder: BaseViewHolder,
        item: GameRecordListBean
    ) {
        val tvTime = holder.getView<TextView>(R.id.tv_time)
        val tvLight = holder.getView<TextView>(R.id.tv_light)
        val tvConsume = holder.getView<TextView>(R.id.tv_consume)
        val tvResultText = holder.getView<TextView>(R.id.tv_result_text)
        val fblGifts = holder.getView<FlexboxLayout>(R.id.fbl_gifts)
        val fblLight = holder.getView<FlexboxLayout>(R.id.fbl_light)
        tvTime.text = item.time
        val win = item.isWin
        //0.未参与，1.抽中，2.未抽中,3.暂未揭晓
        tvResultText.visibility = GONE
        fblGifts.visibility = GONE
        when (win) {
            0 -> {
                tvResultText.visibility = VISIBLE
                tvResultText.text = "未参与"
                tvLight.visibility = GONE
                fblLight.visibility = VISIBLE
                fblLight.removeAllViews()
                item.lightSeabedImage.let {
                    getSmallGift(item.lightSeabedName, it)?.let { view ->
                        fblLight.addView(view)
                    }
                }
            }

            1 -> {
                fblGifts.visibility = VISIBLE
                fblGifts.removeAllViews()
                val rewardGoodsList = item.rewardGoodsList ?: listOf()
                rewardGoodsList.forEach {
                    getSmallGift(it)?.let { view ->
                        fblGifts.addView(view)
                    }
                }
                tvLight.visibility = GONE
                fblLight.visibility = VISIBLE
                fblLight.removeAllViews()
                item.lightSeabedImage.let {
                    getSmallGift(item.lightSeabedName, it)?.let { view ->
                        fblLight.addView(view)
                    }
                }
            }

            2 -> {
                tvResultText.visibility = VISIBLE
                tvResultText.text = "一无所获"
                tvLight.visibility = GONE
                fblLight.visibility = VISIBLE
                fblLight.removeAllViews()
                item.lightSeabedImage.let {
                    getSmallGift(item.lightSeabedName, it)?.let { view ->
                        fblLight.addView(view)
                    }
                }
            }

            3 -> {
                tvResultText.visibility = VISIBLE
                tvResultText.text = "等待揭晓"
                tvLight.text = "暂未揭晓"
            }
        }
        val seabedList = item.seabedList
        tvConsume.text = ""
        seabedList.forEach {
            tvConsume.text = "${tvConsume.text}${it.seabedName} -${it.dewNum}${
                if (seabedList.indexOf(it) != seabedList.size - 1) {
                    "\n"
                } else {
                    ""
                }
            }"
        }
    }

    fun getSmallGift(bean: RewardGoods?): View? {
        bean?.let {
            val bind = ItemSmallGiftBinding.bind(
                LayoutInflater.from(context).inflate(R.layout.item_small_gift, null)
            )
            bind.ivGift.loadImage(
                bean.goodsImage,
                R.mipmap.banner_default,
                R.mipmap.banner_default
            )
            bind.tvGiftName.text = bean.goodsName
            bind.tvGiftCount.text = "x${bean.goodsNum}"
            return bind.root
        }
        return null
    }

    fun getSmallGift(name: String?, image: String): View? {
        name?.let {
            val bind = ItemSmallGiftBinding.bind(
                LayoutInflater.from(context).inflate(R.layout.item_small_gift, null)
            )
            bind.tvGiftName.text = name
            bind.tvGiftCount.visibility = GONE
            bind.ivGift.loadImage(
                image,
                R.mipmap.banner_default,
                R.mipmap.banner_default
            )
            return bind.root
        }
        return null
    }
}