package com.benben.room.inter;

import android.widget.PopupWindow;

import com.benben.bean.RoomSeatBean;
import com.benben.bean.UserDetailsBean;
import com.benben.room.bean.RedPacketListBean;
import com.benben.room.bean.RoomStockListBean;
import com.lxj.xpopup.core.BasePopupView;

import java.util.List;

public interface LiveRoomListener {
    /**
     * 关闭语聊房
     *
     * @param directSeedingId
     */
    default void closeRoom(String directSeedingId) {

    }

    /**
     * 退出直播间
     *
     * @param directSeedingId
     */
    default void exitRoom(String directSeedingId) {

    }

    /**
     * 消息输入框
     *
     * @param type 1：表情，0：输入框,3@用户
     */
    default void showSendTalk(int type) {
        showSendTalk(type, null, null);
    }

    default void showSendTalk(int type, String nickName, String userId) {

    }

    /**
     * 更多设置弹窗
     */
    default void showMoreSettingPop() {
    }

    /**
     * 转盘
     */
    default void onGetLotteryCount() {
    }

    /**
     * 房间弹窗输入
     *
     * @param type  1:房间介绍，2：房间公告,3:房间密码
     * @param input
     */
    default void onInput(BasePopupView popupWindow, int type, String input) {
    }

    /**
     * 发送红包
     *
     * @param popupWindow
     * @param amount
     * @param peopleNum
     * @param type
     * @param command
     * @param countdown
     * @param exclusiveUserId
     */
    default void onSendRedPacket(PopupWindow popupWindow, String amount, String peopleNum, String type, String command, String countdown, String exclusiveUserId) {

    }

    /**
     * 消息列表弹窗
     */
    default void showMessagePop() {

    }

    /**
     * 用户申请上麦
     */
    default void onSubmitWheat(int barleyNum) {

    }


    default void onDownWheat(String userId) {
        onDownWheat(userId, 0);
    }

    /**
     * 下麦旁听
     *
     * @param userId
     * @param type   0：普通下麦，1：被动下麦
     */
    default void onDownWheat(String userId, int type) {

    }

    /**
     * 获取红包结果
     *
     * @param redPackageId
     */
    default void getRedPackageResult(String redPackageId) {
    }

    /**
     * 抢红包
     *
     * @param popupWindow
     * @param item
     */
    default void getRedPacked(BasePopupView popupWindow, RedPacketListBean item) {
    }

    /**
     * 获取红包列表
     */
    default void getRedPackedList() {
    }

    /**
     * 编辑，删除常用语
     *
     * @param type 0编辑，1删除
     * @param data
     */
    default void editShort(int type, RoomStockListBean data) {

    }

    /**
     * 添加常用语
     *
     * @param text
     */
    default void addShort(String text) {

    }

    /**
     * 获取用户名片
     */
    default void getUserInfo(String userId) {

    }

    /**
     * 取消上麦申请
     */
    default void onCancelApplyWheat() {
    }

    /**
     * 审核上麦
     *
     * @param mackId
     * @param auditStatus
     */
    default void onApplyWheat(String mackId, int auditStatus) {
    }

    /**
     * 显示消息大图
     *
     * @param imgUrl
     */
    default void showMessageImage(String imgUrl) {

    }

    default void onMicroPhone() {

    }

    default void onGameMicroPhone(boolean isOpen, String barleyNum) {

    }

    /**
     * 礼物列表
     */
    default void onGiftInfo(UserDetailsBean userId) {
    }

    default void onGiftInfo(List<RoomSeatBean> roomSeatBean, String i) {
    }

    /**
     * 解、封麦位
     *
     * @param wheatId
     */
    default void closedSeat(String wheatId) {

    }

    default void getPlayMusicList() {

    }

    /**
     * 清除礼物值
     *
     * @param userId
     */
    default void cleatGiftValue(String userId) {
    }

    /**
     * 切换麦位
     */
    default void switchWheat(int barleyNum) {

    }

    /**
     * 一键清除魅力值
     */
    default void clearCharmValue() {
    }

    default void startGame(String userId, String gameId) {

    }

    default void stopGame() {

    }

    default void loadGameWheat() {

    }

    /**
     * 游戏麦位
     */
    default void getRoomSeatData() {

    }

    /**
     * 游戏内上麦
     */
    default void upGameWheat(String barleyNum) {
    }

    /**
     * 游戏内下麦
     */
    default void downGameWheat(String barleyNum, String userId) {

    }

    default void buyGameRole(String payload) {

    }

    default void onBlindTips(String config) {
    }

    /**
     * 拍拍房，相亲房转回正常房间
     * roomType:99：相亲房，100：拍拍房
     */
    default void toRegular(int roomType) {
    }

    default void stopPat() {

    }

    default void getPatDetails() {

    }

    default void endGame() {

    }

    default void buyWheat(int barleyNum, String wheatId) {

    }

    default void onPlanetClicked(String opType, String status) {

    }

    default void openSetRelation() {

    }

    default void queryPlantInfo() {

    }

    default void handFailed() {

    }

    default void getPkInfo() {

    }

    default void auditRoomPK(String directId, int status) {

    }

    default void cancelInvite(String inviteDirectId) {

    }

    default void getGameList() {

    }

    default void showSongPop() {
    }

    default void openCamera(String wheatId) {

    }

    default void flowUser(String userId) {

    }
}
