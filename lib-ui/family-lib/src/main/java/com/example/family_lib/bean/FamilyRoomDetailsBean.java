package com.example.family_lib.bean;

import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class FamilyRoomDetailsBean implements MultiItemEntity {

    @SerializedName("budgetList")
    private List<BudgetListDTO> budgetList;
    @SerializedName("createDate")
    private String createDate;
    private BudgetListDTO budgetListDTO;

    @Override
    public int getItemType() {
        return budgetListDTO == null ? 0 : 1;
    }

    public BudgetListDTO getBudgetListDTO() {
        return budgetListDTO;
    }

    public void setBudgetListDTO(BudgetListDTO budgetListDTO) {
        this.budgetListDTO = budgetListDTO;
    }

    public List<BudgetListDTO> getBudgetList() {
        return budgetList;
    }

    public void setBudgetList(List<BudgetListDTO> budgetList) {
        this.budgetList = budgetList;
    }

    public String getCreateDate() {
        return createDate;
    }

    public void setCreateDate(String createDate) {
        this.createDate = createDate;
    }

    public static class BudgetListDTO {
        @SerializedName("id")
        private String id;
        @SerializedName("integralNumStr")
        private String integralNumStr;
        @SerializedName("userId")
        private String userId;
        @SerializedName("inOut")
        private int inOut;
        @SerializedName("type")
        private int type;
        @SerializedName("resourceId")
        private String resourceId;
        @SerializedName("integralNum")
        private int integralNum;
        @SerializedName("message")
        private String message;
        @SerializedName("showId")
        private String showId;
        @SerializedName("directId")
        private String directId;
        @SerializedName("giftId")
        private String giftId;
        @SerializedName("luckyBoxId")
        private String luckyBoxId;
        @SerializedName("luckyBoxName")
        private String luckyBoxName;
        @SerializedName("luckyBoxNum")
        private int luckyBoxNum;
        @SerializedName("giftNum")
        private int giftNum;
        @SerializedName("giftName")
        private String giftName;
        @SerializedName("pkId")
        private String pkId;
        @SerializedName("createDate")
        private String createDate;
        @SerializedName("createTime")
        private String createTime;
        @SerializedName("unionId")
        private String unionId;
        @SerializedName("updateTime")
        private String updateTime;
        @SerializedName("delFlag")
        private int delFlag;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getIntegralNumStr() {
            return integralNumStr;
        }

        public void setIntegralNumStr(String integralNumStr) {
            this.integralNumStr = integralNumStr;
        }

        public String getUserId() {
            return userId;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }

        public int getInOut() {
            return inOut;
        }

        public void setInOut(int inOut) {
            this.inOut = inOut;
        }

        public int getType() {
            return type;
        }

        public void setType(int type) {
            this.type = type;
        }

        public String getResourceId() {
            return resourceId;
        }

        public void setResourceId(String resourceId) {
            this.resourceId = resourceId;
        }

        public int getIntegralNum() {
            return integralNum;
        }

        public void setIntegralNum(int integralNum) {
            this.integralNum = integralNum;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }

        public String getShowId() {
            return showId;
        }

        public void setShowId(String showId) {
            this.showId = showId;
        }

        public String getDirectId() {
            return directId;
        }

        public void setDirectId(String directId) {
            this.directId = directId;
        }

        public String getGiftId() {
            return giftId;
        }

        public void setGiftId(String giftId) {
            this.giftId = giftId;
        }

        public String getLuckyBoxId() {
            return luckyBoxId;
        }

        public void setLuckyBoxId(String luckyBoxId) {
            this.luckyBoxId = luckyBoxId;
        }

        public String getLuckyBoxName() {
            return luckyBoxName;
        }

        public void setLuckyBoxName(String luckyBoxName) {
            this.luckyBoxName = luckyBoxName;
        }

        public int getLuckyBoxNum() {
            return luckyBoxNum;
        }

        public void setLuckyBoxNum(int luckyBoxNum) {
            this.luckyBoxNum = luckyBoxNum;
        }

        public int getGiftNum() {
            return giftNum;
        }

        public void setGiftNum(int giftNum) {
            this.giftNum = giftNum;
        }

        public String getGiftName() {
            return giftName;
        }

        public void setGiftName(String giftName) {
            this.giftName = giftName;
        }

        public String getPkId() {
            return pkId;
        }

        public void setPkId(String pkId) {
            this.pkId = pkId;
        }

        public String getCreateDate() {
            return createDate;
        }

        public void setCreateDate(String createDate) {
            this.createDate = createDate;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

        public String getUnionId() {
            return unionId;
        }

        public void setUnionId(String unionId) {
            this.unionId = unionId;
        }

        public String getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
        }

        public int getDelFlag() {
            return delFlag;
        }

        public void setDelFlag(int delFlag) {
            this.delFlag = delFlag;
        }
    }
}
