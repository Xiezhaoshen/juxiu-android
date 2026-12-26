package com.phyl.app.frame.ui;

import static com.benben.basecommon.bean.MessageEvent.BACK_HOME;
import static com.benben.basecommon.bean.MessageEvent.CLOSE_LIVE_ROOM;
import static com.benben.basecommon.bean.MessageEvent.GO_ROOM;
import static com.benben.basecommon.bean.MessageEvent.HIDE_ROOM_WINDOW;
import static com.benben.basecommon.bean.MessageEvent.LOGIN_OUT_IM;
import static com.benben.basecommon.bean.MessageEvent.LOGIN_SUCCESS;
import static com.benben.basecommon.bean.MessageEvent.REAL_NAME_TIPS;
import static com.benben.basecommon.bean.MessageEvent.RECHARGE_BALANCE_ERROR;
import static com.benben.basecommon.bean.MessageEvent.REFRESH_HOME_MONEY;
import static com.benben.basecommon.bean.MessageEvent.REFRESH_MESSAGE_COUNT;
import static com.benben.basecommon.bean.MessageEvent.SHOW_ROOM_WINDOW;
import static com.benben.widget.effect.RoomCustomMessage.SYNC_HOUR_RANKING_PUSH;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.location.Location;
import android.text.InputType;
import android.text.TextUtils;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.ViewGroup;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.amap.api.location.AMapLocation;
import com.benben.adapter.MainViewPagerAdapter;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.dialog.CommonDialog;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.ConfigByGroupBean;
import com.benben.frame.base.commonRequest.UserRequestUtils;
import com.benben.frame.base.commonRequest.VersionUtils;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.base.pop.TeenModePassWordPop;
import com.benben.frame.base.pop.TeenagersModePop;
import com.benben.frame.base.utils.GenerateTestUserSig;
import com.benben.frame.dynamic.DynamicFragment;
import com.benben.frame.login.LoginActivity;
import com.benben.frame.wallet.activity.RechargeActivity;
import com.benben.mvp.BaseMVPActivity;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.activity.ChatRoomActivity;
import com.benben.room.bean.RoomDetailsBean;
import com.benben.room.bean.RoomResultDetails;
import com.benben.room.bean.SyncHourRankingPushBean;
import com.benben.room.pop.CloseLivePop;
import com.benben.room.pop.HeartBeatPop;
import com.benben.room.utils.IMUtils;
import com.benben.room.utils.RoomNavigator;
import com.benben.room.utils.TRTCAudioManagerUtils;
import com.benben.room.widget.room.AntiRepeatClickHelper;
import com.benben.room.widget.room.RoomDataManager;
import com.benben.room.widget.room.RoomWindowManager;
import com.benben.utils.AppDialogUtils;
import com.benben.widget.HighlightTabView;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.DeviceUtils;
import com.blankj.utilcode.util.GsonUtils;
import com.blankj.utilcode.util.JsonUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.gson.Gson;
import com.lxj.xpopup.XPopup;
import com.phyl.app.R;
import com.phyl.app.databinding.ActivityMainBinding;
import com.phyl.app.frame.AppApplication;
import com.phyl.app.frame.bean.UnReadMessageBean;
import com.phyl.app.frame.ui.home.fragment.HomeRecommendFragment;
import com.phyl.app.frame.ui.message.fragment.MessageFragment;
import com.phyl.app.frame.ui.mine.fragment.MineFragment;
import com.tencent.imsdk.v2.V2TIMAdvancedMsgListener;
import com.tencent.imsdk.v2.V2TIMConversationListener;
import com.tencent.imsdk.v2.V2TIMManager;
import com.tencent.imsdk.v2.V2TIMMessage;
import com.tencent.imsdk.v2.V2TIMValueCallback;
import com.tencent.qcloud.tuicore.TUILogin;
import com.tencent.qcloud.tuicore.interfaces.TUICallback;
import com.tencent.qcloud.tuicore.interfaces.TUILoginListener;
import com.tencent.qcloud.tuicore.util.SPUtils;
import com.tencent.qcloud.tuikit.tuicontact.bean.ContactItemBean;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Route(path = RoutePathCommon.ACTIVITY_MAIN)
public class MainActivity extends BaseMVPActivity<ActivityMainBinding> {
    private List<BaseMVPFragment> fragmentList = new ArrayList<>();
    HomeRecommendFragment homeFragment;//首页
    private DynamicFragment dynamicFragment;
    MessageFragment messageFragment;//消息
    MineFragment mineFragment;//我的
    private CommonDialog loginDialog;
    private final AntiRepeatClickHelper mAntiRepeatClickHelper = new AntiRepeatClickHelper();
    private TeenModePassWordPop timePop;

    private boolean isStart = false;
    private long mExitTime = 0;
    private MainViewPagerAdapter mainViewPagerAdapter;

    @Override
    protected void onResume() {
        super.onResume();
        getMessageUnRead();
    }

    private void getUserInfo() {
        if (AccountManger.getInstance().isLogin())
            UserRequestUtils.getInstance(mPresenter).getUserInfo1(new ICallback<String>(false) {
                @Override
                public void onSuccess(String response) {
                    AccountManger.getInstance().getUserInfo().setAdolescentModel(Integer.parseInt(response));
                    if (!isStart) {
                        showTeenModePop();
                    }
                    isStart = true;

                }

                @Override
                public void onFail(String errorCode, String errorMsg) {

                }
            });
    }


    @Override
    protected int onLayoutId() {
        return R.layout.activity_main;
    }

    @Override
    protected void onInitView() {
        homeFragment = HomeRecommendFragment.newInstance();
        dynamicFragment = new DynamicFragment();
        messageFragment = MessageFragment.getInstance(0);
        mineFragment = new MineFragment();
        fragmentList.add(homeFragment);
        fragmentList.add(dynamicFragment);
        fragmentList.add(messageFragment);
        fragmentList.add(mineFragment);
        initTabLayout();

        imLogin();
//        RoomWindowManager.getInstance(this).hide(true);
        ActivityUtils.finishOtherActivities(MainActivity.class);
        getUserInfo();
        getMessageUnRead();
        isFirstLogin();
        getAudiTimeConfig();
        VersionUtils.getVersion(mPresenter, true);
        V2TIMManager.getMessageManager().addAdvancedMsgListener(new V2TIMAdvancedMsgListener() {
            @Override
            public void onRecvNewMessage(V2TIMMessage msg) {
                String customElem = msg.getCloudCustomData();


                if (ObjectUtils.isNotEmpty(customElem)) {
                    try {
                        if (msg.isBroadcastMessage()) {
                            String messageType = JsonUtils.getString("message_type", customElem);
                            if (SYNC_HOUR_RANKING_PUSH.equals(messageType)) {
                                if (ObjectUtils.isNotEmpty(RoomDataManager.getInstance().getRoomDetails().getId())) {
                                    SyncHourRankingPushBean syncHourRankingPushBean = GsonUtils.fromJson(customElem, SyncHourRankingPushBean.class);
                                    RoomDataManager.getInstance().syncHourRankingPush(syncHourRankingPushBean);
                                }
                            }
                            return;
                        }
                        JSONObject message = new JSONObject(customElem);
                        String businessID = message.getString("businessID");
                        if ("36".equals(businessID)) {
                            String s = message.getString("content");
                            JSONObject content = new JSONObject(s);
                            if (ObjectUtils.isNotEmpty(content) && content.optInt("isShowMessage") == 0) {
                                String relationName = content.getString("relationName");
                                String toUserName = content.getString("toUserName");
                                String userName = content.getString("userName");
                                content.put("isShowMessage", "1");
                                AppDialogUtils.showOneBTDialog("温馨提示", String.format("%s和%s已成为%s", userName, toUserName, relationName), "已知晓", new CommonDialog.OnClickListener() {
                                    @Override
                                    public void rightOnClick() {

                                    }
                                });
                                message.put("content", content);
                                msg.setCloudCustomData(message.toString());
                                V2TIMManager.getMessageManager().modifyMessage(msg, (code, desc, v2TIMMessage) -> {

                                });
                            }

                        }
                    } catch (JSONException e) {
                        e.getLocalizedMessage();
                    }
                }
            }
        });
        mBinding.bottomView.measure(0, 0);
        mBinding.bottomView.post(new Runnable() {
            @Override
            public void run() {
                int height = mBinding.bottomView.getMeasuredHeight();
                ViewGroup.MarginLayoutParams params = (ViewGroup.MarginLayoutParams) mBinding.viewPager.getLayoutParams();
                params.bottomMargin = (height - SizeUtils.dp2px(12));
            }
        });
    }

    private void showTeenModePop() {
        if (AccountManger.getInstance().getUserInfo().getAdolescentModel() == 1) {
            timePop = new TeenModePassWordPop(ActivityUtils.getTopActivity());
            timePop.setOnClickListener(new TeenModePassWordPop.OnClickListener() {
                @Override
                public void openPass(String password) {
                    verifyTeenPassword(password);
                }

                @Override
                public void closePass(String password) {
                    verifyTeenPassword(password);
                }
            });
            timePop.setPopupGravity(Gravity.CENTER);
            timePop.setBackPressEnable(false);
            timePop.setOutSideDismiss(false);
            timePop.setTeenModel(2);
            timePop.showPopupWindow();
        } else {
            TeenagersModePop teenagersModePop = new TeenagersModePop(ActivityUtils.getTopActivity());
            teenagersModePop.showPopupWindow();
        }
    }

    private void verifyTeenPassword(String password) {

        Map<String, Object> params = new HashMap<>();
        params.put("password", password);
        mPresenter.addPost2(BaseRequestApi.URL_CHECKED_TEEN_MODE, params, new ICallback<String>() {

            @Override
            public void onSuccess(String response) {
                showToast("操作成功");
                timePop.dismiss();
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
                timePop.cleanTextResult();
            }
        });
    }

    private void imLogin() {
        IMUtils.getInstance().logOut();
        String id = AccountManger.getInstance().getUserInfo().getUserId();
        Log.e("ywh", "id-----" + id);
        String userSig = GenerateTestUserSig.genTestUserSig(id);
        V2TIMManager.getInstance().unInitSDK();
        TUILogin.login(AppApplication.mContext, GenerateTestUserSig.SDKAPPID, id, userSig, new TUICallback() {
            @Override
            public void onError(final int code, final String desc) {
                Log.e("ywh", "登录失败--------" + code + "   " + desc);
                IMUtils.getInstance().removePushListener();
            }


            @Override
            public void onSuccess() {
                LogUtils.e("登录成功");
                IMUtils.getInstance().initPush(MainActivity.this);
                V2TIMManager.getConversationManager().getTotalUnreadMessageCount(new V2TIMValueCallback<Long>() {
                    @Override
                    public void onSuccess(Long aLong) {
                        runOnUiThread(() -> {
                            mImUnreadCount = aLong;
                            mBinding.bottomView.setBadgeNum(2, (int) (mImUnreadCount + unRead));
                        });
                    }

                    @Override
                    public void onError(int code, String desc) {
                    }
                });
                //                uploadImHeader();
            }
        });


        V2TIMManager.getConversationManager().addConversationListener(unreadListener);

        TUILogin.removeLoginListener(loginListener);
        TUILogin.addLoginListener(loginListener);
    }

    private final TUILoginListener loginListener = new TUILoginListener() {
        @Override
        public void onConnectFailed(int code, String error) {
            super.onConnectFailed(code, error);
            Log.e("ywh", "onConnectFailed------------------------");
            ToastUtils.showShort("网络连接失败，请检查网络状态");
        }

        @Override
        public void onConnectSuccess() {
            super.onConnectSuccess();
        }

        @Override
        public void onKickedOffline() {
            super.onKickedOffline();
            Log.e("ywh", "onKickedOffline------------------------");
            showLogout("账号已在别处登录，请重新登录");
            IMUtils.getInstance().removePushListener();
        }

        @Override
        public void onUserSigExpired() {
            super.onUserSigExpired();
            Log.e("ywh", "onUserSigExpired------------------------");
            ToastUtils.showShort("账号已过期，请重新登录");
            IMUtils.getInstance().removePushListener();
        }
    };

    private void showLogout(String content) {
        RoomWindowManager.getInstance(mActivity).hide(true);
        IMUtils.getInstance().logOut();
        AccountManger.getInstance().clearUserInfo();
        CommonDialog commonDialog = AppDialogUtils.showOneBTDialog("提示", content, "去登录", new CommonDialog.OnClickListener() {
            @Override
            public void leftOnClick() {

            }

            @Override
            public void rightOnClick() {

            }
        });
        commonDialog.setOnDismissListener(dialogInterface -> {
            openActivity(LoginActivity.class);
            finish();
        });
    }


    private long mImUnreadCount = 0;
    private long unRead = 0;
    private final V2TIMConversationListener unreadListener = new V2TIMConversationListener() {
        @Override
        public void onTotalUnreadMessageCountChanged(long totalUnreadCount) {
            mImUnreadCount = (int) totalUnreadCount;
            mBinding.bottomView.setBadgeNum(2, (int) (mImUnreadCount + unRead));
        }
    };


    public void getMessageUnRead() {
        Map<String, Object> params = new HashMap<>();
        mPresenter.addPost2(BaseRequestApi.URL_UNREAD_MESSAGE, params, new ICallback<UnReadMessageBean>(false) {

            @Override
            public void onSuccess(UnReadMessageBean response) {
                // 公会消息(guildNum)之前漏算了，导致公会申请/解约到了也不会在"消息"Tab上出红点
                unRead = response.getSystemMsgNum()
                        + response.getInteractiveMsgNum()
                        + response.getGuildMsgNum();
                mBinding.bottomView.setBadgeNum(2, (int) (mImUnreadCount + unRead));
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });

    }

    @Override
    protected void onEvent() {
        mBinding.bottomView.setOnTabSelectedListener(position -> {
            mBinding.viewPager.setCurrentItem(position, false);
            // 切到消息页立即刷新未读数，避免公会申请/审核等消息延迟很久才显示
            if (position == 2) {
                if (messageFragment != null) {
                    messageFragment.refreshUnread();
                }
                // 同时刷新底部"消息"Tab的红点
                getMessageUnRead();
            }
        });
//        mBinding.ctv.setBottomTabOnClickListener(position -> {
//            if (position == 3) {
//                messageFragment.onResume();
//                getMessageUnRead();
//            } else if (position == 4) {
//                mineFragment.onResume();
//            }
//            return true;
//        });
//        mBinding.bottomView.setOnTabClickListener(new HighlightTabView.OnTabClickListener() {
//            @Override
//            public void onTabClick(int position) {
//                if (AccountManger.getInstance().getUserInfo().getAdolescentModel() == 1) {
//                    ToastUtils.showShort("青少年模式已开启，暂不能使用该功能");
//                    return;
//                }
//                RoomDetailsBean roomDetails = RoomDataManager.getInstance().getRoomDetails();
//                if (ObjectUtils.isNotEmpty(roomDetails) && ObjectUtils.isNotEmpty(roomDetails.getId())) {
//                    int userIdentity = roomDetails.getUserIdentity();
//                    if (userIdentity == 0) {
//                        AppDialogUtils.showTwoBTDialog("提示", "您已开播，是否退出当前直播间？", "取消", "确定", () -> {
//                            RoomWindowManager.getInstance(mActivity).hide(true);
//                            openActivity(SelectRoomTypeActivity.class);
//                        });
//                    } else {
//                        RoomWindowManager.getInstance(mActivity).hide(true);
//                        openActivity(SelectRoomTypeActivity.class);
//                    }
//                } else {
//                    openActivity(SelectRoomTypeActivity.class);
//                }
//            }
//        });
    }


    private void initTabLayout() {
//        mTitles = getResources().getStringArray(R.array.fragment_home_pass);
//        mIconSelectIds = new int[]{R.mipmap.ic_main_home, R.mipmap.ic_main_dynamic, R.mipmap.ic_main_publish, R.mipmap.ic_main_message, R.mipmap.ic_main_mine};
//        mIconUnselectIds = new int[]{R.mipmap.ic_main_home_no, R.mipmap.ic_main_dynamic_no, R.mipmap.ic_main_publish, R.mipmap.ic_main_message_no, R.mipmap.ic_main_mine_no};
//        List<CustomTabAndViewpageBean> customTabAndViewpageBeans = new ArrayList<>();
//        for (int i = 0; i < mIconSelectIds.length; i++) {
//            CustomTabAndViewpageBean bean = new CustomTabAndViewpageBean();
//            bean.setImageID(mIconUnselectIds[i]);
//            bean.setImageSelectorID(mIconSelectIds[i]);
//            bean.setContent(mTitles[i]);
//            if (i == 2) {
//                bean.setLive(true);
//                mBinding.ctv.setLivePosition(i);
//            }
//            customTabAndViewpageBeans.add(bean);
//        }
        mBinding.viewPager.setCanScroll(false);
        List<HighlightTabView.TabItem> tabItems = new ArrayList<>();
        tabItems.add(new HighlightTabView.TabItem(R.mipmap.ic_main_home_no, R.mipmap.ic_main_home, "首页"));
        tabItems.add(new HighlightTabView.TabItem(R.mipmap.ic_main_dynamic_no, R.mipmap.ic_main_dynamic, "广场"));
        tabItems.add(new HighlightTabView.TabItem(R.mipmap.ic_main_message_no, R.mipmap.ic_main_message, "消息"));
        tabItems.add(new HighlightTabView.TabItem(R.mipmap.ic_main_mine_no, R.mipmap.ic_main_mine, "我的"));
        mBinding.bottomView.setTabList(tabItems, 0);
        mainViewPagerAdapter = new MainViewPagerAdapter(getSupportFragmentManager(), fragmentList);
        mBinding.viewPager.setAdapter(mainViewPagerAdapter);
        mBinding.viewPager.setOffscreenPageLimit(fragmentList.size());
    }

    @Override
    protected boolean isUseEventBus() {
        return true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void message(MessageEvent event) {
        if (event.getType() == MessageEvent.LOGIN) {
            showLogin();
        }
        if (event.getType() == MessageEvent.LOGIN_OUT) {
            showLogin();
        }
        if (event.getType() == MessageEvent.LOGIN_SIGN) {
            showUserSigDialog();
        }
        if (event.getType() == MessageEvent.REGISTER) {
            ActivityUtils.finishOtherActivities(MainActivity.class);
        }
        if (event.getType() == MessageEvent.CHANG_PASSWORD) {
            showLogin();
        }
        if (event.getType() == BACK_HOME) {
            ActivityUtils.finishOtherActivities(MainActivity.class);
            mBinding.bottomView.selectTab(0);
        }
        if (event.getType() == LOGIN_SUCCESS) {
            getUserInfo();
        }
        if (event.getType() == SHOW_ROOM_WINDOW) {
            RoomWindowManager.getInstance(mActivity).show(mActivity);
        }
        if (event.getType() == HIDE_ROOM_WINDOW) {
            RoomWindowManager.getInstance(mActivity).hide(true);
        }
        if (event.getType() == REFRESH_MESSAGE_COUNT) {
            getMessageUnRead();
        }
        if (event.getType() == REAL_NAME_TIPS) {
            String errorMsg = (String) event.getData();
            AppDialogUtils.showTwoBTDialog("温馨提示", errorMsg, "取消", "去认证",
                    () -> routeActivity(RoutePathCommon.ACTIVITY_AUTH_REAL));
        }
        if (event.getType() == MessageEvent.REFRESH_CITY) {
            String selectCity = SPUtils.getInstance().getString("selectcity");
            if (!TextUtils.isEmpty(selectCity)) {
                Gson gson = new Gson();
                ContactItemBean contactItemBean = gson.fromJson(selectCity, ContactItemBean.class);


                Location location = new Location("");
                location.setLatitude(contactItemBean.getLat());
                location.setLongitude(contactItemBean.getLng());

                AMapLocation mapLocation = new AMapLocation(location);
                mapLocation.setCity(contactItemBean.getName());
                mapLocation.setLatitude(contactItemBean.getLat());
                mapLocation.setLongitude(contactItemBean.getLng());

                updateLocation(mapLocation);

                modifyCity(contactItemBean);

            }
        }
        if (event.getType() == REFRESH_HOME_MONEY) {
            ActivityUtils.finishOtherActivities(MainActivity.class);
        }
        if (event.getType() == RECHARGE_BALANCE_ERROR) {
            AppDialogUtils.showTwoBTDialog("温馨提示", "您的星币不足，请充值", "取消", "去充值", () -> {
                openActivity(RechargeActivity.class);
            });
        }
        if (event.getType() == GO_ROOM) {
            if (!mAntiRepeatClickHelper.isNotFastClick()) {
                return;
            }
            Object data1 = event.getData();
            if (data1 instanceof Map) {
                Map<String, String> data = (Map<String, String>) data1;
                String userId = ObjectUtils.isNotEmpty(data.get("userId")) ? data.get("userId") : "";
                String directId = ObjectUtils.isNotEmpty(data.get("directId")) ? data.get("directId") : "";
                // 统一走 RoomNavigator：房内切房走 openOrSwitch，避免 hide(true)+CLEAR_TOP 丢监听跳不过去
                RoomNavigator.jumpToRoom(directId, userId, "", true);
            }
        }
        if (event.getType() == LOGIN_OUT_IM) {
            RoomWindowManager.getInstance(mActivity).hide(true);
            IMUtils.getInstance().logOut();
        }
        if (event.getType() == CLOSE_LIVE_ROOM) {
            String roomId = event.getData().toString();
            directRecordDetails(roomId);
        }
    }


    public void modifyCity(ContactItemBean contactItemBean) {
        Map<String, Object> params = new HashMap<>();
        params.put("equipment", DeviceUtils.getUniqueDeviceId());
        params.put("homeCity", contactItemBean.getName());
        params.put("latitude", contactItemBean.getLat());
        params.put("longitude", contactItemBean.getLng());
        mPresenter.addPost2(BaseRequestApi.URL_MODIFY, params, new ICallback<String>(false) {

            @Override
            public void onSuccess(String response) {
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });

    }


    public void showUserSigDialog() {
        RoomWindowManager.getInstance(ActivityUtils.getTopActivity()).hide(true);
        clearSaveInfo();
        if (loginDialog == null) {
            loginDialog = AppDialogUtils.showOneBTDialog(getResources().getString(R.string.alarm),
                    getResources().getString(R.string.login_expired_alarm), "去登录", new CommonDialog.OnClickListener() {
                        @Override
                        public void leftOnClick() {

                        }

                        @Override
                        public void rightOnClick() {

                        }
                    });
            loginDialog.setOnDismissListener(new DialogInterface.OnDismissListener() {
                @Override
                public void onDismiss(DialogInterface dialog) {
                    openActivity(LoginActivity.class);
                    loginDialog = null;
                }
            });
        }
    }


    public void showLogin() {
        RoomWindowManager.getInstance(ActivityUtils.getTopActivity()).hide(true);
        clearSaveInfo();
        if (loginDialog == null) {
            loginDialog = AppDialogUtils.showOneBTDialog(getResources().getString(R.string.alarm),
                    getResources().getString(R.string.longin_no),
                    getResources().getString(R.string.login2_login), new CommonDialog.OnClickListener() {
                        @Override
                        public void leftOnClick() {

                        }

                        @Override
                        public void rightOnClick() {
                            openActivity(LoginActivity.class);
                        }
                    });
            loginDialog.setOnDismissListener(dialog -> loginDialog = null);
        }

    }

    public void showOfflineDialog() {
        clearSaveInfo();
        if (loginDialog == null) {
            loginDialog = AppDialogUtils.showOneBTDialog(getResources().getString(R.string.alarm),
                    getResources().getString(R.string.login_online),
                    getResources().getString(R.string.sure), new CommonDialog.OnClickListener() {
                        @Override
                        public void leftOnClick() {

                        }

                        @Override
                        public void rightOnClick() {
                        }
                    });
            loginDialog.setOnDismissListener(new DialogInterface.OnDismissListener() {
                @Override
                public void onDismiss(DialogInterface dialog) {
                    loginDialog = null;
                }
            });
        }

    }

    private void clearSaveInfo() {
        AccountManger.getInstance().logout();
        mBinding.bottomView.selectTab(0);
        ActivityUtils.finishOtherActivities(MainActivity.class);
    }

    private void updateLocation(AMapLocation aMapLocation) {
//        if (ObjectUtils.isNotEmpty(homeFragment)) {
//            homeFragment.updateLocation(aMapLocation);
//        }
        if (ObjectUtils.isNotEmpty(dynamicFragment)) {
            String longitude = aMapLocation.getLongitude() + "";
            String latitude = aMapLocation.getLatitude() + "";
            dynamicFragment.updateLocation(latitude, longitude);
        }

    }

    //获取房间详情
    private void getChatRoom(String userId, String directSeedingId, int isAfresh) {
        if (ObjectUtils.isEmpty(directSeedingId)) {
            return;
        }
        ProRequest.get(this)
                .addParam("directSeedingId", directSeedingId)
                .setUrl(BaseRequestApi.URL_CHAT_ROOM_DETAILS_JUDGMENT)
                .build().postAsync(new ICallback<Map<String, Object>>() {
                    @Override
                    public void onSuccess(Map<String, Object> response) {
                        Boolean isNeedPassword = (Boolean) response.get("passWordFlag");
                        EventBus.getDefault().post(new MessageEvent<>(MessageEvent.POP_CLOSE));
                        runOnUiThread(() -> {
                            if (Boolean.TRUE.equals(isNeedPassword)) {
                                AppDialogUtils.showInputTwoDialog("房间密码", "请输入密码", "", "取消", "确认", InputType.TYPE_CLASS_NUMBER, 4, content -> {
                                    getChatRoomDetails(userId, directSeedingId, content, isAfresh);
                                });
                            } else {
                                getChatRoomDetails(userId, directSeedingId, "", isAfresh);
                            }
                        });
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    private void getChatRoomDetails(String userId, String directSeedingId, String directPassword, int isAfresh) {
        // 遗留入口：统一交给 RoomNavigator，避免 NPE / 卸监听切房失败
        RoomNavigator.jumpToRoom(directSeedingId, userId, directPassword, false);
    }

    private void isFirstLogin() {
        ProRequest.get(this)
                .setUrl(BaseRequestApi.URL_IS_FIRST_LOGIN)
                .build().getAsync(new ICallback<Map<String, String>>(false, false) {
                    @Override
                    public void onSuccess(Map<String, String> response) {
                        String goldNum = "0";
                        String isFirstLogin = "1";
                        String isNew = "0";
                        if (ObjectUtils.isNotEmpty(response)) {
                            String s = response.get("goldNum");
                            goldNum = ObjectUtils.isNotEmpty(s) ? s : "0";
                            String s1 = response.get("isFirstLogin");
                            isFirstLogin = ObjectUtils.isNotEmpty(s1) ? s1 : "0";
                            String s2 = response.get("isNew");
                            isNew = ObjectUtils.isNotEmpty(s2) ? s2 : "0";
                        }
                        if ("1".equals(isFirstLogin)) {
                            HeartBeatPop heartBeatPop = new HeartBeatPop(mActivity);
                            new XPopup.Builder(mActivity).asCustom(heartBeatPop).show();
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    private void getAudiTimeConfig() {
        ProRequest.get(mActivity).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_GET_AGREEMENT))
                .addParam("configName", "connectionDuration")
                .addParam("configGroup", "cardiacConnection")
                .build().getAsync(new ICallback<ConfigByGroupBean>() {
                    @Override
                    public void onSuccess(ConfigByGroupBean response) {
                        String configValue = response.getConfigValue();
                        AccountManger.getInstance().setAudioChatTime(configValue);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        ToastUtils.showShort(errorMsg);
                    }
                });
    }

    @Override
    protected void onDestroy() {
        TUILogin.removeLoginListener(loginListener);
        RoomDataManager.getInstance().clearData(true);
        TRTCAudioManagerUtils.getInstance().onDestroy();
        super.onDestroy();
    }

    /**
     * 房间结算流水
     *
     * @param directSeedingId
     */
    private void directRecordDetails(String directSeedingId) {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_CHAT_ROOM_DETAILS_RECORD))
                .addParam("directSeedingId", directSeedingId)
                .build().postAsync(new ICallback<RoomResultDetails>(true) {
                    @Override
                    public void onSuccess(RoomResultDetails response) {
                        CloseLivePop closeLivePop = new CloseLivePop(ActivityUtils.getTopActivity(), response);
                        closeLivePop.setOutSideDismiss(false);
                        closeLivePop.setRankingGiftListener(closeLivePop::dismiss);
                        closeLivePop.showPopupWindow();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == KeyEvent.KEYCODE_BACK) {
            if (System.currentTimeMillis() - mExitTime > 1500) {
                ToastUtils.showShort("再按一次退出应用");
                mExitTime = System.currentTimeMillis();
                return true;
            } else {
                RoomDataManager.getInstance().clearData(true);
                ActivityUtils.finishAllActivities();
            }
        }
        return super.onKeyDown(keyCode, event);
    }
}
