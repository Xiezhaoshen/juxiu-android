package com.tencent.qcloud.tuikit.tuichat.classicui.page;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.dialog.CommonDialog;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.manager.AccountManger;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.tencent.qcloud.tuicore.util.ToastUtil;
import com.tencent.qcloud.tuikit.tuichat.R;
import com.tencent.qcloud.tuikit.tuichat.TUIChatConstants;
import com.tencent.qcloud.tuikit.tuichat.bean.ChatInfo;
import com.tencent.qcloud.tuikit.tuichat.presenter.C2CChatPresenter;
import com.tencent.qcloud.tuikit.tuichat.util.TUIChatLog;
import com.tencent.qcloud.tuikit.tuichat.util.TUIChatUtils;

@Route(path = RoutePathCommon.ACTIVITY_MESSAGE_C2C)
public class TUIC2CChatActivity extends TUIBaseChatActivity {
    private static final String TAG = TUIC2CChatActivity.class.getSimpleName();

    private TUIC2CChatFragment chatFragment;
    private C2CChatPresenter presenter;

    /**
     * 单聊
     *
     * @param context
     * @param userId
     * @param nickName
     */
    public static void start(Context context, String userId, String nickName) {
        Intent intent = new Intent(ActivityUtils.getTopActivity(), TUIC2CChatActivity.class);
        intent.putExtra("chatId", userId + "");
        intent.putExtra("chatName", nickName);
        intent.putExtra("chatType", ChatInfo.TYPE_C2C);
        context.startActivity(intent);
    }

    @Override
    public void initChat(ChatInfo chatInfo) {
        TUIChatLog.i(TAG, "inti chat " + chatInfo);


        if (!TUIChatUtils.isC2CChat(chatInfo.getType())) {
            TUIChatLog.e(TAG, "init C2C chat failed , chatInfo = " + chatInfo);
            ToastUtil.toastShortMessage("init c2c chat failed.");
        }
        Bundle extras = getIntent().getExtras();
        String shareData = "";
        int isAdmin = -1;
        if (extras != null) {
            isAdmin = extras.getInt("isAdmin", -1);

            int type = extras.getInt("shareType", 0);
            if (type != 0) {
                shareData = extras.getString("shareData");
            }
        }
        chatFragment = new TUIC2CChatFragment();
        chatInfo.setIsAdmin(isAdmin);
        Bundle bundle = new Bundle();
        bundle.putSerializable(TUIChatConstants.CHAT_INFO, chatInfo);
        if (ObjectUtils.isNotEmpty(shareData)) {
            bundle.putString("shareData", shareData);
        }
        bundle.putInt("isAdmin", isAdmin);
        chatFragment.setArguments(bundle);
        presenter = new C2CChatPresenter();
        presenter.initListener();
        chatFragment.setPresenter(presenter);
        getSupportFragmentManager().beginTransaction().replace(R.id.empty_view, chatFragment).commitAllowingStateLoss();
        if (isAdmin != 1) {
            if (AccountManger.getInstance().getUserInfo().getAdolescentModel() == 1) {
                CommonDialog commonDialog = AppDialogUtils.showOneBTDialog("提示", "您已开启青少年模式，暂不能使用该功能", "确定", () -> {

                });
                commonDialog.setOnDismissListener(dialog -> finish());
            } else {
                getUserIsChat(chatInfo.getId());
            }
        }
    }

    @Override
    protected void onDestroy() {
        if (presenter != null) {
            presenter.removeC2CChatEventListener();
        }
        super.onDestroy();
    }

    private void getUserIsChat(String id) {
        ProRequest.get(TUIC2CChatActivity.this)
                .addParam("toUserId", id)
                .setUrl(BaseRequestApi.URL_USER_IS_CHAT)
                .build()
                .getAsync(new ICallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        if ("1".equals(response)) {
                            CommonDialog commonDialog = AppDialogUtils.showOneBTDialog("提示", "您已被限制聊天", "确定", () -> {

                            });
                            commonDialog.setOnDismissListener(dialog -> finish());
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }
}
