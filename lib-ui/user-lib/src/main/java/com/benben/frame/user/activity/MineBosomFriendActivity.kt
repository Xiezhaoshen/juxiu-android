package com.benben.frame.user.activity

import android.content.Context
import android.content.Intent
import android.util.ArrayMap
import android.view.View
import com.benben.bean.UserFriendInfoBean
import com.benben.bean.UserFriendInfoBean.FriendListDTO
import com.benben.frame.base.app.BaseRequestApi
import com.benben.frame.base.manager.AccountManger
import com.benben.frame.user.R
import com.benben.frame.user.adapter.UserFriendListAdapter
import com.benben.frame.user.databinding.ActivityBosomFriendListBinding
import com.benben.mvp.BaseMVPActivity
import com.benben.network.noHttp.core.ICallback
import com.benben.widget.EqualSpacingItemDecoration
import com.chad.library.adapter.base.BaseQuickAdapter

/**
 * 我的挚友
 */
class MineBosomFriendActivity : BaseMVPActivity<ActivityBosomFriendListBinding>() {
    private val mAdapter: UserFriendListAdapter by lazy { UserFriendListAdapter() }
    override fun onLayoutId() = R.layout.activity_bosom_friend_list
    private var userId: String? = null
    override fun onResume() {
        super.onResume()
        getBestFriendInfo()
    }

    companion object {
        fun stater(context: Context, userId: String) {
            val intent = Intent(context, MineBosomFriendActivity::class.java)
            intent.putExtra("userId", userId)
            context.startActivity(intent)
        }
    }

    override fun onInitView() {
        userId = intent.getStringExtra("userId")
        val userId = AccountManger.getInstance().userId
        mBinding.toolbar.setTitleText(
            if (userId == this.userId) {
                "我的关系"
            } else {
                "TA的关系"
            }
        )
        mBinding.toolbar.setRightShow(userId == this.userId)
        initAdapter()

    }

    private fun initAdapter() {
        mBinding.recyclerView.addItemDecoration(EqualSpacingItemDecoration(3, 16, false))
        mBinding.recyclerView.setAdapter(mAdapter)
        mAdapter.setOnItemClickListener { _: BaseQuickAdapter<*, *>?, view: View?, position: Int ->
            val item = mAdapter.getItem(position)
            val itemType = item.itemType
            if (itemType == UserFriendInfoBean.TYPE_FRIEND) {
                UserDetailsActivity.start(mBinding.root.context, item.userId, 0)
            } else if (itemType == UserFriendInfoBean.TYPE_NORMAL) {
                SelectFriendActivity.start(mBinding.root.context, 1)
            }
        }
    }

    override fun onEvent() {
        mBinding.toolbar.setOnRightClick {
            openActivity(FriendApplyActivity::class.java)
        }
    }

    private fun setFriendList(response: UserFriendInfoBean?) {
        if (response == null) {
            mAdapter.setNewInstance(ArrayList<FriendListDTO?>())
            return
        }
        var friendList = response.friendList
        if (AccountManger.getInstance().getUserInfo().userId == userId) {
            val friendNum = response.friendNum
            if (friendList == null) {
                friendList = ArrayList<FriendListDTO?>()
            }
            val size = friendList.size
            val i = friendNum - size
            if (i > 0) {
                for (j in 0..<i) {
                    val friendListDTO = FriendListDTO()
                    friendListDTO.userId = "-1"
                    friendList.add(friendListDTO)
                }
            }
            val friendListDTO = FriendListDTO()
            friendListDTO.userId = "normal"
            friendList.add(friendListDTO)
            mAdapter.setNewInstance(friendList)
        } else {
            mAdapter.setNewInstance(friendList)
        }
    }

    private fun getBestFriendInfo() {
        val params: MutableMap<String?, Any?> = ArrayMap<String?, Any?>()
        params["toUserId"] = userId
        mPresenter.addGet2<UserFriendInfoBean?>(
            BaseRequestApi.URL_BEST_FRIEND,
            params,
            object : ICallback<UserFriendInfoBean?>() {
                override fun onSuccess(response: UserFriendInfoBean?) {
                    setFriendList(response)
                }

                override fun onFail(errorCode: String?, errorMsg: String?) {
                }
            })
    }
}