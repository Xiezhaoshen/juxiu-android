package com.benben.frame.base.event;

/**
 * @Author : Ben
 * @Time : On 2021/9/18 15:54
 * @Description : PaySuccessEvent
 */
public class PaySuccessEvent {
    public int type;
    public PaySuccessEvent(int type) {
        this.type = type;
    }
}
