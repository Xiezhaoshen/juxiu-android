package com.benben.frame.base;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;


/**
 * Created by lenovo on 2017/3/7.
 */

public class BaseGoto {
    /**
     * 去到拨号界面
     *
     * @param mobile
     */
    public static void toDialMobile(Context context, String mobile) {
        if (TextUtils.isEmpty(mobile)) {
            return;
        }
        Intent intent = new Intent(Intent.ACTION_DIAL);
        Uri data = Uri.parse("tel:" + mobile);
        intent.setData(data);
        context.startActivity(intent);
    }



    public static void toWebView(Context context, String title, String webUrl) {
        Intent intent = new Intent(context, WebViewActivity.class);
        intent.putExtra("title", title);
        intent.putExtra("url", webUrl);
        intent.putExtra("title_bg", 0);
        intent.putExtra("back_res", 0);
        intent.putExtra("status_bar", false);
        context.startActivity(intent);
    }


}
