package com.benben.room.widget.room;

public class AntiRepeatClickHelper {
    private static final long DEFAULT_DELAY = 2500;
    private long lastClickTime = 0;
    private long delayTime;

    public AntiRepeatClickHelper() {
        this.delayTime = DEFAULT_DELAY;
    }

    public AntiRepeatClickHelper(long delayTime) {
        this.delayTime = delayTime;
    }

    public boolean isNotFastClick() {
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastClickTime > delayTime) {
            lastClickTime = currentTime;
            return true;
        }
        return false;
    }
}
