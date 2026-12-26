package com.example.family_lib;


import com.benben.frame.base.app.BaseRequestApi;

/**
 * @Author : Ben
 * @Time : On 2021/7/22 13:51
 * @Description : 用户模块接口配置
 */
public class FamilyRequestApi extends BaseRequestApi {

    /*加入公会*/
    public static final String URL_FAMILY_ADD                 = "union/unionUser/joinUnionApply";
    /*公会列表*/
    public static final String URL_FAMILY_LIST                = "union/union/unionList";
    /*创建公会*/
    public static final String URL_FAMILY_CREATE              = "union/union/add";
    /*公会信息*/
    public static final String URL_FAMILY_INFO                = "union/union/detail";
    /*我的公会审核进度*/
    public static final String URL_FAMILY_INFO_PROGRESS       = "union/union/applyDetail";
    /*申请数量*/
    public static final String URL_FAMILY_APPLY_COUNT          = "union/unionUser/applyCount";

    /*退出公会*/
    public static final String URL_FAMILY_OUT                 = "union/unionUserExit/outUnionApply";
    /*转让公会*/
    public static final String URL_FAMILY_TRANSFER            = "union/union/transferUnion";
    /*更新公会简介*/
    public static final String URL_FAMILY_INFO_UPDATE         = "union/union/setIntro";
    /*搜索公会成员列表*/
    public static final String URL_FAMILY_USER_LIST           = "union/union/unionUserList";
    /*聊天室列表*/
    public static final String URL_FAMILY_LIVE_LIST           = "live/directSeeding/chatList";
    /*同意-拒绝入会*/
    public static final String URL_FAMILY_INFO_APPROVE        = "union/unionUser/unionHandle";
    /*同意-拒绝退出公会*/
    public static final String URL_FAMILY_INFO_EXIT           = "union/unionUserExit/unionExitHandle";
    //邀请加入公会
    public static final String URL_FAMILY_INVITE_MEMBER        = "union/unionUser/inviteJoinUnion";
    //  同意-拒绝邀请加入公会
    public static final String URL_FAMILY_INVITE_MEMBER_HANDLE = "union/unionUser/joinUnionInvite";


    //公会收入记录
    public static final String URL_GUILD_INCOME_RECORD = "union/union/unionRecordList";

    //创建聊天室
    public static final String URL_CREATE_ROOM                = "live/directSeeding/release";
    //获取房间ID
    public static final String URL_ROOM_ID                    = "live/directSeeding/getShowId";
    //聊天室详情
    public static final String URL_ROOM_DETAILS               = "live/directSeeding/detail";
    //聊天室开播
    public static final String URL_ROOM_DETAILS_OPEN          = "live/directSeeding/openDirect";
    //删除聊天室
    public static final String URL_ROOM_DETAILS_DEL           = "live/directSeeding/deleteSedding";
    //公会主播成员
    public static final String URL_UNION_UNIONANCHORLIST      = "union/unionUser/unionUserList";
    //公会主播成员
    public static final String URL_UNION_UNIONINCOMELIST      = "union/union/unionIncomeList";
    //公会主播成员
    public static final String URL_UNION_PLACELOGLIST         = "union/union/placeLogList";
    /*公会申请消息*/
    public static final String URL_FAMILYJOINUSERLIST_APPROVE = "union/unionUser/joinUserList";
    /*退出公会申请列表*/
    public static final String URL_FAMILYJOINUSERLIST_EXIT    = "union/unionUserExit/outUserList";
    /*发星币*/
    public static final String URL_FAMILY_GIVE_COIN           = "union/union/giveCoin";
    /*剔除成员*/
    public static final String URL_FAMILY_USER_REMOVE         = "union/unionUser/deleteUnionUser";
    /*转让公会*/
    public static final String URL_FAMILY_USER_TRANSFER       = "union/union/transferUnion";
    /*是否允许加入公会*/
    public static final String URL_FAMILY_JOIN_SET            = "union/union/setIsJoin";
    /*设置管理员*/
    public static final String URL_FAMILY_SET_MANAGER          = "union/unionUser/setManager";
    /*取消管理员*/
    public static final String URL_FAMILY_CANCEL_MANAGER        = "union/unionUser/cancelManager";
    /*管理员列表*/
    public static final String URL_FAMILY_MANAGER_LIST          = "union/unionUser/unionManagerList";

}
