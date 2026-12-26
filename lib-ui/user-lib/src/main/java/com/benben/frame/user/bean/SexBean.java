package com.benben.frame.user.bean;

import com.benben.bean.BaseSelectorStringBean;
import com.benben.bean.WheelBaseBean;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2024/2/22
 * Time: 18:55
 * 项目名称：基础框架
 * 类名称：SexBean
 */
public class SexBean extends WheelBaseBean {
    String title;
    int id;

    public SexBean(String title, int id) {
        this.title = title;
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title == null ? "" : title;
    }

    @Override
    public String wheelContent() {
        return getTitle();
    }
}
