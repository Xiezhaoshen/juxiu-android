package com.tencent.qcloud.tuikit.tuichat.bean.message;

import android.text.TextUtils;

import com.blankj.utilcode.util.GsonUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.google.gson.Gson;
import com.tencent.imsdk.v2.V2TIMMessage;
import com.tencent.qcloud.tuikit.timcommon.bean.TUIMessageBean;
import com.tencent.qcloud.tuikit.tuichat.R;
import com.tencent.qcloud.tuikit.tuichat.TUIChatService;
import com.tencent.qcloud.tuikit.tuichat.util.TUIChatLog;

public class FriendApplyBean extends TUIMessageBean {

    private com.tencent.qcloud.tuicore.bean.message.FriendApplyBean.FriendContentBean friendApplyMessageBean = new com.tencent.qcloud.tuicore.bean.message.FriendApplyBean.FriendContentBean();

    @Override
    public String onGetDisplayString() {
        return "【申请结果】";
    }

    @Override
    public void onProcessMessage(V2TIMMessage v2TIMMessage) {
        String data = new String(v2TIMMessage.getCustomElem().getData());
        if (!TextUtils.isEmpty(data)) {
            try {
                com.tencent.qcloud.tuicore.bean.message.FriendApplyBean fromJson = new Gson().fromJson(data, com.tencent.qcloud.tuicore.bean.message.FriendApplyBean.class);
                if (ObjectUtils.isNotEmpty(fromJson.getContent())) {
                    String content = fromJson.getContent();
                    content = content.replace("\\\"", "\"");
                    content = content.replaceAll("(?<!\\\\)\\\\(?!\\\\)", "\\\\\\\\");
                    friendApplyMessageBean = GsonUtils.fromJson(content, com.tencent.qcloud.tuicore.bean.message.FriendApplyBean.FriendContentBean.class);
                }
            } catch (Exception e) {
                TUIChatLog.e("CustomLinkMessageBean", "exception e = " + e);
            }
        }
        if (friendApplyMessageBean != null) {
            setExtra("【挚友申请】");
        } else {
            String text = TUIChatService.getAppContext().getString(R.string.no_support_msg);
            setExtra(text);
        }
    }

    public String getRelationBackground() {
        return friendApplyMessageBean.getRelationBackground();
    }

    public String getRelationName() {
        return friendApplyMessageBean.getRelationName();
    }
}
