package com.benben.room.utils;

import com.benben.room.bean.AudioReverbTypeBean;
import com.benben.room.bean.RoomMusicListBean;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.LogUtils;
import com.tencent.liteav.audio.TXAudioEffectManager;
import com.tencent.trtc.TRTCCloud;

import java.util.ArrayList;
import java.util.List;

/**
 * 背景音乐
 */
public class TRTCAudioManagerUtils {
    //单例
    private static final TRTCAudioManagerUtils instance = new TRTCAudioManagerUtils();
    private TXAudioEffectManager.TXVoiceReverbType voiceReverbType = TXAudioEffectManager.TXVoiceReverbType.TXLiveVoiceReverbType_0;
    private List<AudioReverbTypeBean> voiceReverbTypes;
    private int vocalVolume = 100;//人声音量
    private int styleVolume = 60;//背景音量
    private boolean originalSong = true;
    private int musicId = 60;
    private OnPlayMusicListener onPlayMusicListener;
//    private RoomMusicListBean item;

    private TRTCAudioManagerUtils() {
        initAudioEffectManager();
    }

    public static TRTCAudioManagerUtils getInstance() {
        return instance;
    }

    public void initAudioEffectManager() {
        TXAudioEffectManager audioEffectManager = getAudioEffectManager();
        //设置人声音量
        audioEffectManager.setVoiceCaptureVolume(vocalVolume);
        //设置背景音量
        audioEffectManager.setAllMusicVolume(styleVolume);
        audioEffectManager.setMusicObserver(musicId, new TXAudioEffectManager.TXMusicPlayObserver() {
            @Override
            public void onStart(int i, int i1) {

            }

            @Override
            public void onPlayProgress(int i, long curPtsMS, long durationMS) {

            }

            @Override
            public void onComplete(int i, int i1) {
                LogUtils.e("onComplete", i, i1);

            }
        });
        voiceReverbTypes = getVoiceReverbType();
    }

    //0：关闭；1：KTV；2：小房间；3：大会堂；4：低沉；5：洪亮；6：金属声；7：磁性；8：空灵；9：录音棚；10：悠扬 11：录音棚2。
    private List<AudioReverbTypeBean> getVoiceReverbType() {
        TXAudioEffectManager.TXVoiceReverbType[] values = TXAudioEffectManager.TXVoiceReverbType.values();
        List<AudioReverbTypeBean> data = new ArrayList<>();
        for (TXAudioEffectManager.TXVoiceReverbType txVoiceReverbType : values) {
            AudioReverbTypeBean bean = getAudioReverbTypeBean(txVoiceReverbType);
            data.add(bean);
        }
        return data;
    }

    private static AudioReverbTypeBean getAudioReverbTypeBean(TXAudioEffectManager.TXVoiceReverbType type) {
        int nativeValue = type.getNativeValue();
        AudioReverbTypeBean bean = null;
        if (nativeValue == 0) {
            bean = new AudioReverbTypeBean(type, "关闭");
        } else if (nativeValue == 1) {
            bean = new AudioReverbTypeBean(type, "KTV");
        } else if (nativeValue == 2) {
            bean = new AudioReverbTypeBean(type, "小房间");
        } else if (nativeValue == 3) {
            bean = new AudioReverbTypeBean(type, "大会堂");
        } else if (nativeValue == 4) {
            bean = new AudioReverbTypeBean(type, "低沉");
        } else if (nativeValue == 5) {
            bean = new AudioReverbTypeBean(type, "洪亮");
        } else if (nativeValue == 6) {
            bean = new AudioReverbTypeBean(type, "金属声");
        } else if (nativeValue == 7) {
            bean = new AudioReverbTypeBean(type, "磁性");
        } else if (nativeValue == 8) {
            bean = new AudioReverbTypeBean(type, "空灵");
        } else if (nativeValue == 9) {
            bean = new AudioReverbTypeBean(type, "录音棚");
        } else if (nativeValue == 10) {
            bean = new AudioReverbTypeBean(type, "悠扬");
        } else if (nativeValue == 11) {
            bean = new AudioReverbTypeBean(type, "录音棚2");
        }
        return bean;
    }

    /**
     * 获取音效列表
     *
     * @return
     */
    public List<AudioReverbTypeBean> getVoiceReverbTypes() {
        return voiceReverbTypes;
    }

    /**
     * 当前选中的音效
     *
     * @return
     */
    public int getVoiceReverbTypeIndex() {
        if (voiceReverbTypes != null) {
            for (int i = 0; i < voiceReverbTypes.size(); i++) {
                if (voiceReverbTypes.get(i).getType().equals(voiceReverbType)) {
                    return i;
                }
            }
        }
        return 0;
    }

    /**
     * 设置音效
     */
    public void setVoiceReverbType(TXAudioEffectManager.TXVoiceReverbType type) {
        getAudioEffectManager().setVoiceReverbType(type);
        voiceReverbType = type;
    }

    public int getVocalVolume() {
        return vocalVolume;
    }

    /**
     * 设置人声大小
     *
     * @param vocalVolume
     */
    public void setVocalVolume(int vocalVolume) {
        getAudioEffectManager().setVoiceCaptureVolume(vocalVolume);
        this.vocalVolume = vocalVolume;

    }

    public int getStyleVolume() {
        return styleVolume;
    }

    /**
     * 设置背景音大小
     *
     * @param styleVolume
     */
    public void setStyleVolume(int styleVolume) {
        getAudioEffectManager().setAllMusicVolume(styleVolume);
        this.styleVolume = styleVolume;
    }

    public boolean isOriginalSong() {
        return originalSong;
    }

    /**
     * 开始播放
     */
    public void startMusic(RoomMusicListBean item) {
        TXAudioEffectManager.AudioMusicParam audioMusicParam = new TXAudioEffectManager.AudioMusicParam(musicId, item.getMusicUrl());
        audioMusicParam.publish = true;
        audioMusicParam.loopCount = 1000;
        audioMusicParam.startTimeMS = 0;
        getAudioEffectManager().startPlayMusic(audioMusicParam);
    }

    /**
     * 结束播放
     */
    public void stopMusic() {
        getAudioEffectManager().stopPlayMusic(musicId);
    }

    public void pauseMusic() {
        getAudioEffectManager().pausePlayMusic(musicId);
    }

    public void resumeMusic() {
        getAudioEffectManager().resumePlayMusic(musicId);
    }

    public long getMusicMS() {
        return getAudioEffectManager().getMusicCurrentPosInMS(musicId);
    }

    public TXAudioEffectManager getAudioEffectManager() {
        return TRTCCloud.sharedInstance(ActivityUtils.getTopActivity()).getAudioEffectManager();
    }

    public void onDestroy() {
        onPlayMusicListener = null;
    }

    public void setOnPlayMusicListener(OnPlayMusicListener onPlayMusicListener) {
        this.onPlayMusicListener = onPlayMusicListener;
    }

    public interface OnPlayMusicListener {
        void onStart(RoomMusicListBean item);

        void onPlayProgress(long durationMS);

        void onStop(RoomMusicListBean item);
    }
}
