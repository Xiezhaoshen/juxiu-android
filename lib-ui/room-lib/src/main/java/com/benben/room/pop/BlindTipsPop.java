package com.benben.room.pop;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;

import androidx.annotation.NonNull;

import com.benben.room.R;
import com.blankj.utilcode.util.ColorUtils;
import com.just.agentweb.AgentWeb;
import com.just.agentweb.DefaultWebClient;
import com.just.agentweb.WebViewClient;
import com.lxj.xpopup.core.CenterPopupView;

public class BlindTipsPop extends CenterPopupView {

    private final String url;
    private FrameLayout flContent;
    private AgentWeb mAgentWeb;
    private final String js = "javascript:(function() { " +
            "var imgs = document.getElementsByTagName('img'); " +
            "for (var i = 0; i < imgs.length; i++) { " +
            "    imgs[i].style.maxWidth = '100%'; " +
            "    imgs[i].style.height = 'auto'; " +
            "}" +
            "})()";

    public BlindTipsPop(@NonNull Context context, String url) {
        super(context);
        this.url = url;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_blind_tips;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        flContent = findViewById(R.id.fl_content);
        findViewById(R.id.iv_close).setOnClickListener(v -> dismiss());
        initWebView();
    }

    private void initWebView() {
        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(-1, -1);
        mAgentWeb = AgentWeb.with(getActivity())
                .setAgentWebParent(flContent, params)
                .useDefaultIndicator(ColorUtils.getColor(R.color.transparent))
                .setMainFrameErrorView(com.benben.frame.base.R.layout.agentweb_error_page, -1)
                .setSecurityType(AgentWeb.SecurityType.STRICT_CHECK)
                .setOpenOtherPageWays(DefaultWebClient.OpenOtherPageWays.ASK)
                .interceptUnkownUrl()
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
        mAgentWeb.getUrlLoader().loadDataWithBaseURL(null, url, "text/html", "utf-8", null);
    }

    @Override
    public void onDestroy() {
        mAgentWeb.getWebLifeCycle().onDestroy();
        super.onDestroy();
    }
}
