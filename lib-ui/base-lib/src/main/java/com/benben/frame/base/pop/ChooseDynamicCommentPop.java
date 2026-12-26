package com.benben.frame.base.pop;

import android.content.Context;
import android.util.Log;
import android.view.Gravity;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;

import com.benben.frame.base.R;
import com.benben.frame.base.databinding.PopSelectDynamicCommentBinding;
import com.benben.frame.base.manager.AccountManger;

import razerdp.basepopup.BasePopupWindow;

public class ChooseDynamicCommentPop extends BasePopupWindow {
    PopSelectDynamicCommentBinding mBinding;
    public SelectDynamicCommentListener selectDynamicListener;
    public String userId;
    public String recordUserId;

    public ChooseDynamicCommentPop(Context context, String userId, String dynamicUserId) {
        super(context);
        this.userId = userId;
        this.recordUserId = dynamicUserId;

        setPopupGravity(Gravity.BOTTOM);
        setContentView(R.layout.pop_select_dynamic_comment);

    }

    @Override
    public void onViewCreated(@NonNull View contentView) {
        super.onViewCreated(contentView);
        mBinding = DataBindingUtil.bind(getContentView());

        boolean isCurrentPublishRecord = recordUserId.equals(AccountManger.getInstance().getUserInfo().getUserId());
        if (isCurrentPublishRecord && !userId.equals(AccountManger.getInstance().getUserInfo().getUserId())) {
            mBinding.tvDelete.setVisibility(View.VISIBLE);
            mBinding.tvDelete.setOnClickListener(v -> {
                if (selectDynamicListener == null) return;
                selectDynamicListener.onDelete();
                dismiss();
            });
            mBinding.tvReport.setText("举报");
        } else {
            if (userId.equals(AccountManger.getInstance().getUserInfo().getUserId())) {
                mBinding.tvReport.setText("删除");
            } else {
                mBinding.tvReport.setText("举报");
            }
        }

        mBinding.tvReplay.setOnClickListener(v -> {
            if (selectDynamicListener == null) return;
            selectDynamicListener.onReply();
            dismiss();
        });
        mBinding.tvCancel.setOnClickListener(v -> {
            dismiss();
        });
        mBinding.tvReport.setOnClickListener(v -> {
            if (selectDynamicListener == null) return;
            selectDynamicListener.onReport();
            dismiss();
        });
    }

    public void setChooseDynamicCommentListener(SelectDynamicCommentListener selectDynamicListener) {
        this.selectDynamicListener = selectDynamicListener;
    }

    public interface SelectDynamicCommentListener {
        void onReply();

        void onReport();

        void onDelete();
    }
}
