package com.benben.dome.settings.bean;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/4/17
 * Time: 10:55
 * 项目名称：base-demo
 * 类名称：RuleBean
 */
public class RuleBean {
    private String configGroup;
    private String configName;
    private String configValue;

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

    public String getConfigValue() {
        return configValue == null ? "" : configValue;
    }

    public void setConfigValue(String configValue) {
        this.configValue = configValue == null ? "" : configValue;
    }
}
