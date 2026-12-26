package com.benben.frame.wallet.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.basecommon.BenBenTools;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.ConfigValueBean;
import com.benben.frame.base.bean.UserInfo;
import com.benben.frame.base.commonRequest.UserRequestUtils;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.adapter.ExchangeRoseAdapter;
import com.benben.frame.wallet.bean.MoneyToRoseBean;
import com.benben.frame.wallet.databinding.ActivityExchangeRoseBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 兑换星币
 */
@Route(path = RoutePathCommon.ACTIVITY_EXCHANGE_ROSE)
public class ExchangeRoseActivity extends BaseMVPActivity<ActivityExchangeRoseBinding> {

    private ExchangeRoseAdapter mAdapter;
    private int type;

    public static void start(Context context, int type) {
        Intent starter = new Intent(context, ExchangeRoseActivity.class);
        starter.putExtra("type", type);
        context.startActivity(starter);
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_exchange_rose;
    }

    @Override
    protected void onResume() {
        super.onResume();
        getUserData();
    }

    @Override
    protected void onInitView() {
        type = getIntent().getIntExtra("type", 0);
        UserInfo userInfo = AccountManger.getInstance().getUserInfo();
        String diamondNum;
//        if (type == 1) {
//            mBinding.tvBalanceTips.setText("星币余额");
//            mBinding.edtMoney.setHint("输入星币数量，1星币=10星币");
//            mBinding.tvHint.setHint("起兑数量：100星币");
//            diamondNum = userInfo.getBeDiamondNum();
//        } else {
//            mBinding.tvBalanceTips.setText("星钻余额");

        mBinding.edtMoney.setHint("输入星钻数量，1星钻=10星币");
        mBinding.tvHint.setHint("起兑数量：100星钻");
        diamondNum = userInfo.getDiamondNum();
//        }
        mBinding.tvrose.setText(String.format("星钻余额：%s", diamondNum));

        initAdapter();
        getConfigData();
    }

    private void initAdapter() {
        mAdapter = new ExchangeRoseAdapter(type);
        mBinding.recyclerView.setAdapter(mAdapter);

        mBinding.recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() {
            @Override
            public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
                int childAdapterPosition = parent.getChildAdapterPosition(view) + 1;
                if (childAdapterPosition % 3 != 0) {
                    outRect.right = SizeUtils.dp2px(10);
                }
                outRect.bottom = SizeUtils.dp2px(10);
            }
        });
        mAdapter.setOnItemClickListener((adapter, view, position) -> mAdapter.setSelectItem(position));
    }

    @Override
    protected void onEvent() {
        click(mBinding.tvAll, o -> {
            UserInfo userInfo = AccountManger.getInstance().getUserInfo();
            if (type == 1) {
                mBinding.edtMoney.setText(BenBenTools.num(userInfo.getBeDiamondNum()) + "");
            } else {
                mBinding.edtMoney.setText(BenBenTools.num(userInfo.getDiamondNum()) + "");
            }
        });
        click(mBinding.tvExchange, o -> { //兑换
            String moneyInput = mBinding.edtMoney.getText().toString();
            if (TextUtils.isEmpty(moneyInput)) {
                MoneyToRoseBean selectItem = mAdapter.getSelectItem();
                if (ObjectUtils.isEmpty(selectItem)) {
                    toast("请选择");
                    return;
                }
                AppDialogUtils.showTwoBTDialog("温馨提示", "是否确认兑换？", "取消", "确认", () -> updataConfigData(selectItem.getMoney()));
            } else {
                try {
                    int moneyInt = Integer.parseInt(moneyInput);
                    if (moneyInt < 100) {
                        toast(type == 1 ? "起兑数量：100星币" : "起兑数量：100星钻");
                        return;
                    }
                    AppDialogUtils.showTwoBTDialog("温馨提示", "是否确认兑换？", "取消", "确认", () -> updataConfigData(moneyInput));
                } catch (Exception e) {
                }
            }
        });
    }

    //获取 内容
    public void getConfigData() {
        Map<String, Object> params = new HashMap<>();
        params.put("type", 2);
        mPresenter.addGet2(BaseRequestApi.URL_RECHARGE_QUERYRECHARGEMENU, params, new ICallback<List<MoneyToRoseBean>>() {
            @Override
            public void onSuccess(List<MoneyToRoseBean> response) {
                mAdapter.setList(response);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
        Map<String, Object> paramsConfig = new HashMap<>();
        paramsConfig.put("configName", "diamondToGold");
        paramsConfig.put("configGroup", "moneyConvert");
        mPresenter.addGet2(BaseRequestApi.URL_GET_AGREEMENT, paramsConfig, new ICallback<ConfigValueBean>() {
            @Override
            public void onSuccess(ConfigValueBean response) {
                if (type == 1) {
                    mBinding.edtMoney.setHint(String.format("输入星币数量，1星币=%s星币", response.getConfigValue()));
                } else {
                    mBinding.edtMoney.setHint(String.format("输入星钻数量，1星钻=%s星币", response.getConfigValue()));
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    public void updataConfigData(String money) {
        Map<String, Object> params = new HashMap<>();
        params.put("diamondNum", money);//余额
        mPresenter.addGet2(type == 1 ? BaseRequestApi.URL_USERACCOUNT_EXCHANGE_TWO : BaseRequestApi.URL_USERACCOUNT_EXCHANGE, params, new ICallback<String>() {
            @Override
            public void onSuccess(String response) {
                toast("兑换成功");
                ExchangeSuccessActivity.start(ExchangeRoseActivity.this, type, money);
                finish();
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {


            }
        });
    }

    public void getUserData() {
        UserRequestUtils.getInstance(mPresenter).getUserInfo(AccountManger.getInstance().getUserId(), new ICallback<UserInfo>(false) {
            @Override
            public void onSuccess(UserInfo response) {
                int adolescentModel = AccountManger.getInstance().getUserInfo().getAdolescentModel();
                response.setAdolescentModel(adolescentModel);
                AccountManger.getInstance().setUserInfo(response);
                if (type == 1) {
                    mBinding.tvrose.setText(response.getBeDiamondNum());
                } else {
                    mBinding.tvrose.setText(String.format("星钻余额：%s", response.getDiamondNum()));
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }
}
