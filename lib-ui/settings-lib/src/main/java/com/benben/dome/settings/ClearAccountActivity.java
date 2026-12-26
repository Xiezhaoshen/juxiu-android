package com.benben.dome.settings;

import android.webkit.WebView;
import android.widget.FrameLayout;

import com.benben.dome.settings.databinding.ActivityClearAccountBinding;
import com.benben.frame.base.commonRequest.AgreementUtils;
import com.benben.mvp.BaseMVPActivity;
import com.blankj.utilcode.util.ColorUtils;
import com.just.agentweb.AgentWeb;
import com.just.agentweb.DefaultWebClient;
import com.just.agentweb.WebViewClient;

/**
 * @Author : Ben
 * @Time : On 2021/9/6 14:37
 * @Description :注销
 */
public class ClearAccountActivity extends BaseMVPActivity<ActivityClearAccountBinding> {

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
        return R.layout.activity_clear_account;
    }

    @Override
    protected void onInitView() {
        initWebView();
        new AgreementUtils().getConfig(49, response -> mAgentWeb.getUrlLoader().loadDataWithBaseURL(null, response, "text/html", "utf-8", null));
    }

    @Override
    protected void onEvent() {
        click(mBinding.tvStartWriteClear, o -> {
            openActivity(ClearAccountReasonActivity.class);
        });
    }

    private void initWebView() {
        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(-1, -1);
        mAgentWeb = AgentWeb.with(this)
                .setAgentWebParent(mBinding.flContent, params)
                .useDefaultIndicator(ColorUtils.getColor(R.color.main_color))
                .setMainFrameErrorView(com.benben.frame.base.R.layout.agentweb_error_page, -1)
                .setSecurityType(AgentWeb.SecurityType.STRICT_CHECK)
                .setOpenOtherPageWays(DefaultWebClient.OpenOtherPageWays.ASK)
                .setWebViewClient(new WebViewClient() {
                    @Override
                    public void onPageFinished(WebView view, String url) {
                        super.onPageFinished(view, url);
                        view.loadUrl(js);
                    }
                })
                .interceptUnkownUrl()
                .createAgentWeb()
                .ready()
                .get();
    }

    @Override
    protected void onDestroy() {
        mAgentWeb.getWebLifeCycle().onDestroy();
        super.onDestroy();
    }
}
