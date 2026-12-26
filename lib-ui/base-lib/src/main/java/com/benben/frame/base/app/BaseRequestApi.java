package com.benben.frame.base.app;

import android.text.TextUtils;

import com.benben.frame.base.BuildConfig;


/**
 * @Author : Ben
 * @Time : On 2021/7/23 15:30
 * @Description : BaseRequestApi
 */
public class BaseRequestApi {
    //设置服务器地址https://app.qishibao.top
    public static final String URL_HOST = (BuildConfig.DEBUG ? BuildConfig.HOST_TEST : BuildConfig.HOST) + BuildConfig.PATH;
    public static final int PAGE_SIZE = 10;

    /**
     * 获取地址
     *
     * @param path
     * @return
     */
    public static String getUrl(String path) {
        if (path.startsWith("http")) {
            return path;
        }
        return URL_HOST + path;
    }

    /**
     * 获取地址
     *
     * @param host
     * @param path
     * @return
     */
    public static String getUrl(String host, String path) {
        return host + path;
    }

    /**
     * @param path
     * @return
     */
    public static String getImageUrl(String path) {
        if (TextUtils.isEmpty(path)) {
            return "";
        }
        if (path.startsWith("http")) {
            return path;
        }
        return URL_HOST + path;
    }

    /**
     * 默认发言光圈特效
     */
    public static final String URL_HEADER_EFFECTS = "";
    /**
     * 验证码
     */
    public static final String URL_CODE = "sms/aliSend";
    /**
     * 校验验证码
     */
    public static final String URL_CHECK = "sms/checkSend";
    /**
     * 用户注协协议
     */
    public static final String URL_AGREEMENT_REGISTER = "config/queryConfig";
    public static final String URL_PHONE_LOGIN = "user/phoneOneLogin";
    /**
     * 配置接口
     */
    public static final String URL_CONFIG = "config/config/queryByConfigGroup";

    /**
     * 注销账号类型
     */
    public static final String URL_CANCEL_TYPE = "cancel/cancel/list";


    /**
     * oss直传配置
     */
    public static final String URL_GET_OSS_INIT_PARMS = "common/getStsSignature";

    /**
     * cos直传配置
     */

    public static final String URL_GET_COS_INIT_PARMS = "common/getQcloudSign";

    /**
     * 版本更新接口
     */
    public static final String URL_VERSION = "app/version/queryLastVersion";
    public static final String URL_IS_APPLY_VERSION = "app/version/isApplyVersion";
    /**
     * 获取用户信息
     */
    public static final String HOME_USERINFO = "user/userExtend/myUserCenter";

    /**
     * 保存用户信息
     */
    public static final String SAVE_USERINFO = "individual/editInformation";
    public static final String CHECK_PUBLISH = "user/getUserNum";


    public static final String URL_MODIFY_PWD = "update-password";
    /**
     * 忘记密码
     */
    public static final String URL_FORGET_PWD = "user/forgetPwd";

    /**
     * 钱包相关接口
     */


    /**
     * 获取钱包交易流水
     */
    public static final String URL_WALLET_TRADE = "user/user-account-bill/getUserAccountBill";

    public static final String URL_CONFIG_VALUE = "config/queryConfig";


    //认证信息
    public static final String URL_REAL_CERT_INFO = "user/userRealName/queryUserCertificationRealInfo";

    //发布动态
    public static final String URL_PUBLISH_DYNAMIC = "dynamic/dynamic/save";

    //动态列表
    public static final String URL_DYNAMIC_LIST = "dynamic/dynamic/list";

    //聊天室列表
    public static final String URL_USERFANSGROUP_LIST = "fans/userFansGroup/list";
    //退出单身团
    public static final String URL_USERFANSGROUP_OUTGROUP = "fans/userFansGroup/outGroup";

    //聊天室列表
    public static final String URL_DIRECTSEEDING_CHATLIST = "live/directSeeding/chatList";
    //聊天室列表
    public static final String URL_USER_POSITIONUSERLIST = "user/positionUserList";


    //我的动态列表
    public static final String URL_MY_DYNAMIC_LIST = "individual/minePostList";
    //删除动态
    public static final String URL_DELETE_DYNAMIC = "dynamic/dynamic/remove";

    //删除评论
    public static final String URL_DELETE_DYNAMIC_COMMENT = "dynamic/dynamicComment/delComment";

    //个人信息
    public static final String URL_USER_DETAILS = "individual/individualInformation";

    //喜欢的声音标签列表
    public static final String URL_FAVORITE_TAG = "user/queryFavoriteSoundTag";

    //点赞
    public static final String URL_ADD_LIKE_DYNAMIC = "dynamic/dynamicPraise/add";

    //动态取消点赞
    public static final String URL_DELETE_LIKE_DYNAMIC = "dynamic/dynamicPraise/delete";
    //关注
    public static final String URL_ADD_ATTENTION = "user/userFollowersFans/addAttention";
    //取消关注
    public static final String URL_CANCEL_ATTENTION = "user/userFollowersFans/cancelAttention";

    //添加拉黑
    public static final String URL_ADD_BLACK = "user/userShielding/addShielding";
    //取消拉黑
    public static final String URL_CANCEL_BLACK = "user/userShielding/remShielding";
    //动态详情
    public static final String URL_DETAILS_DYNAMIC = "dynamic/dynamic/queryById";
    //发评论
    public static final String URL_SEND_COMMENT = "dynamic/dynamicComment/writeComment";
    //发评论
    public static final String URL_SEND_COMMENT_WRITEREPLYT = "dynamic/dynamicComment/writeReply";


    //一级评论列表
    public static final String URL_COMMENT_LIST = "dynamic/dynamicComment/list";
    //二级评论
    public static final String URL_DYNAMIC_COMMENT_LIST_SECOND = "dynamic/dynamicComment/queryCommentReply";

    //我-他人的粉丝列表
    public static final String URL_MY_FANS_ATTENTION = "user/userFollowersFans/fansList";

    //我-他人-关注列表
    public static final String URL_MY_ATTENTION = "user/userFollowersFans/attentionList";

    //我的好友
    public static final String URL_MY_FRIEND = "user/userFollowersFans/friendList";

    //黑名单
    public static final String URL_BLACKLIST = "user/userShielding/shieldingList";
    public static final String URL_ROOM_BLACKLIST = "user/userShielding/directShieldingList";
    //解除拉黑
    public static final String URL_REMOVE_BLACKLIST = "user/userShielding/remShielding";

    //我的访客列表
    public static final String URL_VISITOR_LIST = "user/userVisitLog/myVisitList";

    //用户搜索列表
    public static final String URL_USER_LIST = "user/userList";
    public static final String URL_USER_MESSAGE_LIST = "user/messageUserList";

    //我的通讯录好有
    public static final String URL_CONTACTS_LIST = "user/userFollowersFans/addressBookList";


    //充值配置
    public static final String URL_RECHARGE_LIST = "gold/goldType/queryGoldTypeList";

    //支付宝支付
    public static final String URL_ALIPAY = "recharge/aliPay";

    //微信支付
    public static final String URL_WX_PAY = "recharge/wxPay";

    //分页查询追心币流水记录
    public static final String URL_GOLD_LIST = "gold/goldRecord/queryPageUserGoldRecordList";

    //我的收益明细
    public static final String URL_EARNINGS_INFO = "individual/revenueInformation";

    /**
     * 支付宝微信绑定详情
     */
    public static final String URL_WALLET = "user/userAccount/myAccount";
    /**
     * 绑定微信支付宝
     */
    public static final String URL_BINDING_PAY = "user/userAccount/bindUserAccount";
    public static final String URL_WALLETBINDINGDETAILS = "user/individualCenter/bindingDetails";

    //用户绑定-替换支付宝（收益）
    public static final String URL_WITHDRAW_BINDING_ZFB = "user/userWithdraw/bindAlipay";
    //用户申请绑定-替换微信提现账号（收益）
    public static final String URL_WITHDRAW_BINDING_WX = "user/userWithdraw/bindWechat";


    //查询星钻兑换配置（收益）
    public static final String URL_GOLD_BEAN_CONFIG = "gold/goldBeanConfig/queryGoldBeanConfigList";

    //星钻流水记录列表(收益)
    public static final String URL_ACCOUNT_BILL = "user/userWithdraw/withdrawList";

    //星钻兑换追心币
    public static final String URL_EXCHANGE_GOLD = "gold/goldBeanConfig/goldBeanToGold";


    //上传相册
    public static final String URL_ADD_PHOTO = "user/userImage/add";

    //删除相册
    public static final String URL_DELETE_PHOTO = "user/userImage/removeImage";

    //相册详情
    public static final String URL_PHOTO_DETAILS = "/user/userImage/imageListBy";

    //邀请信息
    public static final String URL_INVITE_DETAILS = "individual/inviteDetails";

    //查询用户列表
    public static final String URL_INVITE_LIST = "individual/queryInvitUserList";

    //配置
    public static final String URL_CONFIG_GROUP = "config/config/queryByConfigGroup";

    //意见反馈类型
    public static final String URL_FEEDBACK_TYPE = "feedback/queryFeedbackType";
    //举报类型
    public static final String URL_REPORT_TYPE = "report/queryReportReason";

    //首页
    public static final String URL_HOME_USER_LIST = "home/homeUserList";

    //首页列表
    public static final String URL_HOME_MESSAGE_LIST = "message/Message/homeMsgList";
    //房间礼物列表
    public static final String URL_GIFT_LIST = "direct/directSeeding/directGoodsList";
    public static final String URL_LUCKY_BOX_LIST = "direct/directSeeding/directLuckyBoxList";
    //关系列表
    public static final String URL_RELATION_LIST = "user/userRelation/relationList";
    //赠送礼物
    public static final String URL_SEND_GIFT = "goods/goods/giveGift";
    //赠送幸运盒子
    public static final String URL_SEND_LUCKY_BOX = "goods/goodsLuckyBox/giveLuckyBox";

    //系统消息
    public static final String URL_SYSTEM_MESSAGE = "message/systemList";
    //未读消息数量
    public static final String URL_UNREAD_MESSAGE = "message/systemDetails";
    //一键清除
    public static final String URL_MESSAGE_READ_ALL = "message/readAll";

    //互动消息列表
    public static final String URL_INTERACTION_MESSAGE = "message/interactMessageList";

    //音视频速配
    public static final String URL_SPEED_MATCH = "home/speedDating";

    //用户注销记录-查询状态
    public static final String URL_USER_CANCEL_RECOREDS = "user/getCancelApplyStatus";

    //关闭-青少年模式
    public static final String URL_CLOSE_TEEN_MODE = "user/userExtend/closeTeenager";

    //打开青少年模式
    public static final String URL_OPEN_TEEN_MODE = "teenagers/settingsTpwd";
    //校验密码
    public static final String URL_CHECKED_TEEN_MODE = "user/userExtend/verifyTeenager";


    //用户提交录音
    public static final String URL_VOICE_ADD = "user/userExtend/setVoiceUrl";

    //首页-修改经纬度
    public static final String URL_MODIFY = "user/modifyCity";

    //热门城市
    public static final String URL_HOT_CITY = "user/hostCityList";

    //音视频通话前置判断
    public static final String URL_IS_JUST = "user/audioVideoJudgment";
    //余额兑换星币
    public static final String URL_RECHARGE_ROSE = "userAccount/recharge";
    //收益明细
    public static final String URL_USERACCOUNT_INCOMEBILL = "bill/integralBill/diamondList";
    //充值明细
    public static final String URL_USERACCOUNT_RECHARGEBILL = "userAccount/rechargeBill";
    //消费明细(星币流水业务)
    public static final String URL_USERACCOUNT_CONSUMPTIONBILL = "bill/integralBill/integralList";
    //星币流水
    public static final String URL_DIAMOND_TWO_LIST = "bill/integralBill/diamondTwoList";
    //提现明细
    public static final String URL_USERACCOUNT_WITHDRAWBILL = "userAccount/withDrawBill";
    //提现明细
    public static final String URL_USERACCOUNT_GETMYINVITEUSER = "userAccount/getMyInviteUser";
    //搜索用户列表
    public static final String URL_USER_USERLIST = "user/userList";
    //搜索用户精确
    public static final String URL_USER_SEARCHUSER = "user/searchUser";
    //获取充值菜单
    public static final String URL_RECHARGE_QUERYRECHARGEMENU = "recharge/queryRechargeMenu";
    //星钻兑换星币
    public static final String URL_USERACCOUNT_EXCHANGE = "bill/integralBill/goldExchange";
    public static final String URL_USERACCOUNT_EXCHANGE_TWO = "bill/integralBill/goldExchangeTwo";
    //房间分类
    public static final String URL_DIRECTSEEDING_TYPELIST = "live/directSeeding/otherDirectTypeList";

    //banner分类
    public static final String URL_BANNER_LIST = "banner/list";
    //用户相册
    public static final String URL_QUERY_USER_ALBUM_LIST = "user/userImage/imageListBy";
    /**
     * 获取情侣详情
     */
    public static final String URL_USER_CP_GET_CP_MESSAGE = "user/userCp/getCpMessage";
    /**
     * 解除情侣
     */
    public static final String URL_USER_CP_GIRL_RELIEVE_CP = "user/userCp/girlRelieveCp";
    /**
     * 装扮中心列表
     */
    public static final String URL_USER_KNAPSACK_QUERY_OUTFIT_CARD_BY_TYPE = "goods/goods/goodsList";
    /**
     * 装扮中心分类
     */
    public static final String URL_USER_KNAPSACK_QUERY_OUTFIT_CARD = "user/userKnapsack/queryOutfitCard";
    /**
     * 装扮价格获取
     */
    public static final String URl_USER_KNAPSACK_GET_OUTFIT_CARD_PRICE = "user/userKnapsack/getOutfitCardPrice";
    /**
     * 好友列表
     */
    public static final String URL_USER_MY_FRIEND_LIST = "user/userFollowersFans/friendList";
    /**
     * 我的装扮卡
     */
    public static final String URL_USER_KNAPSACK_MY_OUTFIT_CARD = "goods/goods/myDressCenter";
    /**
     * 取消装扮
     */
    public static final String URL_USER_KNAPSACK_CANCEL_OUTFIT_CARD = "goods/goods/unWearGoods";
    /**
     * 绑定装扮
     */
    public static final String URL_USER_KNAPSACK_BINDING_OUTFIT_CARD = "goods/goods/wearGoods";
    /**
     * 购买商品
     */
    public static final String URL_GOODS_BUY_GOODS = "goods/goods/buyGoods";
    /**
     * 购买商品赠送好友
     */
    public static final String URL_GOODS_BUY_GOODS_GIVE_GIFT = "goods/goods/buyAndSendGoods";

    //个人中心
    public static final String URL_INDIVIDUALCENTER_PERSONALCENTER = "user/userExtend/otherUserCenter";
    /**
     * 兴趣标签
     */
    public static final String URL_INTEREST_LIST = "interest/interestTags/interestList";
    /**
     * 礼物数量（收到的礼物点亮，未点亮数量）
     */
    public static final String URL_LIGHTEN_NUM = "goods/goodsDonate/getLightenNum";

    /**
     * 爵位权益
     */
    public static final String URL_NOBILITY_LEVEL = "level/levelPeerage/myPeerageBuy";
    /**
     * 财富等级
     */
    public static final String URL_WEALTH_LEVEL = "level/levelWealth/myWealthLevel";
    /**
     * 魅力等级
     */
    public static final String URL_CHARM_LEVEL = "level/levelCharm/myCharmLevel";
    /**
     * 是否有清除财富和魅力值的权限
     */
    public static final String URL_WEALTH_LEVEL_CLEAR = "user/userExtend/isClearLevel";
    //清除魅力值
    public static final String URL_WEALTH_LEVEL_CLEAR_WEALTH = "level/levelCharm/clearCharmLevel";
    //清除财富值
    public static final String URL_WEALTH_LEVEL_CLEAR_WEALTH_LEVEL = "level/levelWealth/clearWealthLevel";

    //解除绑定
    public static final String URL_USERINVITE_UNBIND = "user/userInvite/unbind";
    //绑定用户
    public static final String URL_USERINVITE_BIND = "user/userInvite/saveData";
    /**
     * 查询银行卡，微信，支付宝绑定状态
     */
    public static final String URL_QUERY_ACCOUNT = "userAccount/queryAccount";
    /**
     * 绑定银行卡
     */
    public static final String URL_BIND_BANK = "user/userAccountBank/bindBank";
    /**
     * 我收到的礼物-点亮
     */
    public static final String URL_DONATE_LIST = "goods/goodsDonate/donateLightenGoodslist";
    /**
     * 收到的礼物-未点亮
     */
    public static final String URL_DONATE_LIST_NO = "goods/goodsDonate/donateUnLightenGoodslist";
    /**
     * 冠名礼物列表
     */
    public static final String URL_NAMING_GIFT_LIST = "goods/goodsNamingLog/namingListBy";
    /**
     * 挚友关系
     */
    public static final String URL_BEST_FRIEND = "user/userExtend/bestFriendBy";
    /**
     * 挚友申请列表
     */
    public static final String URL_FRIEND_APPLY_LIST = "user/userExtend/friendApplyList";
    /**
     * 申请挚友和CP
     */
    public static final String URL_BEST_FRIEND_APPLY = "goods/goods/bestApply";
    /**
     * 拍拍关系列表
     */
    public static final String URL_PAT_LIST = "user/userExtend/patListBy";
    /**
     * 牵手关系列表
     */
    public static final String URl_HAND_LIST = "user/userExtend/handListBy";
    /**
     * 审核挚友、CP申请
     */
    public static final String URL_BEST_FRIEND_AUDIT = "goods/goods/bestAudit";
    /**
     * 帮助中心
     */
    public static final String URL_QUERY_HELP_LIST = "help/queryHelpList";
    /**
     * 获取协议
     */
    public static final String URL_GET_AGREEMENT = "config/queryConfig";
    /**
     * 是否开启青少年模式
     */
    public static final String URL_IS_TEEN = "user/userExtend/isTeenager";
    /**
     * 开启-关闭青少年模式
     */
    public static final String URL_IS_TEEN_CODE = "user/userExtend/openTeenager";
    /**
     * 个人中心——隐私设置
     */
    public static final String URL_IMPROVESET = "user/individualCenter/improveSet";
    /**
     * 获取设置
     */
    public static final String URL_IMPROVEGET = "user/individualCenter/improveGet";
    //资质列表
    public static final String URL_QUALIFICATION = "qualification/qualification/list";
    /**
     * 获取个人资料
     */
    public static final String URL_QUERY_USER_BASE_INFO_CONFIG = "userBaseInfoConfig/queryUserBaseInfoConfig";
    /**
     * 保存个人资料
     */
    public static final String URL_UPDATE_USER_BASE_INFOS = "user/userExtend/saveUserInfo";
    /**
     * 保存个人基本资料
     */
    public static final String URL_SAVE_USER_INFO = "user/userExtend/saveUserInfo";
    /**
     * 保存交友资料
     */
    public static final String URL_UPDATE_FRIEND_INFO = "userFriendInfoConfig/userFriendInfoConfig/updateUserBaseInfos";
    /**
     * 保存个人资料
     */
    public static final String URL_EDIT_USER_INFO = "user/userExtend/saveUserInfo";
    /**
     * 人脸识别
     */
    public static final String URL_FACE_RECOGNITION = "user/userCertification/faceRecognition";
    /**
     * 实名认证
     */
    public static final String URL_REAL_NAME_AUTHENTICATION = "user/userCertification/recognitionResult";
    /**
     * 客服配置
     */
    public static final String URL_CUSTOMER_SERVICE_CONFIG = "config/getCustomerServiceConfig";

    //用户相关榜单排行
    public static final String URL_RANKING_LIST = "ranking/ranking/userRankList";
    public static final String URL_ROOM_RANKING_LIST = "ranking/ranking/directRankList";
    //公会排行
    public static final String URL_RANKING_LIST_UNION = "ranking/ranking/unionRankList";
    //魅力榜
    public static final String URL_RANKING_LIST_INCOME = "user/userRankingDirect/rankingIncome";
    /**
     * ----------------------------------------视频直播START----------------------------------------------
     */

    //获取房间类型
    public static final String URL_ROOM_TYPE = "direct/directSeedingType/list";
    public static final String URL_ROOM_TYPE_BUSINESS = "direct/directSeedingType/businessTypelist";
    //创建语聊房权限校验
    public static final String URL_ROOM_RELEASE_JUDGMENT = "direct/directSeeding/releaseJudgment";

    //创建语聊房
    public static final String URL_CREATE_ROOM = "direct/directSeeding/release";

    //在线列表 聊天室观众列表
    public static final String URL_ROOM_ONLINE_LIST = "direct/directSeeding/viewsList";

    //房间内心跳（刷新在线状态，防止在线人数残留）
    public static final String URL_ROOM_HEARTBEAT = "direct/directSeeding/heartbeat";

    //获取私聊礼物列表
    public static final String URL_ROOM_GIFT_LIST = "goods/goods/giftList";

    //获得背包礼物
    public static final String URL_ROOM_GIFT_BAG = "user/userKnapsack/myGiftKnapsack";

    //礼物分类
    public static final String URL_ROOM_GIFT_TYPE = "goods/goodsTab/tabList";

    //购买礼物 - 赠送
    public static final String URL_ROOM_GIFT_BUY = "goods/goods/giveGift";
    //一键上红毯
    public static final String URL_ROOM_GIFT_START = "goods/goods/giveStarGift";

    //背包礼物 - 赠送
    public static final String URL_ROOM_GIFT_BAG_BUY = "goods/goods/giveKnapsackGift";

    //关闭直播
    public static final String URL_ROOM_CLOSE = "direct/directSeeding/dissolve";

    //退出直播
    public static final String URL_ROOM_EXIT = "direct/directSeeding/exitDirect";

    //直播贡献榜前三
    public static final String URL_ROOM_CONTRIBUTION_LIST = "bill/incomeBill/liveContribution";

    //他人名片
    public static final String URL_ROOM_CARD = "live/directSeeding/themBusiness";

    //设置管理员
    public static final String URL_ROOM_SET_MANAGER = "live/directControl/increaseControl";
    //取消管理员
    public static final String URL_ROOM_CANCEL_MANAGER = "live/directControl/outControl";
    //聊天室踢人
    public static final String URL_ROOM_KICK_OUT = "live/directSeeding/kickOutRoom";


    //聊天室禁言
    public static final String URL_ROOM_MUTE = "live/directSeeding/bannedDirect";
    //聊天室麦位列表
    public static final String URL_ROOM_SEAT_LIST = "direct/directSeeding/barleyList";

    //用户提交上麦申请
    public static final String URL_ROOM_APPLY_SEAT = "live/directSeeding/userSeat";

    //上麦申请列表
    public static final String URL_ROOM_APPLY_SEAT_LIST = "live/directSeeding/userWheatList";

    //主持人邀请用户上麦列表
    public static final String URL_ROOM_APPLY_SEAT_LIST_MANAGER = "live/directSeeding/inviteList";

    //上麦申请主持人审核
    public static final String URL_ROOM_APPLY_SEAT_AUDIT = "live/directSeeding/verseSeatAudit";

    //用户上麦申请审核
    public static final String URL_ROOM_APPLY_SEAT_AUDIT_USER = "direct/directSeeding/userSeatAudit";

    //主持人邀请用户上麦
    public static final String URL_ROOM_APPLY_SEAT_INVITE = "live/directSeeding/naplesSeat";

    //用户主动被动下麦
    public static final String URL_ROOM_DOWN_SEAT = "live/directSeeding/initiativeSeat";
    //主动取消申请
    public static final String URL_ROOM_CANCEL_SEAT = "live/directSeeding/cancelUserSeat";

    //聊天室麦位解除-封麦
    public static final String URL_ROOM_LOCK_SEAT = "live/directSeeding/closedSeat";

    //发送红包
    public static final String URL_ROOM_SEND_RED_PACKET = "direct/directRedEnvelope/sendRedPacket";

    //红包列表
    public static final String URL_ROOM_RED_PACKET_LIST = "direct/directRedEnvelope/selectList";
    //抢红包
    public static final String URL_ROOM_RED_PACKET_GET = "direct/redEnvelopeRecord/getRedPacket";
    //中奖列表
    public static final String URL_ROOM_GET_LIST = "direct/directRedEnvelope/packetDetails";
    //切换麦位
    public static final String URL_ROOM_CHANGE_SEAT = "live/directSeeding/switchSeat";

    //直播背景记录-分页列表查询
    public static final String URL_ROOM_BACKGROUND_PAGE = "direct/directBackdrop/list";

    //设置更换聊天室背景图
    public static final String URL_ROOM_BACKGROUND_SET = "direct/directBackground/setBackground";
    //设置更换聊天室背景图
    public static final String URL_USERREMARK_SYNC = "user/userFollowersFans/setDescr";
    public static final String URL_USERFRIEND_DELETEFRIEND = "user/userFriend/deleteFriend";
    //禁言列表
    public static final String URL_ROOM_DIRECT_LIST = "direct/directSeeding/bannedDirectList";
    //取消禁言
    public static final String URL_ROOM_CANCEL_BANNED = "live/directSeeding/bannedDirect";
    //抽奖次数
    public static final String URL_ROOM_GOLD_COUNT_LIST = "turnplate/turnplateGoodsLog/goldlist";
    //大转盘数据
    public static final String URL_ROOM_GET_TURNPLATE = "turnplate/turnplate/getTurnplate";
    //大转盘数据
    public static final String URL_ROOM_GET_TURNPLATE_NEW = "turnplate/turnplate/getTurnplateList";

    //抽奖
    public static final String URL_ROOM_LOTTERY = "turnplate/turnplateGoodsLog/lottery";
    //抽奖记录
    public static final String URL_ROOM_LOTTERY_RECORD_LIST = "turnplate/turnplateGoodsLog/myList";
    //获取当前用户星币数量
    public static final String URL_ROOM_GET_USER_ROSE_NUM = "user/getUserRoseNum";

    //粉丝团详情
    public static final String URL_FANS_GROUP_DETAIL = "fans/userFansGroup/detail";
    //粉丝团成员
    public static final String URL_FANS_GROUP_MEMBER = "fans/userFansGroup/list";
    //心愿单列表
    public static final String URL_ROOM_WISH_LIST = "direct/directSeeding/directGoodsWishList";
    //添加心愿单
    public static final String URL_ROOM_WISH_ADD = "direct/directSeeding/addDirectGoodsWish";
    //删除心愿单
    public static final String URL_ROOM_WISH_DELETE = "direct/directSeeding/delDirectGoodsWish";
    //管理员列表
    public static final String URL_ROOM_CONTROL_LIST = "live/directControl/controlList";
    //添加才艺
    public static final String URL_TALENT_ADD = "direct/directAccomplishment/add";
    //修改才艺
    public static final String URL_TALENT_UPDATE = "direct/directAccomplishment/editAccomplishment";
    //
    public static final String URL_GIFT_MUSIC_LIST = "music/userMusicGift/getGiftList";
    //邀请房房PK
    public static final String URL_INVITE_PK = "direct/directPkRecord/inviteDirectPK";
    //同意-拒绝房房PK
    public static final String URL_INVITE_PK_AUDIT = "direct/directPkRecord/auditRoomPK";
    //取消邀请房房PK
    public static final String URL_UN_INVITE_PK_AUDIT = "direct/directPkRecord/unInviteDirectPK";


    //PK信息
    public static final String URL_PK_INFO = "direct/directPkRecord/getDirectPkRecord";
    //取消随机匹配
    public static final String URL_UN_INVITE_RANDOM_PK = "direct/directPkRecord/unRandomInviteDirectPK";

    //更改房间类型
    public static final String URL_CHANGE_ROOM_TYPE = "live/directSeeding/updateType";
    //获取用户相亲卡数量
    public static final String URL_BLIND_DATE_CARD_NUM = "user/getUserBlindDateCardNum";
    //聊天室麦位亮灯-关灯
    public static final String URL_ROOM_LIGHT_LAMP = "live/directSeeding/closedLightUp";

    //结束拍卖
    public static final String URL_ROOM_PAI_PAI_END = "direct/directPatConfirm/stopPat";

    //是否已经存在竞拍关系信息
    public static final String URL_ROOM_PAI_PAI_EXISTS = "direct/directPatConfirm/isExistPat";
    //结束演唱
    public static final String URL_ROOM_MUSIC_END = "music/directMusic/endSing";
    //插队送礼
    public static final String URL_ROOM_JUMP_MUSIC = "music/directMusic/jumpTeam";
    //判断当前用户上麦是否需要支付星币
    public static final String URL_ROOM_WHEAT_ROSE_IS_PAY = "live/directSeeding/upWheatIsRosePay";
    //房间隐藏/专属开关配置
    public static final String URL_ROOM_HIDE_STATUS = "live/directSeeding/getHideRoomStatus";
    //是否可私聊
    public static final String URL_IS_SAY = "user/userFriend/isSay";
    //申请进入房间
    public static final String URL_APPLY_EXCLUSIVE_ROOM = "live/directSeeding/applyIntoExclusiveRoom";
    //审核进入房间申请
    public static final String URL_AUDIT_EXCLUSIVE_ROOM = "live/directSeeding/applyIntoExclusiveRoomAudit";
    public static final String AGAIN_INVITE_PK = "direct/directPkRecord/againPKAudit";
    //进入直播间 密码检验
    public static final String URL_ROOM_PASS_CHECK = "live/directSeeding/passwordVer";
    //房间标签
    public static final String URL_ROOM_TAG_LIST = "direct/directTags/list";
    public static final String URL_HOME_TAG_LIST = "direct/directTags/homeTagList";

    //修改国王名称
    public static final String URL_MODIFY_KING_NAME = "user/userExtend/setKingName";
    //语聊房常用语列表
    public static final String URL_STOCK_WORD_LIST = "direct/directStockWord/stockList";
    //删除常用语
    public static final String URL_DELETE_STOCK = "direct/directStockWord/deleteStock";
    //添加常用语
    public static final String URL_ADD_STOCK = "direct/directStockWord/addStock";
    //编辑常用语
    public static final String URL_EDIT_STOCK = "direct/directStockWord/editStock";
    //语聊房列表
    public static final String URL_CHAT_LIST = "direct/directSeeding/chatList";
    //我的语聊房列表
    public static final String URL_MY_ROOM_LIST = "direct/directSeeding/directRecordList";
    //语聊房详情
    public static final String URL_CHAT_ROOM_DETAILS = "direct/directSeeding/directDetail";
    //语聊房详情判断
    public static final String URL_CHAT_ROOM_DETAILS_JUDGMENT = "direct/directSeeding/directDetailJudgment";
    //房间结束后相关流水详情
    public static final String URL_CHAT_ROOM_DETAILS_RECORD = "direct/directSeeding/directRecordDetails";
    //房间设置
    public static final String URL_CHAT_ROOM_SETTING = "direct/directSeeding/chatRoomSettings";
    //主播管理员上麦
    public static final String URL_HOUSE_SEAT = "direct/directSeeding/houseSeat";
    //用户上麦
    public static final String URL_USER_SEAT = "direct/directSeeding/userSeat";
    //用户取消申请上麦
    public static final String URL_CANCEL_USER_SEAT = "direct/directSeeding/cancelUserSeat";
    //上麦申请列表
    public static final String URL_USER_WHEAT_LIST = "direct/directSeeding/userWheatList";
    //用户主动-被动下麦
    public static final String URL_USER_WHEAT_DOWN = "direct/directSeeding/initiativeSeat";
    //麦位解除-封麦
    public static final String URL_CLOSE_SEAT = "direct/directSeeding/closedSeat";
    //禁言-解除禁言
    public static final String URL_USER_BANNED_DIRECT = "direct/directSeeding/bannedDirect";
    //禁言时长列表
    public static final String URL_USER_BANNED_DIRECT_TIME = "direct/directBannedDuration/list";
    //开关麦克风
    public static final String URL_USER_CLOSED_MICROPHONE = "direct/directSeeding/closedIsOpen";
    //设置管理员
    public static final String URL_USE_ADMIN = "direct/directSeeding/addEmcee";
    //邀请上麦
    public static final String URL_USER_NAPLES_SEAT = "direct/directSeeding/naplesSeat";
    //踢人
    public static final String URL_KICK_OUT_USER = "direct/directSeeding/kickOutRoom";
    //礼物数量列表
    public static final String URL_GIFT_SEND_NUM_LIST = "goods/goodsSendNum/list";
    //首充礼物列表
    public static final String URL_GIFT_FIRST_LIST = "goods/goodsFirst/firstGoodsList";
    //热度卡
    public static final String URL_HEAT_CARD = "direct/directSeeding/useDirectDegreeCard";
    public static final String URL_HEAT_CARD_LIST = "direct/directSeeding/directDegreeCardList";
    //用户节目单
    public static final String URL_ORIGINAL_LIST = "user/userOriginal/originalList";
    //添加用户节目单
    public static final String URL_ORIGINAL_ADD = "user/userOriginal/addOriginal";
    //编辑用户节目单
    public static final String URL_ORIGINAL_EDIT = "user/userOriginal/editOriginal";
    //删除用户节目单
    public static final String URL_ORIGINAL_DELETE = "user/userOriginal/deleteOriginal";
    //管理员列表
    public static final String URL_ADMIN_LIST = "direct/directSeeding/emceeList";

    //播放列表
    public static final String URL_MUSIC_PLAY_LIST = "music/music/playMusicList";
    //我的音乐库
    public static final String URL_MUSIC_MY_LIST = "music/music/musicList";
    //添加播放列表
    public static final String URL_ADD_MUSIC_PLAY = "music/music/addPlayMusic";
    public static final String URL_ADD_MUSIC_PLAY_DELETE = "music/music/deletePlayMusic";
    //添加音乐库
    public static final String URL_ADD_MUSIC = "music/music/addMusic";
    public static final String URL_ADD_MUSIC_DELETE = "music/music/deleteMusic";
    //开始播放
    public static final String URL_START_PLAY = "music/music/startPlay";
    //结束播放
    public static final String URL_STOP_PLAY = "music/music/stopPlay";
    //正在播放的歌曲
    public static final String URL_DETAIL_PLAY = "music/music/playMusicDetail";
    //发送喇叭消息
    public static final String URL_SEND_TRUMPET_MSG = "direct/directSeeding/sendTrumpetMsg";
    //一键清屏
    public static final String URL_CLEAR_ALL_INGATE = "direct/directSeeding/clearAllIngate";
    //清除礼物值
    public static final String URL_CLEAR_USER_GIFT_NUM = "direct/directSeeding/clearUserGiftNum";
    //查询用户星币
    public static final String URL_USER_EXTEND_DETAIL = "user/userExtend/detail";
    //礼物福利列表
    public static final String URL_GOODS_WEAL_LIST = "goods/goodsWeal/goodsWealList";
    //重开语聊房
    public static final String URL_REOPEN_CHAT = "direct/directSeeding/reopen";
    //是否是首次登录
    public static final String URL_IS_FIRST_LOGIN = "user/userExtend/isFirstLogin";
    //心动连线列表
    public static final String URL_LIGATURE_USER_LIST = "user/userExtend/ligatureUserList";
    //ID登录
    public static final String URL_ID_LOGIN = "user/loginByShowId";
    //游戏列表
    public static final String URL_GAME_LIST = "direct/directGame/list";
    //挖矿抽取次数列表
    public static final String URL_GAME_WK_COUNT_LIST = "direct/directFinishingExtract/list";
    //挖矿剩余次数和进度
    public static final String URL_GAME_WK_MINING_DETAIL = "direct/directFinishingExtract/miningDetail";
    public static final String URL_GAME_LYH_MINING_EXTRACT_NUM = "direct/directFinishingExtract/getExtractNum";
    //挖矿
    public static final String URL_GAME_WK_MINING_LOTTERY = "direct/directFinishingGoods/miningLottery";
    //挖矿奖池
    public static final String URL_GAME_WK_JACKPOT_LIST = "direct/directFinishingGoods/miningJackpot";
    public static final String URL_GAME_LYH_JACKPOT_LIST = "direct/directFinishingGoods/lakeJackpot";
    public static final String URL_GAME_LYH_MINING_LOTTERY = "direct/directFinishingGoods/lakeLottery";
    //房间送礼记录
    public static final String URL_SEND_GIFT_RECORDS_LIST = "direct/directSeeding/directSendGiftList";
    //房间流水总览
    public static final String URL_ROOM_WATER_OVERVIEW = "direct/directSeeding/roomWater";
    //房间流水列表
    public static final String URL_ROOM_WATER_LIST = "direct/directSeeding/roomWaterList";
    //私聊状态
    public static final String URL_USER_IS_CHAT = "user/userExtend/getUserIsChat";
    //用户银行卡列表
    public static final String URL_USER_BANK_LIST = "user/userAccountBank/bankList";
    public static final String URL_USER_BANK_DELETE = "user/userAccountBank/deleteBatch";
    public static final String URL_USER_BANK_EDIT = "user/userAccountBank/editBank";
    //绑定微信
    public static final String URL_BIND_WX_OPENID = "user/userAccount/bindWxOpenId";
    //获取房间id
    public static final String URL_GET_ROOM_ID = "direct/directSeeding/getDirectShowId";
    //公会房间列表
    public static final String URL_UNION_ROOM_LIST = "union/union/unionRoomList";
    //公会房间流水
    public static final String URL_UNION_ROOM_BILL_LIST = "union/union/unionRoomBillList";
    //切换麦位
    public static final String URL_UPDATE_WHEAT = "direct/directSeeding/updateWheat";
    //清除麦位礼物值
    public static final String URL_CLEAR_ALL_GIFT_NUM = "direct/directSeeding/clearAllGiftNum";
    //表情列表
    public static final String URL_MEME_LIST = "meme/meme/list";
    //添加表情
    public static final String URL_MEME_ADD = "meme/meme/addMeme";
    //删除表情
    public static final String URL_MEME_DELETE = "meme/meme/deleteBatch";
    //指定用户的挚友状态
    public static final String URL_RELIVE_STATUS = "user/userBestFriendRelieve/relieveStatus";
    //申请解除挚友关系
    public static final String URL_RELIVE_ADD = "user/userBestFriendRelieve/addRelieve";
    //取消申请解除挚友关系
    public static final String URL_RELIVE_DELETE = "user/userBestFriendRelieve/deleteRelieve";
    //挚友赠送礼物校验
    public static final String URL_GIVE_GIFT_BEST = "goods/goods/giveBestGiftVer";
    //获取三方游戏用户CODE
    public static final String URL_GAME_CODE_GET = "direct/directSudGi/getCode";
    //房间内游戏列表
    public static final String URL_ROOM_GAME_LIST = "trigonal/trigonalGame/list";
    //开始三方游戏
    public static final String URL_START_GAME = "trigonal/trigonalGame/startGame";
    //结束三方游戏
    public static final String URL_STOP_GAME = "trigonal/trigonalGame/stopGame";
    //游戏麦位列表
    public static final String URL_GAME_WHEAT = "trigonal/trigonalGame/gameParleyList";
    //游戏内上麦
    public static final String URL_UP_GAME_WHEAT = "trigonal/trigonalGame/upGameWheat";
    //游戏内下麦
    public static final String URL_DOWN_GAME_WHEAT = "trigonal/trigonalGame/downGameWheat";
    //开游戏麦
    public static final String URL_OPEN_GAME_WHEAT = "trigonal/trigonalGame/openGameWheat";
    //关游戏麦位
    public static final String URL_SHUT_GAME_WHEAT = "trigonal/trigonalGame/shutGameWheat";
    //狼人杀购买角色
    public static final String URL_GAME_BUG_IDENTITY = "bill/integralBill/buyIdentity";
    //切换结婚房
    public static final String URL_ROOM_TO_MARRY = "direct/directSeedingType/toMarry";
    //更换房间类型
    public static final String URL_ROOM_CHANGE_TYPE = "direct/directSeedingType/updateSeedingType";
    //拍拍房，结婚房转回正常房间
    public static final String URL_ROOM_TO_REGULAR = "direct/directSeedingType/toRegular";
    //转拍拍房
    public static final String URL_ROOM_TO_PAT = "direct/directSeedingType/toPat";
    //拍拍房竞拍时长
    public static final String URL_ROOM_TO_PAT_DURATION = "direct/directPatDuration/list";
    //发起拍拍
    public static final String URL_ROOM_TO_PAT_APPLY = "direct/directPatApply/initiatePat";
    //新增关系
    public static final String URL_SAVE_RELATION = "user/userRelation/saveRelation";
    //删除关系
    public static final String URL_DELETE_RELATION = "user/userRelation/removeRelation";
    //竞拍列表
    public static final String URL_ROOM_PAT_LIST = "direct/directPatApply/patList";
    //删除竞拍
    public static final String URL_ROOM_PAT_DELETE = "direct/directPatApply/deletePat";
    //开始竞拍
    public static final String URL_ROOM_PAT_START = "direct/directPatApply/startPat";
    //结束竞拍
    public static final String URL_ROOM_PAT_STOP = "direct/directPatApply/stopPat";
    //竞拍用户列表
    public static final String URL_PAT_USER_LIST = "direct/directPatApply/patUserList";
    //拍拍详情
    public static final String URL_PAT_DETAIL = "direct/directPatApply/patDetail";
    //结束当局游戏
    public static final String URL_ROOM_GAME_OVER = "trigonal/trigonalGame/overGame";

    //积分列表
    public static final String URL_POINT_LIST = "bill/pointBill/list";
    //小猫钓鱼-钓鱼
    public static final String URL_FISHING_COINS_BET = "game/gameFishStore/coinsBet";
    //小猫钓鱼-商店列表
    public static final String URL_FISHING_SHOP_LIST = "game/gameFishStore/storeList";
    //小猫钓鱼-兑换
    public static final String URL_FISHING_EXCHANGE_GOODS = "game/gameFishStore/exchangeGoods";
    //我的小鱼数量
    public static final String URL_FISHING_NUM = "game/gameFishStore/getFishNum";
    //杀鬼子-鬼子列表
    public static final String URL_KILL_GHOST_LIST = "game/gameGuizi/list";
    //杀鬼子-抽奖
    public static final String URL_KILL_GHOST = "game/gameGuiziGoods/killJapaneseTwo";
    //杀鬼子-兑换
    public static final String URL_KILL_GHOST_EXCHANGE = "game/gameGuiziGoods/killJapanese";
    //杀鬼子-历史
    public static final String URL_KILL_GHOST_HISTORY = "game/gameGuiziRecord/list";
    //背包礼物列表
    public static final String URL_GIFT_BACKPACK = "goods/goods/myKnapsackGiftList";
    //背包礼物赠送
    public static final String URL_GIFT_BACKPACK_SEND = "goods/goods/giveKnapsackGift";
    //电台-购买麦位
    public static final String URL_USER_RADIO_BUY_WHEAT = "direct/directWheat/buyWheat";
    //电台-麦位价格
    public static final String URL_USER_RADIO_INFO = "direct/directWheat/getRadio";
    //主持人下麦
    public static final String URL_EMCEE_DOWN = "direct/directSeeding/emceeDown";
    //星球房阶段设置
    public static final String URL_START_HEART_CONNECT = "direct/directHeartRate/startHeartConnect";
    //星球房-获取直播间其他信息
    public static final String URL_QUERY_DIRECT_INFO = "direct/directHeartRate/queryDirectOtherInfo";
    //星球房-设置良缘关系
    public static final String URL_SET_HEART_RATE = "direct/directHeartRate/setHeartRate";
    //牵手失败
    public static final String URL_HEART_FAIL = "direct/directHeartRate/handFailed";
    //关系列表
    public static final String URL_RELATION_HEART_PAGE = "direct/directHeartRate/getPage";
    //设置背景图
    public static final String URL_ROOM_SET_BACKDROP = "direct/directSeeding/setBackdrop";
    //是否显示大转盘
    public static final String URL_IS_SHOW_GAME = "user/userExtend/isShowGame";
    //开始pk
    public static final String URL_START_PK = "direct/directPkRecord/startPK";
    //提前结束PK
    public static final String URL_PK_END = "direct/directPkRecord/finalPenalty";
    //提前结束PK原因
    public static final String URL_PK_END_CASE = "direct/directPkCause/list";
    //取消PK邀请
    public static final String URL_PK_CANCEL_INVITE = "direct/directPkRecord/cancelRoomPK";
    //邀请pk房间列表
    public static final String URL_PK_DIRECT_LIST = "direct/directPkRecord/pkDirectList";
    //邀请房房Pk
    public static final String URL_PK_INVITE_ROOM = "direct/directPkRecord/inviteDirectPK";
    //游戏列表
    public static final String URL_RIGHT_GAME_LIST = "trigonal/trigonalGame/rightList";
    //小猫钓鱼押注记录
    public static final String URL_GAME_FISH_BET = "game/gameFishStore/myFishBet";
    //小猫钓鱼-添加记录
    public static final String URL_GAME_FISH_ADD = "game/gameFishStore/addFishBet";
    //小猫钓鱼-修改押注
    public static final String URL_GAME_FISH_UPDATE = "game/gameFishStore/updateFishBet";
    //杀鬼子-查询鬼子血量
    public static final String URL_GAME_GHOST_BLOOD = "game/gameGuiziGoods/getNum";
    //装扮中心
    public static final String URL_DRESS_HOME = "goods/goods/goodsHome";
    //查询用户权限
    public static final String URL_USER_POWER = "user/userPower/userPower";
    //编辑权限
    public static final String URL_EDIT_POWER = "user/userPower/editPower";
    //用户签约
    public static final String URL_SBY_USER_SIGN = "sby/userSign";
    //用户签约-查询
    public static final String URL_SBY_USER_SIGN_QUERY = "sby/getSbyMessage";
    //用户签约-人脸识别
    public static final String URL_SBY_USER_SIGN_FACE = "sby/faceRecognition";
    //用户签约-人脸识别结果
    public static final String URL_SBY_USER_SIGN_FACE_RESULLT = "sby/recognitionResult";
    //在线歌单
    public static final String URL_USER_SONG_LIST_ONLINE = "direct/directOriginal/originalList";
    //点歌
    public static final String URL_USER_SONG_CHOICE = "direct/directOriginal/clickOriginal";
    //点歌历史
    public static final String URL_USER_SONG_RECORD_LIST = "direct/directOriginal/originalPlayList";
    //结束演唱
    public static final String URL_USER_SONG_MARK_SOLD = "direct/directOriginal/stopSing";
    //开始演唱
    public static final String URL_USER_SONG_START_SING = "direct/directOriginal/startSing";
    //更新歌单名称
    public static final String URL_USER_SONG_UPDATE = "direct/directOriginal/editOriginal";
    //删除歌单
    public static final String URL_USER_SONG_DELETE = "direct/directOriginal/deleteOriginal";
    /**
     * 加价
     */
    public static final String URL_USER_SONG_ADD_PRICE = "direct/directOriginal/raisePrice";
    //添加歌单
    public static final String URL_USER_SONG_ADD = "direct/directOriginal/addOriginal";
    /**
     * 已结束歌单
     */
    public static final String URL_USER_SONG_LIST_END = "direct/directOriginal/finalOriginalList";
    /**
     * 开播记录
     */
    public static final String URL_ROOM_BROADCAST_RECORD = "direct/directSeeding/broadcastRecord";
    /**
     * 聊天室摄像头开启-关闭
     */
    public static final String URL_ROOM_CLOSED_CAMERA = "direct/directSeeding/closedCamera";
    /**
     * 转双人房
     */
    public static final String URL_TO_DET = "direct/directSeedingType/toDuet";
    /**
     * 转KTV房
     */
    public static final String URL_TO_KTV = "direct/directSeedingType/toKtv";
    /**
     * 小时榜
     */
    public static final String URL_HOUR_RANK = "ranking/rankingHour/epicycleRankList";
    /**
     * 上轮小时榜
     */
    public static final String URL_HOUR_RANK_LAST = "ranking/rankingHour/lastEpicycleRankList";
    /**
     * 推广详情
     */
    public static final String URL_PROMOTE_DETAIL = "user/userInvite/myInviteDetail";
    /**
     * 推广人数统计
     */
    public static final String URL_INVITE_USER_LIST = "user/userInvite/inviteUserList";
    /**
     * 推广收入统计
     */
    public static final String URL_INVITE_INCOME_LIST = "user/userInvite/inviteIncomeList";
    /**
     * 海洋游戏用户信息
     */
    public static final String URL_GAME_USER_INFO = "game/gameSeabed/getGameConfig";
    /**
     * 海洋游戏中奖公告列表
     */
    public static final String URL_GAME_WIN_LIST = "game/gameSeabed/winAnnouncement";
    /**
     * 海洋游戏状态
     */
    public static final String URL_GAME_STATUS = "game/gameSeabed/gameStatus";
    /**
     * 海洋游戏 下单
     */
    public static final String URL_GAME_BUY = "game/gameSeabed/batchBet";
    /**
     * 赠送礼物获取露珠
     */
    public static final String URL_GAME_RECEIVE_DEW = "game/gameSeabed/receiveDew";
    /**
     * 获取探险礼物信息
     */
    public static final String URL_GAME_GIFT_INFO = "game/gameSeabed/getGoods";
    /**
     * 获取消费记录列表
     */
    public static final String URL_GAME_CONSUME_RECORD = "game/gameSeabed/consumeRecord";
    /**
     * 探险记录列表
     */
    public static final String URL_GAME_ADVENTURE_RECORD = "game/gameSeabed/exploreRecord";
    /**
     * 强制退出公会
     */
    public static final String URL_OUT_FAMILY_FORCE = "union/unionUserExit/outUnionForce";
    /**
     * 查询上一个房间信息
     */
    public static final String URL_GET_LAST_DIRECT = "direct/directSeeding/getLastDirect";
    /**
     * 查询推广人数统计
     */
    public static final String URL_INVITE_USER_COUNT = "user/userInvite/inviteUserList";
    /**
     * 删除录制的声音
     */
    public static final String URL_DELETE_VOICE = "user/userExtend/removeVoiceUrl";
}
