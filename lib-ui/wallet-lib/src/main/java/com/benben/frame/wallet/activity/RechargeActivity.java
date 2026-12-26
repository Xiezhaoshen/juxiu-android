package com.benben.frame.wallet.activity;

import static com.benben.basecommon.bean.MessageEvent.PAY_SUCCESS;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.Editable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.launcher.ARouter;
import com.alipay.sdk.app.PayTask;
import com.benben.basecommon.BenBenTools;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.basecommon.common.BigDecimalUtils;
import com.benben.basecommon.common.CacheUtils;
import com.benben.dialog.CommonDialog;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.ConfigByGroupBean;
import com.benben.frame.base.bean.PayResult;
import com.benben.frame.base.bean.UserInfo;
import com.benben.frame.base.commonRequest.AgreementUtils;
import com.benben.frame.base.commonRequest.UserRequestUtils;
import com.benben.frame.base.event.PaySuccessEvent;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.base.pop.InputCustomPricePop;
import com.benben.frame.base.utils.AuditVersionHelper;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.adapter.RechargeAdapter;
import com.benben.frame.wallet.bean.AliPayBean;
import com.benben.frame.wallet.bean.MoneyToRoseBean;
import com.benben.frame.wallet.bean.WxPayBean;
import com.benben.frame.wallet.bean.WxPayOrderBean;
import com.benben.frame.wallet.databinding.ActivityRechargeBinding;
import com.benben.frame.wallet.pop.ChargeTipsPop;
import com.benben.frame.wallet.pop.ChoosePayModePop;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.share.Constants;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.interfaces.SimpleCallback;
import com.tencent.mm.opensdk.modelpay.PayReq;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;


/**
 * @Author : mi
 * @Time : On 2021/8/2 9:36
 * @Description : 充值
 */
@Route(path = RoutePathCommon.ACTIVITY_RECHARGE)
public class RechargeActivity extends BaseMVPActivity<ActivityRechargeBinding> {
    private RechargeAdapter mAdapter;
    private boolean isAgree;
    private String payType = "";
    private String proportion = "10";

    @Override
    protected int onLayoutId() {
        return R.layout.activity_recharge;
    }

    @Override
    protected void onInitView() {
        mBinding.tvChargeTips.setSelected(true);
        initAgree();
        mBinding.etExchangeAmount.setRegion(99999, 1);
        UserInfo userInfo = AccountManger.getInstance().getUserInfo();
        String diamondNum = userInfo.getDiamondNum();
        mBinding.tvBalance.setText(String.format("星币余额：%s", diamondNum));
        mBinding.tvChargeTips.setOnClickListener(v -> {
            ChargeTipsPop chargeTipsPop = new ChargeTipsPop(v.getContext());
            new XPopup.Builder(mActivity).enableDrag(false).asCustom(chargeTipsPop).show();
        });
        mBinding.etExchangeAmount.setMultiple(Integer.parseInt(proportion));
        initAdapter();
        getConfigData();
        // 审核版隐藏微信/支付宝充值入口（商店审核）
        applyPayChannelVisibility(false);
        AuditVersionHelper.check(this::applyPayChannelVisibility);
        showRecharge();
    }

    private void showRecharge() {
        AuditVersionHelper.check(isAudit -> {
            if (isAudit) {
                AppDialogUtils.showTwoBTDialog(getResources().getString(R.string.alarm), "联系客服充值余额",
                        "", "", new CommonDialog.OnClickListener() {
                            @Override
                            public void leftOnClick() {
                                finish();
                            }

                            @Override
                            public void rightOnClick() {
                                goOnLine();
                            }
                        });
            }
        });
    }

    public void goOnLine() {
        ProRequest.get(mActivity).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_GET_AGREEMENT))
                .addParam("configName", "platformKf")
                .addParam("configGroup", "platformKf")
                .build().getAsync(new ICallback<ConfigByGroupBean>() {
                    @Override
                    public void onSuccess(ConfigByGroupBean response) {
                        if (TextUtils.isEmpty(response.getConfigValue())) {
                            ToastUtils.showShort("暂无客服");
                            return;
                        }
                        if (AccountManger.getInstance().getUserInfo() == null) {
                            ToastUtils.showShort("未登录，请先登录");
                            return;
                        }
                        if (AccountManger.getInstance().getUserInfo().getAdolescentModel() == 1) {
                            ToastUtils.showShort("青少年模式已开启，暂不能使用该功能");
                            return;
                        }
                        // wallet-lib 不依赖 tuichat，通过 ARouter 跳转 C2C 聊天页
                        Bundle bundle = new Bundle();
                        bundle.putString("chatId", response.getConfigValue() + "");
                        bundle.putString("chatName", "在线客服");
                        bundle.putInt("isAdmin", 1);
                        bundle.putInt("chatType", 1); // ChatInfo.TYPE_C2C
                        routeActivity(RoutePathCommon.ACTIVITY_MESSAGE_C2C, bundle);
                        finish();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        ToastUtils.showShort(errorMsg);
                        finish();
                    }
                });
    }

    /**
     * @param isAudit true=审核版，隐藏立即充值（其下游为微信/支付宝）
     */
    private void applyPayChannelVisibility(boolean isAudit) {
        int visibility = isAudit ? View.GONE : View.VISIBLE;
        mBinding.tvExchange.setVisibility(visibility);
        mBinding.llAgree.setVisibility(visibility);
    }

    @Override
    protected void onResume() {
        super.onResume();
        getUserData();
        getConfig("moneyToGold", "moneyConvert");
    }

    @Override
    protected void onEvent() {
        // ll_exchange_info：输入星币，按 moneyToGold 比例换算为支付人民币
        mBinding.etExchangeAmount.setOnValueAdjustListener((originalValue, adjustedValue) ->
                refreshExchangeConvert(adjustedValue));
        mBinding.etExchangeAmount.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                String raw = s != null ? s.toString().trim() : "";
                if (ObjectUtils.isEmpty(raw)) {
                    refreshExchangeConvert(0);
                    return;
                }
                try {
                    refreshExchangeConvert(Integer.parseInt(raw));
                } catch (NumberFormatException ignored) {
                    refreshExchangeConvert(0);
                }
            }
        });
        mBinding.etExchangeAmount.setOnFocusChangeListener((v, hasFocus) -> {
            if (hasFocus) {
                KeyboardUtils.showSoftInput(mBinding.etExchangeAmount);
                mAdapter.setSelectItem(-1);
            } else {
                // 失焦时按倍数校正，再隐藏键盘
                mBinding.etExchangeAmount.commitValue();
                KeyboardUtils.hideSoftInput(mBinding.etExchangeAmount);
            }
        });
        click(mBinding.llAgree, o -> {
            isAgree = !isAgree;
            mBinding.ivAgree.setImageResource(isAgree ? R.mipmap.ic_check : R.mipmap.ic_check_no);
        });
        click(mBinding.tvExchange, o -> { //兑换
            int realNameStatus = AccountManger.getInstance().getUserInfo().getIsCertification();
            if (realNameStatus != 1) {
                AppDialogUtils.showTwoBTDialog("提示", "请先进行实名认证", "取消", "确定", () -> ARouter.getInstance().build(RoutePathCommon.ACTIVITY_AUTH_REAL).navigation());
                return;
            }
            if (!isAgree) {
                toast("请阅读并同意《充值服务协议》");
                return;
            }
            // 提交前校正为比例倍数
            mBinding.etExchangeAmount.commitValue();
            String price = "";
            String goldLabel = "";
            MoneyToRoseBean selectItem = mAdapter.getSelectItem();
            if (selectItem != null) {
                // 套餐：money=元，price=星币
                price = selectItem.getMoney();
                goldLabel = ObjectUtils.isNotEmpty(selectItem.getPrice())
                        ? selectItem.getPrice() : price;
            } else {
                // ll_exchange_info：星币 ÷ moneyToGold = 支付金额(元)
                String goldInput = mBinding.etExchangeAmount.getText().toString();
                if (ObjectUtils.isEmpty(goldInput)) {
                    toast("请选择充值金额");
                    return;
                }
                goldLabel = goldInput;
                price = String.valueOf(BigDecimalUtils.div(goldInput, proportion).intValue());
                if (Integer.parseInt(price) < 1) {
                    toast("充值金额过低");
                    return;
                }
            }
            if (ObjectUtils.isEmpty(price)) {
                toast("请选择充值金额");
                return;
            }

            String finalPrice = price;
            String finalGoldLabel = goldLabel;
            AuditVersionHelper.check(isAudit -> {
                if (isAudit) {
                    toast("暂不支持充值");
                    return;
                }
                ChoosePayModePop confirm = new ChoosePayModePop(mActivity, value -> {
                    payType = value;
                    if (Objects.equals(value, "1")) {
                        giWxPay(finalPrice);
                    } else {
                        goZfbPay(finalPrice);
                    }
                });
                confirm.setPrice("立即充值 " + finalGoldLabel + "星币");
                confirm.showPopupWindow();
            });
        });
    }

    /**
     * 刷新 ll_exchange_info 换算展示：星币 → 人民币(元)
     */
    private void refreshExchangeConvert(int gold) {
        if (gold < 0) {
            gold = 0;
        }
        mBinding.tvExchangeAmount.setText(String.valueOf(gold));
        int moneyYuan = 0;
        if (gold > 0 && ObjectUtils.isNotEmpty(proportion)) {
            moneyYuan = BigDecimalUtils.div(String.valueOf(gold), proportion).intValue();
        }
        mBinding.tvExchangeMoney.setText(String.valueOf(moneyYuan));
    }

    private void initAgree() {
        CharSequence agreeText = mBinding.tvAgree.getText();
        SpannableString spannableString = new SpannableString(agreeText);

        // 设置“《充值服务协议》”的点击事件
        int startIndex = agreeText.toString().indexOf("《");
        int endIndex = agreeText.toString().indexOf("》") + 1;
        if (startIndex >= 0 && endIndex > startIndex) {
            ClickableSpan rechargeAgreementSpan = new ClickableSpan() {
                @Override
                public void onClick(View widget) {
                    AgreementUtils.getConfig(mActivity, "充值服务协议", 25);
                }

                @Override
                public void updateDrawState(TextPaint ds) {
                    super.updateDrawState(ds);
                    ds.setColor(ContextCompat.getColor(mActivity, R.color.main_color)); // 设置文本的颜色
                    ds.setUnderlineText(false); // 取消下划线
                }
            };
            spannableString.setSpan(rechargeAgreementSpan, startIndex, endIndex, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        }

        // 设置“在线客服”的点击事件
        int onlineServiceStartIndex = agreeText.toString().indexOf("在线客服");
        int onlineServiceEndIndex = onlineServiceStartIndex + "在线客服".length();
        if (onlineServiceStartIndex >= 0) {
            ClickableSpan onlineServiceSpan = new ClickableSpan() {
                @Override
                public void onClick(View widget) {
                    getConfig(mActivity, "在线客服");
//                    routeActivity(RoutePathCommon.ACTIVITY_SERVER);
                }

                @Override
                public void updateDrawState(TextPaint ds) {
                    super.updateDrawState(ds);
                    ds.setColor(ContextCompat.getColor(mActivity, R.color.main_color)); // 设置文本的颜色
                    ds.setUnderlineText(false); // 取消下划线
                }
            };
            spannableString.setSpan(onlineServiceSpan, onlineServiceStartIndex, onlineServiceEndIndex, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        }

        // 设置文本并启用点击事件
        mBinding.tvAgree.setText(spannableString);
        mBinding.tvAgree.setMovementMethod(LinkMovementMethod.getInstance());
        mBinding.tvAgree.setHighlightColor(Color.TRANSPARENT); // 设置点击背景为透明
    }

    private void initAdapter() {
        mAdapter = new RechargeAdapter();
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
        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            MoneyToRoseBean item = mAdapter.getItem(position);
            String id1 = item.getId();
            if ("-1".equals(id1)) {
                InputCustomPricePop inputCustomPricePop = new InputCustomPricePop(this);
                inputCustomPricePop.setOnConfirmClickListener(price -> {
                    if (!isAgree) {
                        toast("请阅读并同意《充值服务协议》");
                        return;
                    }
                    AuditVersionHelper.check(isAudit -> {
                        if (isAudit) {
                            toast("暂不支持充值");
                            return;
                        }
                        ChoosePayModePop confirm = new ChoosePayModePop(mActivity, value -> {
                            payType = value;
                            if (Objects.equals(value, "1")) {
                                giWxPay(price);
                            } else {
                                goZfbPay(price);
                            }
                        });
                        confirm.showPopupWindow();
                        confirm.setPrice("立即充值 " + price + "星币");
                    });
                });
                new XPopup.Builder(this).enableDrag(false).setPopupCallback(new SimpleCallback() {
                    @Override
                    public void onDismiss(BasePopupView popupView) {
                        super.onDismiss(popupView);
                        KeyboardUtils.hideSoftInput(inputCustomPricePop);
                    }
                }).moveUpToKeyboard(true).asCustom(inputCustomPricePop).show();
            } else {
                mAdapter.setSelectItem(position);
            }
            mBinding.etExchangeAmount.clearFocus();
            KeyboardUtils.hideSoftInput(mBinding.etExchangeAmount);
        });
    }

    public void getUserData() {
        UserRequestUtils.getInstance(mPresenter).getUserInfo(AccountManger.getInstance().getUserId(), new ICallback<UserInfo>(false) {
            @Override
            public void onSuccess(UserInfo response) {
                int adolescentModel = AccountManger.getInstance().getUserInfo().getAdolescentModel();
                response.setAdolescentModel(adolescentModel);
                AccountManger.getInstance().setUserInfo(response);
                mBinding.tvBalance.setText(String.format("星币余额：%s", response.getIntegralNum()));
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    //获取 内容
    public void getConfigData() {
        Map<String, Object> params = new HashMap<>();
        params.put("type", 1);
        mPresenter.addGet2(BaseRequestApi.URL_RECHARGE_QUERYRECHARGEMENU, params, new ICallback<List<MoneyToRoseBean>>() {
            @Override
            public void onSuccess(List<MoneyToRoseBean> response) {
                if (response == null) {
                    response = new ArrayList<>();
                }
//                MoneyToRoseBean moneyToRoseBean = new MoneyToRoseBean();
//                moneyToRoseBean.setId("-1");
//                response.add(moneyToRoseBean);
                mAdapter.setNewInstance(response);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    private void giWxPay(String money) {
        Map<String, Object> params = new HashMap<>();
        params.put("money", money);
        params.put("type", 1);
        mPresenter.addPost2(BaseRequestApi.URL_WX_PAY, params, new ICallback<WxPayOrderBean>() {
            @Override
            public void onSuccess(WxPayOrderBean bean) {
                if (ObjectUtils.isNotEmpty(bean.getResult())) {
                    WxZfbBalancePay wxZfbBalancePay1 = new WxZfbBalancePay();
                    wxZfbBalancePay1.goWxpaySuccess(bean.getResult());
                } else {
                    ToastUtils.showShort("充值成功");
                    showPaySuccess();
                }

            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    private void goZfbPay(String money) {
        Map<String, Object> params = new HashMap<>();
        params.put("money", money);
        params.put("type", 1);
        mPresenter.addPost2(BaseRequestApi.URL_ALIPAY, params, new ICallback<AliPayBean>() {
            @Override
            public void onSuccess(AliPayBean bean) {
                if (ObjectUtils.isNotEmpty(bean.getResult())) {
                    WxZfbBalancePay wxZfbBalancePay1 = new WxZfbBalancePay();
                    wxZfbBalancePay1.goZfbpaySuccess(bean.getResult());
                } else {
                    ToastUtils.showShort("充值成功");
                    showPaySuccess();
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    @Override
    protected boolean isUseEventBus() {
        return true;
    }

    /**
     * 支付结果
     */
    private class WxZfbBalancePay {
        public void goWxpaySuccess(WxPayBean bean) {
            //微信支付
            if (bean != null) {
                ////传递消息支付成功跳转支付成功页面
                final IWXAPI msgApi = WXAPIFactory.createWXAPI(mActivity, null);
                msgApi.registerApp(Constants.WX_APP_ID);

                PayReq request = new PayReq();
                request.appId = bean.getAppid();
                request.partnerId = bean.getPartnerid();
                request.prepayId = bean.getPrepayid();
                request.packageValue = bean.getPackageValue();
                request.nonceStr = bean.getNoncestr();
                request.timeStamp = bean.getTimestamp() + "";
                request.sign = bean.getSign();
                msgApi.sendReq(request);
            }
        }

        public void goWxpayError(String errorCode, String error) {

        }

        public void goZfbpaySuccess(String bean) {
            //支付宝支付
            if (!BenBenTools.isStringEmpty(bean)) {
                orderInfo = bean;
                // 必须异步调用
                Thread payThread = new Thread(payRunnable);
                payThread.start();
            }
        }

        public void goZfbpayError(String errorCode, String error) {

        }

        //支付宝支付
        private String orderInfo = "";   // 订单信息

        private Runnable payRunnable = new Runnable() {
            @Override
            public void run() {
                PayTask alipay = new PayTask(mActivity);
                Map<String, String> result = alipay.payV2(orderInfo, true);

                Message msg = new Message();
                msg.what = OrderPayActivity.ZFBPAY;
                msg.obj = result;
                mHandler.sendMessage(msg);
            }
        };
        @SuppressLint("HandlerLeak")
        private Handler mHandler = new Handler() {
            @SuppressWarnings("unused")
            public void handleMessage(Message msg) {
                switch (msg.what) {
                    case OrderPayActivity.ZFBPAY: {
                        @SuppressWarnings("unchecked") PayResult payResult = new PayResult((Map<String, String>) msg.obj);
                        /**
                         对于支付结果，请商户依赖服务端的异步通知结果。同步通知结果，仅作为支付结束的通知。
                         */
                        String resultInfo = payResult.getResult();// 同步返回需要验证的信息
                        String resultStatus = payResult.getResultStatus();
                        // 判断resultStatus 为9000则代表支付成功
                        if (TextUtils.equals(resultStatus, "9000")) {//支付成功
                            // 该笔订单是否真实支付成功，需要依赖服务端的异步通知。
                            //余额请求成功调整我的余额
                            showPaySuccess();
                        } else {
                            // 该笔订单真实的支付结果，需要依赖服务端的异步通知。
                            Toast.makeText(mActivity, "支付失败", Toast.LENGTH_SHORT).show();
                        }
                        break;
                    }

                }
            }

        };
    }

    @Subscribe
    public void payWxSuccess(PaySuccessEvent event) {
        Log.e("api2", "PaySuccessEvent");
        if (event != null) {
            showPaySuccess();
        }
    }

    private void showPaySuccess() {
        SimpleDateFormat alldate2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");//获取日期时间——EEEE 获取到的就是当前星期几
        String minutes2 = alldate2.format(new Date());
        MoneyToRoseBean selectItem = mAdapter.getSelectItem();
        String price = "";
        if (selectItem == null) {
            String goldInput = mBinding.etExchangeAmount.getText().toString();
            if (ObjectUtils.isNotEmpty(goldInput)) {
                price = String.valueOf(BigDecimalUtils.div(goldInput, proportion).intValue());
            }
        } else {
            price = selectItem.getMoney();
        }
        PayResultActivity.newInstance(this, price, Objects.equals(payType, "1") ? "微信" : "支付宝", minutes2, "1");
        EventBus.getDefault().post(new MessageEvent(PAY_SUCCESS));
        finish();
    }

    private void getConfig(String value, String name) {
        ProRequest.get(mActivity).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_GET_AGREEMENT))
                .addParam("configName", value)
                .addParam("configGroup", name)
                .build().getAsync(new ICallback<ConfigByGroupBean>(false) {
                    @Override
                    public void onSuccess(ConfigByGroupBean response) {
                        String toGold = response.getConfigValue();
                        if (ObjectUtils.isEmpty(toGold)) {
                            RechargeActivity.this.proportion = "10";
                        } else {
                            RechargeActivity.this.proportion = toGold;
                        }
                        mBinding.etExchangeAmount.setMultiple(Integer.parseInt(proportion));
                        // 比例就绪后刷新自定义输入换算
                        String goldInput = mBinding.etExchangeAmount.getText().toString();
                        if (ObjectUtils.isNotEmpty(goldInput)) {
                            try {
                                refreshExchangeConvert(Integer.parseInt(goldInput));
                            } catch (NumberFormatException ignored) {
                                refreshExchangeConvert(0);
                            }
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    private void getConfig(Activity mActivity, String name) {
        ProRequest.get(mActivity).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_GET_AGREEMENT))
                .addParam("configName", "platformKf")
                .addParam("configGroup", "platformKf")
                .build().getAsync(new ICallback<ConfigByGroupBean>() {
                    @Override
                    public void onSuccess(ConfigByGroupBean response) {
                        if (TextUtils.isEmpty(response.getConfigValue())) {
                            ToastUtils.showShort("暂无客服");
                            return;
                        }
                        if (AccountManger.getInstance().getUserInfo() == null) {
                            ToastUtils.showShort("未登录，请先登录");
                            return;
                        }
                        Bundle bundle1 = new Bundle();
                        bundle1.putString("chatId", response.getConfigValue() + "");
                        bundle1.putString("chatName", name);
                        bundle1.putInt("isAdmin", 1);
                        bundle1.putInt("chatType", 1);
                        routeActivity(RoutePathCommon.ACTIVITY_MESSAGE_C2C, bundle1);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        ToastUtils.showShort(errorMsg);
                    }
                });
    }
}
