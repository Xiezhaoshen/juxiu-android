package com.benben.frame.base.utils;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.MediaPlayer;
import android.media.MediaRecorder;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;

import com.blankj.utilcode.util.ActivityUtils;

import java.io.File;
import java.io.IOException;

public class AudioPlayer {
    public final static int DEFAULT_AUDIO_RECORD_MAX_TIME = 60;
    private static final String TAG = "sound";

    private static AudioPlayer sInstance = new AudioPlayer();
    public static String RECORD_DIR = Environment.getExternalStorageDirectory().getAbsolutePath() + "/DCIM/Camera";
    private static String CURRENT_RECORD_FILE = RECORD_DIR + "auto_";
    public static String RECORD_DOWNLOAD_DIR = RECORD_DIR + "download/";
    private static int MAGIC_NUMBER = 500;
    private static int MIN_RECORD_DURATION = 1000;
    private Callback mRecordCallback;
    private Callback mPlayCallback;

    private String mAudioRecordPath;
    private MediaPlayer mPlayer;
    private MediaRecorder mRecorder;
    private Handler mHandler;
    private AudioFocusManager mAudioFocusManager;

    private AudioPlayer() {
        mHandler = new Handler();
    }

    public static AudioPlayer getInstance() {
        return sInstance;
    }


    public void startRecord(Callback callback) {
        mRecordCallback = callback;
        try {
            mAudioRecordPath = CURRENT_RECORD_FILE + System.currentTimeMillis() + ".mp3";
            mRecorder = new MediaRecorder();
            mRecorder.setAudioSource(MediaRecorder.AudioSource.MIC);
            // 使用mp4容器并且后缀改为.m4a，来兼容小程序的播放
            mRecorder.setOutputFormat(MediaRecorder.OutputFormat.MPEG_4);
            mRecorder.setOutputFile(mAudioRecordPath);
            mRecorder.setAudioEncoder(MediaRecorder.AudioEncoder.AAC);
            mRecorder.prepare();
            mRecorder.start();
            // 最大录制时间之后需要停止录制
            mHandler.removeCallbacksAndMessages(null);
            mHandler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    stopInternalRecord();
                    onRecordCompleted(true);
                    mRecordCallback = null;
//                    ToastUtils.show(ActivityUtils.getTopActivity(), "已达到语音最大长度");
                }
            }, DEFAULT_AUDIO_RECORD_MAX_TIME * 1000);
        } catch (Exception e) {
            Log.w(TAG, "startRecord failed", e);
            stopInternalRecord();
            onRecordCompleted(false);
        }
    }

    public void startRecord(Callback callback, int time) {
        mRecordCallback = callback;
        try {
            mAudioRecordPath = getDownloadPath(ActivityUtils.getTopActivity()) + System.currentTimeMillis() + ".mp3";
            mRecorder = new MediaRecorder();
            mRecorder.setAudioSource(MediaRecorder.AudioSource.MIC);
            // 使用mp4容器并且后缀改为.m4a，来兼容小程序的播放
            mRecorder.setOutputFormat(MediaRecorder.OutputFormat.MPEG_4);
            mRecorder.setOutputFile(mAudioRecordPath);
            mRecorder.setAudioEncoder(MediaRecorder.AudioEncoder.AAC);
            mRecorder.prepare();
            mRecorder.start();
            // 最大录制时间之后需要停止录制
            mHandler.removeCallbacksAndMessages(null);
            mHandler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    stopInternalRecord();
                    onRecordCompleted(true);
                    mRecordCallback = null;
//                    ToastUtils.show(BaseApplication.mContext, "已达到最大语音长度");
                }
            }, time * 1000);
        } catch (Exception e) {
            Log.w(TAG, "startRecord failed", e);
            stopInternalRecord();
            onRecordCompleted(false);
        }
    }

    public void stopRecord() {
        stopInternalRecord();
        onRecordCompleted(true);
        mRecordCallback = null;
    }

    private void stopInternalRecord() {
        mHandler.removeCallbacksAndMessages(null);
        if (mRecorder == null) {
            return;
        }
        mRecorder.release();
        mRecorder = null;
    }

    public void startPlay(String filePath, Callback callback) {
        if (mPlayer != null) {
            mPlayer.start();
            return;
        }
        // 初始化音频焦点管理
        if (mAudioFocusManager == null) {
            mAudioFocusManager = new AudioFocusManager(ActivityUtils.getTopActivity());
        }

        // 请求音频焦点
        if (!mAudioFocusManager.requestFocus()) {
            Log.w(TAG, "获取音频焦点失败");
            callback.onCompletion(false);
            return;
        }
        mAudioRecordPath = filePath;
        mPlayCallback = callback;
        try {
            mPlayer = new MediaPlayer();
            mPlayer.setDataSource(filePath);
            mPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                @Override
                public void onCompletion(MediaPlayer mp) {
                    stopInternalPlay();
                    onPlayCompleted(true);
                }
            });
            mPlayer.prepare();
            mPlayer.start();
        } catch (Exception e) {
            Log.w(TAG, "startPlay failed", e);
            stopInternalPlay();
            onPlayCompleted(false);
        }
    }

    public void stopPlay() {
        stopInternalPlay();
        onPlayCompleted(false);
        mPlayCallback = null;
    }

    public void pausePlay() {
        if (mPlayer != null) {
            mPlayer.pause();
        }
    }

    private void stopInternalPlay() {
        if (mPlayer == null) {
            return;
        }
        mPlayer.release();
        mPlayer = null;
        if (mAudioFocusManager != null) {
            mAudioFocusManager.releaseFocus();
        }
    }

    public boolean isPlaying() {
        if (mPlayer != null && mPlayer.isPlaying()) {
            return true;
        }
        return false;
    }

    private void onPlayCompleted(boolean success) {
        if (mPlayCallback != null) {
            mPlayCallback.onCompletion(success);
        }
        mPlayer = null;
    }

    private void onRecordCompleted(boolean success) {
        if (mRecordCallback != null) {
            mRecordCallback.onCompletion(success);
        }
        mRecorder = null;
    }

    public String getPath() {
        return mAudioRecordPath;
    }

    public void clearPath() {
        mAudioRecordPath = "";
    }

    public int getDuration() {
        if (TextUtils.isEmpty(mAudioRecordPath)) {
            return 0;
        }
        int duration = 0;
        // 通过初始化播放器的方式来获取真实的音频长度
        try {
            MediaPlayer mp = new MediaPlayer();
            mp.setDataSource(mAudioRecordPath);
            mp.prepare();
            duration = mp.getDuration();
            // 语音长度如果是59s多，因为外部会/1000取整，会一直显示59'，所以这里对长度进行处理，达到四舍五入的效果
            if (duration < MIN_RECORD_DURATION) {
                duration = 0;
            } else {
                duration = duration + MAGIC_NUMBER;
            }
        } catch (Exception e) {
            Log.w(TAG, "getDuration failed", e);
        }
        if (duration < 0) {
            duration = 0;
        }
        return duration;
    }

    public interface Callback {
        void onCompletion(Boolean success);

        default void onProgress(int second) {
        }

        ;
    }

    /**
     * 打开assets下的音乐mp3文件
     */
    public void openAssetMusics(Context context, String name) {

        try {
            //播放 assets/a2.mp3 音乐文件
            AssetFileDescriptor fd = context.getAssets().openFd(name);
            mPlayer = new MediaPlayer();
            mPlayer.setDataSource(fd.getFileDescriptor(), fd.getStartOffset(), fd.getLength());
            mPlayer.prepare();
            mPlayer.start();
        } catch (IOException e) {
            Log.w(TAG, "startPlay failed", e);
            e.printStackTrace();
        }
    }

    public static String getDownloadPath(Context context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) { //android 11
            return SDCardConstants.getDir(context) + File.separator;
        } else {
            return context.getExternalFilesDir(null).getAbsolutePath();
        }
    }

    /**
     * 播放网络音频
     *
     * @param filePath
     * @param callback
     */
    public void startHttpPlay(String filePath, Callback callback) {
        if (mPlayer != null) {
            stopInternalPlay();
            onPlayCompleted(true);
        }
        mPlayCallback = callback;
        try {
            mPlayer = new MediaPlayer();
            mPlayer.setDataSource(filePath);
            mPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                @Override
                public void onCompletion(MediaPlayer mp) {
                    stopInternalPlay();
                    onPlayCompleted(true);
                }
            });
            mPlayer.prepare();
            mPlayer.start();

            new Thread(new Runnable() {
                @Override
                public void run() {
                    try {

                        while (mPlayer.isPlaying()) {
                            long currentPosition = mPlayer.getCurrentPosition();
                            callback.onProgress((int) currentPosition);
                            Thread.sleep(1000);
                            continue;
                        }


                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }).start();
        } catch (Exception e) {
            Log.w(TAG, "startPlay failed", e);
//            ToastUtil.suc("语音文件已损坏或不存在");
            stopInternalPlay();
            onPlayCompleted(false);
        }
    }

    public int getDuration(String path) {
        if (TextUtils.isEmpty(path)) {
            return 0;
        }
        int duration = 0;
        // 通过初始化播放器的方式来获取真实的音频长度
        try {
            MediaPlayer mp = new MediaPlayer();
            mp.setDataSource(path);
            mp.prepare();
            duration = mp.getDuration();
            // 语音长度如果是59s多，因为外部会/1000取整，会一直显示59'，所以这里对长度进行处理，达到四舍五入的效果
            if (duration < MIN_RECORD_DURATION) {
                duration = 0;
            } else {
                duration = duration + MAGIC_NUMBER;
            }
        } catch (Exception e) {
            Log.w(TAG, "getDuration failed", e);
        }
        if (duration < 0) {
            duration = 0;
        }
        return duration;
    }


}
