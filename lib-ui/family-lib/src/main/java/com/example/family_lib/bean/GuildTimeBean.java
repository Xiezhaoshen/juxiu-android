package com.example.family_lib.bean;

import java.util.List;

public class GuildTimeBean {
    private int key;
    private String value;
    private String start;
    private String end;

    public GuildTimeBean(int key, String value) {
        this.key = key;
        this.value = value;
    }

    public GuildTimeBean(int key, String value, String start, String end) {
        this.key = key;
        this.value = value;
        this.start = start;
        this.end = end;
    }

    public String getStart() {
        return start;
    }

    public void setStart(String start) {
        this.start = start;
    }

    public String getEnd() {
        return end;
    }

    public void setEnd(String end) {
        this.end = end;
    }

    public int getKey() {
        return key;
    }

    public void setKey(int key) {
        this.key = key;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}

