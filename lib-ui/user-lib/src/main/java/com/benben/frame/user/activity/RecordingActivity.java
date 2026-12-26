package com.benben.frame.user.activity;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.Manifest;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;

import com.benben.basecommon.bean.MessageEvent;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.pop.VoiceFreePop;
import com.benben.frame.base.upload.IUploadView;
import com.benben.frame.base.upload.UpLoadPresenter;
import com.benben.frame.base.utils.AudioPlayer;
import com.benben.frame.user.R;
import com.benben.frame.user.adapter.RecordingAdapter;
import com.benben.frame.user.bean.MyInviteBean;
import com.benben.frame.user.databinding.ActivityRecordingBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.benben.utils.FlowLayoutManager;
import com.blankj.utilcode.util.ToastUtils;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RecordingActivity extends BaseMVPActivity<ActivityRecordingBinding> implements IUploadView {

    private int recordType = 0;  //0开始录制  1点击播放/暂停  2重录
    private int playType = 0; //是否在播放音频  0否 1是
    public CountDownTimer mCountDownTimer;//录音计时器
    public CountDownTimer mCountPlayTimer;
    private final int recordTime = 15;
    private VoiceFreePop voiceFreePop;
    private UpLoadPresenter upLoadPresenter;
    private String voiceTag;
    private String voiceTagId;
    private String voiceUrl;
    private int voiceDuration;
    private RecordingAdapter recordingAdapter;
    //是否播放已经上传的声音
    private boolean playOnlineAudio = false;


    @Override
    protected int onLayoutId() {
        return R.layout.activity_recording;
    }

    @Override
    protected void onInitView() {
        centerTitle.setText("录音");
        voiceTag = getIntent().getStringExtra("voiceTag");
        voiceTagId = getIntent().getStringExtra("voiceTagId");
        voiceUrl = getIntent().getStringExtra("voiceUrl");
        voiceDuration = getIntent().getIntExtra("voiceDuration", 0);
//        mBinding.ivSoundPlay.setOnTouchListener(new RecordOnTouchListener());
//        seleteAudition();

        if (null != voiceUrl && !voiceUrl.isEmpty()) {
            mBinding.ivSoundAnew.setVisibility(View.VISIBLE);
        }

        if (voiceDuration > 0) {
            mBinding.tvTimes.setText(voiceDuration < 10 ? ("00:0" + voiceDuration) : ("00:" + voiceDuration));
            playOnlineAudio = true;
            setButtonType();
            mBinding.ivUpload.setVisibility(View.GONE);
            mBinding.tvUpload.setVisibility(View.GONE);
        }

        upLoadPresenter = new UpLoadPresenter();
        upLoadPresenter.setBaseView(this);
        upLoadPresenter.setContext(this);

        initAdapter();
    }

    private void initAdapter() {
        mBinding.rvType.setLayoutManager(new FlowLayoutManager());
        recordingAdapter = new RecordingAdapter();
        mBinding.rvType.setAdapter(recordingAdapter);

        String[] split = voiceTag.split(",");
        List<String> tags = new ArrayList<>();
        for (int i = 0; i < split.length; i++) {
            tags.add(split[i]);
        }
        recordingAdapter.setList(tags);
    }

    @Override
    protected void onEvent() {

        mBinding.ivSoundPlay.setOnClickListener(v -> {
            if (recordType == 0) {
                XXPermissions.with(RecordingActivity.this)
                        .permission(Permission.RECORD_AUDIO)
                        .request(new OnPermissionCallback() {
                            @Override
                            public void onGranted(@NonNull List<String> permissions, boolean allGranted) {
                                if (allGranted) {
                                    seleteAudition();
                                    mCountDownTimer.start();
                                    AudioPlayer.getInstance().stopPlay();
                                    AudioPlayer.getInstance().startRecord(new AudioPlayer.Callback() {
                                        @Override
                                        public void onCompletion(Boolean success) {
                                            Log.e("ywh", "onCompletion-------");
                                            recordComplete(success);


                                        }
                                    }, recordTime);
                                } else {
                                    showToast("录音需要您同意权限奥");
                                }
                            }
                        });
            } else {
                if (!TextUtils.isEmpty(AudioPlayer.getInstance().getPath())) {
                    AudioPlayer.getInstance().stopRecord();
                }
            }


        });
        mBinding.ivSoundPause.setOnClickListener(v -> {
            //是否在播放音频  0否 1是
            if (playType == 0) {

                playType = 1;
                recordType = 1;  //0开始录制  1点击播放/暂停  2重录
                mBinding.tvStatus.setText("点击暂停");
                mBinding.ivSoundPause.setImageResource(R.mipmap.icon_record_puase);

                AudioPlayer.getInstance().startPlay(playOnlineAudio ? voiceUrl : AudioPlayer.getInstance().getPath(), new AudioPlayer.Callback() {
                    @Override
                    public void onCompletion(Boolean success) {
                        Log.e("播放完成","success:"+success.toString());

                        playType = 0;
                        recordType = 2;

                        mBinding.tvTimes.setText("00:00");
                        mBinding.tvStatus.setText("点击播放");

                    }
                });

                if (mCountPlayTimer != null) {
                    mCountPlayTimer.cancel();
                    mCountPlayTimer = null;

                }
                long duration = AudioPlayer.getInstance().getDuration();
                mCountPlayTimer = new CountDownTimer(duration, 1000) {
                    @SuppressLint("SetTextI18n")
                    @Override
                    public void onTick(long millisUntilFinished) {
                        Log.e("ywh", "millisUntilFinished----" + millisUntilFinished);
                        int time = (int) (duration - millisUntilFinished) / 1000;
                        String timeStr = "";
                        if (time < 10) {
                            timeStr = "00:0" + time;
                        } else {
                            timeStr = "00:" + time;
                        }
                        mBinding.tvTimes.setText(timeStr);
                    }

                    @Override
                    public void onFinish() {
                    }
                };
                mCountPlayTimer.start();

            } else {
                mBinding.ivSoundAnew.setVisibility(View.VISIBLE);
                mBinding.tvSoundAnew.setVisibility(View.VISIBLE);
                playType = 0;
                AudioPlayer.getInstance().pausePlay();

                mBinding.ivSoundPause.setImageResource(R.mipmap.icon_record_palying);

                if (mCountPlayTimer != null) {
                    mCountPlayTimer.cancel();
                    mCountPlayTimer = null;
                }
                mBinding.tvTimes.setText("00:00");
            }

        });


        mBinding.tvUpload.setOnClickListener(v -> {
            uploadFile();
        });

        mBinding.ivUpload.setOnClickListener(v -> {
            uploadFile();
        });


        mBinding.ivSoundAnew.setOnClickListener(v -> {

            if (mCountPlayTimer != null) {
                mCountPlayTimer.cancel();
                mCountPlayTimer = null;
            }
            AudioPlayer.getInstance().stopPlay();
            mBinding.tvTimes.setText("00:00");
            playOnlineAudio = false;

            playType = 0;
            recordType = 0;
            mBinding.tvStatus.setText("点击开始录音");

            mBinding.ivSoundAnew.setVisibility(View.GONE);
            mBinding.tvSoundAnew.setVisibility(View.GONE);
            mBinding.ivUpload.setVisibility(View.GONE);
            mBinding.tvUpload.setVisibility(View.GONE);


            mBinding.ivSoundPlay.setVisibility(View.VISIBLE);
            mBinding.ivSoundPause.setVisibility(View.GONE);

            AudioPlayer.getInstance().clearPath();
        });

    }

    private void uploadFile() {
        List<String> list = new ArrayList<>();
        list.add(AudioPlayer.getInstance().getPath());
        upLoadPresenter.upload(list);
    }

    @Override
    public void setUploadPaths(List<String> path) {
        if (path == null || path.size() < 1) {
            return;
        }
        String url = path.get(0);
        long duration = AudioPlayer.getInstance().getDuration();
        String time = duration / 1000 + "";
        Map<String, Object> params = new HashMap<>();
        params.put("voice", url);
        params.put("voiceDuration", time);
        params.put("voiceTag", voiceTagId);
        mPresenter.addPost2(BaseRequestApi.URL_VOICE_ADD, params, new ICallback<MyInviteBean>() {

            @Override
            public void onSuccess(MyInviteBean response) {
                ToastUtils.showShort("提交成功");
                EventBus.getDefault().post(new MessageEvent<>(MessageEvent.REFRESH_PERSONAL));
                finish();
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }


    class RecordOnTouchListener implements View.OnTouchListener {
        @Override
        public boolean onTouch(View v, MotionEvent motionEvent) {

            switch (motionEvent.getAction()) {
                case MotionEvent.ACTION_DOWN:
                    XXPermissions.with(RecordingActivity.this)
                            .permission(Permission.RECORD_AUDIO)
                            .request(new OnPermissionCallback() {
                                @Override
                                public void onGranted(@NonNull List<String> permissions, boolean allGranted) {
                                    if (allGranted) {
                                        seleteAudition();

                                        voiceFreePop = new VoiceFreePop(getBaseContext());
                                        voiceFreePop.setTips("长按进行录音");
                                        voiceFreePop.showPopupWindow();

                                        AudioPlayer.getInstance().stopPlay();
                                        AudioPlayer.getInstance().startRecord(new AudioPlayer.Callback() {
                                            @Override
                                            public void onCompletion(Boolean success) {
                                                Log.e("ywh", "onCompletion-------");
                                                recordComplete(success);
                                            }
                                        }, recordTime);
                                    } else {
                                        showToast("录音需要您同意权限奥");
                                    }
                                }
                            });

                    break;
                case MotionEvent.ACTION_CANCEL:
                case MotionEvent.ACTION_UP:
                    if (!TextUtils.isEmpty(AudioPlayer.getInstance().getPath())) {
                        AudioPlayer.getInstance().stopRecord();
                    }
                    if (voiceFreePop != null && voiceFreePop.isShowing()) {
                        voiceFreePop.dismiss();
                    }
                    break;
                default:
                    break;
            }
            return true;
        }
    }


    private void recordComplete(boolean success) {
        long duration = AudioPlayer.getInstance().getDuration();
        Log.e("ywh", "duration----" + duration);
        //小于5秒提醒重录
        if (duration < 5000) {
            mCountDownTimer.cancel();
            mCountDownTimer = null;
            recordTooShort();
            seleteAudition();
            recordType = 0;
            mBinding.tvTimes.setText("00:00");
            return;
        }
        if (!success) {
            mCountDownTimer.cancel();
            mCountDownTimer = null;
            recordFailed();
            recordType = 0;
            mBinding.tvTimes.setText("00:00");
            return;
        }
        statusAudition();
    }


    private void seleteAudition() {
        AudioPlayer.getInstance().clearPath();

        recordType = 1;
        mBinding.tvStatus.setText("点击结束");

        mCountDownTimer = new CountDownTimer(1000L * recordTime, 1000) {
            @SuppressLint("SetTextI18n")
            @Override
            public void onTick(long millisUntilFinished) {
                Log.e("ywh", "millisUntilFinished----" + millisUntilFinished);
                int time = (int) (recordTime - millisUntilFinished / 1000);
                String timeStr = "";
                if (time < 10) {
                    timeStr = "00:0" + time;
                } else {
                    timeStr = "00:" + time;
                }
                mBinding.tvTimes.setText(timeStr);


            }

            @Override
            public void onFinish() {
            }
        };
    }


    /**
     * 提醒重新录制
     */
    public void recordTooShort() {
        showToast("录制必须超过5秒");
    }

    /**
     * 录制失败
     */
    public void recordFailed() {
        showToast("录音失败");

    }

    /**
     * 录制完成
     */
    private void statusAudition() {
        setButtonType();
        recordType = 2;
        if (mCountDownTimer != null) {
            mCountDownTimer.cancel();
            mCountDownTimer = null;
        }

    }

    private void setButtonType() {
        playType = 0;
        mBinding.tvStatus.setText("点击播放");

        mBinding.ivSoundAnew.setVisibility(View.VISIBLE);
        mBinding.tvSoundAnew.setVisibility(View.VISIBLE);
        mBinding.ivUpload.setVisibility(View.VISIBLE);
        mBinding.tvUpload.setVisibility(View.VISIBLE);


        mBinding.ivSoundPlay.setVisibility(View.GONE);
        mBinding.ivSoundPause.setVisibility(View.VISIBLE);
    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
        AudioPlayer.getInstance().stopPlay();
    }
}