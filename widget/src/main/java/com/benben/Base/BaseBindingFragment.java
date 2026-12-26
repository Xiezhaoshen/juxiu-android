package com.benben.Base;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;

import com.alibaba.android.arouter.launcher.ARouter;

import com.jakewharton.rxbinding4.view.RxView;

import org.greenrobot.eventbus.EventBus;

import java.util.concurrent.TimeUnit;

import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.functions.Consumer;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2022/8/22
 * Time: 15:16
 * 项目名称：base-demo
 * 类名称：BaseBindingFragment
 */
public abstract class BaseBindingFragment< P extends BasePresenter, B extends ViewDataBinding> extends Fragment implements BaseView{
    protected P mPresenter;
    protected B mBinding;
    protected Context mContext;
    /**
     * 当前界面是否可见
     */
    protected boolean isVisibleToUser;
    /**
     * 是否初始化过布局
     */
    protected boolean             isViewInitiated;
    protected FragmentActivity    mActivity;
    public    CompositeDisposable mCompositeDisposable;

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        mContext = getActivity();
        mActivity = getActivity();
        isViewInitiated = true;
        //加载数据
        prepareFetchData();
    }
    public boolean isEventBus(){
        return false;
    }


    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        prepareFetchData();
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
    }
    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        if (mPresenter == null) {
            mPresenter = setPresenter();
        }

        if (mPresenter!=null) {
            getLifecycle().removeObserver(mPresenter);
            getLifecycle().addObserver(mPresenter);
            mPresenter.setContext((AppCompatActivity) getContext());
            mPresenter.setBaseView(this);
        }
        if (mBinding == null) {
            mBinding = DataBindingUtil.inflate(inflater, onLayoutId(), container, false);

        }
        if (openEventBus() && !EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        return mBinding.getRoot();
    }

    protected abstract int onLayoutId();

    protected abstract void onInitView();

    protected abstract void onEvent();

    @NonNull
    protected abstract P setPresenter();


    public void prepareFetchData() {
        if (getUserVisibleHint() && isViewInitiated && (!isDataInitiated)) {
            OnReadyToEnd();
            isDataInitiated = true;//不再重复加载
        }
    }

    /**
     * 是否加载过数据
     */
    protected boolean isDataInitiated;


    private void OnReadyToEnd() {
        onInitView();
        onEvent();
    }



    public boolean openEventBus() {
        return isEventBus();
    }


    @Override
    public void release() {
        clearDisposable();
        if (mBinding != null) {
            mBinding.unbind();
            mBinding = null;
        }
        if (mPresenter != null) {
            mPresenter = null;
        }
        if (mContext != null) {
            mContext = null;
        }
        if(isEventBus()) EventBus.getDefault().unregister(this);
    }

    /**
     * 添加订阅
     */
    public void addDisposable(Disposable mDisposable) {
        if (mCompositeDisposable == null) {
            mCompositeDisposable = new CompositeDisposable();
        }
        mCompositeDisposable.add(mDisposable);
    }

    /**
     * 取消所有订阅
     */
    public void clearDisposable() {
        if (mCompositeDisposable != null) {
            mCompositeDisposable.clear();
            mCompositeDisposable = null;
        }
    }


    public void click(View view, Consumer<Object> consumer) {
        addDisposable(RxView.clicks(view).throttleFirst(800, TimeUnit.MILLISECONDS).subscribe(consumer));
    }
    public void click(View view, Consumer<Object> consumer,boolean isJudgmentLogin) {
        addDisposable(RxView.clicks(view).throttleFirst(800, TimeUnit.MILLISECONDS).subscribe(consumer));
    }
    @Override
    public void onDestroy() {
        super.onDestroy();
        if (openEventBus() && EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    /**
     * 路由跳转
     * @param path
     */
    public void routeActivity(String path){
        ARouter.getInstance().build(path)
                .navigation();
    }

    /**
     * 路由跳转带参数
     * @param path
     * @param bundle
     */
    public void routeActivity(String path,Bundle bundle){
        ARouter.getInstance().build(path)
                .with(bundle)
                .navigation();
    }

    /**
     * 通过类名启动Activity
     *
     * @param pClass
     */
    protected void openActivity(Class<?> pClass) {
        if (!getActivity().isFinishing()) {
            openActivity(pClass, null);
        }
    }

    /**
     * 通过类名启动Activity，并且含有Bundle数据
     *
     * @param pClass
     * @param pBundle
     */
    protected void openActivity(Class<?> pClass, Bundle pBundle) {
        if (!getActivity().isFinishing()) {
            Intent intent = new Intent(getActivity(), pClass);
            intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            if (pBundle != null) {
                intent.putExtras(pBundle);
            }
            startActivity(intent);
        }
    }

    /**
     * 通过类名启动Activity
     *
     * @param pClass
     */
    protected void openActivityForResult(Class<?> pClass, int req) {
        if (!getActivity().isFinishing()) {
            openActivityForResult(pClass, null, req);
        }
    }

    /**
     * 通过类名启动Activity，并且含有Bundle数据
     *
     * @param pClass
     * @param pBundle
     */
    protected void openActivityForResult(Class<?> pClass, Bundle pBundle, int req) {
        if (!getActivity().isFinishing()) {
            Intent intent = new Intent(getActivity(), pClass);
            intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            if (pBundle != null) {
                intent.putExtras(pBundle);
            }
            startActivityForResult(intent, req);
        }
    }

    /**
     * 通过Action启动Activity
     *
     * @param pAction
     */
    protected void openActivity(String pAction) {
        if (!getActivity().isFinishing()) {
            openActivity(pAction, null);
        }
    }

    /**
     * 通过Action启动Activity，并且含有Bundle数据
     *
     * @param pAction
     * @param pBundle
     */
    protected void openActivity(String pAction, Bundle pBundle) {
        if (!getActivity().isFinishing()) {
            Intent intent = new Intent(pAction);
            intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            if (pBundle != null) {
                intent.putExtras(pBundle);
            }
            startActivity(intent);
        }
    }
}
