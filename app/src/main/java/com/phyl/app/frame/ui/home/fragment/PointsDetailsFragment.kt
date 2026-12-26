package com.phyl.app.frame.ui.home.fragment

import android.os.Bundle
import android.view.View
import com.benben.adapter.ListBean
import com.benben.frame.base.app.BaseRequestApi
import com.benben.mvp.BaseMVPFragment
import com.benben.network.ProRequest
import com.benben.network.noHttp.core.ICallback
import com.phyl.app.R
import com.phyl.app.databinding.FragmentPointListBinding
import com.phyl.app.frame.bean.PointsDetailsBean
import com.phyl.app.frame.ui.home.fragment.adapter.PointDetailsAdapter
import com.scwang.smartrefresh.layout.api.RefreshLayout
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener

class PointsDetailsFragment : BaseMVPFragment<FragmentPointListBinding>() {
    val mAdapter by lazy { PointDetailsAdapter() }
    val type by lazy { arguments?.getInt("type") ?: 0 }
    var pageNum: Int = 1

    companion object {
        fun newInstance(type: Int): PointsDetailsFragment {
            val args = Bundle()
            args.putInt("type", type)
            val fragment = PointsDetailsFragment()
            fragment.arguments = args
            return fragment
        }
    }

    override fun onLayoutId(): Int = R.layout.fragment_point_list

    override fun onInitView() {
        mBinding.recyclerView.adapter = mAdapter
        getPointsList()
    }

    override fun onEvent() {
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(object : OnRefreshLoadMoreListener {
            override fun onRefresh(refreshLayout: RefreshLayout) {
                pageNum = 1
                getPointsList()
            }

            override fun onLoadMore(refreshLayout: RefreshLayout) {
                pageNum++
                getPointsList()
            }
        })
    }

    fun getPointsList() {
        val mapOf = mutableMapOf<String, Any>()
        mapOf.apply {
            if (type != 0) {
                put("type", type)
            }
            put("pageNum", pageNum)
            put("pageSize", 10)
        }
        ProRequest.get(activity)
            .addParams(mapOf)
            .setUrl(BaseRequestApi.URL_POINT_LIST)
            .build()
            .getAsync(object : ICallback<ListBean<PointsDetailsBean>>() {
                override fun onSuccess(response: ListBean<PointsDetailsBean>?) {
                    response?.rows?.let {
                        if (pageNum == 1) {
                            mBinding.empty.visibility =
                                if (it.isEmpty()) View.VISIBLE else View.GONE
                            mAdapter.setList(it)
                        } else {
                            mAdapter.addData(it)
                        }
                        if (it.size < 10) {
                            mBinding.refreshLayout.finishLoadMoreWithNoMoreData()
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