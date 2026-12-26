package com.benben.frame.base.utils;

import android.content.Context;
import android.media.AudioManager;

public class AudioFocusManager implements AudioManager.OnAudioFocusChangeListener {
    private final Context mContext;
    private final AudioManager mAudioManager;
    private boolean mIsOtherAppPaused;

    public AudioFocusManager(Context context) {
        mContext = context.getApplicationContext();
        mAudioManager = (AudioManager) mContext.getSystemService(Context.AUDIO_SERVICE);
    }

    // 请求音频焦点
    public boolean requestFocus() {
        int result = mAudioManager.requestAudioFocus(
                this,
                AudioManager.STREAM_MUSIC,
                AudioManager.AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK
        );
        return result == AudioManager.AUDIOFOCUS_REQUEST_GRANTED;
    }
    public void releaseFocus() {
        mAudioManager.abandonAudioFocus(this);
        mIsOtherAppPaused = false;
    }

    @Override
    public void onAudioFocusChange(int focusChange) {
        switch (focusChange) {
            case AudioManager.AUDIOFOCUS_LOSS_TRANSIENT:
                // 临时失去焦点（如来电），暂停播放
                AudioPlayer.getInstance().pausePlay();
                break;
            case AudioManager.AUDIOFOCUS_LOSS:
                // 永久失去焦点，停止播放
                AudioPlayer.getInstance().stopPlay();
                releaseFocus();
                break;
        }
    }

    public boolean isOtherAppPaused() {
        return mIsOtherAppPaused;
    }
}

