package com.benben.frame.login.bean;

import java.io.Serializable;

public class CharacterBean implements Serializable {

    /**
     * {
     * "text":"才思敏捷",
     *  "title":"才思敏捷",
     *  "value":"1"
     *                                                                                                                                                                                                                        }
     */

    private String  text;
    private String  title;
    private String  value;

    private boolean isChecked;


    public boolean isChecked() {
        return isChecked;
    }

    public void setChecked(boolean checked) {
        isChecked = checked;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
