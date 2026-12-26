package com.benben.frame.user.pop;

import android.content.Context;
import android.view.Gravity;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;

import com.benben.frame.base.pop.BasePopup;
import com.benben.frame.user.R;
import com.benben.frame.user.bean.UserReliveStatusBean;
import com.benben.frame.user.databinding.PopDynamicMoreBinding;
import com.blankj.utilcode.util.ObjectUtils;

public class DynamicMorePop extends BasePopup {
    private final UserReliveStatusBean userReliveStatusBean;
    private PopDynamicMoreBinding mBinding;
    private int shielding;

    public DynamicMorePop(Context context, int shielding, UserReliveStatusBean userReliveStatusBean) {
        super(context);
        this.shielding = shielding;
        this.userReliveStatusBean = userReliveStatusBean;
        setPopupGravity(Gravity.BOTTOM);
        setContentView(createPopupById(R.layout.pop_dynamic_more));

    }


    @Override
    public void onViewCreated(@NonNull View contentView) {
        super.onViewCreated(contentView);
        mBinding = DataBindingUtil.bind(getContentView());
        if (shielding == 0) {
            mBinding.tvAddBlack.setText("拉黑");
        } else {
            mBinding.tvAddBlack.setText("取消拉黑");
        }
        mBinding.tvReport.setOnClickListener(v -> {
            dynamicMoreListener.onReport();
        });

        mBinding.tvAddBlack.setOnClickListener(v -> {
            dynamicMoreListener.onAddBlack();
        });

        mBinding.tvCancel.setOnClickListener(v -> {
            dismiss();
        });
        if (ObjectUtils.isNotEmpty(userReliveStatusBean)) {
            int status = userReliveStatusBean.getStatus();//0.无挚友，1.挚友，2.取消挚友冷静期）
            if (status == 2) {
                String surplusDuration = userReliveStatusBean.getSurplusDuration();
                mBinding.tvDisarmRelation.setText(String.format("取消解除挚友关系(%s)", surplusDuration));
            } else if (status == 1) {
                mBinding.tvDisarmRelation.setText("解除挚友关系");
            }
            mBinding.tvDisarmRelation.setVisibility(status > 0 ? View.VISIBLE : View.GONE);
            mBinding.view.setVisibility(status > 0 ? View.VISIBLE : View.GONE);
        }
        mBinding.tvDisarmRelation.setOnClickListener(v -> {
            if (dynamicMoreListener != null && userReliveStatusBean != null) {
                dynamicMoreListener.onRelieve(userReliveStatusBean);
                dismiss();
            }
        });
    }

    private DynamicMoreListener dynamicMoreListener;

    public void setDynamicMoreListener(DynamicMoreListener relieveBlackListener) {
        this.dynamicMoreListener = relieveBlackListener;
    }

    public interface DynamicMoreListener {
        void onReport();

        void onAddBlack();

        void onRelieve(UserReliveStatusBean userReliveStatusBean);
    }

}
