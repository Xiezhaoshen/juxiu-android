package com.benben.dome.settings.bean;

/**
 * Created by Android Studio.
 * User: feng
 * Date: 2020/12/3
 * Time: 17:40
 */
public class FeedbackTypeBean {
    /**
     * "id":"1833150436892536833",
     *                                                                                                     				"isEnabled":0,
     *                                                                                                     				"name":"产品建议",
     *                                                                                                     				"sort":3
     */

    private String id;
    private String isEnabled;
    private String name;
    private String sort;
    private String text;
    private String value;
    private String title;

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    private boolean isChecked;

    public boolean isChecked() {
        return isChecked;
    }

    public void setChecked(boolean checked) {
        isChecked = checked;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getIsEnabled() {
        return isEnabled;
    }

    public void setIsEnabled(String isEnabled) {
        this.isEnabled = isEnabled;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSort() {
        return sort;
    }

    public void setSort(String sort) {
        this.sort = sort;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
