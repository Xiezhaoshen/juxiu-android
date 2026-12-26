package com.benben.room.widget.room.interfaces;

import com.benben.bean.RoomSeatBean;

public interface RoomWheatListener {
    /**
     * 点击用户，名片
     *
     * @param userId
     */
    void onUserCard(String userId);

    /**
     * 点击麦位，上麦
     */
    void onUserWheat(int barleyNum);

    /**
     * 点击麦位，下麦
     */
    void onUserDownWheat(String userId);

    /**
     * 点击麦位，邀请上麦
     */
    void onUserInviteWheat(RoomSeatBean item);

    /**
     * 解、封麦位
     *
     * @param wheatId
     */
    void closedSeat(String wheatId);

    /**
     * 清除礼物值
     *
     * @param userId
     */
    void clearGiftValue(String userId);

    /**
     * 切换麦位
     *
     * @param barleyNum
     */
    void switchWheat(int barleyNum);

    default void onBlindTips(String tips) {

    }
    default void onClickWheat(RoomSeatBean roomSeatBean){

    }

    default void buyWheat(int barleyNum, String id){

    }
    default void sendGift(RoomSeatBean roomSeatBean){

    }
    /**
     * 麦克风
     */
    default  void onMicClick(RoomSeatBean roomSeatBean){

    }
}
