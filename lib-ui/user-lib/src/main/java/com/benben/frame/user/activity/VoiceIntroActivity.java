package com.benben.frame.user.activity;

import static com.benben.frame.base.app.BaseRequestApi.URL_DELETE_VOICE;

import android.annotation.SuppressLint;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.view.View;

import com.benben.dialog.CommonDialog;
import com.benben.frame.base.bean.UserInfo;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.base.utils.AudioPlayer;
import com.benben.frame.user.R;
import com.benben.frame.user.databinding.ActivityVoiceIntroBinding;
import com.benben.frame.user.pop.RecordVoicePop;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ToastUtils;


/**
 * 声音自我介绍
 */
public class VoiceIntroActivity extends BaseMVPActivity<ActivityVoiceIntroBinding> {


    private CountDownTimer mCountPlayTimer;
    private String voiceUrl;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_voice_intro;
    }

    @Override
    protected void onInitView() {

        initVoice();
    }

    private void initVoice() {
        voiceUrl = AccountManger.getInstance().getUserInfo().getVoiceUrl();
        if (TextUtils.isEmpty(voiceUrl)) {
            mBinding.llNoVoice.setVisibility(View.VISIBLE);
            mBinding.llHasVoice.setVisibility(View.GONE);
            mBinding.tvDelete.setVisibility(View.GONE);
        } else {
            mBinding.llNoVoice.setVisibility(View.GONE);
            mBinding.llHasVoice.setVisibility(View.VISIBLE);
            mBinding.tvDelete.setVisibility(View.VISIBLE);
            long duration = AudioPlayer.getInstance().getDuration(voiceUrl);
            mBinding.tvTime.setText(duration / 1000 + "S");
        }
    }

    @Override
    protected void onEvent() {
        mBinding.tvRecord.setOnClickListener(view -> {
            showRecordPop();
        });

        mBinding.tvRestart.setOnClickListener(view -> {
            showRecordPop();
        });
        mBinding.tvDelete.setOnClickListener(view -> AppDialogUtils.showTwoBTDialog("温馨提醒", "是否删除该录音？", "取消", "删除", new CommonDialog.OnClickListener() {
            @Override
            public void rightOnClick() {
                deleteVoice();
            }
        }));
        mBinding.llVoice.setOnClickListener(view -> {
            if (AudioPlayer.getInstance().isPlaying()) {
                AudioPlayer.getInstance().pausePlay();
                if (!TextUtils.isEmpty(voiceUrl)) {
                    long duration = AudioPlayer.getInstance().getDuration(voiceUrl);
                    mBinding.tvTime.setText(duration / 1000 + "S");
                }
                mBinding.ivPlay.setImageResource(R.mipmap.img_voice_pause_small);
                if (mCountPlayTimer != null) {
                    mCountPlayTimer.cancel();
                    mCountPlayTimer = null;
                }
                return;
            }
            initPlayTimer();
            mBinding.ivPlay.setImageResource(R.mipmap.img_voice_play_small);
            AudioPlayer.getInstance().startPlay(voiceUrl, new AudioPlayer.Callback() {
                @Override
                public void onCompletion(Boolean success) {
                    if (mCountPlayTimer != null) {
                        mCountPlayTimer.cancel();
                        mCountPlayTimer = null;
                    }
                    mBinding.ivPlay.setImageResource(R.mipmap.img_voice_pause_small);
                }
            });
        });
    }

    private void showRecordPop() {

        if (mCountPlayTimer != null) {
            mCountPlayTimer.cancel();
            mCountPlayTimer = null;
        }

        AudioPlayer.getInstance().stopPlay();
        if (!TextUtils.isEmpty(voiceUrl)) {
            long duration = AudioPlayer.getInstance().getDuration(voiceUrl);
            mBinding.tvTime.setText(duration / 1000 + "S");
        }
        RecordVoicePop recordVoicePop = new RecordVoicePop(mActivity);
        recordVoicePop.showPopupWindow();
        recordVoicePop.setRecordVoiceListener(new RecordVoicePop.RecordVoiceListener() {
            @Override
            public void onRecordVoiceSuccess(String url) {
                voiceUrl = url;
                if (TextUtils.isEmpty(voiceUrl)) {
                    mBinding.llNoVoice.setVisibility(View.VISIBLE);
                    mBinding.llHasVoice.setVisibility(View.GONE);
                } else {
                    mBinding.llNoVoice.setVisibility(View.GONE);
                    mBinding.llHasVoice.setVisibility(View.VISIBLE);
                    mBinding.tvDelete.setVisibility(View.VISIBLE);
                    int duration = AudioPlayer.getInstance().getDuration(url);
                    mBinding.tvTime.setText(duration / 1000 + "S");
                    UserInfo userInfo = AccountManger.getInstance().getUserInfo();
                    userInfo.setVoiceUrl(voiceUrl);
                    AccountManger.getInstance().setUserInfo(userInfo);
                }

            }
        });
    }


    public void initPlayTimer() {
        if (TextUtils.isEmpty(voiceUrl)) {
            return;
        }
        long duration = AudioPlayer.getInstance().getDuration(voiceUrl);
        mCountPlayTimer = new CountDownTimer(duration, 1000) {
            @SuppressLint("SetTextI18n")
            @Override
            public void onTick(long millisUntilFinished) {
                int time = (int) (duration - millisUntilFinished) / 1000;
                mBinding.tvTime.setText(time + "S");
            }

            @Override
            public void onFinish() {
            }
        };
        mCountPlayTimer.start();
    }


    @Override
    protected void onStop() {
        super.onStop();
        if (mCountPlayTimer != null) {
            mCountPlayTimer.cancel();
            mCountPlayTimer = null;
        }

        if (AudioPlayer.getInstance().isPlaying()) {
            AudioPlayer.getInstance().pausePlay();

            mBinding.ivPlay.setImageResource(R.mipmap.img_voice_pause_small);
        }
    }

    private void deleteVoice() {
        ProRequest.get(this)
                .setUrl(URL_DELETE_VOICE)
                .build()
                .postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("删除成功");
                        UserInfo userInfo = AccountManger.getInstance().getUserInfo();
                        userInfo.setVoiceUrl("");
                        AccountManger.getInstance().setUserInfo(userInfo);
                        initVoice();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });
    }

}