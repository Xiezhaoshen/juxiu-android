package com.benben.widget.giftview;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2024/3/2
 * Time: 16:05
 * 项目名称：Frame Flash
 * 类名称：GiftItemAdapter
 */
public class GiftItemAdapter extends CommonQuickAdapter<GiftBaseBean> {
    CustomViewListener customViewListener;

    public void setCustomViewListener(CustomViewListener customViewListener) {
        this.customViewListener = customViewListener;
    }

    public GiftItemAdapter(int layoutResId) {
        super(layoutResId);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, GiftBaseBean giftBaseBean) {
        if(customViewListener!=null) customViewListener.convert(holder,giftBaseBean);
    }
}
