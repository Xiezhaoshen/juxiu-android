package com.benben.room.fragment

import android.view.View
import com.benben.adapter.ListBean
import com.benben.frame.base.app.BaseRequestApi
import com.benben.mvp.BaseMVPFragment
import com.benben.network.ProRequest
import com.benben.network.noHttp.core.ICallback
import com.benben.room.R
import com.benben.room.adapter.ApplyWheatAdapter
import com.benben.room.bean.UserApplyWheatListBean
import com.benben.room.databinding.FragmentWheatManagerListBinding
import com.benben.room.pop.ApplyWheatManagerPop
import com.benben.room.widget.room.RoomDataManager
import com.blankj.utilcode.util.ActivityUtils
import com.blankj.utilcode.util.ToastUtils
import com.chad.library.adapter.base.BaseQuickAdapter
import com.scwang.smartrefresh.layout.api.RefreshLayout
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener

class ApplyWheatManagerListFragment(val onCancelApplyListener: ApplyWheatManagerPop.OnCancelApplyListener) :
    BaseMVPFragment<FragmentWheatManagerListBinding>() {
    private var pageNum = 1

    private val applyWheatAdapter by lazy { ApplyWheatAdapter() }

    override fun onLayoutId(): Int {
        return R.layout.fragment_wheat_manager_list
    }

    override fun onInitView() {
        initAdapter()
        getUserWheatList(true)
    }

    override fun onEvent() {
    }

    private fun initAdapter() {
        mBinding.rvList.setAdapter(applyWheatAdapter)
        applyWheatAdapter.setOnItemChildClickListener { adapter: BaseQuickAdapter<*, *>?, view: View?, position: Int ->
            val item: UserApplyWheatListBean = applyWheatAdapter.getItem(position)
            val mackId = item.mackId
            when (view?.id) {
                R.id.riv_header -> {
                    onCancelApplyListener.onUserCard(item.mackId)
                }

                R.id.tv_remove -> {
                    userSeatAudit(mackId, 3)
                }

                R.id.tv_apply -> {
                    if (RoomDataManager.getInstance().isPKMode) {
                        ToastUtils.showShort("正在PK中")
                        return@setOnItemChildClickListener
                    }
                    userSeatAudit(mackId, 1)
                }

                R.id.tv_refuse -> {
                    userSeatAudit(mackId, 2)
                }
            }
        }
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(object : OnRefreshLoadMoreListener {
            override fun onLoadMore(refreshLayout: RefreshLayout) {
                pageNum++
                getUserWheatList(false)
            }

            override fun onRefresh(refreshLayout: RefreshLayout) {
                pageNum = 1
                getUserWheatList(false)
            }
        })
    }

    private fun getUserWheatList(isShowLoading: Boolean) {
        val directId = RoomDataManager.getInstance().getRoomDetails().getId()
        ProRequest.get(ActivityUtils.getTopActivity())
            .addParam("directId", directId)
            .addParam("pageNum", pageNum)
            .setUrl(BaseRequestApi.URL_USER_WHEAT_LIST)
            .build()
            .postAsync(object : ICallback<ListBean<UserApplyWheatListBean>>(isShowLoading) {

                override fun onSuccess(response: ListBean<UserApplyWheatListBean>?) {
                    response?.let {
                        var rows = it.getRows()
                        if (rows == null) {
                            rows = ArrayList<UserApplyWheatListBean?>()
                        }
                        if (pageNum == 1) {
                            mBinding.noData.visibility =
                                if (rows.isEmpty()) View.VISIBLE else View.GONE
                            applyWheatAdapter.setList(rows)
                        } else {
                            applyWheatAdapter.addData(rows)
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

    /**
     * 审核上麦
     *
     * @param auditStatus 1 通过 2 拒绝
     * @param mackId
     */
    private fun userSeatAudit(mackId: String?, auditStatus: Int) {
        ProRequest.get(ActivityUtils.getTopActivity())
            .setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ROOM_APPLY_SEAT_AUDIT_USER))
            .addParam("auditStatus", auditStatus)
            .addParam("mackId", mackId)
            .build().postAsync(object : ICallback<String?>() {
                override fun onSuccess(response: String?) {
                    val msg = when (auditStatus) {
                        1 -> {
                            "已通过申请"
                        }

                        2 -> {
                            "已拒绝申请"
                        }

                        else -> {
                            "已移除申请"
                        }
                    }
                    applyWheatAdapter.remove(mackId)
                    ToastUtils.showShort(msg)
                    mBinding.noData.visibility =
                        if (applyWheatAdapter.data.isEmpty()) View.VISIBLE else View.GONE
                }

                override fun onFail(errorCode: String?, errorMsg: String?) {
                }
            })
    }
}