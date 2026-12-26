package com.benben.room.bean;

import com.tencent.liteav.audio.TXAudioEffectManager;

public class AudioReverbTypeBean {
    private TXAudioEffectManager.TXVoiceReverbType type;
    private String title;
    private boolean isSelect;

    public AudioReverbTypeBean() {
    }

    public AudioReverbTypeBean(TXAudioEffectManager.TXVoiceReverbType type, String title) {
        this.type = type;
        this.title = title;
    }

    public boolean isSelect() {
        return isSelect;
    }

    public void setSelect(boolean select) {
        isSelect = select;
    }

    public TXAudioEffectManager.TXVoiceReverbType getType() {
        return type;
    }

    public void setType(TXAudioEffectManager.TXVoiceReverbType type) {
        this.type = type;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
