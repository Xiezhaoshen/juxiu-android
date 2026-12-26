package com.example.family_lib.pop;

import android.content.Context;
import android.view.Gravity;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;

import com.benben.frame.base.R;
import com.benben.frame.base.databinding.PopDynamicDeleteBinding;
import com.benben.frame.base.databinding.PopSelectTimeBinding;
import com.benben.frame.base.pop.BasePopup;


public class SelectTimePop extends BasePopup {

    private PopSelectTimeBinding mBinding;

    public SelectTimePop(Context context) {
        super(context);

        setPopupGravity(Gravity.BOTTOM);
        setContentView(createPopupById(R.layout.pop_select_time));

    }


    @Override
    public void onViewCreated(@NonNull View contentView) {
        super.onViewCreated(contentView);
        mBinding = DataBindingUtil.bind(getContentView());

        //时间类型（1.本日，2.本周，3.本月）
        mBinding.tvDay.setOnClickListener(v -> {
            selectTimeListener.onTime(1,"本日");
            dismiss();
        });
        mBinding.tvWeek.setOnClickListener(v -> {
            selectTimeListener.onTime(2,"本周");
            dismiss();
        });
        mBinding.tvMonth.setOnClickListener(v -> {
            selectTimeListener.onTime(3,"本月");
            dismiss();
        });
    }

    private SelectTimeListener selectTimeListener;
    public void setSelectTimeListener(SelectTimeListener selectTimeListener){
        this.selectTimeListener = selectTimeListener;
    }

    public interface SelectTimeListener{
        void onTime(int type,String time);
    }
}
