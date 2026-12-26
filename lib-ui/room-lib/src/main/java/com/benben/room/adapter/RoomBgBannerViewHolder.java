package com.benben.room.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;

import com.benben.picture.selectgvimage.picture.ImageLoaderUtils;
import com.benben.room.R;
import com.benben.room.bean.RoomBgBean;
import com.zhouwei.mzbanner.holder.MZViewHolder;

public class RoomBgBannerViewHolder implements MZViewHolder<RoomBgBean> {

    private ImageView imageView;

    @Override
    public View createView(Context context) {
        // 返回页面布局
        View view = LayoutInflater.from(context).inflate(R.layout.item_room_bg,null);
        imageView = (ImageView) view.findViewById(R.id.iv_image);
        return view;
    }

    @Override
    public void onBind(Context context, int position, RoomBgBean data) {
        ImageLoaderUtils.display(context,imageView,data.getBackdropImg());
    }

}
