package com.benben.frame.base.pop;

import android.content.Context;
import android.util.Log;
import android.view.Gravity;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;

import com.benben.frame.base.R;
import com.benben.frame.base.databinding.PopSelectDynamicBinding;
import com.benben.frame.base.manager.AccountManger;

import razerdp.basepopup.BasePopupWindow;

public class ChooseDynamicPop extends BasePopupWindow {
    PopSelectDynamicBinding mBinding;
    public SelectDynamicListener selectDynamicListener;
    public String userId;

    public ChooseDynamicPop(Context context, String userId) {
        super(context);
        this.userId = userId;

        setPopupGravity(Gravity.BOTTOM);
        setContentView(R.layout.pop_select_dynamic);

    }


    @Override
    public void onViewCreated(@NonNull View contentView) {
        super.onViewCreated(contentView);
        mBinding = DataBindingUtil.bind(getContentView());

        Log.e("ywh", "userId----" + userId + "      " + AccountManger.getInstance().getUserInfo().getUserId());
        if (userId.equals(AccountManger.getInstance().getUserInfo().getUserId())) {
            mBinding.tvReport.setText("删除");
        } else {
            mBinding.tvReport.setText("举报");
        }


        mBinding.tvCancel.setOnClickListener(v -> {
            dismiss();
        });
        mBinding.tvReport.setOnClickListener(v -> {
            if (selectDynamicListener == null) return;
            selectDynamicListener.onReport();
        });
    }

    public void setChooseDynamicListener(SelectDynamicListener selectDynamicListener) {
        this.selectDynamicListener = selectDynamicListener;
    }

    public interface SelectDynamicListener {

        void onReport();
    }
}
