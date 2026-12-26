package com.benben.dome.settings;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.view.View;

import com.benben.dome.settings.bean.SettingInfoBean;
import com.benben.dome.settings.bean.UserImproveBean;
import com.benben.dome.settings.databinding.ActivityPrivacySettingBinding;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 隐私设置
 */
public class PrivacySettingActivity extends BaseMVPActivity<ActivityPrivacySettingBinding> {
    @Override
    protected void onResume() {
        super.onResume();
        getUserPower();
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_privacy_setting;
    }

    @Override
    protected void onInitView() {

    }

    @Override
    protected void onEvent() {
        //守护榜
        mBinding.switchBtGuard.setOnClickListener(v -> {

        });
        //私聊
        mBinding.switchBtPrivateChat.setOnClickListener(v -> {
            setUserPower("isCloseChat", !v.isSelected() ? "1" : "0");
        });
        //弹幕
        mBinding.switchBtBulletChat.setOnClickListener(v -> {
            Map<String, Object> params = new HashMap<>();
            params.put("isBarrage", !v.isSelected() ? 1 : 0);
            setImprove(params, false, mBinding.switchBtBulletChat);
        });
        //定位
        mBinding.switchBtLocation.setOnClickListener(v -> {
            Map<String, Object> params = new HashMap<>();
            params.put("isLocation", !v.isSelected() ? 1 : 0);
            setImprove(params, false, mBinding.switchBtLocation);
        });
        //所有特效
        mBinding.switchBtAllEffects.setOnClickListener(v -> {
            Map<String, Object> params = new HashMap<>();
            params.put("isGiftEffects", !v.isSelected() ? 1 : 0);
            params.put("isEntrySpecialEffects", !v.isSelected() ? 1 : 0);
            params.put("isFullBanner", !v.isSelected() ? 1 : 0);
            setImprove(params, true, mBinding.switchBtAllEffects, mBinding.switchBtGiftEffects, mBinding.switchBtAdmission, mBinding.switchBtBanner);
        });
        //礼物特效
        mBinding.switchBtGiftEffects.setOnClickListener(v -> {
            Map<String, Object> params = new HashMap<>();
            params.put("isGiftEffects", !v.isSelected() ? 1 : 0);
            setImprove(params, true, mBinding.switchBtGiftEffects);
        });
        //入场特效
        mBinding.switchBtAdmission.setOnClickListener(v -> {
            Map<String, Object> params = new HashMap<>();
            params.put("isEntrySpecialEffects", !v.isSelected() ? 1 : 0);
            setImprove(params, true, mBinding.switchBtAdmission);
        });
        //横幅
        mBinding.switchBtBanner.setOnClickListener(v -> {
            Map<String, Object> params = new HashMap<>();
            params.put("isFullBanner", !v.isSelected() ? 1 : 0);
            setImprove(params, true, mBinding.switchBtBanner);
        });
    }

    private void setImprove(Map<String, Object> params, boolean isAll, View... view) {
        mPresenter.addPost2(BaseRequestApi.URL_IMPROVESET, params, new ICallback<String>() {
            @Override
            public void onSuccess(String response) {
                if (isAll) {
                    List<View> list = Arrays.asList(view);
                    if (list.contains(mBinding.switchBtAllEffects)) {
                        boolean isSelect = !mBinding.switchBtAllEffects.isSelected();
                        mBinding.switchBtAllEffects.setSelected(isSelect);
                        for (View view1 : view) {
                            view1.setSelected(isSelect);
                        }
                    } else {
                        for (View view1 : view) {
                            view1.setSelected(!view1.isSelected());
                        }
                        mBinding.switchBtAllEffects.setSelected(mBinding.switchBtGiftEffects.isSelected()
                                && mBinding.switchBtBanner.isSelected()
                                && mBinding.switchBtAdmission.isSelected());
                    }
                } else {
                    for (View view1 : view) {
                        view1.setSelected(!view1.isSelected());
                    }
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    private void getImprove() {
        mPresenter.addPost2(BaseRequestApi.URL_IMPROVEGET, new ICallback<UserImproveBean>() {
            @Override
            public void onSuccess(UserImproveBean response) {
                if (ObjectUtils.isNotEmpty(response)) {
                    int isListHiding = response.getIsListHiding();//是否隐藏守护榜
                    mBinding.switchBtGuard.setSelected(isListHiding == 1);
                    int isPrivateMessage = response.getIsPrivateMessage();//私信
                    mBinding.switchBtPrivateChat.setSelected(isPrivateMessage == 1);
                    int isBarrage = response.getIsBarrage();//弹幕
                    mBinding.switchBtBulletChat.setSelected(isBarrage == 1);
                    int isLocation = response.getIsLocation();//定位
                    mBinding.switchBtLocation.setSelected(isLocation == 1);
                    int isGiftEffects = response.getIsGiftEffects();//礼物特效
                    int isEntrySpecialEffects = response.getIsEntrySpecialEffects();//入场特效
                    int isFullBanner = response.getIsFullBanner();//全站横幅
                    mBinding.switchBtGiftEffects.setSelected(isGiftEffects == 1);
                    mBinding.switchBtAdmission.setSelected(isEntrySpecialEffects == 1);
                    mBinding.switchBtBanner.setSelected(isFullBanner == 1);
                    mBinding.switchBtAllEffects.setSelected(isGiftEffects == 1 && isEntrySpecialEffects == 1 && isFullBanner == 1);
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    private void getUserPower() {
        ProRequest.get(this)
                .setUrl(BaseRequestApi.URL_USER_POWER)
                .build()
                .getAsync(new ICallback<SettingInfoBean>(false) {
                    @Override
                    public void onSuccess(SettingInfoBean response) {
                        if (response != null) {
                            int isShowCloseChat = response.getIsShowCloseChat();
                            mBinding.clChatSwitch.setVisibility(isShowCloseChat == 1 ? VISIBLE : GONE);
                            mBinding.clChatSwitch.setSelected(response.getIsCloseChat() == 1);
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    private void setUserPower(String key, String param) {
        Map<String, Object> params = new HashMap<>();
        params.put(key, param);
        ProRequest.get(this)
                .addParams(params)
                .setUrl(BaseRequestApi.URL_EDIT_POWER)
                .build()
                .postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        if ("isCloseChat".equals(key)) {
                            mBinding.clChatSwitch.setSelected("1".equals(param));
                        }
                        ToastUtils.showShort("设置成功");
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }
}
