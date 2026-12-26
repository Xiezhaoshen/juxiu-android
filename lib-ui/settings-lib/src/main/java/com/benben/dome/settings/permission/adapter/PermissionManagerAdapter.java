package com.benben.dome.settings.permission.adapter;


import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.dome.settings.R;
import com.benben.dome.settings.permission.bean.PermissionItem;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class PermissionManagerAdapter extends CommonQuickAdapter<PermissionItem> {

    public PermissionManagerAdapter() {
        super(R.layout.list_item_permission);
    }

    @Override
    protected void convert(BaseViewHolder baseViewHolder, PermissionItem item) {
        baseViewHolder.setText(R.id.tv_name, item.getName())
                .setText(R.id.tv_description, item.getDescription());

        if (item.isGranted()) {
            baseViewHolder.setText(R.id.tv_open_close_tag, "已开启");
        } else {
            baseViewHolder.setText(R.id.tv_open_close_tag, "未开启");
        }
    }


}
