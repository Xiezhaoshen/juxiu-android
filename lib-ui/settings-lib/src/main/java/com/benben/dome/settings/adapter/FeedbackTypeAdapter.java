package com.benben.dome.settings.adapter;

import android.text.TextUtils;
import android.widget.TextView;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.dome.settings.R;
import com.benben.dome.settings.bean.FeedbackTypeBean;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/**
 * Created by Android Studio.
 * User: feng
 * Date: 2020/12/3
 * Time: 17:40
 */
public class FeedbackTypeAdapter extends CommonQuickAdapter<FeedbackTypeBean> {

    //适配器共用，是否只显示当前layout布局view，默认只显示当前true,
    private boolean mIsShowCurrent = true;

    public FeedbackTypeAdapter(int layout, boolean isShowCurrent) {
        super(layout);
        this.mIsShowCurrent = isShowCurrent;
    }

    @Override
    protected void convert(BaseViewHolder holder, FeedbackTypeBean mBean) {
        TextView tvTitle = holder.getView(R.id.tv_title);

        if (TextUtils.isEmpty(mBean.getName())) {
            tvTitle.setText(mBean.getTitle());
        } else {
            tvTitle.setText(mBean.getName());
        }


        if (!mIsShowCurrent) {
            if (mBean.isChecked()) {
                tvTitle.setBackgroundResource(R.drawable.shape_feedback_4radius);
                tvTitle.setTextColor(getContext().getResources().getColor(R.color.main_color));
            } else {
                tvTitle.setBackgroundResource(R.drawable.feedback_bf_4radius);
                tvTitle.setTextColor(getContext().getResources().getColor(R.color.color_FFFFFF_70));
            }
        }
    }
}
