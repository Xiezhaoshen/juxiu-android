package com.benben.frame.base.commonRequest;

import android.app.Activity;
import android.content.Intent;

import com.benben.frame.base.WebViewActivity;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.ConfigByGroupBean;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.SPUtils;
import com.blankj.utilcode.util.ToastUtils;


/**
 * 创建日期：2021/8/28 0028 10:49
 *
 * @author Mi Chun Lai
 * @version 1.0
 * @since JDK 1.8.0
 * 类说明： 用户协议/隐私策略$
 */
public class AgreementUtils {

    public static void getConfig(Activity mActivity, String name, int type) {
        ProRequest.get(mActivity).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_GET_AGREEMENT))
                .addParam("configName", getAgreeConfig(type))
                .addParam("configGroup", "protocol")
                .build().getAsync(new ICallback<ConfigByGroupBean>() {
                    @Override
                    public void onSuccess(ConfigByGroupBean response) {
                        Intent intent = new Intent(mActivity, WebViewActivity.class);
                        intent.putExtra("title", name);
                        intent.putExtra("url", response.getConfigValue() + "");
                        mActivity.startActivity(intent);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        ToastUtils.showShort(errorMsg);
                    }
                });
    }


    public static void getConfigByGroup(Activity mActivity, String title, String name, String group) {
        ProRequest.get(mActivity).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_GET_AGREEMENT))
                .addParam("configName", name)
                .addParam("configGroup", group)
                .build().getAsync(new ICallback<ConfigByGroupBean>() {
                    @Override
                    public void onSuccess(ConfigByGroupBean response) {
                        SPUtils.getInstance().put("agreement", response.getConfigValue());
                        Intent intent = new Intent(mActivity, WebViewActivity.class);
                        intent.putExtra("title", title);
                        mActivity.startActivity(intent);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        ToastUtils.showShort(errorMsg);
                    }
                });
    }

    public void getConfig(int type, OnSignListener listener) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_GET_AGREEMENT))
                .addParam("configName", getAgreeConfig(type))
                .addParam("configGroup", "protocol")
                .build().getAsync(new ICallback<ConfigByGroupBean>() {
                    @Override
                    public void onSuccess(ConfigByGroupBean response) {
                        if (listener != null) {
                            listener.onSign(response.getConfigValue());
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        ToastUtils.showShort(errorMsg);
                    }
                });
    }

    public static String getAgreeConfig(int type) {
        String str = "";
        switch (type) {
            case 15://用户注册
                str = "registrationAgreement";
                break;
            case 16://隐私正常
                str = "privacyAgreement";
                break;
            case 17://实名认证协议
                str = "realAuthentication";
                break;
            case 18:
                str = "customer_service";
                break;
            case 19://加油包
                str = "cheerAgree";
                break;
            case 20://发布规则
                str = "publishAgree";
                break;
            case 21://支付协议
                str = "payAgreement";
                break;
            case 22:  //青少年须知
                str = "teenModelNotes";
                break;
            case 23: //提现说明
                str = "withdrawalExplain";
                break;
            case 24:  //邀请规则
                str = "invitationRules";
                break;
            case 25:  //充值协议
                str = "rechargeService";
                break;
            case 26://相亲学院
                str = "datingCollege";
                break;
            case 27://守护榜单
                str = "guardianRule";
                break;
            case 28://实名认证
                str = "realNameServiceAgreement";
                break;
            case 29://我的情侣
                str = "cpMessage";
                break;
            case 30://排行榜
                str = "rankingRules";
                break;
            case 31://多金蛋
                str = "djdDesc";
                break;
            case 32://粉丝团
                str = "joinFansGroupDesc";
                break;
            case 33://pk规则
                str = "pkRule";
                break;
            case 34://K歌房玩法说明
                str = "kSongIntroduce";
                break;
            case 35://星币说明
                str = "goldMessage";
                break;
            case 36://星钻说明
                str = "diamondMessage";
                break;
            case 37://如何获得财富值
                str = "gainWealth";
                break;
            case 38://如何获得魅力值
                str = "gainCharm";
                break;
            case 39://公会流水规则
                str = "unionBillRule";
                break;
            case 40://开播规则协议
                str = "playRule";
                break;
            case 41://绿网行动
                str = "greenOperation";
                break;
            case 42://转盘抽奖
                str = "lotteryRule";
                break;
            case 43://财富榜单说明
                str = "wealthRank";
                break;
            case 44://魅力榜单说明
                str = "charmRank";
                break;
            case 45://捞月湖游戏说明
                str = "laoYueLakeRule";
                break;
            case 46://挖矿
                str = "miningRule";
                break;
            case 47://星币说明
                str = "yooCoin";
                break;
            case 48://幸运星活动规则
                str = "luckyStarActivity";
                break;
            case 49://账号注销说明
                str = "accountCancellation";
                break;
            case 50:
                str = "peerageAgreement";
                break;
            case 51://平台教学
                str = "teachPlatform";
                break;
            case 52:
                str = "guiziMessage";
                break;
            case 53:
                str = "catWatcMessage";
                break;
        }
        return str;
    }

    public OnSignListener listener;

    public interface OnSignListener {
        void onSign(String response);
    }
}
