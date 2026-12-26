package com.benben.frame.base.commonRequest;

import static com.benben.basecommon.bean.MessageEvent.REFRESH_MINE;

import com.benben.basecommon.bean.MessageEvent;
import com.benben.frame.base.R;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.UserInfo;
import com.benben.frame.base.manager.AccountManger;
import com.benben.mvp.presenter.BaseMVPPresenter;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ToastUtils;

import org.greenrobot.eventbus.EventBus;

import java.util.HashMap;
import java.util.Map;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2024/2/23
 * Time: 16:09
 * 项目名称：基础框架
 * 类名称：用户信息相关请求
 */
public class UserRequestUtils {
    private static UserRequestUtils utils;
    private BaseMVPPresenter mPresenter;
    private UserInfo userInfo;
    Map<String, Object> params;

    public static UserRequestUtils getInstance(BaseMVPPresenter mPresenter) {
        utils = new UserRequestUtils(mPresenter);
        return utils;
    }

    public UserRequestUtils(BaseMVPPresenter mPresenter) {
        this.mPresenter = mPresenter;
        userInfo = AccountManger.getInstance().getUserInfo();
        params = new HashMap<>();
        params.put("id", userInfo.userID());
    }


    /**
     * 修改性别
     *
     * @param sex 1男 2女 0保密
     */
    public UserRequestUtils addSex(int sex) {
        params.put("sex", sex);
        return utils;
    }

    /**
     * 昵称
     *
     * @param nickname
     */
    public UserRequestUtils addNickname(String nickname) {
        params.put("nickName", nickname);
        return utils;
    }


    /**
     * 生日 格式1990-04-22
     *
     * @param birthday
     */
    public UserRequestUtils addBirthDay(String birthday) {
        params.put("birthday", birthday);
        return utils;
    }

    /**
     * 简介/签名
     *
     * @param userSign
     */
    public UserRequestUtils addSign(String userSign) {
        params.put("signature", userSign);
        return utils;
    }


    /**
     * 头像
     *
     * @param avatar
     */
    public UserRequestUtils addHeaderImage(String avatar) {
        params.put("avatar", avatar);
        return utils;
    }

    public void updateInfo(ResultListener listener) {
        mPresenter.addJsonPost2(BaseRequestApi.SAVE_USERINFO, params, new ICallback<String>() {
            @Override
            public void onSuccess(String response) {
                ToastUtils.showShort(mPresenter.context.getResources().getString(R.string.update_success));
                saveUserInfo();
                if (listener != null) listener.onSuccess();
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
                if (listener != null) listener.onError();
            }
        });
    }

    private void saveUserInfo() {
        EventBus.getDefault().post(new MessageEvent(REFRESH_MINE));
    }

    public void getUserInfo(String userID, ICallback<UserInfo> callback) {
        Map<String, Object> params = new HashMap<>();
        mPresenter.addGet2(BaseRequestApi.HOME_USERINFO, params, callback);
    }

    public void getUserInfo1(ICallback<String> callback) {
        Map<String, Object> params = new HashMap<>();
        mPresenter.addPost2(BaseRequestApi.URL_IS_TEEN, params, callback);
    }

    public interface ResultListener {

        void onSuccess();

        void onError();
    }
}
