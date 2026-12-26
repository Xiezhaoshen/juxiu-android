package com.benben.frame.user.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.frame.user.R;
import com.benben.frame.user.bean.MyGiftListBean;
import com.benben.picture.selectgvimage.picture.ImageLoaderUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import java.util.List;

/**
 * 创建日期   2025/3/13 15:51
 *
 * @author bcai
 * @类说明
 */
public class UserGiftChildAdapter extends BaseQuickAdapter<MyGiftListBean, BaseViewHolder> {
    private int lightType;

    public UserGiftChildAdapter(int lightType) {
        super(R.layout.item_user_gift_child);
        this.lightType = lightType;
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, MyGiftListBean data) {
        viewHolder.setText(R.id.tv_gift_num, String.format("x%s", data.getGoodsNum()));
        viewHolder.setText(R.id.tv_gift_name, data.getGoodsName());
        if (lightType == 1) {
            ImageLoaderUtils.loadInvertImage(getContext(), data.getGoodsImage(), viewHolder.getView(R.id.iv_gift));
        } else {
            ImageLoader.loadNetImage(getContext(), data.getGoodsImage(), viewHolder.getView(R.id.iv_gift));
        }
    }

    public void setList(List<MyGiftListBean> data, int lightType) {
        this.lightType = lightType;
        setList(data);
    }
}
