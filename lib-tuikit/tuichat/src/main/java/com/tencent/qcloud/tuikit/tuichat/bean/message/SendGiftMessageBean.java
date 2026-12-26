package com.tencent.qcloud.tuikit.tuichat.bean.message;

import android.text.TextUtils;
import android.util.Log;

import com.google.gson.Gson;
import com.tencent.imsdk.v2.V2TIMMessage;
import com.tencent.qcloud.tuicore.bean.message.SendGiftCustomBean;
import com.tencent.qcloud.tuikit.timcommon.bean.TUIMessageBean;
import com.tencent.qcloud.tuikit.tuichat.R;
import com.tencent.qcloud.tuikit.tuichat.TUIChatService;
import com.tencent.qcloud.tuikit.tuichat.util.TUIChatLog;

public class SendGiftMessageBean extends TUIMessageBean {

    private SendGiftCustomBean sendGiftBean;

    @Override
    public String onGetDisplayString() {
        return "【礼物】";
    }

    @Override
    public void onProcessMessage(V2TIMMessage v2TIMMessage) {
        String data = new String(v2TIMMessage.getCustomElem().getData());


        if (!TextUtils.isEmpty(data)) {
            try {
                sendGiftBean = new Gson().fromJson(data, SendGiftCustomBean.class);
            } catch (Exception e) {
                TUIChatLog.e("CustomLinkMessageBean", "exception e = " + e);
            }
        }
        if (sendGiftBean != null) {
            setExtra(sendGiftBean.getGiftName());
        } else {
            String text = TUIChatService.getAppContext().getString(R.string.no_support_msg);
            setExtra(text);
        }
    }




    public String getGiftImg(){
        return sendGiftBean.getGiftImg();
    }


    public String getSvga(){
        return sendGiftBean.getSvga();
    }
    public String getGiftName(){
        return sendGiftBean.getGiftName();
    }

    public String getGiftNum(){
        return sendGiftBean.getGiftNum();
    }

    public String getRecieverId(){
        return sendGiftBean.getRecieverId();
    }
}
