package com.benben.frame.user.activity

import android.content.Context
import android.content.Intent
import android.graphics.Typeface
import android.util.TypedValue
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.benben.basecommon.adapter.TabFragmentPagerAdapter
import com.benben.frame.base.app.BaseRequestApi.URL_PROMOTE_DETAIL
import com.benben.frame.base.commonRequest.AgreementUtils
import com.benben.frame.base.manager.AccountManger
import com.benben.frame.base.utils.AuditVersionHelper
import com.benben.frame.user.R
import com.benben.frame.user.bean.InviteDetailsBean
import com.benben.frame.user.databinding.ActivityInviteCenterBinding
import com.benben.frame.user.fragment.InviteRecordsFragment
import com.benben.frame.wallet.activity.ExchangeRoseActivity
import com.benben.frame.wallet.activity.InviteFriendNewActivity
import com.benben.frame.wallet.activity.WithdrawActivity
import com.benben.mvp.BaseMVPActivity
import com.benben.network.ProRequest
import com.benben.network.noHttp.core.ICallback
import com.benben.utils.loadImage
import com.blankj.utilcode.util.ClipboardUtils
import com.blankj.utilcode.util.SizeUtils
import com.blankj.utilcode.util.ToastUtils
import net.lucode.hackware.magicindicator.ViewPagerHelper
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerTitleView
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.OnPagerTitleChangeListener

/**
 * 推广中心
 */
class InviteCenterActivity : BaseMVPActivity<ActivityInviteCenterBinding>() {
    companion object {
        @JvmStatic
        fun start(context: Context) {
            val starter = Intent(context, InviteCenterActivity::class.java)
            context.startActivity(starter)
        }
    }

    val fragments = arrayListOf<Fragment>()
    override fun onLayoutId(): Int {
        return R.layout.activity_invite_center
    }

    override fun onInitView() {
        mBinding.toolbar.setOnRightClick {
            AgreementUtils.getConfig(this, "邀请规则", 24)
        }
        mBinding.tvChange.setOnClickListener({ view ->
            if (AccountManger.getInstance().getUserInfo().adolescentModel == 1) {
                ToastUtils.showShort("青少年模式已开启，暂不能使用该功能")
                return@setOnClickListener
            }
            openActivity(ExchangeRoseActivity::class.java)
        })
        mBinding.tvExchange.setOnClickListener({ view ->
            if (AccountManger.getInstance().getUserInfo().adolescentModel == 1) {
                ToastUtils.showShort("青少年模式已开启，暂不能使用该功能")
                return@setOnClickListener
            }
            openActivity(WithdrawActivity::class.java)
        })
        fragments.add(InviteRecordsFragment.newInstance(1, 0))
        fragments.add(InviteRecordsFragment.newInstance(2, 0))
        initTab(listOf("我的邀请", "账单明细"))
        initData()
        // 审核版隐藏提现入口
        AuditVersionHelper.check { isAudit ->
            mBinding.tvExchange.visibility = if (isAudit) View.GONE else View.VISIBLE
        }
    }

    private fun initData() {
        mBinding.ivAvatar.loadImage(
            AccountManger.getInstance().userInfo.avatar,
            R.mipmap.ava_default,
            R.mipmap.ava_default
        )
        mBinding.tvNickname.text = AccountManger.getInstance().userInfo.nickname
        mBinding.tvUserId.text = "邀请码:${AccountManger.getInstance().userInfo.inviteCode}"
        getInviteDetails()
    }

    private fun getInviteDetails() {
        ProRequest.get(this@InviteCenterActivity)
            .setUrl(URL_PROMOTE_DETAIL)
            .build()
            .postAsync(object : ICallback<InviteDetailsBean>() {
                override fun onSuccess(response: InviteDetailsBean?) {
                    response?.let {
                        mBinding.tvTotalIncome.text = it.diamondNum
                        mBinding.tvTotalInvite.text = it.inviteNum

                        mBinding.tvTodayInvite.text = it.dayInviteNum
                        mBinding.tvTodayIncome.text = it.dayInviteMoney
                        if (fragments[1] is InviteRecordsFragment) {
                            (fragments[1] as InviteRecordsFragment).setInviteDetails(it)
                        }
                    }
                }

                override fun onFail(errorCode: String?, errorMsg: String?) {
                }
            })
    }

    override fun onEvent() {
        mBinding.tvUserId.setOnClickListener {
            AccountManger.getInstance().userInfo.inviteCode.let {
                ClipboardUtils.copyText(it)
                ToastUtils.showShort("复制成功")
            }
        }
//        mBinding.llTotalInvite.setOnClickListener {
//            //累计邀请
//            InviteRecordsListActivity.start(mActivity, 1, 2)
//        }
//        mBinding.llTodayInvite.setOnClickListener {
//            //今日邀请
//            InviteRecordsListActivity.start(mActivity, 1, 1)
//        }
//        mBinding.llTotalIncome.setOnClickListener {
//            //累计收入
//            InviteRecordsListActivity.start(mActivity, 2, 2)
//        }
//        mBinding.llTodayIncome.setOnClickListener {
//            //今日收入
//            InviteRecordsListActivity.start(mActivity, 2, 1)
//        }
        mBinding.tvInviteFriend.setOnClickListener {
            InviteFriendNewActivity.start(mBinding.root.context)
        }
    }

    private fun initTab(titles: List<String>) {
        val commonNavigator = CommonNavigator(this)
        commonNavigator.setScrollPivotX(0.65f)
        commonNavigator.setAdjustMode(false)
        commonNavigator.setAdapter(object : CommonNavigatorAdapter() {
            override fun getCount(): Int {
                return if (titles == null) 0 else titles.size
            }

            override fun getTitleView(context: Context?, index: Int): IPagerTitleView {
                val simplePagerTitleView = CommonPagerTitleView(mActivity)
                simplePagerTitleView.setContentView(R.layout.tab_text_value)
                // 初始化
                val titleImg = simplePagerTitleView.findViewById<View?>(R.id.iv_filter) as ImageView
                val titleText = simplePagerTitleView.findViewById<View?>(R.id.tv_tab) as TextView
                titleText.setText(titles!!.get(index))
                titleText.setTextSize(SizeUtils.applyDimension(16f, TypedValue.COMPLEX_UNIT_PX))
                titleImg.setVisibility(View.GONE)
                titleImg.setImageResource(R.mipmap.ic_search_tab)

                simplePagerTitleView.setOnPagerTitleChangeListener(object :
                    OnPagerTitleChangeListener {
                    override fun onSelected(index: Int, totalCount: Int) {
                        //                        titleText.setTextSize(16);
                        titleText.setTextColor(getResources().getColor(R.color.main_color))
                        titleText.setTypeface(Typeface.DEFAULT_BOLD)
                        titleImg.setVisibility(View.VISIBLE)
                    }

                    override fun onDeselected(index: Int, totalCount: Int) {
                        //                        titleText.setTextSize(14);
                        titleText.setTypeface(Typeface.DEFAULT)
                        titleText.setTextColor(getResources().getColor(R.color.white_40))
                        titleImg.setVisibility(View.GONE)
                    }

                    override fun onLeave(
                        index: Int,
                        totalCount: Int,
                        leavePercent: Float,
                        leftToRight: Boolean
                    ) {
                    }

                    override fun onEnter(
                        index: Int,
                        totalCount: Int,
                        enterPercent: Float,
                        leftToRight: Boolean
                    ) {
                    }
                })

                simplePagerTitleView.setOnClickListener(View.OnClickListener { v: View? ->
                    mBinding.viewPager.setCurrentItem(
                        index
                    )
                })
                return simplePagerTitleView
            }

            override fun getIndicator(context: Context?): IPagerIndicator? {
                return null
            }
        })
        mBinding.magicindicator.setNavigator(commonNavigator)
        val viewpagerFragmentAdapter =
            TabFragmentPagerAdapter(getSupportFragmentManager(), fragments)
        mBinding.viewPager.setAdapter(viewpagerFragmentAdapter)
        mBinding.viewPager.setOffscreenPageLimit(titles!!.size)
        ViewPagerHelper.bind(mBinding.magicindicator, mBinding.viewPager)
    }
}