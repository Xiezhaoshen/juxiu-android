package com.benben.frame.wallet.fragment;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.UserInfo;
import com.benben.frame.base.commonRequest.AgreementUtils;
import com.benben.frame.base.commonRequest.UserRequestUtils;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.base.utils.AuditVersionHelper;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.activity.ExchangeRoseActivity;
import com.benben.frame.wallet.activity.RechargeActivity;
import com.benben.frame.wallet.adapter.WithdrawDetailsAdapter;
import com.benben.frame.wallet.bean.ShouyiBean;
import com.benben.frame.wallet.databinding.FragmentWithdrawCoinsDetailsBinding;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.noHttp.core.ICallback;
import com.bigkoo.pickerview.builder.TimePickerBuilder;
import com.bigkoo.pickerview.listener.CustomListener;
import com.bigkoo.pickerview.view.TimePickerView;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.TimeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 创建日期   2025/3/17 10:41
 *
 * @author bcai
 * @类说明
 */
public class UserWalletCoinsFragment extends BaseMVPFragment<FragmentWithdrawCoinsDetailsBinding> {

    private int selectYear = 0;
    private int selectMonth = 0;
    private int selectDay = 0;
    private int inOut = 0;
    private TimePickerView mPvTime;
    private WithdrawDetailsAdapter withdrawDetailsAdapter;
    private int pageNum = 1;

    public static UserWalletCoinsFragment getInstance() {
        UserWalletCoinsFragment fragment = new UserWalletCoinsFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_withdraw_coins_details;
    }

    @Override
    public void onResume() {
        super.onResume();
        UserRequestUtils.getInstance(mPresenter).getUserInfo(AccountManger.getInstance().getUserId(), new ICallback<UserInfo>(false) {
            @Override
            public void onSuccess(UserInfo response) {
                AccountManger.getInstance().setUserInfo(response);

                mBinding.tvUserDiamond.setText(response.getBeDiamondNum());
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    @Override
    protected void onInitView() {
        Date nowDate = TimeUtils.getNowDate();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(nowDate);

        selectYear = calendar.get(Calendar.YEAR);
        selectMonth = calendar.get(Calendar.MONTH) + 1; // 注意：月份是从 0 开始的，所以需要加 1
        selectDay = calendar.get(Calendar.DAY_OF_MONTH);
        SimpleDateFormat formatter_year = new SimpleDateFormat("yyyy-MM");
        String year_str = formatter_year.format(nowDate);
        mBinding.tvTime.setText(year_str + "");

        initAdapter();
        initTime();
        // 审核版隐藏充值入口（下游为微信/支付宝）
        AuditVersionHelper.check(isAudit ->
                mBinding.tvRecharge.setVisibility(isAudit ? View.GONE : View.VISIBLE));
    }

    private void initAdapter() {

        withdrawDetailsAdapter = new WithdrawDetailsAdapter();
        mBinding.crvView.setAdapter(withdrawDetailsAdapter);
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                getData(pageNum);
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                getData(pageNum);
            }
        });
    }

    @Override
    protected void onEvent() {
        mBinding.llRule.setOnClickListener(v -> {
            AgreementUtils.getConfig(getActivity(), "说明", 35);
        });
        /*充值*/
        mBinding.tvRecharge.setOnClickListener(v -> {
            if (AccountManger.getInstance().getUserInfo().getAdolescentModel() == 1) {
                ToastUtils.showShort("青少年模式已开启，暂不能使用该功能");
                return;
            }
            openActivity(RechargeActivity.class);
        });
        mBinding.tvAll.setOnClickListener(v -> {
            inOut = 0;
            changeTab(0);
            pageNum = 1;
            getData(1);
        });
        mBinding.tvType1.setOnClickListener(v -> {
            inOut = 1;
            changeTab(1);
            pageNum = 1;
            getData(1);
        });
        mBinding.tvType2.setOnClickListener(v -> {
            inOut = -1;
            changeTab(2);
            pageNum = 1;
            getData(1);
        });
        mBinding.tvTime.setOnClickListener(v -> {
            mPvTime.show();
        });
        //兑换星币
        mBinding.tvExchange.setOnClickListener(v -> {
            ExchangeRoseActivity.start(getActivity(), 1);
        });
        mBinding.llRule.setOnClickListener(v -> AgreementUtils.getConfig(getActivity(), "星币说明", 47));
    }

    private void changeTab(int position) {
        switch (position) {
            case 0:
                mBinding.tvAll.setVisibility(View.VISIBLE);
                mBinding.ivAllLine.setVisibility(View.VISIBLE);
                mBinding.tvAll.setTextColor(ColorUtils.getColor(R.color.main_color));

                mBinding.tvType1.setVisibility(View.VISIBLE);
                mBinding.ivType1Line.setVisibility(View.GONE);
                mBinding.tvType1.setTextColor(ColorUtils.getColor(R.color.future_text_secondary));

                mBinding.tvType2.setVisibility(View.VISIBLE);
                mBinding.ivType2Line.setVisibility(View.GONE);
                mBinding.tvType2.setTextColor(ColorUtils.getColor(R.color.future_text_secondary));
                break;
            case 1:
                mBinding.tvAll.setVisibility(View.VISIBLE);
                mBinding.ivAllLine.setVisibility(View.GONE);
                mBinding.tvAll.setTextColor(ColorUtils.getColor(R.color.future_text_secondary));

                mBinding.tvType1.setVisibility(View.VISIBLE);
                mBinding.ivType1Line.setVisibility(View.VISIBLE);
                mBinding.tvType1.setTextColor(ColorUtils.getColor(R.color.main_color));

                mBinding.tvType2.setVisibility(View.VISIBLE);
                mBinding.ivType2Line.setVisibility(View.GONE);
                mBinding.tvType2.setTextColor(ColorUtils.getColor(R.color.future_text_secondary));
                break;
            case 2:
                mBinding.tvAll.setVisibility(View.VISIBLE);
                mBinding.ivAllLine.setVisibility(View.GONE);
                mBinding.tvAll.setTextColor(ColorUtils.getColor(R.color.future_text_secondary));

                mBinding.tvType1.setVisibility(View.VISIBLE);
                mBinding.ivType1Line.setVisibility(View.GONE);
                mBinding.tvType1.setTextColor(ColorUtils.getColor(R.color.future_text_secondary));

                mBinding.tvType2.setVisibility(View.VISIBLE);
                mBinding.ivType2Line.setVisibility(View.VISIBLE);
                mBinding.tvType2.setTextColor(ColorUtils.getColor(R.color.main_color));
                break;
        }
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
                selectDay = calendar.get(Calendar.DAY_OF_MONTH);
                mBinding.tvTime.setText(year_str + "");
                pageNum = 1;
                getData(1);
            } catch (Exception e) {
            }
        }).setType(new boolean[]{true, true, false, false, false, false}).setRangDate(cal, endDate).setDate(endDate).setTextColorOut(ColorUtils.getColor(R.color.future_text_secondary)) // 设置外部区域的色值
                .setLabel("", "", "", "", "", "")//默认设置为年月日时分秒
                .setOutSideCancelable(true)//点击屏幕，点在控件外部范围时，是否取消显示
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
                }).setDividerColor(getResources().getColor(R.color.color_FFFFFF)) // 设置分割线的颜色 不让显示分割线
                .build();
    }

    //获取内容
    public void getData(int page) {
        Map<String, Object> params = new HashMap<>();
        params.put("monthDay", getTime());
        if (inOut != 0) {
            params.put("inOut", inOut);
        }
        params.put("pageNum", pageNum);
        params.put("pageSize", 10);
        mPresenter.addGet2(BaseRequestApi.URL_DIAMOND_TWO_LIST, params, new ICallback<ListBean<ShouyiBean>>() {
            @Override
            public void onSuccess(ListBean<ShouyiBean> response) {
                List<ShouyiBean> rows = response.getRows();
                if (rows == null) {
                    rows = new ArrayList<>();
                }
                if (pageNum == 1) {
                    mBinding.emptyView.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                    withdrawDetailsAdapter.setList(rows);
                } else {
                    withdrawDetailsAdapter.addData(rows);
                }
                mBinding.refreshLayout.finishRefresh();
                mBinding.refreshLayout.finishLoadMore();
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {


            }
        });
    }


    private String getTime() {
        String timeText;
        if (selectMonth < 10) {
            timeText = selectYear + "-0" + selectMonth;
        } else {
            timeText = selectYear + "-" + selectMonth;
        }
        return timeText;
    }


    @Subscribe(threadMode = ThreadMode.MAIN)
    public void message(MessageEvent event) {
        if (event.getType() == MessageEvent.PAY_SUCCESS) {
            pageNum = 1;
            getData(1);
        }
    }
}
