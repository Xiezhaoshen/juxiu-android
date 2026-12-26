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

public class TipsChatMessageBean extends TUIMessageBean {

    private TipsChatCustomBean tipsChatCustomBean;

    @Override
    public String onGetDisplayString() {
        return "提示消息";
    }

    @Override
    public void onProcessMessage(V2TIMMessage v2TIMMessage) {
        String data = new String(v2TIMMessage.getCloudCustomData().getBytes());
        if (!TextUtils.isEmpty(data)) {
            try {
                tipsChatCustomBean = new Gson().fromJson(data, TipsChatCustomBean.class);
            } catch (Exception e) {
                TUIChatLog.e("CustomLinkMessageBean", "exception e = " + e);
            }
        }
        if (tipsChatCustomBean != null) {
            setExtra("提示消息");
        } else {
            String text = TUIChatService.getAppContext().getString(R.string.no_support_msg);
            setExtra(text);
        }
    }



    public String getContent() {
        return tipsChatCustomBean.getContent();
    }


    public String getUserId() {
        return tipsChatCustomBean.getUserId();
    }



}
