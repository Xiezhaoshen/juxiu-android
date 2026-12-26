package com.phyl.app.frame.ui.demo;

import android.util.Log;

import com.benben.Base.BasePresenter;
import com.benben.Base.BaseView;
import com.benben.network.noHttp.core.ICallback;

import java.util.HashMap;
import java.util.List;

/**
 * author : yzhg
 * 包名: com.benben.frame.ui.demo
 * 时间: 2023-03-30 11:48
 * 描述：
 */
public class DemoPresenter extends BasePresenter<DemoPresenter.DemoView> {

    public interface DemoView extends BaseView{

    }

    public void requestGet(){
        addGet("banner/json", new HashMap<>(), new ICallback<List<DemoBean>>() {
            @Override
            public void onSuccess(List<DemoBean> response) {
                Log.i(TAG, "onSuccess: "+response.size());
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

}
