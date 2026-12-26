package com.benben.room.bean;

import com.chad.library.adapter.base.entity.MultiItemEntity;

import java.util.List;

public class SelectRoomTypeBean implements MultiItemEntity {
    private int type;//1:title,2:内容
    private String title;
    private String description;
    private List<RoomTypeBean.DirectTypeListDTO> contents;
    public static final int TYPE_TITLE = 1;
    public static final int TYPE_CONTENT = 2;

    public SelectRoomTypeBean(int type, String title, String description) {
        this.type = type;
        this.title = title;
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<RoomTypeBean.DirectTypeListDTO> getContents() {
        return contents;
    }

    public void setContents(List<RoomTypeBean.DirectTypeListDTO> contents) {
        this.contents = contents;
    }

    @Override
    public int getItemType() {
        return type;
    }
}
