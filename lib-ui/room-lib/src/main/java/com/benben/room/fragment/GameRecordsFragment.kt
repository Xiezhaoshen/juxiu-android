package com.benben.room.fragment

import android.os.Bundle
import com.benben.adapter.ListBean
import com.benben.frame.base.app.BaseRequestApi
import com.benben.mvp.BaseMVPFragment
import com.benben.network.ProRequest
import com.benben.network.noHttp.core.ICallback
import com.benben.room.R
import com.benben.room.adapter.GameRecordsAdapter
import com.benben.room.bean.GameRecordsBean
import com.benben.room.databinding.FragmentGameRecordsBinding
import com.scwang.smartrefresh.layout.api.RefreshLayout
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener

class GameRecordsFragment : BaseMVPFragment<FragmentGameRecordsBinding>() {
    companion object{
        fun newInstance(): GameRecordsFragment {
            val args = Bundle()
            val fragment = GameRecordsFragment()
            fragment.arguments = args
            return fragment
        }
    }
    private var pageNum: Int = 1
    private val gameRecordsAdapter by lazy { GameRecordsAdapter() }
    override fun onLayoutId(): Int {
        return R.layout.fragment_game_records
    }

    override fun onInitView() {
        initAdapter()
        getRecords()
    }

    private fun initAdapter() {
        mBinding.recyclerView.apply {
            adapter = gameRecordsAdapter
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

    private fun getRecords() {
        ProRequest.get(activity)
            .addParam("pageNum", pageNum)
            .addParam("pageSize", 10)
            .setUrl(BaseRequestApi.URL_GAME_ADVENTURE_RECORD)
            .build()
            .getAsync(object : ICallback<ListBean<GameRecordsBean>>() {
                override fun onSuccess(response: ListBean<GameRecordsBean>?) {
                    response?.let {
                        var rows = it.rows
                        if (rows == null) {
                            rows = listOf<GameRecordsBean>()
                        }
                        if (pageNum == 1) {
                            gameRecordsAdapter.setList(rows)
                        } else {
                            gameRecordsAdapter.addData(rows)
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