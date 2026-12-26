package com.benben.adapter;

import android.widget.ImageView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.RoomMenuListBean;
import com.benben.widget.R;
import com.blankj.utilcode.util.ObjectUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import java.util.List;

public class FaceItemAdapter extends BaseQuickAdapter<RoomMenuListBean, BaseViewHolder> {

    public FaceItemAdapter() {
        super(R.layout.item_face_item);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, RoomMenuListBean bean) {
        ImageView ivFace = baseViewHolder.getView(R.id.iv_face);
        if (ObjectUtils.isNotEmpty(bean.getImage())) {
            ImageLoader.loadNetImage(getContext(), bean.getImage(), ivFace);
        } else {
            ivFace.setImageResource(bean.getImageRes());
        }
        boolean select = bean.isSelect();
        ivFace.setSelected(select);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, RoomMenuListBean item, @NonNull List<?> payloads) {
        super.convert(holder, item, payloads);
        if (!payloads.isEmpty()) {
            ImageView flContent = holder.getView(R.id.iv_face);
            boolean select = item.isSelect();
            flContent.setSelected(select);
        }
    }

    public void setSelect(int position) {
        for (int i = 0; i < getData().size(); i++) {
            if (getData().get(i).isSelect()) {
                getData().get(i).setSelect(false);
                notifyItemChanged(i, "select");
                break;
            }
        }
        RoomMenuListBean faceItemBean = getData().get(position);
        faceItemBean.setSelect(true);
        notifyItemChanged(position, "select");
    }

    public RoomMenuListBean getSelectItem() {
        for (RoomMenuListBean chatFace : getData()) {
            if (chatFace.isSelect()) {
                return chatFace;
            }
        }
        return null;
    }
}
