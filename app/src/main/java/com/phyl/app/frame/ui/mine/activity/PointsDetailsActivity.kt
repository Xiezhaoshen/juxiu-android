package com.phyl.app.frame.ui.mine.activity

import android.app.Activity
import android.content.Intent
import android.graphics.Typeface
import android.view.LayoutInflater
import android.view.View
import android.widget.TextView
import androidx.viewpager.widget.ViewPager
import com.benben.adapter.MainViewPagerAdapter
import com.benben.frame.base.manager.AccountManger
import com.phyl.app.frame.ui.home.fragment.PointsDetailsFragment
import com.phyl.app.R
import com.phyl.app.databinding.ActivityPointsDetailsBinding
import com.benben.mvp.BaseMVPActivity
import com.google.android.material.tabs.TabLayout

/**
 * 积分明细
 */
class PointsDetailsActivity : BaseMVPActivity<ActivityPointsDetailsBinding>() {
    private val mainViewPagerAdapter by lazy {
        MainViewPagerAdapter(
            supportFragmentManager, listOf(
                PointsDetailsFragment.newInstance(0),
                PointsDetailsFragment.newInstance(1),
                PointsDetailsFragment.newInstance(-1)
            )
        )
    }

    companion object {
        fun startActivity(activity: Activity) {
            activity.startActivity(Intent(activity, PointsDetailsActivity::class.java))
        }
    }

    override fun onLayoutId(): Int = R.layout.activity_points_details

    override fun onInitView() {
        AccountManger.getInstance().userInfo.pointNum?.let {
            mBinding.tvPoints.text = it
        }
        mBinding.viewPager.apply {
            adapter = mainViewPagerAdapter
            val homeTabTitle = listOf("全部", "收入记录", "支出记录")
            for (i in homeTabTitle.indices) {
                val tab: TabLayout.Tab =
                    mBinding.tabLayout.newTab().setCustomView(getTabView(homeTabTitle[i], i == 0))
                mBinding.tabLayout.addTab(tab)
            }
            offscreenPageLimit = mainViewPagerAdapter.count
            addOnPageChangeListener(object : ViewPager.OnPageChangeListener {
                override fun onPageScrolled(
                    position: Int,
                    positionOffset: Float,
                    positionOffsetPixels: Int
                ) {

                }

                override fun onPageSelected(position: Int) {
                    setSelectTab(position)
                }

                override fun onPageScrollStateChanged(state: Int) {
                }
            })
            mBinding.tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
                override fun onTabSelected(tab: TabLayout.Tab?) {
                    mBinding.viewPager.currentItem = tab?.position ?: 0
                }

                override fun onTabUnselected(tab: TabLayout.Tab?) {
                }

                override fun onTabReselected(tab: TabLayout.Tab?) {
                }
            })
        }
    }

    override fun onEvent() {
    }

    private fun getTabView(title: String, isSelect: Boolean): View {
        val inflate = LayoutInflater.from(this).inflate(R.layout.item_dynamic_tab, null)
        inflate.isSelected = isSelect
        val tvTabName = inflate.findViewById<TextView>(R.id.tv_title)
        val view = inflate.findViewById<View>(R.id.view)
        tvTabName.typeface = if (isSelect) Typeface.DEFAULT_BOLD else Typeface.DEFAULT
        tvTabName.textSize = (if (isSelect) 20 else 16).toFloat()
        tvTabName.text = title
        view.visibility = if (isSelect) View.VISIBLE else View.GONE
        return inflate
    }

    private fun setSelectTab(position: Int) {
        for (i in 0 until mBinding.tabLayout.tabCount) {
            val tab = mBinding.tabLayout.getTabAt(i)
            if (tab != null && tab.customView != null) {
                val inflate = tab.customView
                val tvTabName = inflate!!.findViewById<TextView>(R.id.tv_title)
                val view = inflate.findViewById<View>(R.id.view)
                tvTabName.typeface = if (position == i) Typeface.DEFAULT_BOLD else Typeface.DEFAULT
                tvTabName.textSize = (if (position == i) 20 else 16).toFloat()
                tvTabName.isSelected = position == i
                view.visibility = if (position == i) View.VISIBLE else View.GONE
            }
        }
        mBinding.viewPager.currentItem = position
    }
}