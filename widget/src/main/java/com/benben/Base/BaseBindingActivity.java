package com.benben.Base;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.WindowManager;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

import com.alibaba.android.arouter.launcher.ARouter;
import com.benben.network.noHttp.CallServer;
import com.benben.utils.LanguageUtils;
import com.benben.widget.R;
import com.blankj.utilcode.util.ToastUtils;
import com.gyf.immersionbar.ImmersionBar;
import com.jakewharton.rxbinding4.view.RxView;
import com.jakewharton.rxbinding4.widget.RxCompoundButton;
import com.jakewharton.rxbinding4.widget.RxTextView;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

import java.util.concurrent.TimeUnit;

import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.functions.Consumer;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2022/8/20
 * Time: 17:39
 * 项目名称：base-demo
 * 类名称：BaseBindingActivity
 */
public abstract class BaseBindingActivity<P extends BasePresenter, B extends ViewDataBinding> extends AppCompatActivity implements BaseView {
    private final String TAG = getClass().getSimpleName();
    protected P mPresenter;
    protected B mBinding;
    protected Bundle bundle;
    public CompositeDisposable mCompositeDisposable;
    public ImageView titleBarRight;
    public ImageView lefBack;
    public TextView titleBarRightTV;
    public TextView centerTitle;
    public EditText edSearch;
    public RelativeLayout back;
    public LinearLayout barBack;
    public ImageView ivRight;
    private RelativeLayout rl_GGLayout;
    protected     AppCompatActivity   mActivity;
    @SuppressLint("WrongViewCast")
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.i("task", "TaskId：" + getTaskId());
        //ARouter注入
        ARouter.getInstance().inject(this);
        beforeSetContentView();
        mActivity = this;
        bundle = savedInstanceState;
        mPresenter = setPresenter();
        if (mPresenter != null) {
            mPresenter.setContext(this);
            getLifecycle().addObserver(mPresenter);
            mPresenter.setBaseView(this);
        }
        mBinding = DataBindingUtil.setContentView(this, onLayoutId());
        LinearLayout titleBar = findViewById(R.id.ll_title_bar);
        initImmersionBar(mBinding.getRoot());
        if (titleBar != null) {
            showBarView();
        }
        onInitView();
        onEvent();
        if (isUseEventBus()) {
            EventBus.getDefault().register(this);
        }
    }

    /**
     * 设置状态栏颜色
     */
    protected int setStatusBarColor() {
        return R.color.color_FFFFFF;
    }

    /**
     * 设置状态栏  透明充满屏幕。默认充满屏幕
     */
    protected Boolean isBarStatusFull() {
        return true;
    }

    protected boolean isDarkFont() {
        return false;
    }

    protected void initImmersionBar(View contentView) {
        if (setStatusBarColor() == 0 || isBarStatusFull()) {
            ImmersionBar.with(this)
                    .transparentStatusBar()  //设置透明的状态栏
                    .statusBarDarkFont(isDarkFont()) //状态栏字体是深色，不写默认为亮色
                    .init();
        } else {
            ImmersionBar.with(this)
                    .statusBarColor(setStatusBarColor())
                    .statusBarDarkFont(isDarkFont()) //状态栏字体是深色，不写默认为亮色
                    .titleBarMarginTop(contentView) //解决状态栏和布局重叠问题，任选其一
                    .init(); //必须调用方可应用以上所配置的参数
        }
    }


    /**
     * 标题头处理
     */
    private void showBarView() {
        lefBack = findViewById(R.id.img_back);
        back = findViewById(R.id.rl_back);
        titleBarRight = findViewById(R.id.iv_right);
        titleBarRightTV = findViewById(R.id.right_title);
        centerTitle = findViewById(R.id.center_title);
        edSearch = findViewById(R.id.ed_search);
        barBack = findViewById(R.id.ll_title_bar);
        if (back != null) {
            back.setOnClickListener(v -> {
                if (onBackClick()) {
                    finish();
                }
            });
        }
    }

    /**
     * 搜索标题
     *
     * @param hint
     */
    public void setSearchHint(String hint) {
        if (edSearch != null) {
            edSearch.setHint(hint);
        }
    }

    /**
     * 公共头返回建自行处理
     * 返回 false 自行处理返回事件， true 自动处理关闭
     *
     * @return
     */
    public boolean onBackClick() {
        return true;
    }

    public void setCenterTitle(String name) {
        if (centerTitle != null) {
            centerTitle.setText(name);
        }

    }

    public void setCenterTextColor(int color) {
        if (centerTitle != null) {
            centerTitle.setTextColor(ContextCompat.getColor(this, color));
        }

    }

    public void setBarBack(int color) {
        if (barBack != null) {
            barBack.setBackgroundColor(ContextCompat.getColor(this, color));
        }

    }

    public void setLefBack(int color) {
        if (lefBack != null) {
            lefBack.setImageResource(color);
        }

    }

    /**
     * 隐藏返回键
     */
    public void hideBack() {
        if (back != null) {
            back.setVisibility(View.GONE);
        }

    }

    /**
     * 标题右边文字
     *
     * @param name
     * @param l
     */
    public void setRightString(String name, View.OnClickListener l) {
        if (titleBarRightTV != null) {
            if (titleBarRightTV.getVisibility() == View.GONE) {
                titleBarRightTV.setVisibility(View.VISIBLE);
            }
            titleBarRightTV.setText(name);
            titleBarRightTV.setOnClickListener(l);
        }

    }

    /**
     * 右边的颜色设置
     *
     * @param colorID
     */
    public void setRightStringColor(int colorID) {
        if (titleBarRightTV != null) {
            if (titleBarRightTV.getVisibility() == View.GONE) {
                titleBarRightTV.setVisibility(View.VISIBLE);
            }
            titleBarRightTV.setTextColor(ContextCompat.getColor(this, colorID));
        }

    }

    /**
     * 标题右边图片设置
     *
     * @param resID
     * @param l
     */
    public void setRightImage(int resID, View.OnClickListener l) {
        if (titleBarRight != null) {
            if (titleBarRight.getVisibility() == View.GONE) {
                titleBarRight.setVisibility(View.VISIBLE);
            }
            titleBarRight.setImageResource(resID);
            titleBarRight.setOnClickListener(l);
        }

    }

    @NonNull
    public abstract P setPresenter();

    protected abstract int onLayoutId();

    protected abstract void onInitView();

    protected abstract void onEvent();

    protected boolean isUseEventBus() {
        return false;
    }

    /**
     * 设置contentView 之前的一些操作
     */
    public void beforeSetContentView() {
        if (isFullScreen()) {
            getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        }

    }

    public boolean isFullScreen() {
        return false;
    }


    public void reFresh() {
        onCreate(bundle);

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

    /**
     * @param title
     * @return void
     * @author yangxin
     * @description 设置标题栏右侧文字按钮
     * @createTime 2021/6/5 10:21
     * @version 1.0
     */
    public TextView tvRightTitle;

    protected void initRightTextTitle(String title) {
        tvRightTitle = findViewById(R.id.right_title);
        if (tvRightTitle != null && !TextUtils.isEmpty(title)) {
            tvRightTitle.setText(title);
            tvRightTitle.setTextColor(ContextCompat.getColor(this, R.color.main_color));
            tvRightTitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
            tvRightTitle.setVisibility(View.VISIBLE);
        }
    }

    @Override
    protected void onDestroy() {
        CallServer.getRequestInstance().cancelBySign(this);
        release();
        super.onDestroy();
    }

    @Override
    protected void onResume() {
        super.onResume();
    }

    @Subscribe
    public void onMainEvent(String e) {

    }
    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(LanguageUtils.wrapContext(newBase));
    }

    public void click(View view, Consumer<Object> consumer) {
        addDisposable(RxView.clicks(view).throttleFirst(500, TimeUnit.MILLISECONDS).subscribe(consumer));
    }

    public void textChanges(TextView editText, Consumer<CharSequence> consumer) {
        addDisposable(RxTextView.textChanges(editText).debounce(600, TimeUnit.MILLISECONDS)
                .subscribe(consumer));
    }

    public void checkedChanges(CompoundButton button, Consumer<Boolean> consumer) {
        addDisposable(RxCompoundButton.checkedChanges(button).debounce(600, TimeUnit.MILLISECONDS).subscribe(consumer));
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
     * @param msg
     */
    public void showToast(String msg) {
        ToastUtils.showShort(msg);
    }

    /**
     * 通过类名启动Activity
     *
     * @param pClass
     */
    protected void openActivity(Class<?> pClass) {
        if (!isFinishing()) {
            openActivity(pClass, null);
        }
    }

    public void toast(String Messsage) {
        com.blankj.utilcode.util.ToastUtils.showShort(Messsage);
    }

    public void toast(int res) {
        com.blankj.utilcode.util.ToastUtils.showShort(res);
    }

    /**
     * 通过类名启动Activity，并且含有Bundle数据
     *
     * @param pClass
     * @param pBundle
     */
    protected void openActivity(Class<?> pClass, Bundle pBundle) {
        if (!isFinishing()) {
            Intent intent = new Intent(this, pClass);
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
        if (!isFinishing()) {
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
        if (!isFinishing()) {
            Intent intent = new Intent(this, pClass);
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
        if (!isFinishing()) {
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
        if (!isFinishing()) {
            Intent intent = new Intent(pAction);
            intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            if (pBundle != null) {
                intent.putExtras(pBundle);
            }
            startActivity(intent);
        }
    }


    /**
     * 路由跳转
     *
     * @param path
     */
    public void routeActivity(String path) {
        ARouter.getInstance().build(path)
                .navigation();
    }

    /**
     * 路由跳转带参数
     *
     * @param path
     * @param bundle
     */
    public void routeActivity(String path, Bundle bundle) {
        ARouter.getInstance().build(path)
                .with(bundle)
                .navigation();
    }

    public void initRight(int res) {
        ivRight = findViewById(R.id.iv_right);
        if (ivRight != null) {
            ivRight.setVisibility(View.VISIBLE);
            ivRight.setImageResource(res);
        }
    }

    @Override
    public void release() {
        clearDisposable();
        if (mPresenter != null) {
            mPresenter = null;
        }
        if (isUseEventBus()) {
            EventBus.getDefault().unregister(this);
        }
    }
}
