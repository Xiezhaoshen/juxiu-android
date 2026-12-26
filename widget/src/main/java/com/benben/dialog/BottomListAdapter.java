package com.benben.dialog;


import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;


import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.widget.R;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;


/**
 * Created by Android Studio.
 * User: yj
 * Date: 2022/1/6
 * Time: 9:42
 * 项目名称：LoveStreet
 * 类名称：BottomListAdapter
 */
public class BottomListAdapter extends CommonQuickAdapter<BottomListBean> {

    public BottomListAdapter() {
        super(R.layout.item_bottom_list);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, BottomListBean bottomListBean) {
        baseViewHolder.setText(R.id.tv_name, bottomListBean.getName());
        baseViewHolder.setGone(R.id.iv_logo, bottomListBean.getResourceID() == -1);
//        baseViewHolder.setImageResource(R.id.iv_logo, bottomListBean.getResourceID() == -1 ? R.mipmap-xhdpi.ic_video : bottomListBean.getResourceID());
        baseViewHolder.setGone(R.id.red, !bottomListBean.isShowRed());
        if (bottomListBean.getTextColor() != -1 && bottomListBean.getTextColor() != 0) {
            baseViewHolder.setTextColor(R.id.tv_name, ContextCompat.getColor(getContext(), bottomListBean.getTextColor()));
        }
    }
}
