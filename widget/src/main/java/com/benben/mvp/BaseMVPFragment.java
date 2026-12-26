package com.benben.mvp;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;

import com.alibaba.android.arouter.launcher.ARouter;
import com.benben.Base.BaseBindingFragment;
import com.benben.adapter.ListBean;
import com.benben.dialog.CommonDialog;
import com.benben.mvp.presenter.BaseMVPPresenter;
import com.benben.network.noHttp.core.ICallback;
import com.benben.utils.AppDialogUtils;

import java.util.HashMap;
import java.util.Map;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2024/2/24
 * Time: 17:47
 * 项目名称：基础框架
 * 类名称：BaseMVPFragement
 */
public abstract class BaseMVPFragment<B extends ViewDataBinding> extends BaseBindingFragment<BaseMVPPresenter,B> {
    @NonNull
    @Override
    public BaseMVPPresenter setPresenter() {
        return new BaseMVPPresenter();
    }



    //审核状态：1审核中 2通过 3拒绝
    public void showAuthentication(int auditStatus) {
        switch (auditStatus){
            case -1:
            case 0:
                AppDialogUtils.showTwoBTDialog("提示",
                        "您当前没有进行实名认证，暂不能使用该功能，是否去认证", "取消",
                        "确定",
                        new CommonDialog.OnClickListener() {
                            @Override
                            public void leftOnClick() {

                            }

                            @Override
                            public void rightOnClick() {
                                ARouter.getInstance().build("/user/CertificationActivity")
                                        .navigation();
                            }
                        });
                break;
            case 1:
                AppDialogUtils.showTwoBTDialog("提示",
                        "您当前实名认证正在审核中，暂不能使用该功能", "取消",
                        "确定",
                        new CommonDialog.OnClickListener() {
                            @Override
                            public void leftOnClick() {

                            }

                            @Override
                            public void rightOnClick() {
                                routeActivity("/user/CertificationResultActivity");
                            }
                        });
                break;
            case 3:
                AppDialogUtils.showTwoBTDialog("提示",
                        "您当前的实名认证审核失败，暂不能使用该功能，是否去查看", "取消",
                        "确定",
                        new CommonDialog.OnClickListener() {
                            @Override
                            public void leftOnClick() {

                            }

                            @Override
                            public void rightOnClick() {
                                Bundle bundle = new Bundle();
                                bundle.putString("reason","");
                                routeActivity("/user/CertificationResultActivity",bundle);
                            }
                        });
                break;
        }
    }
}
