package com.benben.frame.base.bean;

public class ConfigByGroupBean {
    /**
     * {
     *                                                                                                     		"configGroup":"privacyAgreement",
     *                                                                                                     		"configName":"privacyAgreement",
     *                                                                                                     		"configValue":"<h>暂无</h>",
     *                                                                                                     		"title":"隐私政策"
     *                                                                                                     	                                                                                                        }
     */


    private String configGroup;
    private String configName;
    private String configValue;
    private String title;


    public String getConfigGroup() {
        return configGroup;
    }

    public void setConfigGroup(String configGroup) {
        this.configGroup = configGroup;
    }

    public String getConfigName() {
        return configName;
    }

    public void setConfigName(String configName) {
        this.configName = configName;
    }

    public String getConfigValue() {
        return configValue;
    }

    public void setConfigValue(String configValue) {
        this.configValue = configValue;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
