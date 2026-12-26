package com.phyl.app.frame.bean;

import com.benben.bean.ChatRoomListBean;
import com.chad.library.adapter.base.entity.MultiItemEntity;

import java.util.List;

public class HotListBean implements MultiItemEntity {
    private int type;//1:title,2:内容
    private String title;
    private List<ChatRoomListBean> contents;
    public static final int TYPE_TITLE = 1;
    public static final int TYPE_CONTENT = 2;

    public HotListBean(int type,String title, List<ChatRoomListBean> contents) {
        this.type=type;
        this.title = title;
        this.contents = contents;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<ChatRoomListBean> getContents() {
        return contents;
    }

    public void setContents(List<ChatRoomListBean> contents) {
        this.contents = contents;
    }

    @Override
    public int getItemType() {
        return type;
    }
}
