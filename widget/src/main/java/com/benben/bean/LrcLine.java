package com.benben.bean;

public class LrcLine {
    private long time;   // 时间戳（毫秒）
    private String content;

    public LrcLine(long time, String content) {
        this.time = time;
        this.content = content;
    }

    // Getters
    public long getTime() { return time; }
    public String getContent() { return content; }
}
