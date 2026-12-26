package com.benben.room.bean


data class RoomHourDataBean(
    val directId: String,
    val directImage: String,
    val directTitle: String,
    val directUserAvatar: String,
    val directUserId: String,
    val directUserName: String,
    val hourDate: String,
    val integralNum: String,
    val rank: String
)

/**
 * 海洋游戏用户信息
 */
data class GameInfoBean(
    val oceanDewNum: Int,
    val seabedList: List<Seabed>
)

data class Seabed(
    val bl: Int,
    val id: String,
    val image: String,
    val multiple: Int,
    val name: String,
    val sort: Int,
    var userBetDewNum: Int = 0,
    var newBetBewNum: Int = 0
)

/**
 * 海洋游戏中奖名单
 */
data class GameWinListItem(
    val goodsId: String,
    val goodsImage: String,
    val goodsName: String,
    val goodsNum: Int,
    val id: String,
    val nickname: String,
    val userId: String,
    val winIntegralNum: Int,
    val winTime: String
)

/**
 * 海洋游戏状态
 */
data class GameStatusBean(
    val canBet: Int,
    val countdownTime: Int,
    val isOpen: Int,
    val seabedId: String,
    val seabedImage: String,
    val seabedName: String
)

/**
 * 海洋游戏添加露珠数量
 */
data class GameAddDewNumBean(
    var dewNum: Int,
    var isSelect: Boolean = false,
    val id: String = ""
)

/**
 * 海洋游戏下单结果
 */
data class GameBuyResultBean(
    val betRecordList: List<BetRecord>,
    val message: String,
    val remainingDewNum: Int,
    val success: Boolean
)

data class BetRecord(
    val dewNum: Int,
    val id: String,
    val seabedId: String,
    val seabedName: String
)

data class GameResultBean(
    val message_type: String? = null,
    val seabedId: String? = null,
    val secondNum: Int = 0,
    val dewdropToDiamond: Long = 0
)

/**
 * 游戏记录
 */
data class GameRecordListBean(
    val dewNum: Int,
    val isWin: Int,
    val logId: String,
    val lightSeabedImage: String,
    val lightSeabedName: String,
    var rewardGoodsList: List<RewardGoods>? = null,
    val rewardIntegralNum: Int,
    val seabedList: List<GameRecordSeabedBean>,
    val time: String
)

data class RewardGoods(
    val goodsId: String,
    val goodsImage: String,
    val goodsName: String,
    val goodsNum: Int,
    val goodsPrice: Int,
    val totalPrice: Int
)

data class GameRecordSeabedBean(
    val bl: Int,
    val dewNum: Int,
    val id: String,
    val image: String,
    val multiple: Int,
    val name: String,
    val seabedId: String,
    val seabedImage: String,
    val seabedName: String,
    val sort: Int,
    val userBetDewNum: Int
)

/**
 * 游戏探险记录
 */
data class GameRecordsBean(
    val id: String,
    val seabedId: String,
    val seabedImage: String,
    val seabedName: String,
    val time: String
)

/**
 * 同步小时榜
 */
data class SyncHourRankingPushBean(
    val chatRankingHourList: List<ChatRankingHour>,
    val liveRankingHourList: List<ChatRankingHour>,
)

data class ChatRankingHour(
    val directId: String,
    val hourDate: String,
    val integralNum: Int,
    val rank: Int
)