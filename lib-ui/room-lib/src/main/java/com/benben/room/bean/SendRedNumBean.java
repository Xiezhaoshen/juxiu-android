package com.benben.room.bean;

public class SendRedNumBean {
    private String content;
    private boolean isChecked = false;

    public SendRedNumBean(String content, boolean isChecked) {
        this.content = content;
        this.isChecked = isChecked;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public boolean isChecked() {
        return isChecked;
    }

    public void setChecked(boolean checked) {
        isChecked = checked;
    }
}
