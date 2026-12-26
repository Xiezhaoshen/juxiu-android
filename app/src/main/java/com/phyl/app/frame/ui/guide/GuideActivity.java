package com.phyl.app.frame.ui.guide;

import androidx.fragment.app.Fragment;
import com.phyl.app.R;
import com.phyl.app.databinding.ActivityGuideBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.widget.tabandviewpage.ViewpagerFragmentAdapter;
import com.blankj.utilcode.util.SPUtils;

import java.util.ArrayList;
import java.util.List;


/**
 * 引导界面
 */
public class GuideActivity extends BaseMVPActivity< ActivityGuideBinding> {


    ViewpagerFragmentAdapter adapter;
    private final List<Fragment> fragmentList = new ArrayList<>();
    int[] pics = new int[]{R.mipmap.ic_splash1,R.mipmap.ic_splash2,R.mipmap.ic_splash3};




    @Override
    protected int onLayoutId() {
        return R.layout.activity_guide;
    }

    @Override
    protected void onInitView() {

    }

    @Override
    protected void onEvent() {
        SPUtils.getInstance().put("index_first",true);
        for (int i = 0; i < pics.length; i++) {
            fragmentList.add(new GuideFragment(i + "", pics[i]));//传递用户id
        }

        adapter = new ViewpagerFragmentAdapter(getSupportFragmentManager(), fragmentList);
        mBinding.guideViewPager.setAdapter(adapter);
        mBinding.guideViewPager.setOffscreenPageLimit(3);
    }
}
