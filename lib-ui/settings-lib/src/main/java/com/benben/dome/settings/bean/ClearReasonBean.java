package com.benben.dome.settings.bean;

import com.benben.frame.base.bean.BaseCheckBean;
import com.benben.frame.base.bean.CommonReasonBean;

import java.io.Serializable;

/**
 * @Author : Ben
 * @Time : On 2021/9/6 16:05
 * @Description : ClearReasonBean
 */
public class ClearReasonBean {

    private String cancelName;
    private String createTime;
    private String  id;

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    private boolean isChecked;

    public boolean isChecked() {
        return isChecked;
    }

    public void setChecked(boolean checked) {
        isChecked = checked;
    }

    public String getCancelName() {
        return cancelName;
    }

    public void setCancelName(String cancelName) {
        this.cancelName = cancelName;
    }

}
