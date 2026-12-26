package com.benben.frame.wallet.service;

import static com.benben.basecommon.bean.MessageEvent.PAY_SUCCESS;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.widget.Toast;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.alipay.sdk.app.PayTask;
import com.benben.basecommon.BenBenTools;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.PayResult;
import com.benben.frame.base.event.PaySuccessEvent;
import com.benben.frame.base.service.IChoosePayModeService;
import com.benben.frame.base.utils.AuditVersionHelper;
import com.benben.frame.wallet.activity.OrderPayActivity;
import com.benben.frame.wallet.bean.AliPayBean;
import com.benben.frame.wallet.bean.WxPayBean;
import com.benben.frame.wallet.bean.WxPayOrderBean;
import com.benben.frame.wallet.pop.ChoosePayModePop;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.share.Constants;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.tencent.mm.opensdk.modelbase.BaseResp;
import com.tencent.mm.opensdk.modelpay.PayReq;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * 首充等场景：直接弹出选择支付方式并支付（跳过充值档位列表）。
 */
@Route(path = RoutePathCommon.SERVICE_CHOOSE_PAY_MODE)
public class ChoosePayModeServiceImpl implements IChoosePayModeService {

    /** 本服务发起的微信支付，等待 WXPayEntry 回调 */
    private volatile boolean waitingWxResult;

    @Override
    public void init(Context context) {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
    }

    @Override
    public void showChoosePayModeAndPay(String moneyYuan) {
        Activity activity = ActivityUtils.getTopActivity();
        if (activity == null || activity.isFinishing()) {
            ToastUtils.showShort("页面异常，请稍后重试");
            return;
        }
        if (TextUtils.isEmpty(moneyYuan)) {
            ToastUtils.showShort("充值金额异常");
            return;
        }
        AuditVersionHelper.check(isAudit -> {
            if (isAudit) {
                ToastUtils.showShort("暂不支持充值");
                return;
            }
            if (activity.isFinishing()) {
                return;
            }
            ChoosePayModePop confirm = new ChoosePayModePop(activity, value -> {
                if (Objects.equals(value, "1")) {
                    giWxPay(activity, moneyYuan);
                } else {
                    goZfbPay(activity, moneyYuan);
                }
            });
            confirm.showPopupWindow();
            confirm.setPrice("确认支付 ¥" + moneyYuan);
        });
    }

    private void giWxPay(Activity activity, String money) {
        Map<String, Object> params = new HashMap<>();
        params.put("money", money);
        params.put("type", 1);
        params.put("peerageId", "");
        params.put("goldPrice", money);
        params.put("monthNum", 1);
        ProRequest.get(activity).setUrl(BaseRequestApi.URL_WX_PAY).addParams(params).build()
                .postAsync(new ICallback<WxPayOrderBean>() {
                    @Override
                    public void onSuccess(WxPayOrderBean bean) {
                        if (ObjectUtils.isNotEmpty(bean.getResult())) {
                            goWxPay(activity, bean.getResult());
                        } else {
                            ToastUtils.showShort("充值成功");
                            EventBus.getDefault().post(new MessageEvent(PAY_SUCCESS));
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }

    private void goZfbPay(Activity activity, String money) {
        Map<String, Object> params = new HashMap<>();
        params.put("money", money);
        params.put("type", 1);
        params.put("peerageId", "");
        params.put("goldPrice", money);
        params.put("monthNum", 1);
        ProRequest.get(activity).setUrl(BaseRequestApi.URL_ALIPAY).addParams(params).build()
                .postAsync(new ICallback<AliPayBean>() {
                    @Override
                    public void onSuccess(AliPayBean bean) {
                        if (ObjectUtils.isNotEmpty(bean.getResult())) {
                            goAliPay(activity, bean.getResult());
                        } else {
                            ToastUtils.showShort("充值成功");
                            EventBus.getDefault().post(new MessageEvent(PAY_SUCCESS));
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }

    private void goWxPay(Activity activity, WxPayBean bean) {
        if (bean == null) {
            return;
        }
        waitingWxResult = true;
        final IWXAPI msgApi = WXAPIFactory.createWXAPI(activity, null);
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

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onPaySuccess(PaySuccessEvent event) {
        if (!waitingWxResult) {
            return;
        }
        waitingWxResult = false;
        ToastUtils.showShort("充值成功");
        EventBus.getDefault().post(new MessageEvent(PAY_SUCCESS));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onWxResp(BaseResp resp) {
        if (!waitingWxResult || resp == null) {
            return;
        }
        if (resp.errCode != 0) {
            waitingWxResult = false;
        }
    }

    private void goAliPay(Activity activity, String orderInfo) {
        if (BenBenTools.isStringEmpty(orderInfo)) {
            return;
        }
        new Thread(() -> {
            PayTask alipay = new PayTask(activity);
            Map<String, String> result = alipay.payV2(orderInfo, true);
            Message msg = new Message();
            msg.what = OrderPayActivity.ZFBPAY;
            msg.obj = result;
            aliHandler.sendMessage(msg);
        }).start();
    }

    @SuppressLint("HandlerLeak")
    private final Handler aliHandler = new Handler() {
        @Override
        @SuppressWarnings("unchecked")
        public void handleMessage(Message msg) {
            if (msg.what != OrderPayActivity.ZFBPAY) {
                return;
            }
            PayResult payResult = new PayResult((Map<String, String>) msg.obj);
            if (TextUtils.equals(payResult.getResultStatus(), "9000")) {
                ToastUtils.showShort("充值成功");
                EventBus.getDefault().post(new MessageEvent(PAY_SUCCESS));
            } else {
                Activity activity = ActivityUtils.getTopActivity();
                if (activity != null) {
                    Toast.makeText(activity, "支付失败", Toast.LENGTH_SHORT).show();
                }
            }
        }
    };
}
