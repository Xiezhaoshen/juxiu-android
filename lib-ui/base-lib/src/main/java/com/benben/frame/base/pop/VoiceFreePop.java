package com.benben.frame.base.pop;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.animation.AnimationUtils;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;


import com.benben.frame.base.R;
import com.benben.frame.base.databinding.PopVoiceFreeBinding;


public class VoiceFreePop extends BasePopup {

    public PopVoiceFreeBinding bind;
    private AnimationDrawable mVolumeAnim;

    public VoiceFreePop(Context context) {
        super(context);
        setPopupGravity(Gravity.CENTER);
        setContentView(createPopupById(R.layout.pop_voice_free));
    }

    @Override
    public void onViewCreated(@NonNull View contentView) {
        super.onViewCreated(contentView);
        bind = DataBindingUtil.bind(getContentView());
        assert bind != null;

        bind.ivVoice.setImageResource(R.drawable.recording_volume);
        mVolumeAnim = (AnimationDrawable)  bind.ivVoice.getDrawable();
        mVolumeAnim.start();
    }


    @Override
    public void dismiss() {
        super.dismiss();
        if (mVolumeAnim != null) {
            mVolumeAnim.stop();
        }
    }

    public void setTips(String tips) {
        bind.tvTips.setText(tips);
    }
}
