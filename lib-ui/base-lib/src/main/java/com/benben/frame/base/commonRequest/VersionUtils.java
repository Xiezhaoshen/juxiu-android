package com.benben.frame.base.commonRequest;

import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.VersionInfoBean;
import com.benben.frame.base.pop.VersionUpdatePop;
import com.benben.mvp.presenter.BaseMVPPresenter;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.XPopup;

import java.util.HashMap;
import java.util.Map;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2024/3/12
 * Time: 14:19
 * 项目名称：基础框架
 * 类名称：版本更新相关请求
 */
public class VersionUtils {
    public static void getVersion(BaseMVPPresenter mPresenter) {
        Map<String, Object> params = new HashMap<>();
        params.put("type", 1);
        mPresenter.addPost2(BaseRequestApi.URL_VERSION, params, new ICallback<VersionInfoBean>() {
            @Override
            public void onSuccess(VersionInfoBean response) {
                if (response.isUpdateVersion()) {
                    VersionUpdatePop versionUpdatePop = new VersionUpdatePop(mPresenter.context, response.getUrl(), "1".equals(response.getMusted()), response.getContent());
                    new XPopup.Builder(mPresenter.context).enableDrag(false)
                            .dismissOnTouchOutside(!"1".equals(response.getMusted()))
                            .dismissOnBackPressed(!"1".equals(response.getMusted())).asCustom(versionUpdatePop)
                            .show();
//                    AppDialogUtils.showVersion(mPresenter.context,response.getMusted().equals("1"), response
//                            .getUrl(), response.getContent());
                } else {
                    ToastUtils.showShort("已是最新版本~");
                }

            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    public static void getVersion(BaseMVPPresenter mPresenter, boolean isHome) {
        Map<String, Object> params = new HashMap<>();
        params.put("type", 1);
        mPresenter.addPost2(BaseRequestApi.URL_VERSION, params, new ICallback<VersionInfoBean>(false,false) {
            @Override
            public void onSuccess(VersionInfoBean response) {
                if (response.isUpdateVersion()) {
                    VersionUpdatePop versionUpdatePop = new VersionUpdatePop(mPresenter.context, response.getUrl(), "1".equals(response.getMusted()), response.getContent());
                    new XPopup.Builder(mPresenter.context).enableDrag(false)
                            .dismissOnTouchOutside(!"1".equals(response.getMusted()))
                            .dismissOnBackPressed(!"1".equals(response.getMusted())).asCustom(versionUpdatePop)
                            .show();
                } else {
                    if (!isHome) {
                        ToastUtils.showShort("已是最新版本~");
                    }

                }

            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }
}
