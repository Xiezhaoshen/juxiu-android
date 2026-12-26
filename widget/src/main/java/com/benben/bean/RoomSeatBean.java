package com.benben.bean;

import com.blankj.utilcode.util.ObjectUtils;
import com.chad.library.adapter.base.entity.MultiItemEntity;

import java.io.Serializable;
import java.util.LinkedList;

public class RoomSeatBean implements Serializable, MultiItemEntity {

    private String avatar;
    private int barleyNum = -1;
    private String giftNum = "0";
    private String giftNumStr = "0";
    private String id = "0L";
    private int isBanned;
    private int isOpen;
    private int isSeal;
    private String nickname;
    private int sex;
    private String userId;
    private int userIdentity;
    private boolean isSelect;
    private String avatarFrameImage;
    private String avatarFrameEffects;
    private String speakStopImage;
    private String speakStopEffects;
    private boolean isShowAvatarAperture;
    private StartPatBean.PatDetailDTO patDetails;
    private RoomFriendStatusBean roomFriendStatusBean;
    private LinkedList<String> wheatGifs = new LinkedList<>();
    private String boundUserId;
    private String boundUserName;
    private String boundExpireTime;
    private boolean isInvitePk;
    /** 默认开：barley 常缺 isCamera，Gson 对 int 缺省为 0 会被观众误判关摄像 */
    private int isCamera = 1;
    private String directId;
    private int teamSign = -1;//0红队，1蓝队

    public String getDirectId() {
        return directId;
    }

    public void setDirectId(String directId) {
        this.directId = directId;
    }

    public int getIsCamera() {
        return isCamera;
    }

    public void setIsCamera(int isCamera) {
        this.isCamera = isCamera;
    }

    public boolean isInvitePk() {
        return isInvitePk;
    }

    public void setInvitePk(boolean invitePk) {
        isInvitePk = invitePk;
    }

    public int getTeamSign() {
        return teamSign;
    }

    public void setTeamSign(int teamSign) {
        this.teamSign = teamSign;
    }

    public String getBoundUserId() {
        return boundUserId;
    }

    public void setBoundUserId(String boundUserId) {
        this.boundUserId = boundUserId;
    }

    public String getBoundUserName() {
        return boundUserName;
    }

    public void setBoundUserName(String boundUserName) {
        this.boundUserName = boundUserName;
    }

    public String getBoundExpireTime() {
        return boundExpireTime;
    }

    public void setBoundExpireTime(String boundExpireTime) {
        this.boundExpireTime = boundExpireTime;
    }

    public StartPatBean.PatDetailDTO getPatDetails() {
        return patDetails;
    }

    public void setPatDetails(StartPatBean.PatDetailDTO patDetails) {
        this.patDetails = patDetails;
    }

    public RoomFriendStatusBean getRoomFriendStatusBean() {
        return roomFriendStatusBean;
    }

    public void setRoomFriendStatusBean(RoomFriendStatusBean roomFriendStatusBean) {
        this.roomFriendStatusBean = roomFriendStatusBean;
    }

    public LinkedList<String> getWheatGifs() {
        return wheatGifs;
    }

    public void setWheatGifs(LinkedList<String> wheatGifs) {
        this.wheatGifs = wheatGifs;
    }

    public void addWheatGif(String gif) {
        wheatGifs.add(gif);
    }

    public String getWheatGif() {
        return wheatGifs.poll();
    }

    public boolean isShowAvatarAperture() {
        return ObjectUtils.isNotEmpty(userId) && isShowAvatarAperture;
    }

    public void setShowAvatarAperture(boolean showAvatarAperture) {
        isShowAvatarAperture = showAvatarAperture;
    }

    public String getSpeakStopEffects() {
        return speakStopEffects;
    }

    public void setSpeakStopEffects(String speakStopEffects) {
        this.speakStopEffects = speakStopEffects;
    }

    public String getAvatarFrameEffects() {
        return avatarFrameEffects;
    }

    public void setAvatarFrameEffects(String avatarFrameEffects) {
        this.avatarFrameEffects = avatarFrameEffects;
    }

    public String getAvatarFrameImage() {
        return avatarFrameImage;
    }

    public void setAvatarFrameImage(String avatarFrameImage) {
        this.avatarFrameImage = avatarFrameImage;
    }

    public String getSpeakStopImage() {
        return speakStopImage;
    }

    public void setSpeakStopImage(String speakStopImage) {
        this.speakStopImage = speakStopImage;
    }

    public boolean isSelect() {
        return isSelect;
    }

    public void setSelect(boolean select) {
        isSelect = select;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public int getBarleyNum() {
        return barleyNum;
    }

    public void setBarleyNum(int barleyNum) {
        this.barleyNum = barleyNum;
    }

    public String getGiftNum() {
        return ObjectUtils.isEmpty(giftNum) ? "0" : giftNum;
    }

    public void setGiftNum(String giftNum) {
        this.giftNum = giftNum;
    }

    public String getGiftNumStr() {
        return giftNumStr;
    }

    public void setGiftNumStr(String giftNumStr) {
        this.giftNumStr = giftNumStr;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getIsBanned() {
        return isBanned;
    }

    public void setIsBanned(int isBanned) {
        this.isBanned = isBanned;
    }

    public int getIsOpen() {
        return isOpen;
    }

    public void setIsOpen(int isOpen) {
        this.isOpen = isOpen;
    }

    public int getIsSeal() {
        return isSeal;
    }

    public void setIsSeal(int isSeal) {
        this.isSeal = isSeal;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public int getSex() {
        return sex;
    }

    public void setSex(int sex) {
        this.sex = sex;
    }

    public String getUserId() {
        return ObjectUtils.isEmpty(userId) ? "" : userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public int getUserIdentity() {
        return userIdentity;
    }

    public void setUserIdentity(int userIdentity) {
        this.userIdentity = userIdentity;
    }

    @Override
    public int getItemType() {
        if ("-2".equals(id)) {
            return 2;
        }
        return 1;
    }
}
