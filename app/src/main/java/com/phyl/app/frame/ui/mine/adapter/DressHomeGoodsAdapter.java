package com.phyl.app.frame.ui.mine.adapter;

import static android.view.View.VISIBLE;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.phyl.app.R;
import com.phyl.app.frame.ui.mine.bean.DressListBean;

public class DressHomeGoodsAdapter extends BaseQuickAdapter<DressListBean, BaseViewHolder> {
    private boolean isHot = false;

    public DressHomeGoodsAdapter() {
        super(R.layout.item_dress_list_content);
    }

    public boolean isHot() {
        return isHot;
    }

    public void setHot(boolean hot) {
        isHot = hot;
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, DressListBean goodsListDTO) {
        TextView tvHot = viewHolder.getView(R.id.tv_dress_type);
        if (isHot) {
            String typeName = getTypeName(goodsListDTO);
            tvHot.setVisibility(VISIBLE);
            tvHot.setText(typeName);
        } else {
            tvHot.setVisibility(View.GONE);
        }
        String image = goodsListDTO.getImage();
        ImageLoader.loadNetImage(viewHolder.getView(R.id.iv_dress_img).getContext(), image, R.mipmap.ic_default_wide, viewHolder.getView(R.id.iv_dress_img));
        viewHolder.setText(R.id.tv_gift_name, goodsListDTO.getName());
        viewHolder.setText(R.id.tv_rose_num, goodsListDTO.getPrice() + "星币");
    }

    private String getTypeName(DressListBean goodsListDTO) {
        int type = goodsListDTO.getType();
        String typeName = "";
        //1.礼物，2.座驾，3.个性装扮，4.靓号，5.铭牌，6.个人主页
        if (type == 1) {
            typeName = "礼物";
        } else if (type == 2) {
            typeName = "进场特效";
        } else if (type == 3) {
            int dressType = goodsListDTO.getDressType();
            //1.头像框，2.聊天气泡，3.发言光圈
            if (dressType == 1) {
                typeName = "头像框";
            } else if (dressType == 2) {
                typeName = "聊天气泡";
            } else if (dressType == 3) {
                typeName = "发言光圈";
            }
        } else if (type == 4) {
            typeName = "靓号";
        } else if (type == 5) {
            typeName = "铭牌";
        } else if (type == 6) {
            typeName = "个人主页";
        }
        return typeName;
    }
}
