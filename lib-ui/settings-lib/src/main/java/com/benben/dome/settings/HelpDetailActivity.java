package com.benben.dome.settings;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.widget.LinearLayout;

import androidx.core.content.ContextCompat;

import com.benben.dome.settings.databinding.ActivityHelpDetailBinding;
import com.benben.mvp.BaseMVPActivity;
import com.blankj.utilcode.util.ColorUtils;
import com.just.agentweb.AgentWeb;
import com.just.agentweb.DefaultWebClient;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/3/25
 * Time: 09:00
 * 项目名称：base-demo
 * 类名称：HelpDetailActivity
 */
public class HelpDetailActivity extends BaseMVPActivity< ActivityHelpDetailBinding> {
    private AgentWeb mAgentWeb;
    String ID;
    String title;
    private String content;

    public static void  toIntent(Context context, String ID,String title,String content){
                Intent intent = new Intent(context,HelpDetailActivity.class);
                intent.putExtra("ID",ID);
                intent.putExtra("title",title);
                intent.putExtra("content",content);
                context.startActivity(intent);
            }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_help_detail;
    }

    @Override
    protected void onInitView() {
        setCenterTitle(getResources().getString(R.string.question_detail));
        ID = getIntent().getStringExtra("ID");
        title = getIntent().getStringExtra("title");
        content = getIntent().getStringExtra("content");
        mBinding.title.setText(title);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, -1);
        mAgentWeb = AgentWeb.with(this)
                .setAgentWebParent(mBinding.webView, params)
                .useDefaultIndicator(ColorUtils.getColor(R.color.main_color))
                .setMainFrameErrorView(com.benben.basecommon.R.layout.agentweb_error_page, -1)
                .setSecurityType(AgentWeb.SecurityType.STRICT_CHECK)
                .setOpenOtherPageWays(DefaultWebClient.OpenOtherPageWays.ASK)//打开其他应用时，弹窗咨询用户是否前往其他应用
                .interceptUnkownUrl() //拦截找不到相关页面的Scheme
                .createAgentWeb()
                .ready()
                .get();
        mAgentWeb.getWebCreator().getWebView().setBackgroundColor(ContextCompat.getColor(this,R.color.color_f8));
        showContent(content);
    }

    public void showContent(String webUrl){
        if (!TextUtils.isEmpty(webUrl) && webUrl.startsWith("http")) {//加载网页
            mAgentWeb.getUrlLoader().loadUrl(webUrl);
        } else if (!TextUtils.isEmpty(webUrl)) {//加载富文本
            mAgentWeb.getUrlLoader().loadDataWithBaseURL(null, setWebVIewImage(webUrl), "text/html", "utf-8", null);
        }
    }
    @Override
    protected void onEvent() {
        click(mBinding.llFeedback,o -> openActivity(FeedBackActivity.class));
    }
    // 适配image和table标签
    public static String setWebVIewImage(String star) {
        String head = "<head>"
                + "<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0, user-scalable=no\"> "
                + "<style>img{max-width: 100%; width:auto; height:auto;}</style>"
                + "<style>table{max-width: 100%; width:auto; height:auto;}</style>"
                + "</head>";
        return "<html>" + head + "<body>" + star + "</body></html>";

    }
}
