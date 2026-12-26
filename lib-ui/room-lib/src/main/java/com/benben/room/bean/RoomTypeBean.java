package com.benben.room.bean;

import java.util.List;

public class RoomTypeBean {

    private int directType;
    private List<DirectTypeListDTO> directTypeList;

    public int getDirectType() {
        return directType;
    }

    public void setDirectType(int directType) {
        this.directType = directType;
    }

    public List<DirectTypeListDTO> getDirectTypeList() {
        return directTypeList;
    }

    public void setDirectTypeList(List<DirectTypeListDTO> directTypeList) {
        this.directTypeList = directTypeList;
    }

    public static class DirectTypeListDTO {
        private String id;
        private String title;
        private boolean isSelected;
        private String roomType;

        public String getRoomType() {
            return roomType;
        }

        public void setRoomType(String roomType) {
            this.roomType = roomType;
        }

        public boolean isSelected() {
            return isSelected;
        }

        public void setSelected(boolean selected) {
            isSelected = selected;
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
    }
}
