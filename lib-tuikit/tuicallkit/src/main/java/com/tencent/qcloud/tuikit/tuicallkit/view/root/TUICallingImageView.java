package com.tencent.qcloud.tuikit.tuicallkit.view.root;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.benben.basecommon.bean.MessageEvent;
import com.benben.dialog.CommonDialog;
import com.benben.frame.base.manager.AccountManger;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.tencent.qcloud.tuikit.tuicallkit.R;

import org.greenrobot.eventbus.EventBus;

import java.util.HashMap;
import java.util.Map;

public class TUICallingImageView extends BaseCallView {
    private Context mContext;
    private LinearLayout mLayoutUserView;
    private LinearLayout mLayoutOtherUserContainer;
    private LinearLayout llFollowChat;
    private RelativeLayout mLayoutFunction;
    private TextView mTextTime;
    private TextView mTextCallHint;
    private View mRootView;
    private RelativeLayout mLayoutFloatView;
    private RelativeLayout mLayoutAddUserView;

    public TUICallingImageView(Context context) {
        super(context);
        mContext = context;
        initView();
    }

    public void initView() {
        mRootView = LayoutInflater.from(mContext).inflate(R.layout.tuicalling_background_image_view, this);
        mLayoutFloatView = findViewById(R.id.rl_float_view);
        mLayoutAddUserView = findViewById(R.id.rl_add_user_view);
        mLayoutUserView = findViewById(R.id.rl_single_audio_view);
        mTextCallHint = findViewById(R.id.tv_call_hint);
        mLayoutOtherUserContainer = findViewById(R.id.ll_other_user_container);
        mTextTime = findViewById(R.id.tv_image_time);
        mLayoutFunction = findViewById(R.id.rl_image_function);
        llFollowChat = findViewById(R.id.ll_follow_chat);

//        V2TIMManager.getInstance().addSimpleMsgListener(new V2TIMSimpleMsgListener() {
//            @Override
//            public void onRecvC2CCustomMessage(String msgID, V2TIMUserInfo sender, byte[] customData) {
//                super.onRecvC2CCustomMessage(msgID, sender, customData);
//                String data = new String(customData);
//                Log.e("ywh","接收到"+data);
//                if (data.contains("【礼物】")) {
//                    Log.e("ywh","接收到svga----"+data);
//                    SendGiftCustomBean sendGiftCustomBean = new Gson().fromJson(data, SendGiftCustomBean.class);
//                    if (sendGiftCustomBean.getRecieverId().equals(AccountManger.getInstance().getUserInfo().getUserId())) {
//                        Log.e("ywh","播放svga--------------");
//
//                    }
//                }
//            }
//        });
    }

    @Override
    public void showSvga(String svga) {
        super.showSvga(svga);
    }

    @Override
    public void showSendGiftView(boolean visibility, String userId) {
        super.showSendGiftView(visibility, userId);
    }

    @Override
    public void updateUserView(View view) {
        super.updateUserView(view);
        mLayoutUserView.removeAllViews();
        if (null != view) {
            mLayoutUserView.addView(view);
        }
    }

    @Override
    public void addOtherUserView(View view) {
        super.addOtherUserView(view);
        mLayoutOtherUserContainer.removeAllViews();
        if (null != view) {
            mLayoutOtherUserContainer.addView(view);
        }
    }

    @Override
    public void updateCallingHint(String hint) {
        super.updateCallingHint(hint);
        mTextCallHint.setText(hint);
    }

    @Override
    public void updateCallTimeView(String time) {
        mTextCallHint.setText(String.format("倒计时 %s", time));
    }

    @Override
    public void updateFunctionView(View view) {
        mLayoutFunction.removeAllViews();
        if (null != view) {
            mLayoutFunction.addView(view);
        }
    }

    @Override
    public void updateBackgroundColor(int color) {
        mRootView.setBackgroundColor(color);
    }

    @Override
    public void updateTextColor(int color) {
        super.updateTextColor(color);
        mTextCallHint.setTextColor(color);
        mTextTime.setTextColor(color);
    }

    @Override
    public void enableFloatView(View view) {
        mLayoutFloatView.removeAllViews();
        if (null != view) {
            mLayoutFloatView.addView(view);
        }
    }

    @Override
    public void enableAddUserView(View view) {
        mLayoutAddUserView.removeAllViews();
        if (null != view) {
            mLayoutAddUserView.addView(view);
        }
    }

    @Override
    public void isShowFloatChat(String directId, String userId) {
        llFollowChat.setVisibility(ObjectUtils.isNotEmpty(directId) ? VISIBLE : GONE);
        llFollowChat.setOnClickListener(v -> AppDialogUtils.showTwoBTDialog("温馨提示", "是否跟随进入直播间？", "取消", "确定", () -> {
            Map<String, String> params = new HashMap<>();
            params.put("directId", directId);
            if(!userId.equals(AccountManger.getInstance().getUserInfo().getUserId())) {
                params.put("userId", userId);
            }
            EventBus.getDefault().post(new MessageEvent<>(MessageEvent.GO_ROOM, params));
        }));
    }
}
