package com.benben.frame.user.activity

import android.view.View
import com.benben.adapter.ListBean
import com.benben.frame.base.app.BaseRequestApi
import com.benben.frame.user.R
import com.benben.frame.user.adapter.RoomRecordsAdapter
import com.benben.frame.user.bean.Record
import com.benben.frame.user.bean.RoomRecordsBean
import com.benben.frame.user.databinding.ActivityRoomRecordsBinding
import com.benben.frame.wallet.dialog.CalendarScreenDialog
import com.benben.frame.wallet.dialog.CalendarScreenDialog.setOnCalendarListener
import com.benben.mvp.BaseMVPActivity
import com.benben.network.ProRequest
import com.benben.network.noHttp.core.ICallback
import com.scwang.smartrefresh.layout.api.RefreshLayout
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener


/**
 * 开播记录
 */
class MineRoomRecordsActivity : BaseMVPActivity<ActivityRoomRecordsBinding>() {
    private var pageNum: Int = 1
    private val pageSize: Int = 10
    private var startTime: String = ""
    private var endTime: String = ""
    override fun onLayoutId() = R.layout.activity_room_records
    private val mAdapter: RoomRecordsAdapter by lazy {
        RoomRecordsAdapter()
    }

    override fun onInitView() {
        initAdapter()
        getRoomRecords()
    }

    private fun initAdapter() {
        mBinding.recyclerView.adapter = mAdapter
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(object : OnRefreshLoadMoreListener {
            override fun onRefresh(p0: RefreshLayout) {
                pageNum = 1
                getRoomRecords()
            }

            override fun onLoadMore(p0: RefreshLayout) {
                pageNum++
                getRoomRecords()
            }
        })
    }

    override fun onEvent() {
        mBinding.toolbar.setOnRightClick {
            initTime()
        }
    }

    private fun initTime() {
        val dialog = CalendarScreenDialog(this)
        dialog.setOnCalendarListener { left_date, right_date ->
            startTime = left_date
            endTime = right_date
            pageNum = 1
            getRoomRecords()
        }
        dialog.show()
    }

    private fun getRoomRecords() {
        ProRequest.get(this@MineRoomRecordsActivity)
            .addParam("startTime", startTime)
            .addParam("endTime", endTime)
            .addParam("pageNum", pageNum)
            .addParam("pageSize", pageSize)
            .setUrl(BaseRequestApi.URL_ROOM_BROADCAST_RECORD)
            .build()
            .postAsync(object : ICallback<ListBean<RoomRecordsBean>>() {
                override fun onSuccess(response: ListBean<RoomRecordsBean>?) {
                    response?.let {
                        val rows = it.rows
                        val mutableListOf = mutableListOf<Record>()
                        if (rows != null && rows.isNotEmpty()) {
                            rows.forEach { data ->
                                data.dayDate
                                val record = Record(dayDate = data.dayDate, type = 0)
                                mutableListOf.add(record)
                                data.recordList.forEach { record ->
                                    record.type = 1
                                    mutableListOf.add(record)
                                }
                            }
                        }
                        if (pageNum == 1) {
                            mBinding.emptyView.visibility = if (mutableListOf.isEmpty()) {
                                View.VISIBLE
                            } else {
                                View.GONE
                            }
                            mAdapter.setList(mutableListOf)
                        } else {
                            mAdapter.addData(mutableListOf)
                        }
                    }
                    mBinding.refreshLayout.finishRefresh()
                    mBinding.refreshLayout.finishLoadMore()
                }

                override fun onFail(errorCode: String?, errorMsg: String?) {
                    mBinding.refreshLayout.finishRefresh()
                    mBinding.refreshLayout.finishLoadMore()
                }
            })

    }
}