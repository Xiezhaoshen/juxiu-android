package com.benben.room.bean;

import com.google.gson.annotations.SerializedName;



public class ClubListBean {


    /**
     * avatar
     */
    @SerializedName("avatar")
    private String avatar;
    /**
     * charmNum
     */
    @SerializedName("charmNum")
    private String charmNum;
    /**
     * groupId
     */
    @SerializedName("groupId")
    private String groupId;
    /**
     * groupName
     */
    @SerializedName("groupName")
    private String groupName;
    /**
     * joined
     */
    @SerializedName("joined")
    private Boolean joined;
    /**
     * memberCount
     */
    @SerializedName("memberCount")
    private String memberCount;

    public String getAvatar() {
        return avatar == null ? "" : avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar == null ? "" : avatar;
    }

    public String getCharmNum() {
        return charmNum == null ? "" : charmNum;
    }

    public void setCharmNum(String charmNum) {
        this.charmNum = charmNum == null ? "" : charmNum;
    }

    public String getGroupId() {
        return groupId == null ? "" : groupId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId == null ? "" : groupId;
    }

    public String getGroupName() {
        return groupName == null ? "" : groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName == null ? "" : groupName;
    }

    public Boolean getJoined() {
        return joined;
    }

    public void setJoined(Boolean joined) {
        this.joined = joined;
    }

    public String getMemberCount() {
        return memberCount == null ? "" : memberCount;
    }

    public void setMemberCount(String memberCount) {
        this.memberCount = memberCount == null ? "" : memberCount;
    }
}
