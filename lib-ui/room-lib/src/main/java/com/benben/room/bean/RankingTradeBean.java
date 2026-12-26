package com.benben.room.bean;

import java.util.List;

public class RankingTradeBean {

    private String integralNum;
    private String rankIntegralNum;
    private int rank;
    private List<RankListDTO> rankList;
    private String unionAvatar;
    private String unionId;
    private String unionName;

    public String getRankIntegralNum() {
        return rankIntegralNum;
    }

    public void setRankIntegralNum(String rankIntegralNum) {
        this.rankIntegralNum = rankIntegralNum;
    }

    public String getIntegralNum() {
        return integralNum;
    }

    public void setIntegralNum(String integralNum) {
        this.integralNum = integralNum;
    }

    public int getRank() {
        return rank;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }

    public List<RankListDTO> getRankList() {
        return rankList;
    }

    public void setRankList(List<RankListDTO> rankList) {
        this.rankList = rankList;
    }

    public String getUnionAvatar() {
        return unionAvatar;
    }

    public void setUnionAvatar(String unionAvatar) {
        this.unionAvatar = unionAvatar;
    }

    public String getUnionId() {
        return unionId;
    }

    public void setUnionId(String unionId) {
        this.unionId = unionId;
    }

    public String getUnionName() {
        return unionName;
    }

    public void setUnionName(String unionName) {
        this.unionName = unionName;
    }

    public static class RankListDTO {
        private String id;
        private int rank;
        private String userId;
        private String avatar;
        private String name;
        private String anchorNum;
        private String linkman;
        private String contactWay;
        private String rankIntegralNum;
        private String gapIntegralNum;
        private String intro;
        private String status;
        private String refusalCause;
        private String integralNum;
        private String showId;
        private String dayIncomeNum;
        private String dayPointNum;
        private String directNum;
        private String incomeRatio;
        private String isJoin;
        private String monthIncomeNum;
        private String pointNum;
        private String quarteIncomeNum;
        private String unPointNum;
        private String unSendPointNum;
        private String userNum;
        private String weekIncomeNum;
        private String weekPointNum;
        private String yearIncomeNum;
        private String createTime;
        private String delFlag;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public int getRank() {
            return rank;
        }

        public void setRank(int rank) {
            this.rank = rank;
        }

        public String getUserId() {
            return userId;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }

        public String getAvatar() {
            return avatar;
        }

        public void setAvatar(String avatar) {
            this.avatar = avatar;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getAnchorNum() {
            return anchorNum;
        }

        public void setAnchorNum(String anchorNum) {
            this.anchorNum = anchorNum;
        }

        public String getLinkman() {
            return linkman;
        }

        public void setLinkman(String linkman) {
            this.linkman = linkman;
        }

        public String getContactWay() {
            return contactWay;
        }

        public void setContactWay(String contactWay) {
            this.contactWay = contactWay;
        }

        public String getRankIntegralNum() {
            return rankIntegralNum;
        }

        public void setRankIntegralNum(String rankIntegralNum) {
            this.rankIntegralNum = rankIntegralNum;
        }

        public String getGapIntegralNum() {
            return gapIntegralNum;
        }

        public void setGapIntegralNum(String gapIntegralNum) {
            this.gapIntegralNum = gapIntegralNum;
        }

        public String getIntro() {
            return intro;
        }

        public void setIntro(String intro) {
            this.intro = intro;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public String getRefusalCause() {
            return refusalCause;
        }

        public void setRefusalCause(String refusalCause) {
            this.refusalCause = refusalCause;
        }

        public String getIntegralNum() {
            return integralNum;
        }

        public void setIntegralNum(String integralNum) {
            this.integralNum = integralNum;
        }

        public String getShowId() {
            return showId;
        }

        public void setShowId(String showId) {
            this.showId = showId;
        }

        public String getDayIncomeNum() {
            return dayIncomeNum;
        }

        public void setDayIncomeNum(String dayIncomeNum) {
            this.dayIncomeNum = dayIncomeNum;
        }

        public String getDayPointNum() {
            return dayPointNum;
        }

        public void setDayPointNum(String dayPointNum) {
            this.dayPointNum = dayPointNum;
        }

        public String getDirectNum() {
            return directNum;
        }

        public void setDirectNum(String directNum) {
            this.directNum = directNum;
        }

        public String getIncomeRatio() {
            return incomeRatio;
        }

        public void setIncomeRatio(String incomeRatio) {
            this.incomeRatio = incomeRatio;
        }

        public String getIsJoin() {
            return isJoin;
        }

        public void setIsJoin(String isJoin) {
            this.isJoin = isJoin;
        }

        public String getMonthIncomeNum() {
            return monthIncomeNum;
        }

        public void setMonthIncomeNum(String monthIncomeNum) {
            this.monthIncomeNum = monthIncomeNum;
        }

        public String getPointNum() {
            return pointNum;
        }

        public void setPointNum(String pointNum) {
            this.pointNum = pointNum;
        }

        public String getQuarteIncomeNum() {
            return quarteIncomeNum;
        }

        public void setQuarteIncomeNum(String quarteIncomeNum) {
            this.quarteIncomeNum = quarteIncomeNum;
        }

        public String getUnPointNum() {
            return unPointNum;
        }

        public void setUnPointNum(String unPointNum) {
            this.unPointNum = unPointNum;
        }

        public String getUnSendPointNum() {
            return unSendPointNum;
        }

        public void setUnSendPointNum(String unSendPointNum) {
            this.unSendPointNum = unSendPointNum;
        }

        public String getUserNum() {
            return userNum;
        }

        public void setUserNum(String userNum) {
            this.userNum = userNum;
        }

        public String getWeekIncomeNum() {
            return weekIncomeNum;
        }

        public void setWeekIncomeNum(String weekIncomeNum) {
            this.weekIncomeNum = weekIncomeNum;
        }

        public String getWeekPointNum() {
            return weekPointNum;
        }

        public void setWeekPointNum(String weekPointNum) {
            this.weekPointNum = weekPointNum;
        }

        public String getYearIncomeNum() {
            return yearIncomeNum;
        }

        public void setYearIncomeNum(String yearIncomeNum) {
            this.yearIncomeNum = yearIncomeNum;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

        public String getDelFlag() {
            return delFlag;
        }

        public void setDelFlag(String delFlag) {
            this.delFlag = delFlag;
        }
    }
}
