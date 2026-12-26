package com.example.family_lib.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;

import com.benben.basecommon.BenBenTools;
import com.benben.mvp.BaseMVPFragment;
import com.blankj.utilcode.util.ToastUtils;
import com.example.family_lib.R;
import com.example.family_lib.databinding.FragmentGuildTimeCustomBinding;
import com.haibin.calendarview.Calendar;
import com.haibin.calendarview.CalendarView;

public class GuildTimeCustomFragment extends BaseMVPFragment<FragmentGuildTimeCustomBinding>  {

    private int mYear; //年
    private int mMonth; //月
    private String mLeftDate;//开始日期
    private String mRightDate;//结束日期

    private OnClickListener onClickListener;

    public void setOnClickListener(OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    public interface OnClickListener {
        void onClick(String startTime,String endTime);
    }

    public static GuildTimeCustomFragment instance() {
        Bundle args = new Bundle();
        GuildTimeCustomFragment fragment = new GuildTimeCustomFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    protected void onInitView() {
        initCalendar();

        mYear = mBinding.calendarView.getCurYear();
        mMonth = mBinding.calendarView.getCurMonth();
        mBinding.tvTime.setText(mYear + getContext().getResources().getString(com.benben.frame.wallet.R.string.year)
                + mMonth + getContext().getResources().getString(com.benben.frame.wallet.R.string.month));
    }

    @Override
    protected void onEvent() {
        click(mBinding.ivLaterYear, o -> {
            //上年
            if (mBinding.calendarView.isYearSelectLayoutVisible()) {
                mYear = mYear - 1;
                mBinding.calendarView.scrollToYear(mYear);
            } else {
                mBinding.calendarView.showYearSelectLayout(mYear);
            }
        });
        click(mBinding.ivLastMonth, o -> {
            //上月
            mBinding.calendarView.scrollToPre();
        });
        click(mBinding.ivLaterMonth, o -> {
            //后月
            mBinding.calendarView.scrollToNext();
        });
        click(mBinding.ivLastYear, o -> {
            //后年
            if (mBinding.calendarView.isYearSelectLayoutVisible()) {
                mYear = mYear + 1;
                mBinding.calendarView.scrollToYear(mYear);
            } else {
                mBinding.calendarView.showYearSelectLayout(mYear);
            }
        });
    }

    private void initCalendar() {
        mBinding.calendarView.setOnCalendarRangeSelectListener(new CalendarView.OnCalendarRangeSelectListener() {
            @Override
            public void onCalendarSelectOutOfRange(Calendar calendar) {

            }

            @Override
            public void onSelectOutOfRange(Calendar calendar, boolean isOutOfMinRange) {
                ToastUtils.showShort( calendar.toString() + (isOutOfMinRange ? "小于最小选择范围" : "超过最大选择范围"));
            }

            @Override
            public void onCalendarRangeSelect(Calendar calendar, boolean isEnd) {
                String mMonth;
                if (calendar.getMonth() < 10) {
                    mMonth = "0" + calendar.getMonth();
                } else {
                    mMonth = "" + calendar.getMonth();
                }
                String mDay;
                if (calendar.getDay() < 10) {
                    mDay = "0" + calendar.getDay();
                } else {
                    mDay = "" + calendar.getDay();
                }
                if (!isEnd) {//开始日期
                    mLeftDate = mYear + "-" + mMonth + "-" + mDay;
//                    WEEK[calendar.getWeek()] //星期几
                } else {//结束日期
                    mRightDate = mYear + "-" + mMonth + "-" + mDay;
//                    WEEK[calendar.getWeek()] //星期几
                    if (onClickListener != null) {
                        onClickListener.onClick(mLeftDate, mRightDate);
                    }
                }
            }
        });
        mBinding.calendarView.setOnYearChangeListener(new CalendarView.OnYearChangeListener() {
            @Override
            public void onYearChange(int year) {
                //切换后返回年
                mYear = year;
                mBinding.tvTime.setText(mYear + getContext().getResources().getString(com.benben.frame.wallet.R.string.year) + mMonth +
                        getContext().getResources().getString(com.benben.frame.wallet.R.string.month));
            }
        });
        mBinding.calendarView.setOnMonthChangeListener(new CalendarView.OnMonthChangeListener() {
            @Override
            public void onMonthChange(int year, int month) {
                //切换后返回年月
                mYear = year;
                mMonth = month;
                mBinding.tvTime.setText(mYear +getContext().getResources().getString(com.benben.frame.wallet.R.string.year)
                        + mMonth + getContext().getResources().getString(com.benben.frame.wallet.R.string.month));
            }
        });
        //设置日期拦截事件，当前有效
        mBinding.calendarView.setOnCalendarInterceptListener(new CalendarView.OnCalendarInterceptListener() {
            @Override
            public boolean onCalendarIntercept(Calendar calendar) {
                return false;
            }

            @Override
            public void onCalendarInterceptClick(Calendar calendar, boolean isClick) {
                ToastUtils.showShort( calendar.toString() + (isClick ? "拦截不可点击" : "拦截设定为无效日期"));
            }
        });


        Log.e("getSelectRangeMin:", String.format("min range = %s", mBinding.calendarView.getMinSelectRange()));
        Log.e("getSelectRangeMax:", String.format("min range = %s", mBinding.calendarView.getMaxSelectRange()));
    }


    @Override
    protected int onLayoutId() {
        return R.layout.fragment_guild_time_custom;
    }
}