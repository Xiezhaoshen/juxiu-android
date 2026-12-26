package com.benben.frame.user.pop;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.CountDownTimer;
import android.util.Log;
import android.view.Gravity;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.pop.BasePopup;
import com.benben.frame.base.upload.IUploadView;
import com.benben.frame.base.upload.UpLoadPresenter;
import com.benben.frame.base.utils.AudioPlayer;
import com.benben.frame.base.utils.permission.PermissionInterceptor;
import com.benben.frame.user.R;
import com.benben.frame.user.databinding.PopRecordVoiceBinding;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RecordVoicePop extends BasePopup implements IUploadView {

    private PopRecordVoiceBinding mBinding;
    private int playType = 0;  //0未播放  1、播放中  2、播放完成
    private int isRecord = 0;  //0未录制  1、录制中  2、已完成
    private final int recordTime = 15;//最大录制时间
    private CountDownTimer mCountDownTimer;
    public CountDownTimer mCountPlayTimer;
    private UpLoadPresenter upLoadPresenter;

    public RecordVoicePop(Context context) {
        super(context);
        setPopupGravity(Gravity.BOTTOM);
        setContentView(createPopupById(R.layout.pop_record_voice));
    }

    @Override
    public void onViewCreated(@NonNull View contentView) {
        super.onViewCreated(contentView);
        mBinding = PopRecordVoiceBinding.bind(getContentView());


        mBinding.ivClose.setOnClickListener(view -> {
            dismiss();
        });

        mBinding.ivMic.setOnClickListener(view -> {
            setVoice();
        });

        mBinding.tvRecord.setOnClickListener(view -> {
        });


        upLoadPresenter = new UpLoadPresenter();
        upLoadPresenter.setBaseView(this);
        upLoadPresenter.setContext((AppCompatActivity) ActivityUtils.getTopActivity());

        mBinding.ivComplete.setOnClickListener(view -> {
            uploadFile();
        });
        mBinding.tvComplete.setOnClickListener(view -> {
            uploadFile();
        });

        mBinding.ivDelete.setOnClickListener(view -> {
            deleteFile();
        });

        mBinding.tvDelete.setOnClickListener(view -> {
            deleteFile();
        });

    }

    private void deleteFile() {
        if (mCountDownTimer != null) {
            mCountDownTimer.cancel();
            mCountDownTimer = null;
        }
        AudioPlayer.getInstance().stopPlay();
        mBinding.tvTime.setText("0S");

        playType = 0;
        isRecord = 0;
        setVoiceStatus();
        AudioPlayer.getInstance().clearPath();
    }


    private void uploadFile() {
        int duration = AudioPlayer.getInstance().getDuration() / 1000;
        if (duration < 2) {
            ToastUtils.showShort("音频时间小于2S，请重新录制");
            return;
        }
        List<String> list = new ArrayList<>();
        list.add(AudioPlayer.getInstance().getPath());
        upLoadPresenter.upload(list);
    }

    private void setVoice() {
        switch (isRecord) {
            case 0:  //未录制
                recordVoice();
                break;
            case 1:  //录制中
                isRecord = 2;
                AudioPlayer.getInstance().stopRecord();
                setVoiceStatus();
                break;
            case 2:
                voicePlay();
                break;
        }


    }

    private void voicePlay() {
        if (playType == 0) {
            playType = 1;
            setVoiceStatus();
            AudioPlayer.getInstance().startPlay(AudioPlayer.getInstance().getPath(), new AudioPlayer.Callback() {
                @Override
                public void onCompletion(Boolean success) {
                    Log.e("播放完成", "success:" + success.toString());
                    playType = 2;
                    setVoiceStatus();
                }
            });

        } else if (playType == 1) {
            playType = 2;
            setVoiceStatus();
            AudioPlayer.getInstance().pausePlay();

        }
    }

    private void recordVoice() {
        XXPermissions.with(ActivityUtils.getTopActivity())
                .interceptor(new PermissionInterceptor())
                .permission(Permission.RECORD_AUDIO)
                .request(new OnPermissionCallback() {
                    @Override
                    public void onGranted(@NonNull List<String> permissions, boolean allGranted) {
                        if (allGranted) {
                            isRecord = 1;
                            setVoiceStatus();
//                            VoiceFreePop  voiceFreePop = new VoiceFreePop(ActivityUtils.getTopActivity());
//                            voiceFreePop.setTips("长按进行录音");
//                            voiceFreePop.showPopupWindow();
                            AudioPlayer.getInstance().stopPlay();

                            AudioPlayer.getInstance().startRecord(new AudioPlayer.Callback() {
                                @Override
                                public void onCompletion(Boolean success) {
                                    isRecord = 2;
                                    setVoiceStatus();
                                }
                            }, recordTime);
                        } else {
                            showToast("录音需要您同意权限奥");
                        }
                    }
                });

    }

    private void setVoiceStatus() {
        if (isRecord == 0) {
            mBinding.tvTime.setTextColor(getContext().getResources().getColor(R.color.future_text_secondary));
            mBinding.tvRecord.setTextColor(getContext().getResources().getColor(R.color.future_text_secondary));
            mBinding.tvRecord.setText("点击录音");

            if (mCountDownTimer != null) {
                mCountDownTimer.cancel();
                mCountDownTimer = null;
            }

            if (mCountPlayTimer != null) {
                mCountPlayTimer.cancel();
                mCountPlayTimer = null;
            }

            mBinding.tvDelete.setVisibility(View.GONE);
            mBinding.ivDelete.setVisibility(View.GONE);
            mBinding.tvComplete.setVisibility(View.GONE);
            mBinding.ivComplete.setVisibility(View.GONE);
        } else if (isRecord == 1) {
            mBinding.tvTime.setTextColor(getContext().getResources().getColor(R.color.main_color_70));
            mBinding.tvRecord.setTextColor(getContext().getResources().getColor(R.color.main_color_70));
            mBinding.tvRecord.setText("录音中");

            mBinding.tvDelete.setVisibility(View.GONE);
            mBinding.ivDelete.setVisibility(View.GONE);
            mBinding.tvComplete.setVisibility(View.GONE);
            mBinding.ivComplete.setVisibility(View.GONE);

            initTimer();
            mCountDownTimer.start();


        } else if (isRecord == 2) {
            mBinding.tvTime.setTextColor(getContext().getResources().getColor(R.color.main_color_70));
            mBinding.tvRecord.setTextColor(getContext().getResources().getColor(R.color.main_color_70));
            if (playType == 0) {
                mBinding.tvRecord.setText("录音完成");
                if (mCountDownTimer != null) {
                    mCountDownTimer.cancel();
                    mCountDownTimer = null;
                }
            } else if (playType == 1) {
                mBinding.tvRecord.setText("播放中");
                if (mCountPlayTimer != null) {
                    mCountPlayTimer.cancel();
                    mCountPlayTimer = null;
                }
                initPlayTimer();
                mCountPlayTimer.start();
            } else if (playType == 2) {
                mBinding.tvRecord.setText("录音完成");
                if (mCountPlayTimer != null) {
                    mCountPlayTimer.cancel();
                    mCountPlayTimer = null;
                }

                if (mCountDownTimer != null) {
                    mCountDownTimer.cancel();
                    mCountDownTimer = null;
                }
            }


            mBinding.tvDelete.setVisibility(View.VISIBLE);
            mBinding.ivDelete.setVisibility(View.VISIBLE);
            mBinding.tvComplete.setVisibility(View.VISIBLE);
            mBinding.ivComplete.setVisibility(View.VISIBLE);
        }
    }


    public void initTimer() {
        mCountDownTimer = new CountDownTimer(1000L * recordTime, 1000) {
            @SuppressLint("SetTextI18n")
            @Override
            public void onTick(long millisUntilFinished) {
                int time = (int) (recordTime - millisUntilFinished / 1000);
//                String timeStr = "";
//                if (time < 10) {
//                    timeStr = "00:0" + time;
//                } else {
//                    timeStr = "00:" + time;
//                }
                mBinding.tvTime.setText(time + "S");
            }

            @Override
            public void onFinish() {
            }
        };
    }

    public void initPlayTimer() {
        long duration = AudioPlayer.getInstance().getDuration();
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
    }


    @Override
    public void dismiss() {
        super.dismiss();
        if (mCountPlayTimer != null) {
            mCountPlayTimer.cancel();
            mCountPlayTimer = null;
        }
        if (mCountDownTimer != null) {
            mCountDownTimer.cancel();
            mCountDownTimer = null;
        }
    }


    @Override
    public void setUploadPaths(List<String> path) {
        if (path == null || path.size() < 1) {
            return;
        }
        String url = path.get(0);
        Map<String, Object> params = new HashMap<>();
        params.put("voiceUrl", url);
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_VOICE_ADD))
                .addParams(params)
                .build().postAsync(true, new ICallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        ToastUtils.showShort("提交成功");
                        if (recordVoiceListener != null) {
                            recordVoiceListener.onRecordVoiceSuccess(url);
                            dismiss();
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        ToastUtils.showShort(errorMsg);
                    }
                });
    }

    @Override
    public void release() {

    }

    private RecordVoiceListener recordVoiceListener;

    public void setRecordVoiceListener(RecordVoiceListener recordVoiceListener) {
        this.recordVoiceListener = recordVoiceListener;
    }

    public interface RecordVoiceListener {
        void onRecordVoiceSuccess(String url);
    }
}
