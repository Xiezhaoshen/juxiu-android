package com.benben.frame.user.activity

import android.content.Context
import android.content.Intent
import android.view.View
import com.benben.adapter.ListBean
import com.benben.frame.base.app.BaseRequestApi.URL_INVITE_INCOME_LIST
import com.benben.frame.base.app.BaseRequestApi.URL_INVITE_USER_LIST
import com.benben.frame.base.app.BaseRequestApi.URL_PROMOTE_DETAIL
import com.benben.frame.user.R
import com.benben.frame.user.adapter.InviteRecordsListAdapter
import com.benben.frame.user.bean.InviteDetailsBean
import com.benben.frame.user.bean.InviteRecordsIncomeBean
import com.benben.frame.user.bean.InviteRecordsListBean
import com.benben.frame.user.bean.InviteUserListBean
import com.benben.frame.user.databinding.ActivityInviteRecordsListBinding
import com.benben.mvp.BaseMVPActivity
import com.benben.network.ProRequest
import com.benben.network.noHttp.core.ICallback
import com.blankj.utilcode.util.ColorUtils
import com.scwang.smartrefresh.layout.api.RefreshLayout
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener

/**
 * 邀请记录列表
 */
class InviteRecordsListActivity : BaseMVPActivity<ActivityInviteRecordsListBinding>() {


    private var pageNum: Int = 1
    private val inviteRecordsListAdapter by lazy { InviteRecordsListAdapter() }
    private var type = 0//1：人数，2：收入
    private var time = 0//1：今日，2：累计

    companion object {
        @JvmStatic
        fun start(context: Context, type: Int, time: Int) {
            val starter = Intent(context, InviteRecordsListActivity::class.java)
                .putExtra("type", type)
                .putExtra("time", time)
            context.startActivity(starter)
        }
    }

    override fun onLayoutId(): Int {
        return R.layout.activity_invite_records_list
    }

    override fun onInitView() {
        initAdapter()
        initData()
    }

    private fun initData() {
        type = intent.getIntExtra("type", 0)
        time = intent.getIntExtra("time", 0)
        when (type) {
            1 -> {
                //人数
                mBinding.tvTitle.setTextColor(ColorUtils.getColor(R.color.color_E0E0E0))
                mBinding.toolbar.setTitleText("邀请记录")
            }

            2 -> {
                //收入
                mBinding.tvTitle.setTextColor(ColorUtils.getColor(R.color.color_FFF689))
                if (time == 1) {
                    mBinding.toolbar.setTitleText("今日收入")
                } else {
                    mBinding.toolbar.setTitleText("累计收入")
                }
            }
        }
        getInviteDetails()
        if (type == 1) {
            getInviteUserList()
        } else {
            getInviteIncomeList()
        }
    }

    private fun initAdapter() {
        mBinding.recyclerView.apply {
            adapter = inviteRecordsListAdapter
            inviteRecordsListAdapter.setOnItemClickListener { adapter, view, i ->
                inviteRecordsListAdapter.data[i].let {
                    UserDetailsActivity.start(view.context, it.userId, 0)
                }
            }
            mBinding.refreshLayout.setOnRefreshLoadMoreListener(object : OnRefreshLoadMoreListener {
                override fun onRefresh(p0: RefreshLayout) {
                    pageNum = 1
                    if (type == 1) {
                        getInviteUserList()
                    } else {
                        getInviteIncomeList()
                    }
                }

                override fun onLoadMore(p0: RefreshLayout) {
                    pageNum++
                    if (type == 1) {
                        getInviteUserList()
                    } else {
                        getInviteIncomeList()
                    }
                }

            })
        }
    }

    override fun onEvent() {
    }

    private fun getInviteDetails() {
        ProRequest.get(this)
            .setUrl(URL_PROMOTE_DETAIL)
            .build()
            .postAsync(object : ICallback<InviteDetailsBean>(false, false) {
                override fun onSuccess(response: InviteDetailsBean?) {
                    response?.let {
                        when (type) {
                            1 -> {
                                //人数
                                mBinding.tvTitle.setTextColor(ColorUtils.getColor(R.color.color_E0E0E0))
                                if (time == 1) {
                                    //今日
                                    mBinding.tvTitle.text = "今日邀请人数：${response.dayInviteNum}"
                                } else {
                                    mBinding.tvTitle.text = "累计邀请人数：${response.inviteNum}"
                                }
                            }

                            2 -> {
                                //收入
                                mBinding.tvTitle.setTextColor(ColorUtils.getColor(R.color.color_FFF689))
                                if (time == 1) {
                                    //今日
                                    mBinding.tvTitle.text = "今日收入：${response.dayInviteMoney}"
                                } else {
                                    mBinding.tvTitle.text = "累计收入：${response.inviteMoney}"
                                }
                            }
                        }
                    }
                }

                override fun onFail(errorCode: String?, errorMsg: String?) {
                }
            })
    }

    private fun getInviteUserList() {
        ProRequest.get(this)
            .addParam("pageNum", pageNum)
            .addParam("pageSize", 10)
            .addParam("type", type)
            .setUrl(URL_INVITE_USER_LIST)
            .build()
            .postAsync(object : ICallback<ListBean<InviteUserListBean>>() {
                override fun onSuccess(response: ListBean<InviteUserListBean>?) {
                    response?.let {
                        var records = response.records
                        if (records.isNullOrEmpty()) {
                            records = mutableListOf<InviteUserListBean>()
                        }
                        val list = mutableListOf<InviteRecordsListBean>().apply {
                            records.forEach {
                                add(
                                    InviteRecordsListBean(
                                        it.id,
                                        it.userId,
                                        it.userName,
                                        it.userMobileEncrypt,
                                        it.userAvatar,
                                        null,
                                        it.userShowId,
                                        it.createTime
                                    )
                                )
                            }
                        }

                        if (pageNum == 1) {
                            mBinding.emptyView.visibility = if (records.isEmpty()) {
                                View.VISIBLE
                            } else {
                                View.GONE
                            }
                            inviteRecordsListAdapter.setList(list)
                        } else {
                            inviteRecordsListAdapter.addData(list)
                        }
                    }
                    mBinding.refreshLayout.finishLoadMore()
                    mBinding.refreshLayout.finishRefresh()
                }

                override fun onFail(errorCode: String?, errorMsg: String?) {
                    mBinding.refreshLayout.finishLoadMore()
                    mBinding.refreshLayout.finishRefresh()
                }
            })
    }

    private fun getInviteIncomeList() {
        ProRequest.get(this)
            .addParam("pageNum", pageNum)
            .addParam("pageSize", 10)
            .addParam("type", type)
            .setUrl(URL_INVITE_INCOME_LIST)
            .build()
            .postAsync(object : ICallback<ListBean<InviteRecordsIncomeBean>>() {
                override fun onSuccess(response: ListBean<InviteRecordsIncomeBean>?) {
                    response?.let {
                        var records = response.records
                        if (records.isNullOrEmpty()) {
                            records = mutableListOf<InviteRecordsIncomeBean>()
                        }
                        val list = mutableListOf<InviteRecordsListBean>().apply {
                            records.forEach {
                                add(
                                    InviteRecordsListBean(
                                        it.id,
                                        it.userId,
                                        it.userName,
                                        it.userMobileEncrypt,
                                        it.userAvatar,
                                        it.integralNum.toString(),
                                        it.userShowId,
                                        it.createTime
                                    )
                                )
                            }
                        }

                        if (pageNum == 1) {
                            mBinding.emptyView.visibility = if (records.isEmpty()) {
                                View.VISIBLE
                            } else {
                                View.GONE
                            }
                            inviteRecordsListAdapter.setList(list)
                        } else {
                            inviteRecordsListAdapter.addData(list)
                        }
                    }
                    mBinding.refreshLayout.finishLoadMore()
                    mBinding.refreshLayout.finishRefresh()
                }

                override fun onFail(errorCode: String?, errorMsg: String?) {
                    mBinding.refreshLayout.finishLoadMore()
                    mBinding.refreshLayout.finishRefresh()
                }
            })
    }
}