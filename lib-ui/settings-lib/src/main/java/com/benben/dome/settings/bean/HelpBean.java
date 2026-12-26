package com.benben.dome.settings.bean;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/4/4
 * Time: 14:13
 * 项目名称：base-demo
 * 类名称：HelpBean
 */
public class HelpBean {

    /**
     * content : 在首页使用验证码进行手机号注册，在验证完手机号之后，便可注册成功，账号为接受验证码的手机号
     * createBy :
     * createTime : 2021-10-14 17:05:37
     * id : 123412342
     * title : 账号注册
     * type : 2
     * updateBy : admin
     * updateTime : 2023-08-04 17:54:01
     */

    private String content;
    private String createBy;
    private String createTime;
    private String id;
    private String title;
    private String type;
    private String updateBy;
    private String updateTime;
    /**
     * remark : 备注
     */

    private String remark;

    public String helPTitle(){
        return getTitle();
    }

    public String helPID(){
        return getId();
    }

    public String getContent() {
        return content == null ? "" : content;
    }

    public void setContent(String content) {
        this.content = content == null ? "" : content;
    }

    public String getCreateBy() {
        return createBy == null ? "" : createBy;
    }

    public void setCreateBy(String createBy) {
        this.createBy = createBy == null ? "" : createBy;
    }

    public String getCreateTime() {
        return createTime == null ? "" : createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime == null ? "" : createTime;
    }

    public String getId() {
        return id == null ? "" : id;
    }

    public void setId(String id) {
        this.id = id == null ? "" : id;
    }

    public String getTitle() {
        return title == null ? "" : title;
    }

    public void setTitle(String title) {
        this.title = title == null ? "" : title;
    }

    public String getType() {
        return type == null ? "" : type;
    }

    public void setType(String type) {
        this.type = type == null ? "" : type;
    }

    public String getUpdateBy() {
        return updateBy == null ? "" : updateBy;
    }

    public void setUpdateBy(String updateBy) {
        this.updateBy = updateBy == null ? "" : updateBy;
    }

    public String getUpdateTime() {
        return updateTime == null ? "" : updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime == null ? "" : updateTime;
    }

    public String getRemark() {
        return remark == null ? "" : remark;
    }

    public void setRemark(String remark) {
        this.remark = remark == null ? "" : remark;
    }
}
