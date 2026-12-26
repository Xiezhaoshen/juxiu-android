package com.benben.room.bean;

import com.google.gson.annotations.SerializedName;

public class RoomFlowItemBean {
    private String title;
    private String content;
    private boolean isShowIcon;
    private String id;

    public RoomFlowItemBean(String title, String content, boolean isShowIcon, String id) {
        this.title = title;
        this.content = content;
        this.isShowIcon = isShowIcon;
        this.id = id;
    }

    public RoomFlowItemBean() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public boolean isShowIcon() {
        return isShowIcon;
    }

    public void setShowIcon(boolean showIcon) {
        isShowIcon = showIcon;
    }
    public static class RoomFlowData{

        @SerializedName("dayDiamondNum")
        private String dayDiamondNum;
        @SerializedName("lastMonthDiamondNum")
        private String lastMonthDiamondNum;
        @SerializedName("lastWeekDiamondNum")
        private String lastWeekDiamondNum;
        @SerializedName("monthDiamondNum")
        private String monthDiamondNum;
        @SerializedName("weekDiamondNum")
        private String weekDiamondNum;
        @SerializedName("yesterDiamondNum")
        private String yesterDiamondNum;

        public String getDayDiamondNum() {
            return dayDiamondNum;
        }

        public void setDayDiamondNum(String dayDiamondNum) {
            this.dayDiamondNum = dayDiamondNum;
        }

        public String getLastMonthDiamondNum() {
            return lastMonthDiamondNum;
        }

        public void setLastMonthDiamondNum(String lastMonthDiamondNum) {
            this.lastMonthDiamondNum = lastMonthDiamondNum;
        }

        public String getLastWeekDiamondNum() {
            return lastWeekDiamondNum;
        }

        public void setLastWeekDiamondNum(String lastWeekDiamondNum) {
            this.lastWeekDiamondNum = lastWeekDiamondNum;
        }

        public String getMonthDiamondNum() {
            return monthDiamondNum;
        }

        public void setMonthDiamondNum(String monthDiamondNum) {
            this.monthDiamondNum = monthDiamondNum;
        }

        public String getWeekDiamondNum() {
            return weekDiamondNum;
        }

        public void setWeekDiamondNum(String weekDiamondNum) {
            this.weekDiamondNum = weekDiamondNum;
        }

        public String getYesterDiamondNum() {
            return yesterDiamondNum;
        }

        public void setYesterDiamondNum(String yesterDiamondNum) {
            this.yesterDiamondNum = yesterDiamondNum;
        }
    }
}
