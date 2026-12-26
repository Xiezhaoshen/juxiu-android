package com.benben.frame.user.activity;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.bean.UserDetailsBean;
import com.benben.dialog.CommonDialog;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.pop.RelieveBlackPop;
import com.benben.frame.user.R;
import com.benben.frame.user.databinding.ActivityChatUserDetailsBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.benben.picture.selectgvimage.picture.ImageLoaderUtils;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.tencent.imsdk.v2.V2TIMCallback;
import com.tencent.imsdk.v2.V2TIMFriendInfo;
import com.tencent.imsdk.v2.V2TIMFriendInfoResult;
import com.tencent.imsdk.v2.V2TIMManager;
import com.tencent.imsdk.v2.V2TIMValueCallback;
import com.tencent.qcloud.tuikit.tuichat.bean.ChatInfo;

import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Route(path = RoutePathCommon.ACTIVITY_USER_CHAT_DETAILS)
public class ChatUserDetailsActivity extends BaseMVPActivity<ActivityChatUserDetailsBinding> {


    private String userId;
    private ChatInfo chatInfo;
    private int type; //1正常 2 机器人

    boolean isTop = false;
    private UserDetailsBean userDetailsBean;

    @Override
    protected void onResume() {
        super.onResume();
        getUserInfo();
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_chat_user_details;
    }

    @Override
    protected void onInitView() {
        userId = getIntent().getStringExtra("userId");
        chatInfo = (ChatInfo) getIntent().getSerializableExtra("chatInfo");
        type = getIntent().getIntExtra("type", 1);
        isTop = chatInfo.isTopChat();
    }


    private void getUserInfo() {

        Map<String, Object> params = new HashMap<>();
        params.put("toUserId", userId);
        mPresenter.addGet2(BaseRequestApi.URL_INDIVIDUALCENTER_PERSONALCENTER, params, new ICallback<UserDetailsBean>() {


            @Override
            public void onSuccess(UserDetailsBean bean) {
                userDetailsBean = bean;
                setData(bean);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    private void setData(UserDetailsBean bean) {

        ImageLoaderUtils.display(getBaseContext(), mBinding.rivHeader, bean.getAvatar());
        if (!TextUtils.isEmpty(bean.getUserRemark())) {
            mBinding.tvName.setText(bean.getUserRemark());
            mBinding.tvnikename.setText("昵称：" + bean.getNickname());
        } else {
            mBinding.tvName.setText(bean.getNickname());
            mBinding.tvnikename.setText("");
        }

        if (bean.getIsAtt() != 1) {
            mBinding.tvDelete.setVisibility(View.GONE);
        } else {
            mBinding.tvDelete.setVisibility(View.VISIBLE);
        }
        if (userDetailsBean.getIsAtt() == 1) {
            mBinding.checkAttention.setBackgroundResource(R.mipmap.ic_switch_on);
        } else {
            mBinding.checkAttention.setBackgroundResource(R.mipmap.ic_switch_off);
        }

        if (bean.getSex() == 0) {
            mBinding.llSex.setVisibility(View.GONE);
        } else if (bean.getSex() == 1) {
//            mBinding.llSex.setVisibility(View.VISIBLE);
//            mBinding.llSex.setBackgroundResource(R.drawable.shape_sex_man_9);
            mBinding.ivSex.setImageResource(R.mipmap.ic_sex_man);
        } else if (bean.getSex() == 2) {
//            mBinding.llSex.setVisibility(View.VISIBLE);
//            mBinding.llSex.setBackgroundResource(R.drawable.shape_sex_women);
            mBinding.ivSex.setImageResource(R.mipmap.ic_sex_woman);
        }
        mBinding.tvAge.setText(bean.getAge());
        if (bean.getIsPretty() == 1) {
            mBinding.tvPrettyNumber.setText(bean.getShowId());
            mBinding.llPrettyNumber.setVisibility(View.VISIBLE);
        } else {
            mBinding.llPrettyNumber.setVisibility(View.GONE);
        }
        if (bean.getIsShielding() == 1) {
            mBinding.tvAddBlack.setText("解除拉黑");
        } else {
            mBinding.tvAddBlack.setText("拉黑");
        }
        if (isTop) {
            mBinding.checkRange.setBackgroundResource(R.mipmap.ic_switch_on);
        } else {
            mBinding.checkRange.setBackgroundResource(R.mipmap.ic_switch_off);
        }
    }

    @Override
    protected boolean isUseEventBus() {
        return true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void message(MessageEvent event) {
        if (event.getType() == MessageEvent.REFRESH_NAME) {
            String ss = (String) event.getData();
            mBinding.tvName.setText(ss + "  ");
            changRemak(ss, userId);
            // 设置个人资料
            //            V2TIMUserFullInfo info = new V2TIMUserFullInfo();
            //            if (!TextUtils.isEmpty(ss)) {
            //                info.setNickname(ss);
            //            }
            //
            //            V2TIMManager.getInstance().setSelfInfo(info, new V2TIMCallback() {
            //                @Override
            //                public void onSuccess() {
            //                    // 设置个人资料成功
            //                    toast("设置备注名成功");
            //
            //                }
            //
            //                @Override
            //                public void onError(int code, String desc) {
            //                    // 设置个人资料失败
            //                    toast("设置备注名失败");
            //                }
            //            });


        }
    }


    @Override
    protected void onEvent() {
        mBinding.tvDelete.setOnClickListener(view -> {
            AppDialogUtils.showTwoBTDialog("", "确认要删除该好友？", "取消", "确定", new CommonDialog.OnClickListener() {
                @Override
                public void leftOnClick() {

                }

                @Override
                public void rightOnClick() {
                    cancelAttention(userId);
                }
            });
        });

        mBinding.llChage.setOnClickListener(v -> {
            String nickName = "";
            if (userDetailsBean != null && ObjectUtils.isNotEmpty(userDetailsBean.getUserRemark())) {
                nickName = userDetailsBean.getUserRemark();
            }
            PersonalNameActivity.toIntent(ChatUserDetailsActivity.this, nickName);
        });

        mBinding.checkRange.setOnClickListener(v -> {
            isTop = !isTop;
            V2TIMManager.getConversationManager().pinConversation(String.format("c2c_%s", userId), isTop, new V2TIMCallback() {
                @Override
                public void onSuccess() {
                    if (isTop) {
                        mBinding.checkRange.setBackgroundResource(R.mipmap.ic_switch_on);
                    } else {
                        mBinding.checkRange.setBackgroundResource(R.mipmap.ic_switch_off);
                    }
                }

                @Override
                public void onError(int code, String desc) {
                    ToastUtils.showShort("需要聊天后，消息才可置顶");
                }
            });
        });


        mBinding.llAddBlack.setOnClickListener(v -> {
            if (userDetailsBean == null) {
                return;
            }
            RelieveBlackPop relieveBlackPop = new RelieveBlackPop(ChatUserDetailsActivity.this, userDetailsBean.getIsShielding());
            relieveBlackPop.showPopupWindow();
            relieveBlackPop.setRelieveBlackListener(() -> {
                if (userDetailsBean.getIsShielding() == 0) {
                    addBlack(userId);
                } else {
                    cancelBlack(userId);
                }
            });
        });


        mBinding.llReport.setOnClickListener(v -> {
            Bundle bundle1 = new Bundle();
            bundle1.putString("ID", "");
            bundle1.putString("userID", userId);
            bundle1.putInt("type", 1);
            routeActivity(RoutePathCommon.ACTIVITY_REPORT, bundle1);
        });

        mBinding.clInfo.setOnClickListener(v -> {
            Bundle bundle1 = new Bundle();
            bundle1.putString("userId", userId);
            openActivity(UserDetailsActivity.class, bundle1);
        });
        mBinding.checkAttention.setOnClickListener(view -> {
            int isAtt = userDetailsBean.getIsAtt();
            if (isAtt == 1) {
                cancelAttention(userId);
            } else {
                addAttention(userId);
            }
        });
    }

    private void changRemak(String remark, String userId) {
        Map<String, Object> params = new HashMap<>();
        params.put("descr", remark);
        params.put("followUserId", userId);
        mPresenter.addPost2(BaseRequestApi.URL_USERREMARK_SYNC, params, new ICallback<String>() {
            @Override
            public void onSuccess(String bean) {
                ToastUtils.showShort("修改备注成功");
                getUserInfo();
                V2TIMManager.getFriendshipManager().getFriendsInfo(Arrays.asList(chatInfo.getId()), new V2TIMValueCallback<List<V2TIMFriendInfoResult>>() {
                    @Override
                    public void onSuccess(List<V2TIMFriendInfoResult> v2TIMFriendInfoResults) {
                        if (v2TIMFriendInfoResults != null) {
                            V2TIMFriendInfoResult v2TIMFriendInfoResult = v2TIMFriendInfoResults.get(0);
                            if (v2TIMFriendInfoResult != null) {
                                V2TIMFriendInfo v2TIMFriendInfo = v2TIMFriendInfoResult.getFriendInfo();
                                v2TIMFriendInfo.setFriendRemark(remark);
                                V2TIMManager.getFriendshipManager().setFriendInfo(v2TIMFriendInfo, new V2TIMCallback() {
                                    @Override
                                    public void onSuccess() {

                                    }

                                    @Override
                                    public void onError(int code, String desc) {

                                    }
                                });
                            }
                        }
                    }

                    @Override
                    public void onError(int code, String desc) {

                    }
                });
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });

    }

    private void deleteFriends() {
        Map<String, Object> params = new HashMap<>();
        params.put("toUserId", userId);
        mPresenter.addPost2(BaseRequestApi.URL_USERFRIEND_DELETEFRIEND, params, new ICallback<String>() {
            @Override
            public void onSuccess(String bean) {
                toast("删除好友成功");
                finish();
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });

    }

    private void addBlack(String userId) {
        Map<String, Object> params = new HashMap<>();
        params.put("shieldingUserId", userId);
        mPresenter.addPost2(BaseRequestApi.URL_ADD_BLACK, params, new ICallback<String>() {
            @Override
            public void onSuccess(String bean) {
                userDetailsBean.setIsShielding(1);
                mBinding.tvAddBlack.setText("解除拉黑");

            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });

    }


    private void cancelBlack(String userId) {
        Map<String, Object> params = new HashMap<>();
        params.put("shieldingUserId", userId);
        mPresenter.addPost2(BaseRequestApi.URL_CANCEL_BLACK, params, new ICallback<String>() {
            @Override
            public void onSuccess(String bean) {
                Log.e("ywh", "uuuuuuuuuuuu");
                userDetailsBean.setIsShielding(0);
                mBinding.tvAddBlack.setText("拉黑");

            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });

    }


    private void addAttention(String userId) {
        Map<String, Object> params = new HashMap<>();
        params.put("followUserId", userId);
        mPresenter.addPost2(BaseRequestApi.URL_ADD_ATTENTION, params, new ICallback<Object>() {
            @Override
            public void onSuccess(Object bean) {
                userDetailsBean.setIsAtt(1);

                if (userDetailsBean.getIsAtt() == 1) {
                    mBinding.checkAttention.setBackgroundResource(R.mipmap.ic_switch_on);
                    mBinding.tvDelete.setVisibility(View.VISIBLE);
                } else {
                    mBinding.checkAttention.setBackgroundResource(R.mipmap.ic_switch_off);
                    mBinding.tvDelete.setVisibility(View.GONE);
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });

    }


    private void cancelAttention(String userId) {
        Map<String, Object> params = new HashMap<>();
        params.put("followUserId", userId);
        mPresenter.addPost2(BaseRequestApi.URL_CANCEL_ATTENTION, params, new ICallback<Object>() {
            @Override
            public void onSuccess(Object bean) {
                userDetailsBean.setIsAtt(0);
                mBinding.tvDelete.setVisibility(View.GONE);
                if (userDetailsBean.getIsAtt() == 1) {
                    mBinding.checkAttention.setBackgroundResource(R.mipmap.ic_switch_on);
                } else {
                    mBinding.checkAttention.setBackgroundResource(R.mipmap.ic_switch_off);
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }
}