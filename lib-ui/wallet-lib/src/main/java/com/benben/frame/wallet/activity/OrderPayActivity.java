package com.benben.frame.wallet.activity;

import static com.benben.basecommon.bean.MessageEvent.PAY_SEX_SUCCESS;
import static com.benben.basecommon.bean.MessageEvent.PAY_SUCCESS;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.alipay.sdk.app.PayTask;
import com.benben.basecommon.BenBenTools;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.PayResult;
import com.benben.frame.base.event.PaySuccessEvent;
import com.benben.frame.base.utils.AuditVersionHelper;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.bean.AliPayBean;
import com.benben.frame.wallet.bean.WxPayBean;
import com.benben.frame.wallet.bean.WxPayOrderBean;
import com.benben.frame.wallet.databinding.ActivityPayactivityBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.benben.share.Constants;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.tencent.mm.opensdk.modelpay.PayReq;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * author : yzhg
 * 包名: com.benben.shop.ui.activity.pay
 * 时间: 2023-03-21 13:33
 * 描述：订单支付页面
 */
@Route(path = RoutePathCommon.ACTIVITY_ORDER_PAY)
public class OrderPayActivity extends BaseMVPActivity<ActivityPayactivityBinding> {
    private String money = "";
    private String refuelingId = "";
    private String num = "";
    int payWay;//0VIP 1加油包
    private WxZfbBalancePay wxZfbBalancePay;
    public static final int ZFBPAY = 2;//2支付宝
    /**
     * 支付方式
     * 0: 余额支付
     * 1：微信支付
     * 2：支付宝支付
     */
    private int payType = 1;
    private int type = 1;//1.星币充值，2.RMB修改性别，3.购买爵位
    private String goldPrice = "";
    private int sex = -1;
    /** 审核版无微信/支付宝渠道 */
    private boolean payChannelsVisible = true;

    public static void toIntent(Context context, String money, String refuelingId, int type) {
        Intent intent = new Intent(context, OrderPayActivity.class);
        intent.putExtra("money", money);
        intent.putExtra("refuelingId", refuelingId);
        intent.putExtra("type", type);
        context.startActivity(intent);
    }

    public static void toIntent(Context context, String money, String refuelingId, int type, int sex) {
        Intent intent = new Intent(context, OrderPayActivity.class);
        intent.putExtra("money", money);
        intent.putExtra("refuelingId", refuelingId);
        intent.putExtra("type", type);
        intent.putExtra("sex", sex);
        context.startActivity(intent);
    }

    public static void toIntent(Context context, String money, String refuelingId, String num) {
        Intent intent = new Intent(context, OrderPayActivity.class);
        intent.putExtra("money", money);
        intent.putExtra("refuelingId", refuelingId);
        intent.putExtra("num", num);
        context.startActivity(intent);
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_payactivity;
    }

    @Override
    protected void onInitView() {
        wxZfbBalancePay = new WxZfbBalancePay();
        money = getIntent().getStringExtra("money");
        refuelingId = getIntent().getStringExtra("refuelingId");
        num = getIntent().getStringExtra("num");
        type = getIntent().getIntExtra("type", -1);
        sex = getIntent().getIntExtra("sex", -1);
        goldPrice = getIntent().getStringExtra("goldPrice");

        if (!TextUtils.isEmpty(money)) {
            mBinding.tvMoney.setText(BenBenTools.num2Smart(money, 16));
        }

        if (!TextUtils.isEmpty(goldPrice)) {
            mBinding.tvMoney.setText(BenBenTools.num2Smart(goldPrice, 16));
        }


        mBinding.time.setCountDownNum(43200 * 1000);

        showSelectorPayType(2);
        // 审核版隐藏微信 / 支付宝（商店审核）
        applyPayChannelVisibility(false);
        AuditVersionHelper.check(this::applyPayChannelVisibility);
    }

    /**
     * @param i 1微信  2 支付宝
     */
    private void showSelectorPayType(int i) {
        payType = i;
        mBinding.stvSelectWx.setRightIcon(payType == 1 ? R.mipmap.ic_check : R.mipmap.ic_check_no);
        mBinding.stvSelectZfb.setRightIcon(payType == 2 ? R.mipmap.ic_check : R.mipmap.ic_check_no);

    }

    /**
     * @param isAudit true=审核版，隐藏微信/支付宝支付入口
     */
    private void applyPayChannelVisibility(boolean isAudit) {
        payChannelsVisible = !isAudit;
        int visibility = isAudit ? View.GONE : View.VISIBLE;
        mBinding.stvSelectWx.setVisibility(visibility);
        mBinding.stvSelectZfb.setVisibility(visibility);
        mBinding.tvRecharge.setVisibility(visibility);
        if (isAudit) {
            payType = 0;
        } else if (payType != 1 && payType != 2) {
            showSelectorPayType(2);
        }
    }

    @Override
    protected void onEvent() {
        click(mBinding.stvSelectWx, o -> {
            showSelectorPayType(1);
        });
        click(mBinding.stvSelectZfb, o -> {
            showSelectorPayType(2);
        });


        click(mBinding.tvRecharge, o -> {
            if (!payChannelsVisible) {
                ToastUtils.showShort("暂不支持该支付方式");
                return;
            }
            if (payType == 1) {
                giWxPay();
            } else {
                goZfbPay();
            }

        });

    }

    private void giWxPay() {
        Map<String, Object> params = new HashMap<>();

        if (TextUtils.isEmpty(refuelingId)) {
            params.put("peerageId", "");
        } else {
            params.put("peerageId", refuelingId);
        }
        params.put("type", type);
        params.put("goldPrice", money);
        params.put("money", money);
        params.put("monthNum", 1);
        if (type == 2) {
            params.put("sex", sex);
        }
        mPresenter.addPost2(BaseRequestApi.URL_WX_PAY, params, new ICallback<WxPayOrderBean>() {
            @Override
            public void onSuccess(WxPayOrderBean bean) {
                WxZfbBalancePay wxZfbBalancePay1 = new WxZfbBalancePay();
                wxZfbBalancePay1.goWxpaySuccess(bean.getResult());
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    private void goZfbPay() {
        Map<String, Object> params = new HashMap<>();
        if (TextUtils.isEmpty(refuelingId)) {
            params.put("peerageId", "");
        } else {
            params.put("peerageId", refuelingId);
        }
        params.put("type", type);
        params.put("goldPrice", money);
        params.put("money", money);
        params.put("monthNum", 1);
        if (type == 2) {
            params.put("sex", sex);
        }
        mPresenter.addPost2(BaseRequestApi.URL_ALIPAY, params, new ICallback<AliPayBean>() {
            @Override
            public void onSuccess(AliPayBean bean) {
                WxZfbBalancePay wxZfbBalancePay1 = new WxZfbBalancePay();
                wxZfbBalancePay1.goZfbpaySuccess(bean.getResult());
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });

    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
        mBinding.time.stopTimer();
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
                //                new CacheUtil().savePayType(2,"","","","");//传递消息支付成功跳转支付成功页面

                final IWXAPI msgApi = WXAPIFactory.createWXAPI(OrderPayActivity.this, null);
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
                PayTask alipay = new PayTask(OrderPayActivity.this);
                Map<String, String> result = alipay.payV2(orderInfo, true);

                Message msg = new Message();
                msg.what = ZFBPAY;
                msg.obj = result;
                mHandler.sendMessage(msg);
            }
        };
        @SuppressLint("HandlerLeak")
        private Handler mHandler = new Handler() {
            @SuppressWarnings("unused")
            public void handleMessage(Message msg) {
                switch (msg.what) {
                    case ZFBPAY: {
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
                            Toast.makeText(OrderPayActivity.this, "支付失败", Toast.LENGTH_SHORT).show();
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
        if (type == 2) {
            EventBus.getDefault().post(new MessageEvent(PAY_SEX_SUCCESS, sex));
            finish();
        } else {
            SimpleDateFormat alldate2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");//获取日期时间——EEEE 获取到的就是当前星期几
            String minutes2 = alldate2.format(new Date());
            if (ObjectUtils.isEmpty(refuelingId)) {
                PayResultActivity.newInstance(this, money, payType == 1 ? "微信" : "支付宝", minutes2, num);
            }
            EventBus.getDefault().post(new MessageEvent(PAY_SUCCESS, refuelingId));
            finish();
        }
    }
}
