package com.benben.frame.base.pop;

import android.content.Context;
import android.view.Gravity;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;

import com.benben.frame.base.R;
import com.benben.frame.base.databinding.PopChatVideoBinding;
import com.benben.frame.base.presenter.ChatVideoBean;
import com.benben.frame.base.presenter.ChatVideoPresenter;

public class ChatVideoPop extends BasePopup implements ChatVideoPresenter.ChatVideoView {

    private PopChatVideoBinding mBinding;
    public ChatVideoPop(Context context) {
        super(context);

        setPopupGravity(Gravity.BOTTOM);
        setContentView(createPopupById(R.layout.pop_chat_video));
    }


    @Override
    public void onViewCreated(@NonNull View contentView) {
        super.onViewCreated(contentView);
        mBinding = DataBindingUtil.bind(getContentView());

        ChatVideoPresenter chatVideoPresenter = new ChatVideoPresenter(this);
        chatVideoPresenter.getChatVideo();

        mBinding.tvCancel.setOnClickListener(v -> {
            dismiss();
        });

        mBinding.tvAudio.setOnClickListener(v -> {
            videoListener.onCall();
        });

        mBinding.tvVideo.setOnClickListener(v -> {
            videoListener.onVideo();
        });
    }

    @Override
    public void getChatVideo(ChatVideoBean chatVideoBean) {
        mBinding.tvAudio.setText("语音通话（" +
                chatVideoBean.getAudioPrice()+
                "追心币/分钟）");

        mBinding.tvVideo.setText("视频通话（" +
                chatVideoBean.getVideoPrice()+
                "追心币/分钟）");
    }



    private VideoListener videoListener;
    public void setVideoListener(VideoListener videoListener){
        this.videoListener = videoListener;
    }
    public interface VideoListener{
        void  onCall();
        void onVideo();
    }
}
