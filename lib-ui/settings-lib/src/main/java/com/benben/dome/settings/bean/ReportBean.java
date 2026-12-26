package com.benben.dome.settings.bean;

import com.benben.frame.base.bean.BaseCheckBean;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/10/28
 * Time: 12:03
 * 项目名称：木火通明
 * 类名称：ReportBean
 */
public class ReportBean extends BaseCheckBean {

    /**
     * id : 3
     * name : 恶意攻击谩骂内容
     */

    private String id;
    private String title;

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

    @Override
    public String checkContent() {
        return getTitle();
    }

    @Override
    public String checkID() {
        return getId();
    }
}
