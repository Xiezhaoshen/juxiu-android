package com.benben.dome.settings;

import android.view.Gravity;
import android.webkit.WebView;
import android.widget.LinearLayout;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.dome.settings.databinding.ActivityTeenModeBinding;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.ConfigByGroupBean;
import com.benben.frame.base.bean.UserInfo;
import com.benben.frame.base.commonRequest.AgreementUtils;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.base.pop.TeenModePassWordPop;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.just.agentweb.AgentWeb;
import com.just.agentweb.DefaultWebClient;
import com.just.agentweb.WebViewClient;

import java.util.HashMap;
import java.util.Map;

@Route(path = RoutePathCommon.ACTIVITY_TEEN_MODE)
public class TeenModeActivity extends BaseMVPActivity<ActivityTeenModeBinding> {
    private TeenModePassWordPop timePop;
    private String js = "javascript:(function() { " +
            "var imgs = document.getElementsByTagName('img'); " +
            "for (var i = 0; i < imgs.length; i++) { " +
            "    imgs[i].style.maxWidth = '100%'; " +
            "    imgs[i].style.height = 'auto'; " +
            "}" +
            "var body = document.getElementsByTagName('body')[0]; " +
            "if (body) { " +
            "    body.style.backgroundColor = '#0F0F11'; " +
            "} " +
            "    var texts = document.querySelectorAll('*'); " +
            "    for (var j = 0; j < texts.length; j++) { " +
            "        if (texts[j].childNodes.length === 1 && texts[j].childNodes[0].nodeType === 3) { " +
            "            texts[j].style.color = '#DBDBDB'; " +
            "        } " +
            "} " +
            "})()";
    private AgentWeb mAgentWeb;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_teen_mode;
    }

    @Override
    protected void onInitView() {
        int youngMode = AccountManger.getInstance().getUserInfo().getAdolescentModel();
        if (youngMode == 0) {
            mBinding.tvStatus.setText("开启青少年模式");
        } else {
            mBinding.tvStatus.setText("关闭青少年模式");
        }
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, -1);
        mAgentWeb = AgentWeb.with(this)
                .setAgentWebParent(mBinding.flContent, params)
                .useDefaultIndicator(ColorUtils.getColor(com.benben.frame.base.R.color.main_color))
                .setMainFrameErrorView(com.benben.frame.base.R.layout.agentweb_error_page, -1)
                .setSecurityType(AgentWeb.SecurityType.STRICT_CHECK)
                .setOpenOtherPageWays(DefaultWebClient.OpenOtherPageWays.ASK)//打开其他应用时，弹窗咨询用户是否前往其他应用
                .interceptUnkownUrl() //拦截找不到相关页面的Scheme
                .setWebViewClient(new WebViewClient() {
                    @Override
                    public void onPageFinished(WebView view, String url) {
                        super.onPageFinished(view, url);
                        view.loadUrl(js);
                    }
                })
                .createAgentWeb()
                .ready()
                .get();

        getConfig();
        getIsTeenager();
    }

    @Override
    protected void onEvent() {
        click(mBinding.tvStatus, o -> {
            int youngMode = AccountManger.getInstance().getUserInfo().getAdolescentModel();
            timePop = new TeenModePassWordPop(TeenModeActivity.this);
            timePop.setOnClickListener(new TeenModePassWordPop.OnClickListener() {
                @Override
                public void openPass(String password) {
                    openTeenMode(password, 1);
                }

                @Override
                public void closePass(String password) {
//                    verifyTeenPassword(password);
                    closeTeenMode(password, 0);
                }
            });

            timePop.setPopupGravity(Gravity.CENTER);
            timePop.setTeenModel(youngMode);
            timePop.showPopupWindow();
        });
        click(mBinding.linAgreement, o -> {
            AgreementUtils.getConfig(this, "青少年使用须知", 22);
        });
    }

    private void getConfig() {
        Map<String, Object> params = new HashMap<>();
        params.put("configName", "juvenileAgreement");
        params.put("configGroup", "protocol");
        mPresenter.addGet2(BaseRequestApi.URL_GET_AGREEMENT, params, new ICallback<ConfigByGroupBean>() {

            @Override
            public void onSuccess(ConfigByGroupBean response) {
                mAgentWeb.getUrlLoader().loadDataWithBaseURL(null, response.getConfigValue(), "text/html", "utf-8", null);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
            }
        });
    }

    private void getIsTeenager() {
        Map<String, Object> params = new HashMap<>();
        mPresenter.addPost2(BaseRequestApi.URL_IS_TEEN, params, new ICallback<String>() {

            @Override
            public void onSuccess(String response) {
                if (ObjectUtils.isEmpty(response)) {
                    response = "0";
                }
                if ("0".equals(response)) {
                    mBinding.tvStatus.setText("开启青少年模式");
                } else {
                    mBinding.tvStatus.setText("关闭青少年模式");
                }
                AccountManger.getInstance().getUserInfo().setAdolescentModel(Integer.parseInt(response));
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
//                timePop.cleanTextResult();
            }
        });
    }

    private void verifyTeenPassword(String password) {
        Map<String, Object> params = new HashMap<>();
        params.put("password", password);
        mPresenter.addPost2(BaseRequestApi.URL_CHECKED_TEEN_MODE, params, new ICallback<String>() {

            @Override
            public void onSuccess(String response) {
                showToast("操作成功");
                closeTeenMode(password, 0);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
                timePop.cleanTextResult();
            }
        });
    }

    private void openTeenMode(String password, int isTeenager) {
        Map<String, Object> params = new HashMap<>();
        params.put("password", password);
//        params.put("isTeenager", isTeenager);
        mPresenter.addPost2(BaseRequestApi.URL_IS_TEEN_CODE, params, new ICallback<String>() {

            @Override
            public void onSuccess(String response) {
                UserInfo userInfo = AccountManger.getInstance().getUserInfo();
                userInfo.setAdolescentModel(AccountManger.getInstance().getUserInfo().getAdolescentModel() == 0 ? 1 : 0);
                AccountManger.getInstance().setUserInfo(userInfo);
                showToast("操作成功");
                finish();
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });

    }

    private void closeTeenMode(String password, int isTeenager) {
        Map<String, Object> params = new HashMap<>();
        params.put("password", password);
        mPresenter.addPost2(BaseRequestApi.URL_CLOSE_TEEN_MODE, params, new ICallback<String>() {

            @Override
            public void onSuccess(String response) {
                UserInfo userInfo = AccountManger.getInstance().getUserInfo();
                userInfo.setAdolescentModel(0);
                AccountManger.getInstance().setUserInfo(userInfo);
                showToast("操作成功");
                finish();
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    @Override
    protected void onDestroy() {
        if (mAgentWeb != null) {
            mAgentWeb.destroy();
        }
        super.onDestroy();
    }
}