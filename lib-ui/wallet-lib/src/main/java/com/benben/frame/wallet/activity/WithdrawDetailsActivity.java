package com.benben.frame.wallet.activity;

import android.view.View;
import android.widget.TextView;

import androidx.viewpager.widget.ViewPager;

import com.benben.basecommon.recycle.BaseFragmentAdapter;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.fragment.WithdrawDetailsFragment;
import com.benben.frame.wallet.databinding.ActivityWithdrawDetailsBinding;
import com.benben.mvp.BaseMVPActivity;
import com.bigkoo.pickerview.builder.TimePickerBuilder;
import com.bigkoo.pickerview.listener.CustomListener;
import com.bigkoo.pickerview.listener.OnTimeSelectListener;
import com.bigkoo.pickerview.view.TimePickerView;
import com.blankj.utilcode.util.TimeUtils;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/**
 * 消费明细
 */
public class WithdrawDetailsActivity extends BaseMVPActivity<ActivityWithdrawDetailsBinding> {

    private int mType = 0;//
    // 生日选择器
    private TimePickerView mPvTime;
    private BaseFragmentAdapter mFragmentAdapter;

    int selectYear=0;
    int selectMonth=0;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_withdraw_details;
    }

    @Override
    protected void onInitView() {
        Date nowDate = TimeUtils.getNowDate();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(nowDate);

        selectYear = calendar.get(Calendar.YEAR);
        selectMonth = calendar.get(Calendar.MONTH) + 1; // 注意：月份是从 0 开始的，所以需要加 1
        SimpleDateFormat formatter_year = new SimpleDateFormat("yyyy-MM");
        String year_str = formatter_year.format(nowDate);
        mBinding.tvTime.setText(year_str+"");

        initViewPager();
        initTime();


    }

    private void initViewPager() {

        WithdrawDetailsFragment fragment =   WithdrawDetailsFragment.getInstance(1,selectYear,selectMonth);
        WithdrawDetailsFragment  fragment1 = WithdrawDetailsFragment.getInstance(2,selectYear,selectMonth);
        WithdrawDetailsFragment  fragment2 = WithdrawDetailsFragment.getInstance(3,selectYear,selectMonth);
        WithdrawDetailsFragment  fragment3 = WithdrawDetailsFragment.getInstance(4,selectYear,selectMonth);

        mFragmentAdapter = new BaseFragmentAdapter(getSupportFragmentManager());
        mBinding.vpContent.setAdapter(mFragmentAdapter);
        mBinding.vpContent.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
                mType = position;
                 switch (position) {
                                case 0:
                                    fragment.selectData(selectYear,selectMonth);
                                    break;
                                case 1:
                                    fragment1.selectData(selectYear,selectMonth);
                                    break;
                                case 2:
                                    fragment2.selectData(selectYear,selectMonth);
                                    break;
                                case 3:
                                    fragment3.selectData(selectYear,selectMonth);
                                    break;

                            }
            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });



        mFragmentAdapter.add(fragment);
        mFragmentAdapter.add(fragment1);
        mFragmentAdapter.add(fragment2);
        mFragmentAdapter.add(fragment3);

        mFragmentAdapter.notifyDataSetChanged();
        mBinding.vpContent.setOffscreenPageLimit(3);
        mBinding.tab.setViewPager(mBinding.vpContent,  getResources().getStringArray(R.array.wallet_detail_tab));


    }

    @Override
    protected void onEvent() {
             click(mBinding.llTime, o -> {  //时间筛选
                 mPvTime.show();

                });

    }
    /**
     * 初始化时间选择器
     */
    private void initTime() {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.YEAR, 1950);
        cal.set(Calendar.MONTH, 1);
        cal.set(Calendar.DATE, 1);

        Calendar endDate = Calendar.getInstance();
        endDate.set(Calendar.YEAR, endDate.get(Calendar.YEAR) );

        //时间选择器
        mPvTime = new TimePickerBuilder(this, new OnTimeSelectListener() {
            @Override
            public void onTimeSelect(Date date, View v) {//选中事件回调
               SimpleDateFormat formatter_year = new SimpleDateFormat("yyyy-MM");
                 String year_str = formatter_year.format(date);


                try {

                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime(date);

                    selectYear = calendar.get(Calendar.YEAR);
                    selectMonth = calendar.get(Calendar.MONTH) + 1; // 注意：月份是从 0 开始的，所以需要加 1
                   mBinding.tvTime.setText(year_str+"");

                } catch (Exception e) {

                }

//                if (mBinding.tvBirthday != null) {
//                    mBinding.tvBirthday.setText(year_str);
//                }
            }
        }).setType(new boolean[]{true, true, false, false, false, false})
                .setRangDate(cal, endDate)
                .setDate(endDate)
                .setTextColorOut(getResources().getColor(R.color.future_text_secondary)) // 设置外部区域的色值
                .setLabel("年",  "月", getString(R.string.day),
                        "", "", "")//默认设置为年月日时分秒
                .setOutSideCancelable(true)//点击屏幕，点在控件外部范围时，是否取消显示
                .setLayoutRes(R.layout.pickerview_custom_time, new CustomListener() {
                    @Override
                    public void customLayout(View v) {
                        TextView tvSubmit = (TextView) v.findViewById(R.id.tv_finish);
                        tvSubmit.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                mPvTime.returnData();
                                mPvTime.dismiss();
                            }
                        });
                        TextView tvCancel = (TextView) v.findViewById(R.id.tv_cancel);
                        tvCancel.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                mPvTime.dismiss();
                            }
                        });
                    }
                })
                .setDividerColor(getResources().getColor(R.color.color_FFFFFF)) // 设置分割线的颜色 不让显示分割线
                .build();
    }


}