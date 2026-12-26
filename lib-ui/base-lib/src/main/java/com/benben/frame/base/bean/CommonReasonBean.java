package com.benben.frame.base.bean;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2024/4/3
 * Time: 15:11
 * 项目名称：基础框架
 * 类名称：原因基础bean
 */
public abstract class CommonReasonBean extends BaseCheckBean {
    private boolean isSelect;

    @Override
    public String checkContent() {
        return getTitle();
    }

    @Override
    public String checkID() {
        return getId();
    }

    @Override
    public boolean isCheck() {
        return  isSelect();
    }

    @Override
    public void setCheck(boolean check) {
        setSelect(check);
    }

    /**
     * id : 1668157783460876038
     * configGroup : feedback_reason
     * configName : cause1
     * title : 产品建议
     * description : 产品建议
     * configValue : 产品建议
     * type : 1
     * cateName :
     * createTime : 2023-03-24 16:09:55
     * remark : null
     */

    private String id;
    private String configGroup;
    private String configName;
    private String title;
    private String description;
    private String configValue;
    private int type;
    private String cateName;
    private String createTime;
    private String remark;

    public boolean isSelect() {
        return isSelect;
    }

    public void setSelect(boolean select) {
        isSelect = select;
    }

    public String getId() {
        return id == null ? "" : id;
    }

    public void setId(String id) {
        this.id = id == null ? "" : id;
    }

    public String getConfigGroup() {
        return configGroup == null ? "" : configGroup;
    }

    public void setConfigGroup(String configGroup) {
        this.configGroup = configGroup == null ? "" : configGroup;
    }

    public String getConfigName() {
        return configName == null ? "" : configName;
    }

    public void setConfigName(String configName) {
        this.configName = configName == null ? "" : configName;
    }

    public String getTitle() {
        return title == null ? "" : title;
    }

    public void setTitle(String title) {
        this.title = title == null ? "" : title;
    }

    public String getDescription() {
        return description == null ? "" : description;
    }

    public void setDescription(String description) {
        this.description = description == null ? "" : description;
    }

    public String getConfigValue() {
        return configValue == null ? "" : configValue;
    }

    public void setConfigValue(String configValue) {
        this.configValue = configValue == null ? "" : configValue;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getCateName() {
        return cateName == null ? "" : cateName;
    }

    public void setCateName(String cateName) {
        this.cateName = cateName == null ? "" : cateName;
    }

    public String getCreateTime() {
        return createTime == null ? "" : createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime == null ? "" : createTime;
    }

    public String getRemark() {
        return remark == null ? "" : remark;
    }

    public void setRemark(String remark) {
        this.remark = remark == null ? "" : remark;
    }
}
