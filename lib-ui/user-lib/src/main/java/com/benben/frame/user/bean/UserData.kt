package com.benben.frame.user.bean

import com.chad.library.adapter.base.entity.MultiItemEntity

/**
 * 房间记录
 */
data class RoomRecordsBean(
    val dayDate: String,
    val recordList: List<Record>
)

/**
 * 房间流水记录
 */
data class Record(
    var airTime: String = "",
    var dayDate: String,
    var directId: String = "",
    var duration: String = "0",
    var durationStr: String = "",
    var gold: String = "0",
    var newFans: String = "0",
    var onlineNumber: String = "",
    var sowingTime: String = "",
    var type: Int
) : MultiItemEntity {
    override val itemType: Int
        get() = type
}

/**
 * 邀请详情
 */
data class InviteDetailsBean(
    val age: String,
    val avatar: String,
    val birthday: String,
    val diamondNum: String,
    val integralNum: String,
    val cid: String,
    val createBy: String,
    val createTime: String,
    val dayInviteMoney: String,
    val dayInviteNum: String,
    val delFlag: String,
    val id: String,
    val inviteCode: String,
    val inviteMoney: String,
    val inviteNum: String,
    val isFirstSex: String,
    val isOnline: String,
    val isPretty: String,
    val isShutChat: String,
    val isShutLive: String,
    val isShutScreen: String,
    val isShutWheat: String,
    val mobile: String,
    val mobileEncrypt: String,
    val nickname: String,
    val password: String,
    val registerClient: String,
    val salt: String,
    val sex: String,
    val showId: String,
    val shutChatTime: String,
    val shutLiveTime: String,
    val shutScreenTime: String,
    val shutTime: String,
    val shutType: String,
    val shutWheatTime: String,
    val signature: String,
    val updateBy: String,
    val updateTime: String
)

data class InviteRecordsListBean(
    val id: String,
    var userId: String = "",
    var userName: String = "",
    var userMobile: String = "",
    var userAvatar: String = "",
    var userMoney: String? = null,
    var userShowId: String = "",
    var createTime: String = ""
)

data class InviteRecordsIncomeBean(
    val createTime: String,
    val delFlag: Int,
    val directId: String,
    val giftId: String,
    val giftName: String,
    val giftNum: Int,
    val id: String,
    val inOut: Int,
    val integralNum: Int,
    val integralNumStr: String,
    val luckyBoxId: String,
    val luckyBoxName: String,
    val luckyBoxNum: Int,
    val message: String,
    val mobileEncrypt: String,
    val pkId: String,
    val resourceId: String,
    val showId: String,
    val type: Int,
    val unionId: String,
    val updateTime: String,
    val userAvatar: String,
    val userId: String,
    val userMobile: String,
    val userName: String,
    val userShowId: String,
    val userMobileEncrypt: String
)

data class InviteUserListBean(
    val createTime: String,
    val dayInviteMoney: Int,
    val id: String,
    val inviteMoney: Int,
    val inviteUserId: String,
    val userAvatar: String,
    val userId: String,
    val userName: String,
    val userShowId: String,
    val userMobileEncrypt: String
)