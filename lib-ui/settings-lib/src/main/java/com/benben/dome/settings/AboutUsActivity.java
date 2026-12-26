package com.benben.dome.settings;

import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.dome.settings.bean.AboutUsBean;
import com.benben.dome.settings.databinding.ActivityAboutUsBinding;
import com.benben.frame.base.RoutePathCommon;
import com.benben.mvp.BaseMVPActivity;
import com.blankj.utilcode.util.TimeUtils;

import java.text.SimpleDateFormat;


/**
 * @Author : Ben
 * @Time : On 2021/6/16 15:08
 * @Description : 关于我们
 */
@Route(path = RoutePathCommon.ACTIVITY_ABOUT_US)
public class AboutUsActivity extends BaseMVPActivity<ActivityAboutUsBinding> {


    @Override
    protected int onLayoutId() {
        return R.layout.activity_about_us;
    }

    @Override
    protected void onInitView() {
        try {
            mBinding.tvShowEdition.setText(getResources().getString(R.string.now_version) + getVersionName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        String appName = getString(R.string.app_name);
        mBinding.tvAppName.setText(getString(R.string.about_us_app_name, appName));
        mBinding.tvContent.setText(getString(
                R.string.about_us_copyright,
                TimeUtils.getNowString(new SimpleDateFormat("yyyy")),
                appName
        ));
    }

    @Override
    protected void onEvent() {
        mBinding.copyTv.setOnClickListener(v -> openBeianLink());
        mBinding.goToLinkTv.setOnClickListener(v -> openBeianLink());
    }

    private void openBeianLink() {
        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setData(Uri.parse(getString(R.string.about_us_beian_url)));
        startActivity(intent);
    }


    /**
     * @return
     * @throws Exception
     */
    private String getVersionName() throws Exception {
        // 获取packagemanager的实例
        PackageManager packageManager = getPackageManager();
        // getPackageName()是你当前类的包名，0代表是获取版本信息
        PackageInfo packInfo = packageManager.getPackageInfo(getPackageName(), 0);
        String version = packInfo.versionName;
        return version;
    }


    public void setData(AboutUsBean response) {
        if (response.data != null) {
            ImageLoader.displayRound(AboutUsActivity.this, mBinding.ivLogo, response.data.getLogo(), 12);
            mBinding.tvContent.setText(response.data.getContent());
        }
    }
}
