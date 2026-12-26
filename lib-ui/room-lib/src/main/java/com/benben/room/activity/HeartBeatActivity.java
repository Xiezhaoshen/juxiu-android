package com.benben.room.activity;

import android.content.Context;
import android.content.Intent;
import android.text.SpannableStringBuilder;

import androidx.viewpager.widget.ViewPager;

import com.alibaba.android.arouter.launcher.ARouter;
import com.benben.adapter.ListBean;
import com.benben.basecommon.common.BigDecimalUtils;
import com.benben.dialog.CommonDialog;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.HeartBeatBean;
import com.benben.frame.base.utils.AudioPlayer;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.HeartBeatViewHolder;
import com.benben.room.databinding.ActivityHeartBeatBinding;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.tencent.qcloud.tuicore.TUIConstants;
import com.tencent.qcloud.tuicore.TUICore;
import com.tencent.qcloud.tuikit.tuichat.util.PermissionHelper;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 心动连线-匹配列表
 */
public class HeartBeatActivity extends BaseMVPActivity<ActivityHeartBeatBinding> {

    private List<HeartBeatBean> rows;
    private int position = 0;
    private String goldNum = "0";
    private String isFirstLogin = "1";
    private String isNew = "0";

    @Override
    protected void onResume() {
        super.onResume();
        isFirstLogin();
    }

    @Override
    protected void onStop() {
        super.onStop();

        if (AudioPlayer.getInstance().isPlaying()) {
            AudioPlayer.getInstance().pausePlay();
        }
    }

    public static void start(Context context) {
        Intent starter = new Intent(context, HeartBeatActivity.class);
        context.startActivity(starter);
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_heart_beat;
    }

    @Override
    protected void onInitView() {
        mBinding.banner.setIndicatorVisible(false);
        mBinding.banner.addPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
                HeartBeatActivity.this.position = position;
            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });
        mBinding.llCall.setOnClickListener(v -> {
            if (ObjectUtils.isNotEmpty(rows)) {
                if ("0".equals(isNew)) {
                    AppDialogUtils.showTwoBTDialog("", "是否支付" + goldNum + "星币开启心动连线", "取消", "确定", () -> callAudioUser(rows.get(position).getId()));
                } else {
                    callAudioUser(rows.get(position).getId());
                }
            }
        });

        ligatureUserList();
    }

    @Override
    protected void onEvent() {

    }

    private void ligatureUserList() {
        ProRequest.get(this)
                .setUrl(BaseRequestApi.URL_LIGATURE_USER_LIST)
                .build().getAsync(new ICallback<ListBean<HeartBeatBean>>() {
                    @Override
                    public void onSuccess(ListBean<HeartBeatBean> response) {
                        rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        mBinding.banner.setPages(rows, () -> {
                            HeartBeatViewHolder heartBeatViewHolder = new HeartBeatViewHolder();
                            heartBeatViewHolder.setOnPlaySoundListener(new HeartBeatViewHolder.OnPlaySoundListener() {
                                @Override
                                public void onPlaySound(HeartBeatBean heartBeatBean) {
                                    if (AudioPlayer.getInstance().isPlaying()) {
                                        AudioPlayer.getInstance().stopPlay();
                                        return;
                                    }
                                    AudioPlayer.getInstance().startPlay(heartBeatBean.getVoiceUrl(), new AudioPlayer.Callback() {
                                        @Override
                                        public void onCompletion(Boolean success) {

                                        }
                                    });
                                }
                            });
                            return heartBeatViewHolder;
                        });
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    private void callAudioUser(String userId) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.URL_USER_EXTEND_DETAIL)
                .addParam("toUserId", userId)
                .build().getAsync(new ICallback<Map<String, String>>() {
                    @Override
                    public void onSuccess(Map<String, String> response) {
                        String integralNum = ObjectUtils.isEmpty(response.get("integralNum")) ? "0" : response.get("integralNum");
                        String directId = ObjectUtils.isEmpty(response.get("directId")) ? "" : response.get("directId");
                        if (ObjectUtils.isNotEmpty(directId)) {
                            AppDialogUtils.showOneBTDialog("提示", "对方正在直播间中，暂不能接听语音电话", "确定", new CommonDialog.OnClickListener() {
                                @Override
                                public void rightOnClick() {

                                }
                            });
                            return;
                        }
                        int isCharge = 1;
                        if ("0".equals(isNew)) {
                            isCharge = BigDecimalUtils.compare(integralNum, goldNum);
                        }
                        if (isCharge > -1) {
                            PermissionHelper.requestPermission(PermissionHelper.PERMISSION_MICROPHONE, new PermissionHelper.PermissionCallback() {
                                @Override
                                public void onGranted() {
                                    Map<String, Object> map = new HashMap<>();
                                    map.put(TUIConstants.TUICalling.PARAM_NAME_USERIDS, new String[]{userId});
                                    map.put(TUIConstants.TUICalling.PARAM_NAME_TYPE, TUIConstants.TUICalling.TYPE_AUDIO);
                                    TUICore.callService(TUIConstants.TUICalling.SERVICE_NAME, TUIConstants.TUICalling.METHOD_NAME_CALL, map);
                                }

                                @Override
                                public void onDenied() {

                                }
                            });
                        } else {
                            AppDialogUtils.showTwoBTDialog("温馨提示", "您的星币不足，请充值", "取消", "去充值", () -> {
                                ARouter.getInstance().build(RoutePathCommon.ACTIVITY_RECHARGE)
                                        .navigation();
                            });
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    private void isFirstLogin() {
        ProRequest.get(this)
                .setUrl(BaseRequestApi.URL_IS_FIRST_LOGIN)
                .build().getAsync(new ICallback<Map<String, String>>() {
                    @Override
                    public void onSuccess(Map<String, String> response) {
                        if (ObjectUtils.isNotEmpty(response)) {
                            String s = response.get("goldNum");
                            goldNum = ObjectUtils.isNotEmpty(s) ? s : "0";
                            String s1 = response.get("isFirstLogin");
                            isFirstLogin = ObjectUtils.isNotEmpty(s1) ? s1 : "0";
                            String s2 = response.get("isNew");
                            isNew = ObjectUtils.isNotEmpty(s2) ? s2 : "0";
                        }
                        if (!"1".equals(isNew)) {
                            SpannableStringBuilder spannableStringBuilder = SpannableStringBuilder.valueOf("立即匹配");
                            spannableStringBuilder.append(" ").append(goldNum).append("星币");
                            mBinding.tvStart.setText(spannableStringBuilder);
                        } else {
                            mBinding.tvStart.setText("立即匹配");
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    @Override
    protected void onDestroy() {
        AudioPlayer.getInstance().stopPlay();
        super.onDestroy();
    }
}
