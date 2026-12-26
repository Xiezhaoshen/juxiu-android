package com.benben.room.activity;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;
import static com.benben.frame.base.app.BaseRequestApi.URL_ROOM_SET_BACKDROP;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.Nullable;

import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.ConfigValueBean;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.bean.RoomBgBean;
import com.benben.room.bean.RoomDetailsBean;
import com.benben.room.databinding.ActivityManagerRoomBinding;
import com.benben.room.inter.LiveRoomListener;
import com.benben.room.pop.PopSettingInput;
import com.benben.room.pop.RoomPasswordPop;
import com.benben.room.widget.room.RoomDataManager;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.AppUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.BasePopupView;

import java.util.HashMap;
import java.util.Map;

/**
 * 房间管理-主播
 */
public class ManagerRoomActivity extends BaseMVPActivity<ActivityManagerRoomBinding> implements LiveRoomListener {
    public static void start(Context context) {
        Intent starter = new Intent(context, ManagerRoomActivity.class);
        context.startActivity(starter);
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_manager_room;
    }

    @Override
    protected void onInitView() {
        mBinding.llAutoAudio.setSelected("1".equals(RoomDataManager.getInstance().getRoomDetails().getAutomatic()));
        mBinding.llHideRoom.setSelected("1".equals(RoomDataManager.getInstance().getRoomDetails().getShowGiftNum()));
        int roomType = RoomDataManager.getInstance().getRoomDetails().getRoomType();
        int directType = RoomDataManager.getInstance().getRoomDetails().getDirectType();
        int userIdentity = RoomDataManager.getInstance().getRoomDetails().getUserIdentity();
        if (userIdentity == 0) {
            if (roomType == 1) {
                //直播间
                mBinding.tvCover.setVisibility(GONE);
                mBinding.tvRoomBg.setVisibility(GONE);
                mBinding.tvRoomFlow.setVisibility(GONE);
            } else {
                //音频,小窝，KTV
                mBinding.tvEidtRoomTitle.setVisibility(GONE);
                mBinding.tvRoomHotCard.setVisibility(VISIBLE);
                mBinding.tvRoomBg.setVisibility(VISIBLE);
                mBinding.llAccPk.setVisibility(GONE);
                getConfigValueRequest("version", "version");
            }
        } else {
            mBinding.tvEidtRoomTitle.setVisibility(GONE);
            mBinding.tvRoomFlow.setVisibility(GONE);
            mBinding.tvRoomBg.setVisibility(GONE);
            mBinding.tvEidtRoomPassword.setVisibility(GONE);
            mBinding.tvRoomNotice.setVisibility(GONE);
            mBinding.tvCover.setVisibility(GONE);
            mBinding.tvRoomFlow.setVisibility(GONE);
            mBinding.llAutoAudio.setVisibility(GONE);
            mBinding.llHideRoom.setVisibility(GONE);
        }

    }

    @Override
    protected void onEvent() {
        //房间标题
        mBinding.tvEidtRoomTitle.setOnClickListener(v -> {
            PopSettingInput popSettingInput = new PopSettingInput(ManagerRoomActivity.this, 4, this);
            new XPopup.Builder(v.getContext()).enableDrag(false).autoFocusEditText(true).asCustom(popSettingInput).show();
        });
        //房间介绍
        mBinding.tvInfoRoom.setOnClickListener(v -> {
            PopSettingInput popSettingInput = new PopSettingInput(ManagerRoomActivity.this, 1, this);
            new XPopup.Builder(v.getContext()).enableDrag(false).autoFocusEditText(true).asCustom(popSettingInput).show();
        });
        //房间公告
        click(mBinding.tvRoomNotice, o -> {
            PopSettingInput popSettingInput = new PopSettingInput(ManagerRoomActivity.this, 2, ManagerRoomActivity.this);
            new XPopup.Builder(ManagerRoomActivity.this).enableDrag(false).autoFocusEditText(true).asCustom(popSettingInput).show();
        });
        //房间密码
        click(mBinding.tvEidtRoomPassword, o -> {
            RoomPasswordPop passwordPop = new RoomPasswordPop(ManagerRoomActivity.this, ManagerRoomActivity.this);
            new XPopup.Builder(ManagerRoomActivity.this).enableDrag(false).autoFocusEditText(true).asCustom(passwordPop).show();
        });
        //房间封面
        click(mBinding.tvCover, o -> {
            openActivityForResult(RoomCoverActivity.class, 100);
        });
        //房间流水
        click(mBinding.tvRoomFlow, o -> openActivity(RoomFlowActivity.class));
        //禁言名单
        click(mBinding.llSilence, o -> {
            openActivity(SilenceListActivity.class);
        });
        //黑名单
        click(mBinding.llRoomBlack, o -> {
            openActivity(RoomBlackListActivity.class);
        });
        //自动上麦
        click(mBinding.llAutoAudio, o -> {
            Map<String, Object> params = new HashMap<>();
            params.put("directId", RoomDataManager.getInstance().getRoomDetails().getId());
            params.put("automatic", mBinding.llAutoAudio.isSelected() ? 0 : 1);
            chatRoomSetting(null, params);
        });
        //展示礼物值
        click(mBinding.llHideRoom, o -> {
            Map<String, Object> params = new HashMap<>();
            params.put("directId", RoomDataManager.getInstance().getRoomDetails().getId());
            params.put("showGiftNum", mBinding.llHideRoom.isSelected() ? 0 : 1);
            chatRoomSetting(null, params);
        });
        //热度卡
        click(mBinding.tvRoomHotCard, o -> openActivity(RoomHotCardActivity.class));
        click(mBinding.tvRoomBg, o -> {
            Bundle bundle1 = new Bundle();
            RoomDetailsBean roomDetails = RoomDataManager.getInstance().getRoomDetails();
            String directBackdropId = roomDetails.getDirectBackdropId();
            if (ObjectUtils.isNotEmpty(directBackdropId)) {
                bundle1.putString("directBackdropId", directBackdropId);
            }
            String id = roomDetails.getId();
            if (ObjectUtils.isNotEmpty(id)) {
                bundle1.putString("roomId", id);
            }
            openActivityForResult(ChangeRoomBgActivity.class, bundle1, 1001);
        });
    }

    @Override
    public void onInput(BasePopupView popupWindow, int type, String input) {
        Map<String, Object> params = new HashMap<>();
        params.put("directId", RoomDataManager.getInstance().getRoomDetails().getId());
        //房间密码
        if (type == 3) {
            if (ObjectUtils.isEmpty(input)) {
                input = "-1";
            }
            params.put("directPassword", input);
        } else if (type == 2) {
            //房间公告
            params.put("announcement", input);
        } else if (type == 4) {
            //房间标题
            params.put("title", input);
        }
        chatRoomSetting(popupWindow, params);
    }

    private void chatRoomSetting(BasePopupView popupWindow, Map<String, Object> params) {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_CHAT_ROOM_SETTING))
                .addParams(params)
                .build().postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        if (popupWindow != null) {
                            popupWindow.dismiss();
                        }
                        if (params.containsKey("automatic")) {
                            int value = (int) params.get("automatic");
                            mBinding.llAutoAudio.setSelected(value == 1);
                        }
                        if (params.containsKey("showGiftNum")) {
                            int value = (int) params.get("showGiftNum");
                            mBinding.llHideRoom.setSelected(value == 1);
                        }
                        ToastUtils.showShort("设置成功");
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    public void getConfigValueRequest(String configGroup, String configKey) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_CONFIG_VALUE))
                .addParam("configGroup", configGroup).addParam("configName", configKey)
                .build()
                .getAsync(new ICallback<ConfigValueBean>(false, false) {
                    @Override
                    public void onSuccess(ConfigValueBean response) {
                        if (response != null) {
                            String configValue = response.getConfigValue();
                            if (ObjectUtils.isNotEmpty(configValue)) {
                                String appVersionCode = AppUtils.getAppVersionName();
                                mBinding.tvEidtRoomPassword.setVisibility(appVersionCode.equalsIgnoreCase(configValue) ? GONE : VISIBLE);
                            }
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == Activity.RESULT_OK) {
            if (requestCode == 1001) {
                if (data != null) {
                    RoomBgBean bgBean = null;
                    if (data.getSerializableExtra("data") instanceof RoomBgBean) {
                        bgBean = (RoomBgBean) data.getSerializableExtra("data");
                    }
                    String backdropId = data.getStringExtra("directBackdropId");
                    if (bgBean != null && ObjectUtils.isNotEmpty(bgBean.getId())) {
                        backdropId = bgBean.getId();
                        // 乐观更新：选背景页已带回静图+动效，勿等 SET_BACKDROP（IM 常缺 backdropEffects）
                        String effects = bgBean.getBackdropEffects();
                        RoomDataManager.getInstance().setBackdrop(
                                bgBean.getBackdropImg(),
                                effects != null ? effects : "",
                                bgBean.getId());
                    }
                    if (ObjectUtils.isNotEmpty(backdropId)) {
                        requestSetBackdrop(backdropId);
                    }
                }
            }
        }
    }

    private void requestSetBackdrop(String backdropId) {
        ProRequest.get(this)
                .addParam("directSeedingId", RoomDataManager.getInstance().getRoomDetails().getId())
                .addParam("directBackdropId", backdropId)
                .setUrl(URL_ROOM_SET_BACKDROP)
                .build()
                .postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("设置成功");
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }
}
