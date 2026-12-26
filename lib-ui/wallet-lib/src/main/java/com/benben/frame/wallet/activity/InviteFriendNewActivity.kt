package com.benben.frame.wallet.activity

import android.content.Context
import android.content.Intent
import com.benben.bean.BannerItemBean
import com.benben.frame.base.app.BaseRequestApi
import com.benben.frame.base.manager.AccountManger
import com.benben.frame.wallet.R
import com.benben.frame.wallet.adapter.InviteBannerAdapter
import com.benben.frame.wallet.adapter.InviteFriendViewHolder
import com.benben.frame.wallet.bean.InviteBannerBean
import com.benben.frame.wallet.databinding.ActivityInviteFriendsNewBinding
import com.benben.mvp.BaseMVPActivity
import com.benben.network.BuildConfig
import com.benben.network.ProRequest
import com.benben.network.noHttp.core.ICallback
import com.benben.share.pop.SharePop
import com.blankj.utilcode.util.AppUtils
import com.youth.banner.indicator.CircleIndicator
import com.youth.banner.transformer.ScaleInTransformer

class InviteFriendNewActivity : BaseMVPActivity<ActivityInviteFriendsNewBinding>() {
    private var pageIndex = 0
    private lateinit var adapter: InviteBannerAdapter

    companion object {
        @JvmStatic
        fun start(context: Context) {
            val starter = Intent(context, InviteFriendNewActivity::class.java)
            context.startActivity(starter)
        }
    }

    override fun onLayoutId() = R.layout.activity_invite_friends_new

    override fun onInitView() {
        initBanner()
        getInviteBanner()
    }

    override fun onEvent() {
        mBinding.tvSave.setOnClickListener {
            InviteFriendViewHolder.getHolder(pageIndex)?.saveImage()
        }
        mBinding.tvShare.setOnClickListener {
            val mobile = AccountManger.getInstance().userInfo?.mobile
            val inviteCode = AccountManger.getInstance().userInfo?.inviteCode
            val url = String.format(
                BuildConfig.HOST + "share/h5/#/pages/register/index?code=%s&invite_code=%s",
                mobile,
                inviteCode
            )
            val sharePop = SharePop(this@InviteFriendNewActivity, url)
            sharePop.setShareConfig(AppUtils.getAppName(), "邀请好友", "", url)
            sharePop.show()
        }
    }

    fun initBanner() {
        adapter = InviteBannerAdapter()
        mBinding.banner.setAdapter(adapter)
        // 画廊效果：左右留白露出相邻卡片
        mBinding.banner.clipToPadding = false
        mBinding.banner.setPageTransformer(ScaleInTransformer())
        // 指示器
        mBinding.banner.indicator = CircleIndicator(this)
        // 页面切换监听
        mBinding.banner.addOnPageChangeListener(object : com.youth.banner.listener.OnPageChangeListener {
            override fun onPageScrolled(position: Int, positionOffset: Float, positionOffsetPixels: Int) {}
            override fun onPageSelected(position: Int) {
                pageIndex = position
            }
            override fun onPageScrollStateChanged(state: Int) {}
        })
    }

    private fun getInviteBanner() {
        ProRequest.get(this)
            .setUrl(BaseRequestApi.URL_BANNER_LIST)
            .addParam("place", 4)
            .build().getAsync(
                object : ICallback<MutableList<BannerItemBean>?>(false) {
                    override fun onSuccess(list: MutableList<BannerItemBean>?) {
                        val banners = mutableListOf<InviteBannerBean>().apply {
                            list?.forEach {
                                val mobile = AccountManger.getInstance().userInfo?.mobile
                                val inviteCode = AccountManger.getInstance().userInfo?.inviteCode
                                val url = String.format(
                                    BuildConfig.HOST + "share/h5/#/pages/register/index?code=%s&invite_code=%s",
                                    mobile,
                                    inviteCode
                                )
                                add(InviteBannerBean(inviteCode, url, it.image))
                            }
                        }
                        adapter.setDatas(banners)
                    }

                    override fun onFail(errorCode: String?, errorMsg: String?) {
                    }
                })
    }

    override fun onDestroy() {
        super.onDestroy()
        InviteFriendViewHolder.clearHolders()
    }
}
