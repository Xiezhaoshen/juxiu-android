package com.benben.room.inter;

import com.benben.bean.RoomSeatBean;
import com.benben.room.bean.CustomChatMsgBean;
import com.benben.room.bean.IntoRoomBean;
import com.benben.room.bean.InviteUpWheatBean;
import com.benben.room.bean.RoomDetailsBean;
import com.benben.room.bean.RoomFriendApplyBean;
import com.benben.room.bean.RoomOnlineBean;
import com.benben.room.bean.UpWheatBean;
import com.benben.room.widget.room.danmu.DMBean;

import java.util.List;

public interface HandleCustomMsgListener {
    /**
     * 上麦
     */
    void upWheat(UpWheatBean upWheatBean);

    /**
     * 下麦
     *
     * @param upWheatBean
     */
    void downWheat(UpWheatBean upWheatBean);

    /**
     * 拒绝邀请
     */
    void refuseWheat(String userId, String userName);

    /**
     * 更新申请人数
     *
     * @param count
     */
    void applyWheatCount(String count);

    /**
     * 房间已结束
     */
    void closeRoom();

    /**
     * 禁言
     *
     * @param type
     * @param userId
     * @param userName
     */
    void estoppel(int type, String userId, String userName);

    /**
     * 开关麦克风
     */
    void microphone(int type, String userId, String position, String wheatId);

    /**
     * 赠送礼物svga动画
     *
     * @param url
     * @param md5
     */
    void sendGiftSvgaUrl(String url, String md5);

    /**
     * 解，封麦位
     */
    void closedWheat(int type, String id);

    /**
     * 踢出房间
     */
    void kickOutRoom(UpWheatBean kickOutRoom);

    /**
     * 邀请上麦
     */
    void inviteUpWheat(InviteUpWheatBean inviteUpWheatBean);

    /**
     * 房间人数变化
     *
     * @param roomOnlineBean
     */
    void roomOnline(RoomOnlineBean roomOnlineBean);

    /**
     * 更新心愿单数量
     *
     * @param finishWishNum
     * @param wishNum
     */

    void changeWishNum(String finishWishNum, String wishNum);

    /**
     * 设置管理员
     *
     * @param userId
     * @param isAdmin
     */
    void presideOver(String userId, String isAdmin);

    /**
     * 小喇叭消息
     *
     */
    void trumpetMsg(DMBean danmuBean);

    /**
     * 一键清屏
     */
    void clearMessage();

    void syncWheatInfo(List<RoomSeatBean> wheatList);

    void syncOnlineUser(List<RoomDetailsBean.UserDirectVOListDTO> userDirectVOList);

    void intoRoom(IntoRoomBean intoRoomBean);

    void illEgalMsg(String msg,String userId);
    //限制公屏发言
    void screenEstoppel(int status, String userId, String userName);
    /**
     * 房间内大礼物横幅
     */
    void roomBigGiftBanner(DMBean dmBean);

    /**
     * 游戏横幅（GAME_SEABED），挂 game_view 固定槽
     */
    void roomGameBanner(DMBean dmBean);

    void bestApply(RoomFriendApplyBean friendApplyBean);


}
