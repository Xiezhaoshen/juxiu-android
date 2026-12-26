package com.phyl.app.frame.ui.message;


import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import androidx.fragment.app.FragmentTransaction;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.dialog.CommonDialog;
import com.phyl.app.R;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.manager.AccountManger;
import com.phyl.app.databinding.ActivityImMesdetailPopBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ActivityUtils;
import com.luck.picture.lib.utils.DensityUtil;
import com.tencent.imsdk.v2.V2TIMGroupAtInfo;
import com.tencent.imsdk.v2.V2TIMMessage;
import com.tencent.qcloud.tuicore.TUIConstants;
import com.tencent.qcloud.tuicore.TUILogin;
import com.tencent.qcloud.tuicore.util.ToastUtil;
import com.tencent.qcloud.tuikit.timcommon.bean.TUIMessageBean;
import com.tencent.qcloud.tuikit.tuichat.TUIChatConstants;
import com.tencent.qcloud.tuikit.tuichat.bean.ChatInfo;
import com.tencent.qcloud.tuikit.tuichat.bean.DraftInfo;
import com.tencent.qcloud.tuikit.tuichat.bean.GroupInfo;
import com.tencent.qcloud.tuikit.tuichat.bean.GroupMemberInfo;
import com.tencent.qcloud.tuikit.tuichat.classicui.page.TUIC2CChatFragment;
import com.tencent.qcloud.tuikit.tuichat.presenter.C2CChatPresenter;
import com.tencent.qcloud.tuikit.tuichat.util.ChatMessageBuilder;
import com.tencent.qcloud.tuikit.tuichat.util.TUIChatUtils;

import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.List;


/**
 * 人物专访
 */
@Route(path = RoutePathCommon.ACTIVITY_IMMESSAGEGROUPDETAILPOPACTIVITY)
public class ImMessageDetailPopActivity extends BaseMVPActivity<ActivityImMesdetailPopBinding> {


    private TUIC2CChatFragment chatFragment;
    private C2CChatPresenter presenter;


    @Override
    protected int onLayoutId() {
        return R.layout.activity_im_mesdetail_pop;
    }

    @Override
    protected void onInitView() {


        windowColor();


        Bundle bundles = getIntent().getExtras();

        if (!TUILogin.isUserLogined()) {
            ToastUtil.toastShortMessage(getString(com.tencent.qcloud.tuikit.tuichat.R.string.chat_tips_not_login));
            finish();
            return;
        }

        ChatInfo chatInfo = getChatInfo(getIntent());


        if (!TUIChatUtils.isGroupChat(chatInfo.getType())) {

//            ToastUtil.toastShortMessage("init group chat failed.");
        }
        chatFragment = new TUIC2CChatFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable(TUIChatConstants.CHAT_INFO, chatInfo);
        chatFragment.setArguments(bundle);
        presenter = new C2CChatPresenter();
        presenter.initListener();
        chatFragment.setPresenter(presenter);
//        getSupportFragmentManager().beginTransaction().replace(com.tencent.qcloud.tuikit.tuichat.R.id.empty_view, chatFragment).commitAllowingStateLoss();


        //开启事务
        FragmentTransaction mFragmentTransaction = getSupportFragmentManager().beginTransaction();

//        Fragment dyOneFragment = new TUIFoldedConversationFragment();
        //加入事务
        mFragmentTransaction.add(R.id.fmTab, chatFragment);
        //提交事务
        mFragmentTransaction.commitAllowingStateLoss();
        if (AccountManger.getInstance().getUserInfo().getAdolescentModel() == 1) {
            CommonDialog commonDialog = AppDialogUtils.showOneBTDialog("提示", "您已开启青少年模式，暂不能使用该功能", "确定", () -> {

            });
            commonDialog.setOnDismissListener(dialog -> finish());
        } else {
            getUserIsChat(chatInfo.getId());
        }
    }

    private void windowColor() {
        Window window = getWindow();
        //取消设置Window半透明的Flag
        window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
        //添加Flag把状态栏设为可绘制模式
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);


        //设置状态栏为透明/或者需要的颜色
//        window.setStatusBarColor(getResources().getColor(R.color.color_4c686969));

        getWindow().setGravity(Gravity.BOTTOM);//设置显示在底部 默认在中间


        WindowManager m = getWindowManager();
        Display d = m.getDefaultDisplay(); // 为获取屏幕宽、高
        android.view.WindowManager.LayoutParams p = getWindow().getAttributes();
        p.width = WindowManager.LayoutParams.MATCH_PARENT;//设置宽度满屏
        p.height = DensityUtil.dip2px(ActivityUtils.getTopActivity(), 500); // 高度设置为屏幕的0.3
        getWindow().setAttributes(p);
        setFinishOnTouchOutside(true);//允许点击空白处关闭
    }

    private ChatInfo getChatInfo(Intent intent) {
        int chatType = intent.getIntExtra(TUIConstants.TUIChat.CHAT_TYPE, ChatInfo.TYPE_INVALID);
        ChatInfo chatInfo;
        if (chatType == ChatInfo.TYPE_C2C) {
            chatInfo = new ChatInfo();
        } else if (chatType == ChatInfo.TYPE_GROUP) {
            chatInfo = new GroupInfo();
        } else {
            return null;
        }
        chatInfo.setType(chatType);
        chatInfo.setId(intent.getStringExtra(TUIConstants.TUIChat.CHAT_ID));
        chatInfo.setChatName(intent.getStringExtra(TUIConstants.TUIChat.CHAT_NAME));
        DraftInfo draftInfo = new DraftInfo();
        draftInfo.setDraftText(intent.getStringExtra(TUIConstants.TUIChat.DRAFT_TEXT));
        draftInfo.setDraftTime(intent.getLongExtra(TUIConstants.TUIChat.DRAFT_TIME, 0));
        chatInfo.setDraft(draftInfo);
        chatInfo.setTopChat(intent.getBooleanExtra(TUIConstants.TUIChat.IS_TOP_CHAT, false));
        V2TIMMessage v2TIMMessage = (V2TIMMessage) intent.getSerializableExtra(TUIConstants.TUIChat.LOCATE_MESSAGE);
        TUIMessageBean messageInfo = ChatMessageBuilder.buildMessage(v2TIMMessage);
        chatInfo.setLocateMessage(messageInfo);
        chatInfo.setAtInfoList((List<V2TIMGroupAtInfo>) intent.getSerializableExtra(TUIConstants.TUIChat.AT_INFO_LIST));
        chatInfo.setFaceUrl(intent.getStringExtra(TUIConstants.TUIChat.FACE_URL));
        chatInfo.setEnableAudioCall(intent.getBooleanExtra(TUIConstants.TUIChat.ENABLE_AUDIO_CALL, true));
        chatInfo.setEnableVideoCall(intent.getBooleanExtra(TUIConstants.TUIChat.ENABLE_VIDEO_CALL, true));
        chatInfo.setEnableRoom(intent.getBooleanExtra(TUIConstants.TUIChat.ENABLE_ROOM, true));
        if (chatType == ChatInfo.TYPE_GROUP) {
            GroupInfo groupInfo = (GroupInfo) chatInfo;
            groupInfo.setGroupName(intent.getStringExtra(TUIConstants.TUIChat.GROUP_NAME));
            groupInfo.setGroupType(intent.getStringExtra(TUIConstants.TUIChat.GROUP_TYPE));
            groupInfo.setJoinType(intent.getIntExtra(TUIConstants.TUIChat.JOIN_TYPE, 0));
            groupInfo.setMemberCount(intent.getIntExtra(TUIConstants.TUIChat.MEMBER_COUNT, 0));
            groupInfo.setMessageReceiveOption(intent.getBooleanExtra(TUIConstants.TUIChat.RECEIVE_OPTION, false));
            groupInfo.setNotice(intent.getStringExtra(TUIConstants.TUIChat.NOTICE));
            groupInfo.setOwner(intent.getStringExtra(TUIConstants.TUIChat.OWNER));
            groupInfo.setMemberDetails((List<GroupMemberInfo>) intent.getSerializableExtra(TUIConstants.TUIChat.MEMBER_DETAILS));
        }

        if (TextUtils.isEmpty(chatInfo.getId())) {
            return null;
        }
        return chatInfo;
    }

    @Override
    protected void onEvent() {
        mBinding.llroot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    @Override
    protected boolean isUseEventBus() {
        return true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void message(MessageEvent event) {
        if (event.getType() == MessageEvent.POP_CLOSE) {
            finish();
        }
    }

    private void getUserIsChat(String id) {
        ProRequest.get(this)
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