package com.example.family_lib.fragment;

import android.os.Bundle;
import android.view.View;
import com.benben.basecommon.common.DateUtils;
import com.benben.mvp.BaseMVPFragment;
import com.example.family_lib.R;
import com.example.family_lib.bean.GuildTimeBean;
import com.example.family_lib.databinding.FragmentGuildTimeBinding;
import com.github.gzuliyujiang.wheelpicker.entity.DateEntity;
import com.github.gzuliyujiang.wheelview.contract.OnWheelChangedListener;
import com.github.gzuliyujiang.wheelview.widget.WheelView;

import java.util.ArrayList;
import java.util.List;

/**
 * 礼物列表
 */
public class GuildTimeFragment extends BaseMVPFragment<FragmentGuildTimeBinding> {

    //0年月日
    //1年月周
    //2年月
    //3年季度
    //4年
    private int mType = 0;
    private List<GuildTimeBean> mYearList = new ArrayList<>();
    private List<GuildTimeBean> mMonthList = new ArrayList<>();
    private List<GuildTimeBean> mDayList = new ArrayList<>();
    private List<GuildTimeBean> mWeekList = new ArrayList<>();
    private List<GuildTimeBean> mQuarterList = new ArrayList<>();
    private int mCurrentYear = DateEntity.today().getYear();
    private int mCurrentMonth = DateEntity.today().getMonth();
    private int mCurrentDay = DateEntity.today().getDay();

    private int mSelectYear = 0;
    private int mSelectMonth = 0;
    private int mSelectDay = 0;
    private int mSelectWeek = 0;
    private int mSelectQuarter = 0;

    private OnClickListener onClickListener;

    public void setOnClickListener(OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    public interface OnClickListener {
        void onClick(String startTime,String endTime);
    }


    public static GuildTimeFragment instance(int type) {
        Bundle args = new Bundle();
        GuildTimeFragment fragment = new GuildTimeFragment();
        args.putInt("type", type);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    protected void onInitView() {
        mType = getArguments().getInt("type");
        initDataList();
        initWheel();
    }

    private void initDataList() {
        mYearList.clear();
        for (int i = 1945; i <= mCurrentYear; i++) {
            mYearList.add(new GuildTimeBean(i, i + "年"));
        }

        mMonthList = getMonthList(mCurrentYear);
        mDayList = getDayList(mCurrentYear, mCurrentMonth);
        mWeekList = getWeekList(mCurrentYear, mCurrentMonth);
        mQuarterList = getQuarterList(mCurrentYear);
    }

    private List<GuildTimeBean> getMonthList(int year) {
        mMonthList.clear();
        if (year == mCurrentYear) {
            for (int i = 1; i <= mCurrentMonth; i++) {
                mMonthList.add(new GuildTimeBean(i, i + "月"));
            }
        } else {
            for (int i = 1; i <= 12; i++) {
                mMonthList.add(new GuildTimeBean(i, i + "月"));
            }
        }

        return mMonthList;
    }

    private List<GuildTimeBean> getDayList(int year, int month) {
        mDayList.clear();
        if (year == mCurrentYear && month == mCurrentMonth) {

            for (int i = 1; i <= mCurrentDay; i++) {
                mDayList.add(new GuildTimeBean(i, i + "日"));
            }
        } else {
            for (int i = 1; i <= DateUtils.getMonthMaxDay(year, month); i++) {
                mDayList.add(new GuildTimeBean(i, i + "日"));
            }
        }

        return mDayList;
    }

    private List<GuildTimeBean> getWeekList(int year, int month) {
        mWeekList.clear();
        if (year == mCurrentYear && month == mCurrentMonth) {
            if (DateUtils.getCurrentWeekOfYear() >= 1) {
                mWeekList.add(new GuildTimeBean(1, "第一周","01","07"));
            }
            if (DateUtils.getCurrentWeekOfYear() >= 2) {
                mWeekList.add(new GuildTimeBean(2, "第二周","08","14"));
            }
            if (DateUtils.getCurrentWeekOfYear() >= 3) {
                mWeekList.add(new GuildTimeBean(3, "第三周","15","21"));
            }
            if (DateUtils.getCurrentWeekOfYear() >= 4) {
                mWeekList.add(new GuildTimeBean(4, "第四周","22","28"));
            }
            if (DateUtils.getCurrentWeekOfYear() >= 5) {
                mWeekList.add(new GuildTimeBean(5, "第五周","29",DateUtils.getMonthMaxDay(year, month)+""));
            }
        } else {
            mWeekList.add(new GuildTimeBean(1, "第一周","01","07"));
            mWeekList.add(new GuildTimeBean(2, "第二周","08","14"));
            mWeekList.add(new GuildTimeBean(3, "第三周","15","21"));
            mWeekList.add(new GuildTimeBean(4, "第四周","22","28"));

            if (DateUtils.getWeekCount(year, month) >= 5) {
                mWeekList.add(new GuildTimeBean(5, "第五周","29",DateUtils.getMonthMaxDay(year, month)+""));
            }
        }

        return mWeekList;
    }

    private List<GuildTimeBean> getQuarterList(int year) {
        mQuarterList.clear();
        if (year == mCurrentYear) {
            if (DateUtils.getCurrentQuarter() >= 1) {
                mQuarterList.add(new GuildTimeBean(1, "第一季度","01-01","03-"+DateUtils.getMonthMaxDay(year,3)));
            }
            if (DateUtils.getCurrentQuarter() >= 2) {
                mQuarterList.add(new GuildTimeBean(2, "第二季度","04-01","06-"+DateUtils.getMonthMaxDay(year,6)));
            }
            if (DateUtils.getCurrentQuarter() >= 3) {
                mQuarterList.add(new GuildTimeBean(3, "第三季度","07-01","09-"+DateUtils.getMonthMaxDay(year,9)));
            }
            if (DateUtils.getCurrentQuarter() >= 4) {
                mQuarterList.add(new GuildTimeBean(4, "第四季度","10-01","12-"+DateUtils.getMonthMaxDay(year,12)));
            }
        } else {
            mQuarterList.add(new GuildTimeBean(1, "第一季度","01-01","03-"+DateUtils.getMonthMaxDay(year,3)));
            mQuarterList.add(new GuildTimeBean(2, "第二季度","04-01","06-"+DateUtils.getMonthMaxDay(year,6)));
            mQuarterList.add(new GuildTimeBean(3, "第三季度","07-01","09-"+DateUtils.getMonthMaxDay(year,9)));
            mQuarterList.add(new GuildTimeBean(4, "第四季度","10-01","12-"+DateUtils.getMonthMaxDay(year,12)));
        }

        return mQuarterList;
    }

    //0年月日
    //1年月周
    //2年月
    //3年季度
    //4年
    private void initWheel() {
        mBinding.wheelYear.setData(getValueList(mYearList), mYearList.size() - 1);
        mBinding.wheelMonth.setData(getValueList(mMonthList), mMonthList.size() - 1);
        mBinding.wheelDay.setData(getValueList(mDayList), mDayList.size() - 1);
        mBinding.wheelWeek.setData(getValueList(mWeekList), mWeekList.size() - 1);
        mBinding.wheelQuarter.setData(getValueList(mQuarterList), mQuarterList.size() - 1);

        boolean isShowMonth = mType == 0 || mType == 1 || mType == 2;
        mBinding.wheelMonth.setVisibility(isShowMonth ? View.VISIBLE : View.GONE);

        mBinding.wheelDay.setVisibility(mType == 0 ? View.VISIBLE : View.GONE);
        mBinding.wheelWeek.setVisibility(mType == 1 ? View.VISIBLE : View.GONE);
        mBinding.wheelQuarter.setVisibility(mType == 3 ? View.VISIBLE : View.GONE);

        mSelectYear = mYearList.size() - 1;
        mSelectMonth = mMonthList.size() - 1;
        mSelectDay = mDayList.size() - 1;
        mSelectWeek = mWeekList.size() - 1;
        mSelectQuarter = mQuarterList.size() - 1;

        initListener(mBinding.wheelYear,1);
        initListener(mBinding.wheelMonth,2);
        initListener(mBinding.wheelDay,3);
        initListener(mBinding.wheelWeek,4);
        initListener(mBinding.wheelQuarter,5);

        setTime();
    }

    private List<String> getValueList(List<GuildTimeBean> list) {
        List<String> keyList = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            keyList.add(list.get(i).getValue());
        }

        return keyList;
    }

    private void initListener(WheelView view,int type) {
        view.setOnWheelChangedListener(new OnWheelChangedListener(){

            @Override
            public void onWheelScrolled(WheelView view, int offset) {

            }

            @Override
            public void onWheelSelected(WheelView view, int position) {
                switch (type){
                    case 1:
                        mSelectYear=position;
                        break;
                    case 2:
                        mSelectMonth=position;
                        break;
                    case 3:
                        mSelectDay=position;
                        break;
                    case 4:
                        mSelectWeek=position;
                        break;
                    case 5:
                        mSelectQuarter=position;
                        break;
                }

                int yearKey=mYearList.get(mSelectYear).getKey();
                int monthKey=mMonthList.get(mSelectMonth).getKey();

                List<String> monthList=getValueList(getMonthList(yearKey));
                List<String> dayList=getValueList(getDayList(yearKey,monthKey));

                if(type==1){
                    mBinding.wheelMonth.setData(monthList,0);
                    mBinding.wheelQuarter.setData(getValueList(getQuarterList(yearKey)),0);

                    mSelectMonth =0;
                    mSelectQuarter =0;
                }

                if(type==1||type==2){
                    mBinding.wheelDay.setData(dayList,0);
                    mBinding.wheelWeek.setData(getValueList(getWeekList(yearKey,monthKey)),0);

                    mSelectDay=0;
                    mSelectWeek=0;
                }

                setTime();
            }

            @Override
            public void onWheelScrollStateChanged(WheelView view, int state) {

            }

            @Override
            public void onWheelLoopFinished(WheelView view) {

            }
        });
    }

    //0年月日
    //1年月周
    //2年月
    //3年季度
    //4年
    private void setTime(){
        int year=mYearList.get(mSelectYear).getKey();
        int month=mMonthList.get(mSelectMonth).getKey();
        int day=mDayList.get(mSelectDay).getKey();
        String startWeek=mWeekList.get(mSelectWeek).getStart();
        String endWeek=mWeekList.get(mSelectWeek).getEnd();
        String startQuarter=mQuarterList.get(mSelectQuarter).getStart();
        String endQuarter=mQuarterList.get(mSelectQuarter).getEnd();

        if(onClickListener!=null){
            if(mType==0){
                onClickListener.onClick(year+"-"+month+"-"+day,year+"-"+month+"-"+day);
            }else if(mType==1){
                onClickListener.onClick(year+"-"+month+"-"+startWeek,year+"-"+month+"-"+endWeek);
            }else if(mType==2){
                onClickListener.onClick(year+"-"+month,year+"-"+month);
            }else if(mType==3){
                onClickListener.onClick(year+"-"+startQuarter,year+"-"+endQuarter);
            }else if(mType==4){
                onClickListener.onClick(year+"",year+"");
            }
        }
    }

    @Override
    protected void onEvent() {

    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_guild_time;
    }
}
