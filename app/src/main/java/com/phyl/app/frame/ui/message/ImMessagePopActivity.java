package com.phyl.app.frame.ui.message;


import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.frame.base.RoutePathCommon;
import com.phyl.app.R;
import com.phyl.app.databinding.ActivityImMespopBinding;
import com.benben.mvp.BaseMVPActivity;
import com.blankj.utilcode.util.ActivityUtils;
import com.luck.picture.lib.utils.DensityUtil;
import com.tencent.qcloud.tuikit.tuiconversation.classicui.page.TUIConversationFragment;

import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;


/**
 * 人物专访
 */
@Route(path = RoutePathCommon.ACTIVITY_IMMESSAGEPOPACTIVITY)
public class ImMessagePopActivity extends BaseMVPActivity<ActivityImMespopBinding> {
    @Override
    protected int onLayoutId() {
        return R.layout.activity_im_mespop;
    }

    @Override
    protected void onInitView() {

        windowColor();
        //开启事务
//        FragmentTransaction mFragmentTransaction = getSupportFragmentManager().beginTransaction();
//        MessageFragment dyOneFragment = new MessageFragment();
//        Bundle args = new Bundle();
//        args.putInt("type", 1);
//        dyOneFragment.setArguments(args);
//        //加入事务
//        mFragmentTransaction.add(R.id.fmTab, dyOneFragment);
//        //提交事务
//        mFragmentTransaction.commitAllowingStateLoss();
        TUIConversationFragment conversationFragment = TUIConversationFragment.newInstance();
        getSupportFragmentManager().beginTransaction()
                .add(R.id.fmTab, conversationFragment).commitAllowingStateLoss();
    }

    private void windowColor() {
        Window window = getWindow();
        //取消设置Window半透明的Flag
        window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
        //添加Flag把状态栏设为可绘制模式
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);


        //设置状态栏为透明/或者需要的颜色
//        window.setStatusBarColor(getResources().getColor(R.color.color_4c686969));

        getWindow().setGravity(Gravity.BOTTOM);//设置显示在底部 默认在中间


        WindowManager m = getWindowManager();
        Display d = m.getDefaultDisplay(); // 为获取屏幕宽、高
        android.view.WindowManager.LayoutParams p = getWindow().getAttributes();
        p.width = WindowManager.LayoutParams.MATCH_PARENT;//设置宽度满屏
        p.height = DensityUtil.dip2px(ActivityUtils.getTopActivity(), 500); // 高度设置为屏幕的0.3
        getWindow().setAttributes(p);
        setFinishOnTouchOutside(true);//允许点击空白处关闭
    }


    @Override
    protected void onEvent() {
        mBinding.ivClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
        mBinding.llRoot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    @Override
    protected boolean isUseEventBus() {
        return true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void message(MessageEvent event) {
        if (event.getType() == MessageEvent.POP_CLOSE) {
            finish();
        }
    }
}