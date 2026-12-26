package com.benben.dialog;

import android.content.Context;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.widget.R;
import com.benben.widget.databinding.PopColumnDateLayoutBinding;
import com.github.gzuliyujiang.wheelpicker.annotation.DateMode;
import com.github.gzuliyujiang.wheelpicker.contract.DateFormatter;
import com.github.gzuliyujiang.wheelpicker.entity.DateEntity;
import com.lxj.xpopup.core.BottomPopupView;

public class SelectDatePop extends BottomPopupView {
    private OnDatePickedListener mListener;

    public SelectDatePop(@NonNull Context context, OnDatePickedListener listener) {
        super(context);
        mListener = listener;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_column_date_layout;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        PopColumnDateLayoutBinding mBinding = PopColumnDateLayoutBinding.bind(getPopupImplView());
        mBinding.dateWheel.setDateMode(DateMode.YEAR_MONTH_DAY);
        mBinding.dateWheel.setDateFormatter(new DateFormatter() {
            @Override
            public String formatYear(int year) {
                return year + "";
            }

            @Override
            public String formatMonth(int month) {
                return month + "";
            }

            @Override
            public String formatDay(int day) {
                return day + "";
            }
        });
        mBinding.dateWheel.setDateLabel("年", "月", "日");
        DateEntity starTime = DateEntity.target(DateEntity.today().getYear() - 65, 1, 1);
        DateEntity endTime = DateEntity.target(DateEntity.today().getYear() - 18, DateEntity.today().getMonth(), DateEntity.today().getDay());
        DateEntity defaultTime = DateEntity.today();
        mBinding.dateWheel.setRange(starTime, endTime, defaultTime);
        mBinding.tvSubmit.setOnClickListener(view -> {
            String yearStr = String.valueOf(mBinding.dateWheel.getSelectedYear());
            int month = mBinding.dateWheel.getSelectedMonth();
            int day = mBinding.dateWheel.getSelectedDay();
            String monthStr = String.format("%02d", month);
            String dayStr = String.format("%02d", day);
            String birthday = yearStr + "-" + monthStr + "-" + dayStr;
            if (mListener != null) {
                mListener.onDatePicked(birthday);
                dismiss();
            }
        });
        mBinding.tvCancel.setOnClickListener(view -> dismiss());
    }

    public interface OnDatePickedListener {
        void onDatePicked(String date);
    }
}
