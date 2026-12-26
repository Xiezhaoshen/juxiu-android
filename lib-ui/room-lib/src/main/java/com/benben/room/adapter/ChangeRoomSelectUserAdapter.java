package com.benben.room.adapter;

import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.RoomSeatBean;
import com.benben.room.R;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

import java.util.ArrayList;
import java.util.List;

public class ChangeRoomSelectUserAdapter extends BaseQuickAdapter<RoomSeatBean, BaseViewHolder> {
    public ChangeRoomSelectUserAdapter() {
        super(R.layout.item_select_user);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, RoomSeatBean roomSeatBean) {
        RoundedImageView ivAvatar = baseViewHolder.getView(R.id.iv_avatar);
        TextView tvUserName = baseViewHolder.getView(R.id.tv_user_name);
        ImageLoader.loadNetImage(ivAvatar.getContext(), roomSeatBean.getAvatar(), R.mipmap.ava_default, ivAvatar);
        tvUserName.setText(roomSeatBean.getNickname());
        baseViewHolder.itemView.setSelected(roomSeatBean.isSelect());
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, RoomSeatBean item, @NonNull List<?> payloads) {
        super.convert(holder, item, payloads);
        if (!payloads.isEmpty()) {
            holder.itemView.setSelected(item.isSelect());
        }
    }

    public List<RoomSeatBean> getSelectItem() {
        ArrayList<RoomSeatBean> objects = new ArrayList<>();
        for (RoomSeatBean datum : getData()) {
            if (datum.isSelect()) {
                objects.add(datum);
            }
        }
        return objects;
    }

    public void setSelectItem(int position) {
        RoomSeatBean selectItem = getItem(position);
        if (!selectItem.isSelect()) {
            List<RoomSeatBean> selectItems = getSelectItem();
            if (selectItems.size() >= 2) {
                ToastUtils.showShort("最多可选择两个用户");
                return;
            }
        }
        RoomSeatBean item = getItem(position);
        item.setSelect(!item.isSelect());
        notifyItemChanged(position, "select");
    }
}
