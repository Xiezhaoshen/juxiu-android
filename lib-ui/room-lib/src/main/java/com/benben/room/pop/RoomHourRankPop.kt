package com.benben.room.pop

import android.content.Context
import android.view.View
import com.benben.frame.base.app.BaseRequestApi.URL_HOUR_RANK
import com.benben.frame.base.app.BaseRequestApi.URL_HOUR_RANK_LAST
import com.benben.network.ProRequest
import com.benben.network.noHttp.core.ICallback
import com.benben.room.R
import com.benben.room.adapter.RoomHourRankAdapter
import com.benben.room.bean.RoomHourDataBean
import com.benben.room.databinding.PopHourRankBinding
import com.benben.room.widget.room.RoomDataManager
import com.benben.utils.loadImage
import com.lxj.xpopup.core.BottomPopupView

class RoomHourRankPop(context: Context) : BottomPopupView(context) {
    private var isCurrent = true
    private val mBinding: PopHourRankBinding by lazy {
        PopHourRankBinding.bind(popupImplView)
    }
    private val mAdapter: RoomHourRankAdapter by lazy {
        RoomHourRankAdapter()
    }

    override fun getImplLayoutId(): Int {
        return R.layout.pop_hour_rank
    }

    override fun onCreate() {
        super.onCreate()
        initClick()
        initAdapter()
        setSelect(mBinding.tvCurrent)
    }

    private fun initAdapter() {
        mBinding.rvList.adapter = mAdapter
    }

    private fun initClick() {
        mBinding.tvCurrent.setOnClickListener {
            setSelect(mBinding.tvCurrent)
        }
        mBinding.tvLastHour.setOnClickListener {
            setSelect(mBinding.tvLastHour)
        }
    }

    fun setSelect(view: View) {
        mBinding.tvCurrent.isSelected = view == mBinding.tvCurrent
        mBinding.tvLastHour.isSelected = view == mBinding.tvLastHour
        isCurrent = view == mBinding.tvCurrent
        getRoomHourData()
    }

    private fun clearRankData() {
        mBinding.tvUserNameFirst.text = ""
        mBinding.tvWealthValue1.text = ""
        mBinding.imgTop1.loadImage("", R.mipmap.ava_default, R.mipmap.ava_default)

        mBinding.tvUserNameSecond.text = ""
        mBinding.tvWealthValue2.text = ""
        mBinding.imgTop2.loadImage("", R.mipmap.ava_default, R.mipmap.ava_default)

        mBinding.tvUserNameThird.text = ""
        mBinding.tvWealthValue3.text = ""
        mBinding.imgTop3.loadImage("", R.mipmap.ava_default, R.mipmap.ava_default)

        mAdapter.setList(mutableListOf())
        mBinding.clContent.visibility = GONE
    }

    fun getRoomHourData() {
        val type = if (RoomDataManager.getInstance().roomDetails.roomType == 1) {
            1
        } else {
            2
        }
        val url = if (isCurrent) {
            URL_HOUR_RANK
        } else {
            URL_HOUR_RANK_LAST
        }
        ProRequest.get(activity)
            .addParam("type", type)
            .setUrl(url)
            .build()
            .getAsync(object : ICallback<List<RoomHourDataBean>>() {
                override fun onSuccess(response: List<RoomHourDataBean>?) {
                    if (response.isNullOrEmpty()) {
                        clearRankData()
                        return
                    }
                    val take = response.take(3)
                    val remainList = response.drop(3)
                    take.forEachIndexed { index, bean ->
                        when (index) {
                            0 -> {
                                mBinding.tvUserNameFirst.text = bean.directUserName
                                mBinding.tvWealthValue1.text = bean.integralNum
                                mBinding.imgTop1.loadImage(
                                    bean.directUserAvatar,
                                    R.mipmap.ava_default,
                                    R.mipmap.ava_default
                                )
                            }

                            1 -> {
                                mBinding.tvUserNameSecond.text = bean.directUserName
                                mBinding.tvWealthValue2.text = bean.integralNum
                                mBinding.imgTop2.loadImage(
                                    bean.directUserAvatar,
                                    R.mipmap.ava_default,
                                    R.mipmap.ava_default
                                )
                            }

                            2 -> {
                                mBinding.tvUserNameThird.text = bean.directUserName
                                mBinding.tvWealthValue3.text = bean.integralNum
                                mBinding.imgTop3.loadImage(
                                    bean.directUserAvatar,
                                    R.mipmap.ava_default,
                                    R.mipmap.ava_default
                                )
                            }
                        }
                    }
                    mAdapter.setList(remainList)
                    val directId = RoomDataManager.getInstance().roomDetails.id
                    val found = take.find { it.directId == directId }
                    if (found != null) {
                        mBinding.clContent.visibility = VISIBLE
                        mBinding.tvNum.text = found.rank
                        mBinding.tvNickName.text = found.directUserName
                        mBinding.ivAvatar.loadImage(
                            found.directUserAvatar,
                            R.mipmap.ava_default,
                            R.mipmap.ava_default
                        )
                    } else {
                        mBinding.clContent.visibility = GONE
                        mBinding.tvNum.text = ""
                        mBinding.tvNickName.text = ""
                        mBinding.ivAvatar.setImageResource(R.mipmap.ava_default)
                    }
                }

                override fun onFail(errorCode: String?, errorMsg: String?) {
                }
            })
    }
}