package com.phyl.app.frame.ui.home.fragment;

import android.os.Bundle;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;

import com.phyl.app.R;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.ConfigByGroupBean;
import com.phyl.app.databinding.FragmentWebviewBinding;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.just.agentweb.AgentWeb;
import com.just.agentweb.DefaultWebClient;
import com.just.agentweb.WebViewClient;

public class RankTipsFragment extends BaseMVPFragment<FragmentWebviewBinding> {

    private AgentWeb mAgentWeb;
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
    public static RankTipsFragment newInstance(String type) {
        Bundle args = new Bundle();
        args.putString("type", type);
        RankTipsFragment fragment = new RankTipsFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_webview;
    }

    @Override
    protected void onInitView() {
        ViewGroup.LayoutParams params = new ViewGroup.LayoutParams(FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT);
        mAgentWeb = AgentWeb.with(this)
                .setAgentWebParent(mBinding.flContent, params)
                .useDefaultIndicator(ColorUtils.getColor(R.color.main_color))
                .setMainFrameErrorView(com.benben.frame.base.R.layout.agentweb_error_page, -1)
                .setSecurityType(AgentWeb.SecurityType.STRICT_CHECK)
                .setWebViewClient(new WebViewClient() {
                    @Override
                    public void onPageFinished(WebView view, String url) {
                        super.onPageFinished(view, url);
                        view.loadUrl(js);
                    }
                })
                .setOpenOtherPageWays(DefaultWebClient.OpenOtherPageWays.ASK)
                .interceptUnkownUrl()
                .createAgentWeb()
                .ready()
                .get();
        Bundle arguments = getArguments();
        if (arguments != null) {
            String type = arguments.getString("type");
            if (ObjectUtils.isNotEmpty(type)) {
                getConfig(type);
            }
        }
    }

    @Override
    protected void onEvent() {

    }

    public void setUrl(String url) {
        mAgentWeb.getUrlLoader().loadDataWithBaseURL(null, url, "text/html", "utf-8", null);
    }

    @Override
    public void onDestroy() {
        if (mAgentWeb != null) {
            mAgentWeb.getWebLifeCycle().onDestroy();
        }
        super.onDestroy();
    }

    public void getConfig(String name) {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_GET_AGREEMENT))
                .addParam("configName", name)
                .addParam("configGroup", "protocol")
                .build().getAsync(new ICallback<ConfigByGroupBean>() {
                    @Override
                    public void onSuccess(ConfigByGroupBean response) {
                        mAgentWeb.getUrlLoader().loadDataWithBaseURL(null, response.getConfigValue(), "text/html", "utf-8", null);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }

}
