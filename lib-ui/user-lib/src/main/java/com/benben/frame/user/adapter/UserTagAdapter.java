package com.benben.frame.user.adapter;

import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.frame.user.R;
import com.benben.frame.user.bean.UserTagListBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import java.util.ArrayList;
import java.util.List;

public class UserTagAdapter extends BaseQuickAdapter<UserTagListBean, BaseViewHolder> {
    public UserTagAdapter() {
        super(R.layout.item_user_label);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, UserTagListBean userTagListBean) {
        TextView tvLabel = viewHolder.getView(R.id.tv_label);
        tvLabel.setText(userTagListBean.getTagName());
        tvLabel.setSelected(userTagListBean.isSelect());
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, UserTagListBean item, @NonNull List<?> payloads) {
        super.convert(holder, item, payloads);
        if (!payloads.isEmpty()) {
            holder.getView(R.id.tv_label).setSelected(item.isSelect());
        }
    }

    public void setSelectItem(int position) {
        UserTagListBean userTagListBean = getData().get(position);
        userTagListBean.setSelect(!userTagListBean.isSelect());
        notifyItemChanged(position, "1");
    }

    public List<UserTagListBean> getSelectItem() {
        List<UserTagListBean> objects = new ArrayList<>();
        for (UserTagListBean userTagListBean : getData()) {
            if (userTagListBean.isSelect()) {
                objects.add(userTagListBean);
            }
        }
        return objects;
    }
}
