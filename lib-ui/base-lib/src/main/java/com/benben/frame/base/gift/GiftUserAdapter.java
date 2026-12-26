package com.benben.frame.base.gift;

import android.view.View;
import android.widget.ImageView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.RoomSeatBean;
import com.benben.widget.R;
import com.blankj.utilcode.util.SizeUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

import java.util.ArrayList;
import java.util.List;

public class GiftUserAdapter extends BaseQuickAdapter<RoomSeatBean, BaseViewHolder> {
    public GiftUserAdapter() {
        super(R.layout.item_room_gift_wheat);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, RoomSeatBean item) {
        String avatar = item.getAvatar();
        String nickname = item.getNickname();
        viewHolder.setText(R.id.tv_name, nickname);
        RoundedImageView ivAvatar = viewHolder.getView(R.id.riv_header);
        ImageView ivSelect = viewHolder.getView(R.id.iv_select);
        ImageLoader.loadNetImage(getContext(), avatar, R.mipmap.ava_default, ivAvatar);
        ivAvatar.setBorderWidth(item.isSelect() ? (float) SizeUtils.dp2px(1) : 0f);
        ivSelect.setVisibility(item.isSelect() ? View.VISIBLE : View.GONE);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, RoomSeatBean item, @NonNull List<?> payloads) {
        if (!payloads.isEmpty()) {
            RoundedImageView ivAvatar = holder.getView(R.id.riv_header);
            ImageView ivSelect = holder.getView(R.id.iv_select);
            ivAvatar.setBorderWidth(item.isSelect() ? (float) SizeUtils.dp2px(1) : 0f);
            ivSelect.setVisibility(item.isSelect() ? View.VISIBLE : View.GONE);
        }
    }

    public List<RoomSeatBean> getSelect() {
        List<RoomSeatBean> data = new ArrayList<>();
        for (RoomSeatBean datum : getData()) {
            boolean select = datum.isSelect();
            if (select) {
                data.add(datum);
            }
        }
        return data;
    }
}
