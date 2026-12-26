package com.benben.dialog;

import android.content.Context;
import android.webkit.WebView;
import android.widget.FrameLayout;

import androidx.annotation.NonNull;

import com.benben.widget.R;
import com.benben.widget.databinding.DialogTipsBinding;
import com.blankj.utilcode.util.ColorUtils;
import com.just.agentweb.AgentWeb;
import com.just.agentweb.DefaultWebClient;
import com.just.agentweb.WebViewClient;
import com.lxj.xpopup.core.CenterPopupView;

/**
 * 说明弹窗
 */
public class TipsDialog extends CenterPopupView {

    private final String equitDes;
    private final String title;
    private DialogTipsBinding mBinding;
    private AgentWeb mAgentWeb;
    private String js = "javascript:(function() { " +
            "var imgs = document.getElementsByTagName('img'); " +
            "for (var i = 0; i < imgs.length; i++) { " +
            "    imgs[i].style.maxWidth = '100%'; " +
            "    imgs[i].style.height = 'auto'; " +
            "}" +
            "})()";

    public TipsDialog(@NonNull Context context, String equitDes, String title) {
        super(context);
        this.equitDes = equitDes;
        this.title = title;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.dialog_tips;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = DialogTipsBinding.bind(getPopupImplView());
        mBinding.ivClose.setOnClickListener(v -> dismiss());

        mBinding.tvTitle.setText(title);
        initWebView();
        mAgentWeb.getUrlLoader().loadDataWithBaseURL(null, equitDes, "text/html", "utf-8", null);
    }

    private void initWebView() {
        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(-1, -1);
        mAgentWeb = AgentWeb.with(getActivity())
                .setAgentWebParent(mBinding.flContent, params)
                .useDefaultIndicator(ColorUtils.getColor(R.color.main_color))
                .setMainFrameErrorView(R.layout.agentweb_error_page, -1)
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
    public void onDestroy() {
        mAgentWeb.getWebLifeCycle().onDestroy();
        super.onDestroy();
    }
}
