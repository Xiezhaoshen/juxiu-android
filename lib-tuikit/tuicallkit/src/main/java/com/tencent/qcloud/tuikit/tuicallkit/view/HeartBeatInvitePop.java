package com.tencent.qcloud.tuikit.tuicallkit.view;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.blankj.utilcode.util.ColorUtils;
import com.lxj.xpopup.core.CenterPopupView;
import com.tencent.qcloud.tuikit.tuicallkit.R;
import com.tencent.qcloud.tuikit.tuicallkit.base.TUICallingAction;

public class HeartBeatInvitePop extends CenterPopupView {
    private final OnHeartBeatInvitePopListener listener;

    public HeartBeatInvitePop(@NonNull Context context,  OnHeartBeatInvitePopListener listener) {
        super(context);
        this.listener = listener;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_heart_beat_invite;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        TUICallingAction tuiCallingAction = new TUICallingAction(getContext());
        findViewById(R.id.tv_refuse).setOnClickListener(v -> {
            tuiCallingAction.reject(null);
            dismiss();
        });
        findViewById(R.id.tv_watch).setOnClickListener(v -> {
            if (listener != null) {
                listener.onAccept();
                dismiss();
            }
        });
        TextView tvInviteName = findViewById(R.id.tv_invite_name);
        SpannableStringBuilder spannableStringBuilder = SpannableStringBuilder.valueOf("");
//        spannableStringBuilder.setSpan(new ForegroundColorSpan(ColorUtils.getColor(R.color.main_color)), 0, userName.length(), SpannableStringBuilder.SPAN_INCLUSIVE_EXCLUSIVE);
        spannableStringBuilder.append("有用户邀请您心动连线");
        tvInviteName.setText(spannableStringBuilder);
    }

    public interface OnHeartBeatInvitePopListener {
        void onAccept();
    }
}
