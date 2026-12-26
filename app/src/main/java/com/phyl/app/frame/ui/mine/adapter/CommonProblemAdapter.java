package com.phyl.app.frame.ui.mine.adapter;

import androidx.annotation.NonNull;

import com.phyl.app.R;
import com.phyl.app.frame.ui.mine.bean.HelperListBean;
import com.benben.widget.CustomMineTextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class CommonProblemAdapter extends BaseQuickAdapter<HelperListBean, BaseViewHolder> {
    public CommonProblemAdapter() {
        super(R.layout.item_problem);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, HelperListBean data) {
        CustomMineTextView view = viewHolder.getView(R.id.tv_title);
        view.setLeftText(data.getTitle());
    }
}
