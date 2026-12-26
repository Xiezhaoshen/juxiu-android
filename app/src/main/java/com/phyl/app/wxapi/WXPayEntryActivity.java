package com.phyl.app.wxapi;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import com.benben.frame.base.event.PaySuccessEvent;
import com.benben.share.Constants;
import com.blankj.utilcode.util.ToastUtils;
import com.tencent.mm.opensdk.modelbase.BaseReq;
import com.tencent.mm.opensdk.modelbase.BaseResp;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.IWXAPIEventHandler;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;

import org.greenrobot.eventbus.EventBus;

public class WXPayEntryActivity extends Activity implements IWXAPIEventHandler {
    private IWXAPI wxAPI;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        wxAPI = WXAPIFactory.createWXAPI(this, Constants.WX_APP_ID);
        wxAPI.handleIntent(getIntent(), this);
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        wxAPI.handleIntent(getIntent(), this);
    }

    @Override
    public void onReq(BaseReq baseReq) {

    }

    @Override
    public void onResp(BaseResp baseResp) {
        Log.e("WXPayEntryActivity", "code=" + baseResp.errCode);
        EventBus.getDefault().post(baseResp);
        if (baseResp.errCode == 0) {
            //支付成功,涉及需要跳转页面传递数据，可使用EventBus
            EventBus.getDefault().post(new PaySuccessEvent(0));
            finish();

        } else if (baseResp.errCode == BaseResp.ErrCode.ERR_USER_CANCEL) {
            //取消支付
            ToastUtils.showShort("取消支付");
            Log.e("WXPayEntryActivity", "取消支付");
        } else {
            //支付失败
            ToastUtils.showShort("支付失败");
            Log.e("WXPayEntryActivity", "支付失败");
        }
        finish();
    }
}



