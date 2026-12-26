package com.benben.frame.user.activity;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.GridLayoutManager;

import com.alibaba.android.arouter.launcher.ARouter;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.user.R;
import com.benben.frame.user.adapter.SendGiftsAdapter;
import com.benben.frame.user.databinding.ActivitySendGiftsBinding;
import com.benben.mvp.BaseMVPActivity;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

/**
 * 送出的礼物
 */
public class SendGiftsActivity extends BaseMVPActivity<ActivitySendGiftsBinding>   {


    private SendGiftsAdapter sendGiftsAdapter;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_send_gifts;
    }

    @Override
    protected void onInitView() {
        setCenterTitle("送出的礼物");
        initAdapter();
    }

    private void initAdapter() {
        //开启事务
        FragmentTransaction mFragmentTransaction = getSupportFragmentManager().beginTransaction();

        Fragment dyOneFragment = (Fragment) ARouter.getInstance().build(RoutePathCommon.ACTIVITY_MYGIFTFRAGMENT).withInt("type",2).navigation();
        //加入事务
        mFragmentTransaction.add(R.id.fmTab, dyOneFragment);
        //提交事务
        mFragmentTransaction.commitAllowingStateLoss();
    }

    @Override
    protected void onEvent() {

    }


}