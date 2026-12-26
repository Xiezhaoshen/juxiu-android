package com.benben.basecommon.bean;

public class MessageEvent<T> {
    public static final int CHANGE_LANGUAGE = 0x1201;//改变语言
    public static final int LOGIN_SUCCESS = 0x1202;//登录成功
    public static final int COUNT_DOWN_END = 0x1103;//根据 type 确定消息类型，data 则是传递的数据部分
    public static final int LOGIN_SIGN = 0x001;
    public static final int LOGIN_OUT = 0x002;
    public static final int LOGIN = 0x003;
    public static final int REGISTER = 0x004;
    public static final int CHANG_PASSWORD = 0x005;
    public static final int REFRESH_MINE = 0x006;
    public static final int BACK_HOME = 0x007;
    public static final int PAY_SUCCESS = 0x008;
    public static final int REFRESH_NAME = 0x009;
    public static final int BANK_NAME_SELECTOR = 0x010;
    public static final int BIND_WITHDRAW_ACCOUNT = 0x011;
    public static final int REFRESH_SIGN = 0x012;

    public static final int REFRESH_PERSONAL = 0x013;

    public static final int REFRESH_PHOTO = 0x013;
    public static final int REFRESH_CITY = 0x014;
    public static final int REFRESH_DYNAMIC = 0x015;
    public static final int REFRESH_DYNAMIC_THUMB = 0X016;
    public static final int REFRESH_HOME_LOCATION = 0X017;
    public static final int REFRESH_HOME_MONEY = 0X018;
    public static final int REFRESH_DRESS = 0X019;
    public static final int ADD_CUSTOM_TALENT = 0X020;
    public static final int REFRESH_TALENT = 0X021;

    public static final int GO_ROOM = 0X022;
    public static final int SHARE_GO_LIVE = 0X023;

    public static final int REFRESH_DYNAMIC_DELETE = 0X032;

    public static final int REFRESH_DYNAMIC_COMMENT_NUM = 0X033;
    public static final int REFRESH_DYNAMIC_PUBLISH = 0X034;
    /*刷新成员*/
    public static final int REFRESH_FAMILY_USER = 0X010080;
    /*转让公会*/
    public static final int REFRESH_FAMILY_MAKEOVER = 0X010081;
    //星币不足去充值
    public static final int RECHARGE_BALANCE_ERROR = 0X099999;
    //修改性别支付成功
    public static final int PAY_SEX_SUCCESS = 0X099998;
    //显示房间窗口
    public static final int SHOW_ROOM_WINDOW = 0X099997;
    public static final int REFRESH_MESSAGE_COUNT = 0X099996;
    public static final int REFRESH_GAME_LIST = 0X099995;
    public static final int LOGIN_OUT_IM = 0X099994;
    public static final int HIDE_ROOM_WINDOW = 0X099993;
    public static final int REAL_NAME_TIPS = 0X099992;
    public static final int REFRESH_CHAT_EMOJI = 0X099991;
    public static final int POP_CLOSE = 0X099990;
    public static final int REFRESH_RELATION = 0X099980;
    public static final int CANCEL_INVITE_PK = 0X099979;
    public static final int CLOSE_LIVE_ROOM = 0X099978;
    /** 海洋游戏开奖结果：消费记录页只刷新第一页第一条 */
    public static final int REFRESH_OCEAN_CONSUME_RECORD = 0X099977;
    public static final int REFRESH_FAMILY = 0X099976;
    public static final int MULTI_PK_INVITE_CHANGED = 0X099975;
    private int type;
    private T data;
    private String content;
    private String pass;
    private Object object;

    public MessageEvent(int type) {
        this.type = type;
    }

    public MessageEvent(int type, T data) {
        this.type = type;
        this.data = data;
    }

    public MessageEvent(int type, T data, String content) {
        this.type = type;
        this.data = data;
        this.content = content;
    }

    public MessageEvent(int type, T data, String content, String pass) {
        this.type = type;
        this.data = data;
        this.content = content;
        this.pass = pass;
    }

    public MessageEvent(int type, T data, String content, String pass, Object object) {
        this.type = type;
        this.data = data;
        this.content = content;
        this.pass = pass;
        this.object = object;
    }

    public Object getObject() {
        return object;
    }

    public void setObject(Object object) {
        this.object = object;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "EventMessage{" +
                "type=" + type +
                ", data=" + data +
                '}';
    }
}
