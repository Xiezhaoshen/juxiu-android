package com.benben.frame.base;

import android.content.Intent;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

import com.benben.frame.base.bean.ConfigValueBean;
import com.benben.frame.base.databinding.WebViewUiBinding;
import com.benben.frame.base.presenter.ConfigValuePresenter;
import com.benben.mvp.BaseMVPActivity;
import com.blankj.utilcode.util.ColorUtils;
import com.just.agentweb.AgentWeb;
import com.just.agentweb.DefaultWebClient;


/**
 * Created by gaoy on 2017/1/21.
 * webview
 */

public class WebViewConfigActivity extends BaseMVPActivity< WebViewUiBinding> implements ConfigValuePresenter.ConfigValueView {
    protected AgentWeb mAgentWeb;
    private String webUrl;
    private String webTitle;
    private int type;


    @Override
    protected int onLayoutId() {
        return R.layout.web_view_ui;
    }

    @Override
    protected void onInitView() {
        Intent intent = getIntent();
        if (intent != null) {
            type = intent.getIntExtra("type",-1);
        }

        setCenterTitle(webTitle);
        FrameLayout fbWb = findViewById(R.id.fb_wb);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, -1);
        mAgentWeb = AgentWeb.with(this)
                .setAgentWebParent(fbWb, params)
                .useDefaultIndicator(ColorUtils.getColor(R.color.main_color))
                .setMainFrameErrorView(R.layout.agentweb_error_page, -1)
                .setSecurityType(AgentWeb.SecurityType.STRICT_CHECK)
                .setOpenOtherPageWays(DefaultWebClient.OpenOtherPageWays.ASK)//打开其他应用时，弹窗咨询用户是否前往其他应用
                .interceptUnkownUrl() //拦截找不到相关页面的Scheme
                .createAgentWeb()
                .ready()
                .get();

        ConfigValuePresenter configValuePresenter = new ConfigValuePresenter(this, this);
        switch (type){
            case 1:  //开播规则协议
                setCenterTitle("开播规则协议");
                configValuePresenter.getConfigValueRequest("directSeeding","broadcastingRules");
                break;
        }
    }

    @Override
    protected void onEvent() {

    }

    @Override
    protected boolean isUseEventBus() {
        return false;
    }



    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (mAgentWeb.handleKeyEvent(keyCode, event)) {
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }


    @Override
    protected void onPause() {
        mAgentWeb.getWebLifeCycle().onPause();
        super.onPause();

    }


    @Override
    protected void onResume() {
        mAgentWeb.getWebLifeCycle().onResume();
        super.onResume();
    }


    @Override
    protected void onDestroy() {
        mAgentWeb.getWebLifeCycle().onDestroy();
        super.onDestroy();
    }

    @Override
    public void getConfigValue(ConfigValueBean configValueBean) {
        webUrl = configValueBean.getConfigValue();
        if (!TextUtils.isEmpty(webUrl) && webUrl.startsWith("http")) {//加载网页
            mAgentWeb.getUrlLoader().loadUrl(webUrl);
        } else if (!TextUtils.isEmpty(webUrl)) {//加载富文本
            mAgentWeb.getUrlLoader().loadDataWithBaseURL(null, webUrl, "text/html", "utf-8", null);
        }
    }
}
