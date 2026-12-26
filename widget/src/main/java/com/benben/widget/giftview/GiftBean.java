package com.benben.widget.giftview;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2024/3/2
 * Time: 15:33
 * 项目名称：Frame Flash
 * 类名称：GiftBean
 */
public  class GiftBean {
    int page;
    int  pageNum;

    List<GiftBaseBean>  datas;

    public GiftBean(List<GiftBaseBean> datas) {
        this.datas = datas;
    }

    public List<GiftBaseBean> getDatas() {
        if (datas == null) {
            return new ArrayList<>();
        }
        return datas;
    }

    public void setDatas(List<GiftBaseBean> datas) {
        this.datas = datas;
    }
}
