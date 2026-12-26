package com.phyl.app.frame.ui.custormerservice.fragment;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.Base.BaseBindingFragment;
import com.benben.Base.BasePresenter;
import com.phyl.app.R;
import com.phyl.app.databinding.FragCustomerServiceBinding;
import com.benben.widget.customrecyclerview.CustomRecyclerView;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2022/4/25
 * Time: 14:27
 * 项目名称：base-demo
 * 类名称：咨询员
 */
public class CustomerServiceFragment extends BaseBindingFragment<BasePresenter, FragCustomerServiceBinding> {

    public void onViewClicked(View view) {
        switch (view.getId()){
            case R.id.ll_city:
                break;
            case R.id.ll_education:
                break;
            case R.id.ll_school:
                break;
            case R.id.ll_subject:
                break;
        }
    }


    @Override
    protected int onLayoutId() {
        return R.layout.frag_customer_service;
    }

    @Override
    protected void onInitView() {

    }

    @Override
    protected void onEvent() {

    }

    @NonNull
    @Override
    protected BasePresenter setPresenter() {
        return null;
    }
}
