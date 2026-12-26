package com.benben.frame.wallet.activity;

import android.util.Log;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.utils.TextUtils;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.adapter.WithdrawalRecordsAdapter;
import com.benben.frame.wallet.bean.WithdrawRecordsBean;
import com.benben.frame.wallet.databinding.ActivityWaithdrawDetailBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.benben.widget.ToolBarView;
import com.bigkoo.pickerview.builder.TimePickerBuilder;
import com.bigkoo.pickerview.listener.CustomListener;
import com.bigkoo.pickerview.view.TimePickerView;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.TimeUtils;
import com.contrarywind.view.WheelView;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * @Author : mi
 * @Time : On 2021/6/7 11:34
 * @Description : WaithdrawDetailActivity
 */
@Route(path = RoutePathCommon.ACTIVITY_WITHDRAW_DETAIL)
public class WithdrawDetailActivity extends BaseMVPActivity<ActivityWaithdrawDetailBinding> implements OnRefreshLoadMoreListener {
    private int            selectYear  = 0;
    private int            selectMonth = 0;
    private WithdrawalRecordsAdapter mAdapter;
    private int page = 1;
    private TimePickerView mPvTime;
    private List<WithdrawRecordsBean.Records> dataList = new ArrayList<>();

    @Override
    protected int onLayoutId() {
        return R.layout.activity_waithdraw_detail;
    }

    @Override
    protected void onInitView() {

//        Date nowDate = TimeUtils.getNowDate();
//        Calendar calendar = Calendar.getInstance();
//        calendar.setTime(nowDate);
//        selectYear = calendar.get(Calendar.YEAR);
//        selectMonth = calendar.get(Calendar.MONTH) + 1; // 注意：月份是从 0 开始的，所以需要加 1

        initAdapter();
        getList();
        initTime();
    }


    @Override
    protected void onEvent() {
        mBinding.bar.setOnRightClick(new ToolBarView.OnToolBarClick() {
            @Override
            public void rightClick() {
                mPvTime.show();
            }
        });
    }

    private void initAdapter() {
        mBinding.srf.setOnRefreshLoadMoreListener(this);
        mBinding.rvContent.setLayoutManager(new LinearLayoutManager(this));
        mAdapter = new WithdrawalRecordsAdapter(this);
        mBinding.rvContent.setAdapter(mAdapter);
    }

    private void getList() {

        Map<String, Object> params = new HashMap<>();
        params.put("pageNo", page);
        params.put("pageSize", BaseRequestApi.PAGE_SIZE);
        if (!TextUtils.isEmpty(getTime())){
            params.put("dateTime", getTime());
        }

        mPresenter.addPost2(BaseRequestApi.URL_ACCOUNT_BILL, params, new ICallback<WithdrawRecordsBean>() {

            @Override
            public void onSuccess(WithdrawRecordsBean response) {
                mBinding.srf.finishRefresh();
                mBinding.srf.finishLoadMore();

                List<WithdrawRecordsBean.Records> list = response.getRows();
                if (list != null) {
                    dataList.addAll(list);
                }

                mAdapter.setList(dataList);

                if (dataList.size() > 0) {
                    mBinding.noData.setVisibility(View.GONE);
                } else {
                    mBinding.noData.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });

    }

    private String getTime() {
        if (selectYear == 0 || selectMonth == 0){
            return  "";
        }
        String timeText;
        if (selectMonth < 10) {
            timeText = selectYear + "-0" + selectMonth;
        } else {
            timeText = selectYear + "-" + selectMonth;
        }
        return timeText;
    }

    @Override
    public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
        page = page + 1;
        getList();
    }

    @Override
    public void onRefresh(@NonNull RefreshLayout refreshLayout) {
        page = 1;
        dataList.clear();
        getList();
    }

    /**
     * 初始化时间选择器
     */
    private void initTime() {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.YEAR, 2000);
        cal.set(Calendar.MONTH, 1);
        cal.set(Calendar.DATE, 1);

        Calendar endDate = Calendar.getInstance();
        endDate.set(Calendar.YEAR, endDate.get(Calendar.YEAR));

        //时间选择器
        mPvTime = new TimePickerBuilder(mActivity, (date, v) -> {//选中事件回调
            SimpleDateFormat formatter_year = new SimpleDateFormat("yyyy-MM");
            String year_str = formatter_year.format(date);
            try {
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(date);

                selectYear = calendar.get(Calendar.YEAR);
                selectMonth = calendar.get(Calendar.MONTH) + 1; // 注意：月份是从 0 开始的，所以需要加 1

                page = 1;
                getList();
            } catch (Exception e) {
            }
        }).setType(new boolean[]{true, true, false, false, false, false})
                .setRangDate(cal, endDate)
                .setDate(endDate)
                .setTextColorOut(getResources().getColor(R.color.future_text_secondary)) // 设置外部区域的色值
                .setTextColorCenter(getResources().getColor(R.color.white))
                .setLabel("", "", "", "", "", "")//默认设置为年月日时分秒
                .setOutSideCancelable(true)//点击屏幕，点在控件外部范围时，是否取消显示
                .setBgColor(ColorUtils.getColor(R.color.color_0F0F11))
                .setLayoutRes(R.layout.pickerview_custom_time, new CustomListener() {
                    @Override
                    public void customLayout(View v) {
                        TextView tvSubmit = (TextView) v.findViewById(R.id.tv_finish);
                        tvSubmit.setOnClickListener(v12 -> {
                            mPvTime.returnData();
                            mPvTime.dismiss();
                        });
                        TextView tvCancel = (TextView) v.findViewById(R.id.tv_cancel);
                        tvCancel.setOnClickListener(v1 -> mPvTime.dismiss());
                    }
                }).setDividerColor(getResources().getColor(R.color.color_0F0F11))// 设置分割线的颜色 不让显示分割线
                .build();
    }


}

