package com.phyl.app.frame.ui.mine.adapter;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.phyl.app.frame.ui.mine.bean.DressListBean;
import com.phyl.app.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class DressAdapter extends BaseQuickAdapter<DressListBean, BaseViewHolder> {
    private  boolean isHot;
    private boolean isMine;
    public DressAdapter(boolean isMine) {
        super(isMine ? R.layout.item_dress_personal : R.layout.item_dress);
        this.isMine = isMine;
    }
    public DressAdapter(boolean isMine,boolean isHot) {
        super(isMine ? R.layout.item_dress_personal : R.layout.item_dress);
        this.isMine = isMine;
        this.isHot=isHot;
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, DressListBean data) {
        int isAttired = data.getIsAttired();
        viewHolder.getView(R.id.cl_content).setSelected(isAttired == 1);
        viewHolder.setVisible(R.id.iv_dress, isAttired == 1);
        viewHolder.setVisible(R.id.tv_dress_tips, isAttired == 1);
        String image = data.getImage();
        ImageLoader.loadNetImage(viewHolder.getView(R.id.iv_dress_img).getContext(), image, R.mipmap.ic_default_wide, viewHolder.getView(R.id.iv_dress_img));

        viewHolder.setText(R.id.tv_gift_name, data.getName());
        viewHolder.setText(R.id.tv_rose_num, data.getPrice() + "星币");
        TextView view = viewHolder.getView(R.id.tv_dress_type);
        if (isHot) {
            String typeName = getTypeName(data);
            view.setText(typeName);
            view.setVisibility(View.VISIBLE);
        } else {
            view.setVisibility(View.GONE);
        }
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
