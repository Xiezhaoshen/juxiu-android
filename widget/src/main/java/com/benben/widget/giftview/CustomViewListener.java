package com.benben.widget.giftview;

import androidx.annotation.NonNull;

import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2024/3/2
 * Time: 16:06
 * 项目名称：Frame Flash
 * 类名称：CUstomViewListener
 */
public interface CustomViewListener {
     int layoutView();
    void convert(@NonNull BaseViewHolder holder, GiftBaseBean giftBaseBean);

    void onClickItem(GiftBaseBean giftBaseBean, int itemPosition);
}
