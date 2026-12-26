package com.phyl.app.frame.ui.demo;

import com.phyl.app.R;
import com.phyl.app.databinding.ActivityDemoLayoutBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;

import java.util.HashMap;

/**
 * 编辑 : yzhg
 * 时间 ：21:43-02-03 21:43
 * 包名 : com.benben.frame.ui.demo
 * 描述 : 一句话描述
 */
public class Demo2Activity extends BaseMVPActivity<ActivityDemoLayoutBinding> {

    @Override
    protected int onLayoutId() {
        return R.layout.activity_demo_layout;
    }

    @Override
    protected void onInitView() {
        mPresenter.addGet2("", new HashMap<>(), listener);
    }


    private ICallback<DemoBean> listener = new ICallback<DemoBean>() {
        @Override
        public void onSuccess(DemoBean response) {

        }

        @Override
        public void onFail(String errorCode, String errorMsg) {

        }
    };


    @Override
    protected void onEvent() {

    }
}
