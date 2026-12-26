package com.benben.widget.giftview;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2024/3/2
 * Time: 15:32
 * 项目名称：Frame Flash
 * 类名称：GiftBaseBean
 */
public abstract class GiftBaseBean {
    int itemPosition;
    public boolean isSelector;
    public abstract String giftImage();
    public abstract String giftID();
    public abstract String giftName();

    public int getItemPosition() {
        return itemPosition;
    }

    public void setItemPosition(int itemPosition) {
        this.itemPosition = itemPosition;
    }

    public boolean isSelector() {
        return isSelector;
    }

    public void setSelector(boolean selector) {
        isSelector = selector;
    }
}
