package com.benben.room.fragment

import android.os.Bundle
import android.view.View
import com.benben.adapter.ListBean
import com.benben.frame.base.RoutePathCommon
import com.benben.frame.base.app.BaseRequestApi
import com.benben.mvp.BaseMVPFragment
import com.benben.network.ProRequest
import com.benben.network.noHttp.core.ICallback
import com.benben.room.R
import com.benben.room.adapter.RoomOnlineAdapter
import com.benben.room.bean.OnlineListBean
import com.benben.room.databinding.FragmentWheatManagerListBinding
import com.benben.room.pop.ApplyWheatManagerPop
import com.benben.room.widget.room.RoomDataManager
import com.blankj.utilcode.util.ActivityUtils
import com.blankj.utilcode.util.ToastUtils
import com.chad.library.adapter.base.BaseQuickAdapter
import com.scwang.smartrefresh.layout.api.RefreshLayout
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener

class InviteWheatManagerListFragment(val onCancelApplyListener: ApplyWheatManagerPop.OnCancelApplyListener) :
    BaseMVPFragment<FragmentWheatManagerListBinding>() {
    private val roomOnlineAdapter by lazy {
        RoomOnlineAdapter(
            RoomDataManager.getInstance().roomDetails.userIdentity,
            null
        )
    }
    private var pageNum = 1
    override fun onLayoutId(): Int {
        return R.layout.fragment_wheat_manager_list
    }

    override fun onInitView() {
        initAdapter()
        viewList(true)
    }

    override fun onEvent() {
    }

    private fun initAdapter() {
        mBinding.rvList.adapter = roomOnlineAdapter
        roomOnlineAdapter.setOnItemChildClickListener { adapter: BaseQuickAdapter<*, *>?, view: View?, position: Int ->
            val item: OnlineListBean = roomOnlineAdapter.getItem(position)
            if (view?.id == R.id.tv_apply_wheat) {
                if(RoomDataManager.getInstance().isPKMode){
                    ToastUtils.showShort("正在PK中")
                    return@setOnItemChildClickListener
                }
                naplesSeat(item.userId)
            } else if (view?.id == R.id.iv_avatar) {
                val bundle = Bundle()
                bundle.putString("userId", item.userId)
                routeActivity(RoutePathCommon.ACTIVITY_USER_DETAILS, bundle)
            }
        }
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(object : OnRefreshLoadMoreListener {
            override fun onLoadMore(refreshLayout: RefreshLayout) {
                pageNum++
                viewList(false)
            }

            override fun onRefresh(refreshLayout: RefreshLayout) {
                pageNum = 1
                viewList(false)
            }
        })
    }

    private fun viewList(isShowLoading: Boolean) {
        val directSeedingId = RoomDataManager.getInstance().getRoomDetails().getId()
        ProRequest.get(ActivityUtils.getTopActivity())
            .addParam("directSeedingId", directSeedingId)
            .addParam("pageNum", pageNum)
            .setUrl(BaseRequestApi.URL_ROOM_ONLINE_LIST)
            .build()
            .postAsync(object : ICallback<ListBean<OnlineListBean?>?>(isShowLoading) {
                override fun onSuccess(response: ListBean<OnlineListBean?>?) {
                    response?.let {
                        var rows = response.getRows()
                        if (rows == null) {
                            rows = ArrayList()
                        }
                        if (pageNum == 1) {
                            mBinding.noData.visibility =
                                if (rows.isEmpty()) View.VISIBLE else View.GONE
                            roomOnlineAdapter.setList(rows)
                        } else {
                            roomOnlineAdapter.addData(rows)
                        }
                        if (rows.size >= 10) {
                            mBinding.refreshLayout.setEnableLoadMore(true)
                        } else {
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

    private fun naplesSeat(userId: String?) {
        val params: MutableMap<String?, Any?> = HashMap()
        val directId = RoomDataManager.getInstance().getRoomDetails().getId()
        params["directId"] = directId
        params["othUserId"] = userId
        ProRequest.get(ActivityUtils.getTopActivity())
            .setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_USER_NAPLES_SEAT))
            .addParams(params)
            .build().postAsync(object : ICallback<String?>(true) {
                override fun onSuccess(response: String?) {
                    ToastUtils.showShort("已发送邀请")
                }

                override fun onFail(errorCode: String?, errorMsg: String?) {
                }
            })
    }
}