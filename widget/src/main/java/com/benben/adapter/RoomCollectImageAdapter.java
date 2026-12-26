package com.benben.adapter;


import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.RoomMenuListBean;
import com.benben.widget.R;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import java.util.ArrayList;
import java.util.List;

public class RoomCollectImageAdapter extends BaseQuickAdapter<RoomMenuListBean, BaseViewHolder> {
    private boolean isEdit;//是否编辑

    public RoomCollectImageAdapter() {
        super(R.layout.item_collect_emoji);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, RoomMenuListBean chatFace) {
        ImageView image = viewHolder.getView(R.id.image);
        TextView tvName = viewHolder.getView(R.id.tv_name);
        tvName.setText(chatFace.getName());
        String chatFaceImage = chatFace.getImage();
        if (ObjectUtils.isNotEmpty(chatFaceImage)) {
            if (isGif(chatFaceImage)) {
                Glide.with(image.getContext())
                        .asGif()
                        .skipMemoryCache(true)
                        .load(chatFaceImage)
                        .override(SizeUtils.dp2px(60), SizeUtils.dp2px(60))
                        .placeholder(R.mipmap.banner_default)
                        .into(image);
            } else {
                ImageLoader.loadNetImage(image.getContext(), chatFaceImage, R.mipmap.banner_default, image);
            }
        } else {
            image.setImageResource(chatFace.getImageRes());
        }
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, RoomMenuListBean item, @NonNull List<?> payloads) {
        holder.getView(R.id.iv_select).setSelected(item.isSelect());
    }

    public void setSelectItem(int position) {
        RoomMenuListBean chatFace = getData().get(position);
        chatFace.setSelect(!chatFace.isSelect());
        notifyItemChanged(position, "select");
    }

    public List<RoomMenuListBean> getSelectItem() {
        List<RoomMenuListBean> selectItem = new ArrayList<>();
        for (RoomMenuListBean chatFace : getData()) {
            if (chatFace.isSelect()) {
                selectItem.add(chatFace);
            }
        }
        return selectItem;
    }

    private boolean isGif(String url) {
        return url != null && url.toLowerCase().endsWith(".gif");
    }
}
