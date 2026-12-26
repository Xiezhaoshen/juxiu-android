package com.benben.room.fragment

import android.os.Bundle
import com.benben.adapter.ListBean
import com.benben.basecommon.bean.MessageEvent
import com.benben.frame.base.app.BaseRequestApi
import com.benben.mvp.BaseMVPFragment
import com.benben.network.ProRequest
import com.benben.network.noHttp.core.ICallback
import com.benben.room.R
import com.benben.room.adapter.GameRecordsListAdapter
import com.benben.room.bean.GameRecordListBean
import com.benben.room.databinding.FragmentGameResultRecordsBinding
import com.scwang.smartrefresh.layout.api.RefreshLayout
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener
import org.greenrobot.eventbus.Subscribe
import org.greenrobot.eventbus.ThreadMode

class GameRecordsResultFragment : BaseMVPFragment<FragmentGameResultRecordsBinding>() {
    companion object {
        fun newInstance(): GameRecordsResultFragment {
            val args = Bundle()
            val fragment = GameRecordsResultFragment()
            fragment.arguments = args
            return fragment
        }
    }

    private val gameRecordsListAdapter by lazy { GameRecordsListAdapter() }
    private var pageNum = 1
    /** 静默刷新第一页第一条，避免与下拉刷新/加载更多互相干扰 */
    private var refreshingFirstItem = false

    override fun isEventBus(): Boolean = true

    override fun onLayoutId(): Int {
        return R.layout.fragment_game_result_records
    }

    override fun onInitView() {
        initAdapter()
        getRecords()
    }

    private fun initAdapter() {
        mBinding.recyclerView.apply {
            adapter = gameRecordsListAdapter
            mBinding.refreshLayout.setEnableLoadMore(false)
            mBinding.refreshLayout.setOnRefreshLoadMoreListener(object : OnRefreshLoadMoreListener {
                override fun onRefresh(p0: RefreshLayout) {
                    pageNum = 1
                    getRecords()
                }

                override fun onLoadMore(p0: RefreshLayout) {
                    pageNum++
                    getRecords()
                }
            })
        }
    }

    override fun onEvent() {
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    fun onMessageEvent(event: MessageEvent<*>) {
        if (event.type == MessageEvent.REFRESH_OCEAN_CONSUME_RECORD) {
            refreshFirstItem()
        }
    }

    /**
     * 开奖结果到达后：只拉第一页第一条，替换列表 index 0，不整表刷新。
     */
    private fun refreshFirstItem() {
        if (!isAdded || mBinding == null || refreshingFirstItem) return
        refreshingFirstItem = true
        ProRequest.get(activity)
            .addParam("pageNum", 1)
            .addParam("pageSize", 1)
            .setUrl(BaseRequestApi.URL_GAME_CONSUME_RECORD)
            .build()
            .getAsync(object : ICallback<ListBean<GameRecordListBean>>(false) {
                override fun onSuccess(response: ListBean<GameRecordListBean>?) {
                    refreshingFirstItem = false
                    if (!isAdded || mBinding == null) return
                    val first = response?.rows?.firstOrNull() ?: return
                    if (gameRecordsListAdapter.data.isEmpty()) {
                        gameRecordsListAdapter.setList(listOf(first))
                    } else {
                        gameRecordsListAdapter.setData(0, first)
                    }
                }

                override fun onFail(errorCode: String?, errorMsg: String?) {
                    refreshingFirstItem = false
                }
            })
    }

    private fun getRecords() {
        ProRequest.get(activity)
            .addParam("pageNum", pageNum)
            .addParam("pageSize", 10)
            .setUrl(BaseRequestApi.URL_GAME_CONSUME_RECORD)
            .build()
            .getAsync(object : ICallback<ListBean<GameRecordListBean>>() {
                override fun onSuccess(response: ListBean<GameRecordListBean>?) {
                    response?.let {
                        if (it.rows == null) {
                            it.rows = listOf()
                        }
                        if (pageNum == 1) {
                            gameRecordsListAdapter.setList(it.rows)
                        } else {
                            gameRecordsListAdapter.addData(it.rows)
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
