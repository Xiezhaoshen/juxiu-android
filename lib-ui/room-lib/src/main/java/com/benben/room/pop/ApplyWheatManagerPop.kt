package com.benben.room.pop

import android.graphics.Typeface
import android.view.LayoutInflater
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.viewpager.widget.ViewPager
import com.benben.adapter.MainViewPagerAdapter
import com.benben.basecommon.widget.dialogfragment.BaseDialogFragment
import com.benben.basecommon.widget.dialogfragment.ViewHolder
import com.benben.room.R
import com.benben.room.fragment.ApplyWheatManagerListFragment
import com.benben.room.fragment.InviteWheatManagerListFragment
import com.blankj.utilcode.util.ColorUtils
import com.google.android.material.tabs.TabLayout

class ApplyWheatManagerPop(val cancelApplyListener: OnCancelApplyListener, val barleyNum: Int) :
    BaseDialogFragment() {
    private lateinit var viewPager: ViewPager
    private lateinit var tabLayout: TabLayout
    private lateinit var ivClose: ImageView
    private val mainViewPagerAdapter by lazy {
        MainViewPagerAdapter(
            childFragmentManager, listOf(
                ApplyWheatManagerListFragment(cancelApplyListener),
                InviteWheatManagerListFragment(cancelApplyListener)
            )
        )
    }

    override fun setUpLayoutId(): Int {
        return R.layout.pop_wheat_apply_list_admin_new
    }

    override fun convertView(
        viewHolder: ViewHolder,
        baseDialog: BaseDialogFragment?
    ) {
        viewPager = viewHolder.getView(R.id.viewPager)
        tabLayout = viewHolder.getView(R.id.tabLayout)
        ivClose = viewHolder.getView(R.id.iv_close)
        ivClose.setOnClickListener {
            dismiss()
        }
        initViewPager()
    }

    private fun initViewPager() {
        val title = listOf("申请列表", "邀请列表")
        viewPager.apply {
            adapter = mainViewPagerAdapter
            addOnPageChangeListener(object : ViewPager.OnPageChangeListener {
                override fun onPageScrolled(p0: Int, p1: Float, p2: Int) {
                }

                override fun onPageSelected(p0: Int) {
                    setSelectTab(p0)
                }

                override fun onPageScrollStateChanged(p0: Int) {
                }
            })
        }

        viewPager.adapter = mainViewPagerAdapter
        title.forEachIndexed { index, string ->
            tabLayout.addTab(
                tabLayout.newTab().setCustomView(getTabView(string, index == 0, index))
            )
        }
        if (barleyNum == -3) {
            viewPager.post {
                viewPager.currentItem = 1
            }
        }
    }

    private fun getTabView(title: String?, isSelect: Boolean, position: Int): View {
        val inflate = LayoutInflater.from(activity).inflate(R.layout.item_home_amuse_tab, null)
        inflate.isSelected = isSelect
        val tvTabName = inflate.findViewById<TextView>(R.id.tv_title)
        val view = inflate.findViewById<View>(R.id.iv_indicate)
        tvTabName.setTypeface(if (isSelect) Typeface.DEFAULT_BOLD else Typeface.DEFAULT)
        tvTabName.text = title
        tvTabName.setTextColor(ColorUtils.getColor(if (isSelect) R.color.white else R.color.color_B9BABB))
        view.visibility = if (isSelect) View.VISIBLE else View.GONE
        inflate.setOnClickListener {
            viewPager.currentItem = position
        }
        return inflate
    }

    private fun setSelectTab(position: Int) {
        for (i in 0..<tabLayout.tabCount) {
            val tab: TabLayout.Tab? = tabLayout.getTabAt(i)
            if (tab != null && tab.customView != null) {
                val inflate = tab.customView
                val tvTabName = inflate?.findViewById<TextView>(R.id.tv_title)
                val view = inflate?.findViewById<View>(R.id.iv_indicate)
                tvTabName?.setTypeface(if (position == i) Typeface.DEFAULT_BOLD else Typeface.DEFAULT)
                tvTabName?.setTextColor(ColorUtils.getColor(if (position == i) R.color.white else R.color.color_B9BABB))
                view?.visibility = if (position == i) View.VISIBLE else View.GONE
            }
        }
    }

    interface OnCancelApplyListener {
        fun onCancelApply()

        fun onUserCard(userId: String?)
    }
}