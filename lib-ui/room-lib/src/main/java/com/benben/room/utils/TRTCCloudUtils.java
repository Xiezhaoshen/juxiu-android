package com.benben.room.utils;

import static com.tencent.trtc.TRTCCloudDef.TRTC_APP_SCENE_LIVE;
import static com.tencent.trtc.TRTCCloudDef.TRTC_APP_SCENE_VOICE_CHATROOM;
import static com.tencent.trtc.TRTCCloudDef.TRTC_AUDIO_ROUTE_SPEAKER;

import android.os.Bundle;
import android.util.Log;

import com.benben.frame.base.utils.GenerateTestUserSig;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ThreadUtils;
import com.blankj.utilcode.util.Utils;
import com.tencent.trtc.TRTCCloud;
import com.tencent.trtc.TRTCCloudDef;
import com.tencent.trtc.TRTCCloudListener;

import java.nio.ByteBuffer;
import java.util.ArrayList;

public class TRTCCloudUtils {

    private TRTCCloudVoiceListener listener;
    public static TRTCCloudUtils instance;

    public static TRTCCloudUtils getInstance() {
        if (instance == null) {
            instance = new TRTCCloudUtils();
        }
        return instance;
    }

    private boolean isAnchor = false;

    public TRTCCloudUtils() {

    }

    public TRTCCloud getTRTCCloud(String userId, String strRoomId, String streamId, boolean isChatRoom) {
        isAnchor = false;
        TRTCCloud mCloud = TRTCCloud.sharedInstance(Utils.getApp());
        mCloud.enableAudioVolumeEvaluation(1000, true);
        TRTCCloudDef.TRTCParams params = new TRTCCloudDef.TRTCParams();
        params.sdkAppId = GenerateTestUserSig.SDKAPPID;  // Please replace with your own SDKAppID
        params.userId = userId;       // Please replace with your own userid
        params.strRoomId = strRoomId;        // Please replace with your own room number
        params.streamId = streamId;
        params.userSig = GenerateTestUserSig.genTestUserSigss(userId);        // Please replace with your own userSig
        params.role = TRTCCloudDef.TRTCRoleAudience;
        mCloud.enterRoom(params, isChatRoom ? TRTC_APP_SCENE_VOICE_CHATROOM : TRTC_APP_SCENE_LIVE);
        TRTCCloudDef.TRTCRenderParams param = new TRTCCloudDef.TRTCRenderParams();
        param.fillMode = TRTCCloudDef.TRTC_VIDEO_RENDER_MODE_FILL;
        param.mirrorType = TRTCCloudDef.TRTC_VIDEO_MIRROR_TYPE_AUTO;
        mCloud.setLocalRenderParams(param);
        mCloud.setAudioRoute(TRTC_AUDIO_ROUTE_SPEAKER);
        return mCloud;
    }

    public TRTCCloud getCloud() {
        return TRTCCloud.sharedInstance(Utils.getApp());
    }


    /**
     * 上麦：切换为主播角色并开启本地音频
     */
    public void startAnchorAudio() {
        isAnchor = true;
        TRTCCloudDef.TRTCAudioVolumeEvaluateParams params = new TRTCCloudDef.TRTCAudioVolumeEvaluateParams();
        params.enableSpectrumCalculation = false;
        params.enableVadDetection = true;
        params.interval = 600;
        TRTCCloud trtcCloud = TRTCCloud.sharedInstance(Utils.getApp());
        trtcCloud.enableAudioVolumeEvaluation(true, params);
        trtcCloud.switchRole(TRTCCloudDef.TRTCRoleAnchor);
        trtcCloud.startLocalAudio(TRTCCloudDef.TRTC_AUDIO_QUALITY_MUSIC);
        trtcCloud.muteLocalAudio(false);
    }

    /**
     * 下麦：切换回观众角色并停止本地音视频
     */
    public void stopAnchorAudio() {

        isAnchor = false;
        getCloud().stopLocalPreview();
        getCloud().switchRole(TRTCCloudDef.TRTCRoleAudience);
        getCloud().stopLocalAudio();
    }

    /**
     * 应用退到后台时调用，保持音频采集不中断
     */
    public void onAppBackground() {

        if (isAnchor) {
            // 确保退后台后音频不被 TRTC 内部暂停，重新开启并取消静音
            getCloud().muteLocalAudio(false);
        }
    }

    /**
     * 应用回到前台时调用
     */
    public void onAppForeground() {
        if (isAnchor) {
            getCloud().muteLocalAudio(false);
        }
    }

    public void startPCMCapture() {
        TRTCCloudDef.TRTCAudioFrameCallbackFormat format = new TRTCCloudDef.TRTCAudioFrameCallbackFormat();
        format.sampleRate = TRTCCloudDef.TRTCAudioSampleRate16000;
        format.channel = 1;
        format.samplesPerCall = 160;
        getCloud().setCapturedAudioFrameCallbackFormat(format);

        /* 设置原始音频数据回调 */
        getCloud().setAudioFrameListener(mAudioFrameListener);
    }

    private final TRTCCloudListener.TRTCAudioFrameListener mAudioFrameListener = new TRTCCloudListener.TRTCAudioFrameListener() {
        @Override
        public void onCapturedAudioFrame(TRTCCloudDef.TRTCAudioFrame trtcAudioFrame) {
            ThreadUtils.runOnUiThread(() -> {
                ByteBuffer wrap = ByteBuffer.wrap(trtcAudioFrame.data);
                int length = trtcAudioFrame.data.length;
                if (listener != null) {
                    listener.onCapturedAudioData(wrap, length);
                }
            });
        }

        @Override
        public void onLocalProcessedAudioFrame(TRTCCloudDef.TRTCAudioFrame trtcAudioFrame) {

        }

        @Override
        public void onRemoteUserAudioFrame(TRTCCloudDef.TRTCAudioFrame trtcAudioFrame, String s) {

        }

        @Override
        public void onMixedPlayAudioFrame(TRTCCloudDef.TRTCAudioFrame trtcAudioFrame) {

        }

        @Override
        public void onMixedAllAudioFrame(TRTCCloudDef.TRTCAudioFrame trtcAudioFrame) {

        }

        @Override
        public void onVoiceEarMonitorAudioFrame(TRTCCloudDef.TRTCAudioFrame trtcAudioFrame) {

        }
    };

    public void setTRTCCloudVoiceListener(TRTCCloudVoiceListener listener) {
        this.listener = listener;
        getCloud().addListener(mListener);
    }

    public void removeListener() {
        listener = null;
        isAnchor = false;
    }

    private final TRTCCloudListener mListener = new TRTCCloudListener() {
        @Override
        public void onEnterRoom(long result) {
            super.onEnterRoom(result);
            LogUtils.e("onEnterRoom:" + (result > 0 ? "创建连麦房间成功" : "创建连麦房间失败"));
        }

        @Override
        public void onError(int errCode, String errMsg, Bundle extraInfo) {
            super.onError(errCode, errMsg, extraInfo);
            LogUtils.e("onError:" + errCode + "," + errMsg + "," + extraInfo);
        }


        @Override
        public void onRemoteUserLeaveRoom(String userId, int reason) {
            super.onRemoteUserLeaveRoom(userId, reason);
            LogUtils.e("onRemoteUserLeaveRoom:" + userId);
        }

        @Override
        public void onRemoteUserEnterRoom(String userId) {
            super.onRemoteUserEnterRoom(userId);
            LogUtils.e("onRemoteUserEnterRoom:" + userId);
            listener.onRemoteUserEnterRoom(userId);
        }

        @Override
        public void onUserVoiceVolume(ArrayList<TRTCCloudDef.TRTCVolumeInfo> userVolumes, int totalVolume) {
            super.onUserVoiceVolume(userVolumes, totalVolume);
            listener.onUserVoiceVolume(userVolumes, totalVolume);
        }

        @Override
        public void onFirstVideoFrame(String userId, int streamType, int width, int height) {
            super.onFirstVideoFrame(userId, streamType, width, height);
            LogUtils.e("onFirstVideoFrame" + userId);
        }

        @Override
        public void onConnectOtherRoom(String userId, int errCode, String errMsg) {
            super.onConnectOtherRoom(userId, errCode, errMsg);
            Log.e("ywh", "userId---" + userId + "  errCode---- " + errCode + "    errMsg---" + errMsg);
        }


        @Override
        public void onUserVideoAvailable(String userId, boolean available) {
            listener.onUserVideoAvailable(userId, available);
        }

        @Override
        public void onSendFirstLocalVideoFrame(int streamType) {
            LogUtils.e("onSendFirstLocalVideoFrame:" + streamType);
        }

        @Override
        public void onWarning(int warningCode, String warningMsg, Bundle extraInfo) {
            LogUtils.e("onWarning:" + warningCode + "," + warningMsg + "," + extraInfo);
        }

        @Override
        public void onRemoteVideoStatusUpdated(String userId, int streamType, int status, int reason, Bundle extraInfo) {
            //远端视频状态变化的事件回调。
            super.onRemoteVideoStatusUpdated(userId, streamType, status, reason, extraInfo);
        }

        @Override
        public void onConnectionLost() {
            super.onConnectionLost();
        }
    };
    private final TRTCCloudListener.TRTCVideoRenderListener videoRenderListener = new TRTCCloudListener.TRTCVideoRenderListener() {
        @Override
        public void onRenderVideoFrame(String s, int i, TRTCCloudDef.TRTCVideoFrame trtcVideoFrame) {
            //自定义视频渲染回调。
        }
    };
    private final TRTCCloudListener.TRTCVideoFrameListener videoFrameListener = new TRTCCloudListener.TRTCVideoFrameListener() {

        @Override
        public void onGLContextCreated() {

        }

        @Override
        public int onProcessVideoFrame(TRTCCloudDef.TRTCVideoFrame trtcVideoFrame, TRTCCloudDef.TRTCVideoFrame trtcVideoFrame1) {
            //美颜
            return 0;
        }

        @Override
        public void onGLContextDestory() {

        }
    };

    public interface TRTCCloudVoiceListener {
        void onUserVoiceVolume(ArrayList<TRTCCloudDef.TRTCVolumeInfo> userVolumes, int totalVolume);

        void onUserVideoAvailable(String userId, boolean available);

        default void onRemoteUserEnterRoom(String userId) {
        }

        default void onCapturedAudioData(ByteBuffer wrap, int length) {

        }
    }
}
