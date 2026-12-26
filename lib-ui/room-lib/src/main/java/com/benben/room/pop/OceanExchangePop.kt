package com.benben.room.pop

import android.content.Context
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.benben.frame.base.app.BaseRequestApi.URL_GAME_GIFT_INFO
import com.benben.frame.base.app.BaseRequestApi.URL_GAME_RECEIVE_DEW
import com.benben.frame.base.gift.GiftCategory
import com.benben.network.ProRequest
import com.benben.network.noHttp.core.ICallback
import com.benben.room.R
import com.benben.room.adapter.GameAddDewNumAdapter
import com.benben.room.bean.GameAddDewNumBean
import com.benben.room.databinding.PopOceanExchangeBinding
import com.benben.room.widget.room.RoomDataManager
import com.benben.utils.AppDialogUtils
import com.blankj.utilcode.util.ToastUtils
import com.lxj.xpopup.core.CenterPopupView

class OceanExchangePop(context: Context, var listener: OnGetDewListener?) :
    CenterPopupView(context) {
    private val mBinding: PopOceanExchangeBinding by lazy {
        PopOceanExchangeBinding.bind(popupImplView)
    }
    private val mCountAdapter by lazy { GameAddDewNumAdapter() }
    private var gift: GiftCategory.GiftItem? = null
    override fun getImplLayoutId(): Int {
        return R.layout.pop_ocean_exchange
    }

    override fun onCreate() {
        super.onCreate()
        initAdapter()
        initClick()
        getGiftInfo()
    }

    private fun initClick() {
        mBinding.tvSubmit.setOnClickListener {
            receiveDew()
        }
    }

    private fun initAdapter() {
        mBinding.recyclerView.apply {
            adapter = mCountAdapter
            val apply = mutableListOf<GameAddDewNumBean>().apply {
                add(GameAddDewNumBean(1, true))
                add(GameAddDewNumBean(10, false))
                add(GameAddDewNumBean(100, false))
                add(GameAddDewNumBean(0, false, "-1"))
            }
            layoutManager = LinearLayoutManager(context, RecyclerView.HORIZONTAL, false)
            mCountAdapter.setOnItemClickListener { adapter, view, i ->
                val item = mCountAdapter.getItem(i)
                if ("-1" == item.id) {
                    AppDialogUtils.showInputTwoDialog(
                        "其他数量", "请输入", "", "取消", "确认", 2, -1, 1, 10000,
                    ) {
                        mCountAdapter.setSelect(i, it.toInt())
                        gift?.let { it1 ->
                            mBinding.tvTotalPrice.text =
                                "将消耗${it1.price.toLong() * it.toLong()}星币"
                        }
                    }
                } else {
                    val select = mCountAdapter.setSelect(i)
                    gift?.let {
                        mBinding.tvTotalPrice.text =
                            "将消耗${it.price.toLong() * select.dewNum}星币"
                    }
                }
            }
            mCountAdapter.setList(apply)
        }
    }

    private fun receiveDew() {
        if (gift == null) {
            return
        }
        val select = mCountAdapter.getSelect()
        if (select == null) {
            ToastUtils.showShort("请选择赠送数量")
            return
        }
        ProRequest.get(activity)
            .setUrl(URL_GAME_RECEIVE_DEW)
            .addParam("goodsId", gift?.id)
            .addParam("goodsNum", select.dewNum)
            .addParam("toUserId", RoomDataManager.getInstance().roomDetails.userId)
            .addParam("directId", RoomDataManager.getInstance().roomDetails.id)
            .build()
            .postAsync(object : ICallback<Map<String, String>>() {
                override fun onSuccess(response: Map<String, String>?) {
                    ToastUtils.showShort("赠送成功")
                    response?.let {
                        val get = it["availableDewNum"].toString()
                        listener?.onGetDew(get)
                    }
                    this@OceanExchangePop.dismiss()
                }

                override fun onFail(errorCode: String?, errorMsg: String?) {
                }
            })
    }

    private fun getGiftInfo() {
        ProRequest.get(activity)
            .setUrl(URL_GAME_GIFT_INFO)
            .build()
            .postAsync(object : ICallback<GiftCategory.GiftItem>() {
                override fun onSuccess(response: GiftCategory.GiftItem?) {
                    gift = response
                    response?.let {
                        mBinding.tvPriceTips.text = "将花费${it.price}星币/个礼物送给当前主播"
                    }
                }

                override fun onFail(errorCode: String?, errorMsg: String?) {
                }

            })
    }

    interface OnGetDewListener {
        fun onGetDew(dewNum: String)
    }
}