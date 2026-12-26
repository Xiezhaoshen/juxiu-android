package com.phyl.app.frame.ui.guide;


import androidx.annotation.NonNull;

import com.benben.Base.BaseBindingFragment;
import com.benben.Base.BasePresenter;
import com.phyl.app.R;
import com.phyl.app.databinding.FragmentGuideBinding;
import com.phyl.app.frame.ui.MainActivity;


/**
 * 引导页面的碎片
 */
public class GuideFragment extends BaseBindingFragment<BasePresenter, FragmentGuideBinding> {

    private String postion;
    private int bg;


    public GuideFragment(String postion, int bg) {
        this.postion = postion;//所在位置
        this.bg = bg;
    }

    private void goFinish() {
        openActivity(MainActivity.class);
        getActivity().finish();
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_guide;
    }

    @Override
    protected void onInitView() {
        mBinding.imgPic.setBackgroundResource(bg);

        mBinding.imgPic.setOnClickListener(view1 -> {
            if ("2".equals(postion)) {
                goFinish();
            }
        });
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
