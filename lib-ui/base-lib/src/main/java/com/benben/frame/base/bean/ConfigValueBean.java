package com.benben.frame.base.bean;

public class ConfigValueBean {

    /**
     * {
     *                                                                                                     		"configGroup":"userWithdraw",
     *                                                                                                     		"configName":"minMoney",
     *                                                                                                     		"configValue":"100",
     *                                                                                                     		"title":"起提最低金额"
     *                                                                                                     	                                                                                                        }
     */
    private String id;
    private String configGroup;
    private String configName;
    private String configKey;
    private String configValue;
    private String configType;
    private String configSystem;
    private String createTime;
    private String remark;
    private String title;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setId(String id) {
        this.id = id;
    }
    public String getId() {
        return id;
    }

    public void setConfigGroup(String configGroup) {
        this.configGroup = configGroup;
    }
    public String getConfigGroup() {
        return configGroup;
    }

    public void setConfigName(String configName) {
        this.configName = configName;
    }
    public String getConfigName() {
        return configName;
    }

    public void setConfigKey(String configKey) {
        this.configKey = configKey;
    }
    public String getConfigKey() {
        return configKey;
    }

    public void setConfigValue(String configValue) {
        this.configValue = configValue;
    }
    public String getConfigValue() {
        return configValue;
    }

    public void setConfigType(String configType) {
        this.configType = configType;
    }
    public String getConfigType() {
        return configType;
    }

    public void setConfigSystem(String configSystem) {
        this.configSystem = configSystem;
    }
    public String getConfigSystem() {
        return configSystem;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }
    public String getCreateTime() {
        return createTime;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }
    public String getRemark() {
        return remark;
    }

}
