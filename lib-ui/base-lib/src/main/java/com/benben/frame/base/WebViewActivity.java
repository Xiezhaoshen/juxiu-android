package com.benben.frame.base;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;

import com.benben.frame.base.databinding.WebViewUiBinding;
import com.benben.mvp.BaseMVPActivity;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SPUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.just.agentweb.AgentWeb;
import com.just.agentweb.DefaultWebClient;
import com.just.agentweb.WebChromeClient;
import com.just.agentweb.WebViewClient;
import com.just.agentweb.filechooser.FileChooser;

/**
 * Created by gaoy on 2017/1/21.
 * webview
 */

public class WebViewActivity extends BaseMVPActivity<WebViewUiBinding> {
    protected AgentWeb mAgentWeb;
    private String webUrl;
    private String webTitle;
    private FileChooser mFileChooser;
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


    @Override
    protected int onLayoutId() {
        return R.layout.web_view_ui;
    }

    @Override
    protected void onInitView() {
        Intent intent = getIntent();
        if (intent != null) {
            webUrl = intent.getStringExtra("url");
            if (ObjectUtils.isEmpty(webUrl)) {
                webUrl = SPUtils.getInstance().getString("agreement", "");
            }
            webTitle = intent.getStringExtra("title");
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
                .setWebViewClient(new WebViewClient() {
                    @Override
                    public void onPageFinished(WebView view, String url) {
                        super.onPageFinished(view, url);
                        view.loadUrl(js);
                    }

                    @Override
                    public void onPageStarted(WebView view, String url, android.graphics.Bitmap favicon) {
                        super.onPageStarted(view, url, favicon);
                        // 之前这里强制 LAYER_TYPE_SOFTWARE（软件渲染），
                        // 规则页那种几千像素高的长图在软件渲染下每一帧都要 CPU 重绘，
                        // 滑动必然掉帧。改为硬件加速后滚动明显顺滑。
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.HONEYCOMB) {
                            view.setLayerType(WebView.LAYER_TYPE_HARDWARE, null);
                        }
                    }
                })
                .setWebChromeClient(new WebChromeClient() {
                    @Override
                    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, FileChooserParams fileChooserParams) {
                        mFileChooser = FileChooser.newBuilder(WebViewActivity.this, webView)
                                .setUriValueCallbacks(valueCallback)
                                .setFileChooserParams(fileChooserParams)
                                .build();
                        mFileChooser.openFileChooser();
                        return true;
                    }

                    @Override
                    public void onPermissionRequest(PermissionRequest permissionRequest) {
                        super.onPermissionRequest(permissionRequest);
                        runOnUiThread(() -> permissionRequest.grant(permissionRequest.getResources()));
                    }
                })
                .createAgentWeb()
                .ready()
                .get();

        // WebView 自身也设为深空黑，避免网页加载前刷出一块白
        try {
            WebView webView = mAgentWeb.getWebCreator().getWebView();
            if (webView != null) {
                webView.setBackgroundColor(ColorUtils.getColor(R.color.space_bg));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        if (!TextUtils.isEmpty(webUrl) && webUrl.startsWith("http")) {//加载网页
            mAgentWeb.getUrlLoader().loadUrl(webUrl);
        } else if (!TextUtils.isEmpty(webUrl)) {//加载富文本
            // 富文本没有自带背景，包一层深色 <body> 避免白底闪烁
            String html = "<html><head><meta name=\"viewport\" content=\"width=device-width,initial-scale=1\">"
                    + "<style>body{margin:0;padding:12px;background:#050B08;color:#F1FAF5;"
                    + "font-size:15px;line-height:1.75;}img{max-width:100%;height:auto;}"
                    + "a{color:#5EE7AE;}</style></head><body>"
                    + webUrl
                    + "</body></html>";
            mAgentWeb.getUrlLoader().loadDataWithBaseURL(null, html, "text/html", "utf-8", null);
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
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (mFileChooser != null) {
            mFileChooser.onIntentResult(requestCode, resultCode, data);
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        // WebRTC 权限通过后刷新页面（FileChooser 内部自行处理权限，无需额外逻辑）
        if (requestCode == 1001) {
            boolean allGranted = true;
            for (int result : grantResults) {
                if (result != android.content.pm.PackageManager.PERMISSION_GRANTED) {
                    allGranted = false;
                    break;
                }
            }
            if (allGranted) {
                mAgentWeb.getUrlLoader().reload();
            } else {
                ToastUtils.showShort("权限申请失败");
            }
        }
    }
}
