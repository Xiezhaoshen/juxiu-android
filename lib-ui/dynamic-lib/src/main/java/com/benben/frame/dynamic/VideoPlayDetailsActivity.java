package com.benben.frame.dynamic;

import android.view.View;

import androidx.annotation.NonNull;

import com.benben.Base.BaseBindingActivity;
import com.benben.Base.BasePresenter;
import com.benben.frame.dynamic.databinding.ActivityVideoPlayDetailsBinding;
import com.blankj.utilcode.util.LogUtils;
import com.shuyu.gsyvideoplayer.builder.GSYVideoOptionBuilder;
import com.shuyu.gsyvideoplayer.listener.GSYSampleCallBack;
import com.shuyu.gsyvideoplayer.listener.GSYStateUiListener;
import com.shuyu.gsyvideoplayer.listener.GSYVideoProgressListener;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;

import java.util.HashMap;
import java.util.Map;

/**
 * @Author : Ben
 * @Time : On 2021/6/16 13:34
 * @Description : PersonalActivity  个人简介
 */
//@Route(path = RoutePathCommon.Video.VIDEO_PLAY_DETAILS_ACTIVITY)
public class VideoPlayDetailsActivity extends BaseBindingActivity<BasePresenter, ActivityVideoPlayDetailsBinding> {


    private String videoUrl = "";
    private String videoCover = "";

    private GSYVideoOptionBuilder gsyVideoOptionBuilder;


    @NonNull
    @Override
    public BasePresenter setPresenter() {
        return null;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_video_play_details;
    }

    @Override
    protected void onInitView() {
        videoUrl = getIntent().getStringExtra("videoUrl");
        videoCover = getIntent().getStringExtra("videoCover");
        initVideoView();
    }

    @Override
    protected void onEvent() {
        mBinding.llBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }


    private void initVideoView() {
        gsyVideoOptionBuilder = new GSYVideoOptionBuilder();
        Map<String, String> header = new HashMap<>();
        mBinding.viewVideo.initUIState();
        gsyVideoOptionBuilder.setIsTouchWiget(false)
                .setVideoTitle("")
                .setCacheWithPlay(false)
                .setRotateViewAuto(true)
                .setLockLand(true)
                .setPlayTag("TAG")
                .setMapHeadData(header)
                .setShowFullAnimation(false)
                .setNeedLockFull(true)
                .setLooping(true)
                .setLoading(false)
                .setPlayPosition(0)
                .setGSYStateUiListener(new GSYStateUiListener() {
                    @Override
                    public void onStateChanged(int state) {

                    }
                }).setGSYVideoProgressListener(new GSYVideoProgressListener() {
                    @Override
                    public void onProgress(long progress, long secProgress, long currentPosition, long duration) {
                        LogUtils.v("----------*********onProgress" + progress);
                        if (progress >= 5) {
                            return;
                        }
                        if (mBinding.viewVideo.getCurrentVideoWidth() > mBinding.viewVideo.getCurrentVideoHeight()) {
                            mBinding.fullTv.setVisibility(View.VISIBLE);
                        } else {
                            mBinding.fullTv.setVisibility(View.GONE);
                        }
                    }
                }).setVideoAllCallBack(new GSYSampleCallBack() {
                    @Override
                    public void onPrepared(String url, Object... objects) {
                        super.onPrepared(url, objects);
                        if (!mBinding.viewVideo.isIfCurrentIsFullscreen()) {
                            //静音
//                            GSYVideoManager.instance().setNeedMute(true);
                        }

                    }

                    @Override
                    public void onQuitFullscreen(String url, Object... objects) {
                        super.onQuitFullscreen(url, objects);
                        //全屏不静音
//                        GSYVideoManager.instance().setNeedMute(true);
                    }

                    @Override
                    public void onEnterFullscreen(String url, Object... objects) {
                        super.onEnterFullscreen(url, objects);
//                        GSYVideoManager.instance().setNeedMute(false);
                        mBinding.viewVideo.getCurrentPlayer().getTitleTextView().setText((String) objects[0]);
                    }
                }).build(mBinding.viewVideo);


        mBinding.viewVideo.getTitleTextView().setVisibility(View.GONE);

        mBinding.viewVideo.getBackButton().setVisibility(View.GONE);

        mBinding.viewVideo.getFullscreenButton().setVisibility(View.GONE);

        mBinding.viewVideo.getCurrentTimeTextView().setVisibility(View.GONE);

        mBinding.viewVideo.getTotalTimeTextView().setVisibility(View.GONE);

        mBinding.viewVideo.getFullscreenButton().setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resolveFullBtn(mBinding.viewVideo);
            }
        });
        mBinding.viewVideo.loadCoverImage(videoCover, R.color.transparent);

        mBinding.viewVideo.setUp(videoUrl, true, "");
        mBinding.viewVideo.startPlayLogic();
    }

    private void resolveFullBtn(final StandardGSYVideoPlayer standardGSYVideoPlayer) {
        standardGSYVideoPlayer.startWindowFullscreen(this, true, true);
    }

}
