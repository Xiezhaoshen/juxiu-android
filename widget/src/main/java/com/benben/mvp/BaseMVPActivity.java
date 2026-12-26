package com.benben.mvp;

import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;

import com.benben.Base.BaseBindingActivity;
import com.benben.mvp.presenter.BaseMVPPresenter;

/**
 * 编辑 : yzhg
 * 时间 ：21:32-02-03 21:32
 * 包名 : com.benben.mvp.presenter
 * 描述 : 一句话描述
 */
public abstract class BaseMVPActivity<B extends ViewDataBinding> extends BaseBindingActivity<BaseMVPPresenter,B> {
    @NonNull
    @Override
    public BaseMVPPresenter setPresenter() {
        return new BaseMVPPresenter();
    }

}
