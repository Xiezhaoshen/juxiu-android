package com.benben.room.bean;

public class OperateWheatBean {
    private int value;
    private int id;
    private String content;
    private boolean isChecked;

    public boolean isChecked() {
        return isChecked;
    }

    public void setChecked(boolean checked) {
        isChecked = checked;
    }

    public OperateWheatBean(int id, String content, int value) {
        this.id = id;
        this.content = content;
        this.value = value;
    }

    public OperateWheatBean(int id, String content) {
        this.id = id;
        this.content = content;
    }

    public int getValue() {
        return value;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
