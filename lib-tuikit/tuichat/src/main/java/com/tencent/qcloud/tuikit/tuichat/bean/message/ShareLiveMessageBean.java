package com.tencent.qcloud.tuikit.tuichat.bean.message;

import android.text.TextUtils;

import com.google.gson.Gson;
import com.tencent.imsdk.v2.V2TIMMessage;
import com.tencent.qcloud.tuicore.bean.message.ShareLiveBean;
import com.tencent.qcloud.tuikit.timcommon.bean.TUIMessageBean;
import com.tencent.qcloud.tuikit.tuichat.R;
import com.tencent.qcloud.tuikit.tuichat.TUIChatService;
import com.tencent.qcloud.tuikit.tuichat.util.TUIChatLog;

public class ShareLiveMessageBean extends TUIMessageBean {
    private ShareLiveBean shareLiveBean = new ShareLiveBean();

    @Override
    public String onGetDisplayString() {
        return "【分享直播间】";
    }

    @Override
    public void onProcessMessage(V2TIMMessage v2TIMMessage) {
        String data = new String(v2TIMMessage.getCustomElem().getData());
        if (!TextUtils.isEmpty(data)) {
            try {
                shareLiveBean = new Gson().fromJson(data, ShareLiveBean.class);
            } catch (Exception e) {
                TUIChatLog.e("CustomLinkMessageBean", "exception e = " + e);
            }
        }
        if (shareLiveBean != null) {
            setExtra("【分享】");
        } else {
            String text = TUIChatService.getAppContext().getString(R.string.no_support_msg);
            setExtra(text);
        }
    }

    public String getLiveCover() {
        return shareLiveBean.getLiveCover();
    }

    public String getDirectTypeId() {
        return shareLiveBean.getDirectTypeId();
    }

    public String getRoomName() {
        return shareLiveBean.getRoomName();
    }

    public String getRoomId() {
        return shareLiveBean.getRoomId();
    }
}
