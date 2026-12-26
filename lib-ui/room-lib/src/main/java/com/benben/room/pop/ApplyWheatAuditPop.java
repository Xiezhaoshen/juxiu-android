package com.benben.room.pop;

import android.content.Context;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.room.R;
import com.benben.room.databinding.PopApplyWheatAuditBinding;
import com.lxj.xpopup.core.CenterPopupView;

/**
 * 申请上麦/邀请pk/邀请上麦
 */
public class ApplyWheatAuditPop extends CenterPopupView {

    private final OnApplyListener listener;
    private com.benben.room.databinding.PopApplyWheatAuditBinding mBinding;

    public ApplyWheatAuditPop(@NonNull Context context, OnApplyListener listener) {
        super(context);
        this.listener = listener;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_apply_wheat_audit;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopApplyWheatAuditBinding.bind(getPopupImplView());
        mBinding.tvCancel.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.refuse();
                }
            }
        });
        mBinding.tvConfirm.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.agree();
                }
            }
        });
    }

    public interface OnApplyListener {
        void refuse();

        void agree();
    }
}
