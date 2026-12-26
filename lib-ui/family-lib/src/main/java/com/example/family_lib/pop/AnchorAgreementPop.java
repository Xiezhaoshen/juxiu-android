package com.example.family_lib.pop;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.webkit.WebView;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;

import com.benben.frame.base.WebViewActivity;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.ConfigByGroupBean;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.example.family_lib.R;
import com.example.family_lib.databinding.PopAnchorAgreementBinding;
import com.just.agentweb.AgentWeb;
import com.just.agentweb.DefaultWebClient;
import com.just.agentweb.WebViewClient;
import com.lxj.xpopup.core.BottomPopupView;

/**
 * 协议计时弹窗
 */
public class AnchorAgreementPop extends BottomPopupView {

    private com.example.family_lib.databinding.PopAnchorAgreementBinding mBinding;
    private AgentWeb mAgentWeb;
    private Handler mTimeHandler;
    private Runnable mTimeRunnable;
    private HandlerThread mTimeHandlerThread;
    private int mTime = 10;
    private OnSignListener listener;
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
    public AnchorAgreementPop(@NonNull Context context) {
        super(context);
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_anchor_agreement;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopAnchorAgreementBinding.bind(getPopupImplView());
        initWebView();
        getConfig("签约合规协议", "protocol", "signAgreement", false);
        mBinding.tvSign.setSelected(false);
        mBinding.tvSign.setEnabled(false);
        mBinding.tvSign.setText(String.format("我要签约(%ds)", mTime));
        mBinding.tvSign.setOnClickListener(v -> {
            if (listener != null) {
                boolean isCheck = mBinding.cbTreaty.isCheck();
                if (isCheck) {
                    listener.onSign();
                    dismiss();
                } else {
                    ToastUtils.showShort("请勾选阅读并同意");
                }
            }
        });
        mBinding.cbTreaty.setOnClickListener(v -> mBinding.cbTreaty.switchover());
        mBinding.tvRegistrationProtocol.setOnClickListener(v -> getConfig("签约合规协议", "protocol", "signAgreement", true));
    }

    private void initWebView() {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, -1);
        mAgentWeb = AgentWeb.with(getActivity())
                .setAgentWebParent(mBinding.fbWb, params)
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
    }

    private void getConfig(String name, String group, String key, boolean isToActivity) {
        ProRequest.get(getActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_GET_AGREEMENT))
                .addParam("configName", key)
                .addParam("configGroup", group)
                .build().getAsync(new ICallback<ConfigByGroupBean>() {
                    @Override
                    public void onSuccess(ConfigByGroupBean response) {
                        if (isToActivity) {
                            Intent intent = new Intent(getActivity(), WebViewActivity.class);
                            intent.putExtra("title", name);
                            intent.putExtra("url", response.getConfigValue() + "");
                            getActivity().startActivity(intent);
                        } else {
                            mAgentWeb.getUrlLoader().loadDataWithBaseURL(null, response.getConfigValue(), "text/html", "utf-8", null);
                            createTimeHandler();
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    private void createTimeHandler() {
        mTimeHandlerThread = new HandlerThread("time-count-thread-2");
        mTimeHandlerThread.start();
        mTimeHandler = new Handler(mTimeHandlerThread.getLooper());
        mTimeRunnable = () -> getActivity().runOnUiThread(() -> {
            mTime--;
            if (mTime == 0) {
                mBinding.tvSign.setText("我要签约");
                mBinding.tvSign.setSelected(true);
                mBinding.tvSign.setEnabled(true);
                stopDownTime();
            } else {
                mBinding.tvSign.setSelected(false);
                mBinding.tvSign.setEnabled(false);
                mBinding.tvSign.setText(String.format("我要签约(%ds)", mTime));
                mTimeHandler.postDelayed(mTimeRunnable, 1000);
            }
        });
        mTimeHandler.post(mTimeRunnable);
    }

    private void stopDownTime() {
        if (mTimeHandler != null) {
            mTimeHandler.removeCallbacks(mTimeRunnable);
            mTimeHandler = null;
            mTimeHandlerThread = null;
        }
    }

    public void setOnSignListener(OnSignListener listener) {
        this.listener = listener;
    }

    public interface OnSignListener {
        void onSign();
    }

    @Override
    public void onDestroy() {
        mAgentWeb.getWebLifeCycle().onDestroy();
        if (mTimeHandler != null) {
            mTimeHandler.removeCallbacks(mTimeRunnable);
            mTimeHandlerThread = null;
        }
        super.onDestroy();
    }
}
