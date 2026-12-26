package com.benben.frame.user.fragment;

import android.view.View;

import androidx.fragment.app.Fragment;

import com.benben.basecommon.recycle.BaseFragmentAdapter;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.user.R;
import com.benben.frame.user.activity.FriendApplyActivity;
import com.benben.frame.user.databinding.FragmentUserGiftBinding;
import com.benben.mvp.BaseMVPFragment;
import com.flyco.tablayout.listener.OnTabSelectListener;

import java.util.ArrayList;
import java.util.List;

/**
 * 创建日期   2025/3/13 18:41
 *
 * @author bcai
 * @类说明
 */
public class UserFriendFragment extends BaseMVPFragment<FragmentUserGiftBinding> {
    private int isToFragment;
    private String userId = "";
    private BaseFragmentAdapter baseFragmentAdapter;

    public UserFriendFragment(String userId, int isToFragment) {
        this.userId = userId;
        this.isToFragment = isToFragment;
    }

    public UserFriendFragment() {
    }
//
//    @Override
//    public void onResume() {
//        super.onResume();
//        if (baseFragmentAdapter != null) {
//            int current = mBinding.viewPager.getCurrentItem();
//            Fragment item = baseFragmentAdapter.getItem(current);
//            item.onResume();
//        }
//    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_user_gift;
    }

    @Override
    protected void onInitView() {
        mBinding.llGiftLighten.setVisibility(View.GONE);
        if (AccountManger.getInstance().getUserInfo().getUserId().equals(userId)) {
            mBinding.tvAppleFriend.setVisibility(View.VISIBLE);
            mBinding.tvAppleFriend.setOnClickListener(v -> openActivity(FriendApplyActivity.class));
        }
        String[] mTitle = {"挚友关系", "拍拍关系"};
        List<Fragment> fragments = new ArrayList<>();
        fragments.add(UserFriendChildFragment.newInstance(userId));
        fragments.add(UserFriendPatFragment.newInstance(userId));
        baseFragmentAdapter = new BaseFragmentAdapter(getChildFragmentManager(), fragments, mTitle);
        mBinding.viewPager.setAdapter(baseFragmentAdapter);
        mBinding.tabLayout.setViewPager(mBinding.viewPager);

        mBinding.tabLayout.setOnTabSelectListener(new OnTabSelectListener() {
            @Override
            public void onTabSelect(int position) {
                mBinding.viewPager.setCurrentItem(position);
            }

            @Override
            public void onTabReselect(int position) {

            }
        });
        if (isToFragment != -1) {
            mBinding.viewPager.setCurrentItem(isToFragment - 1);
        } else {
            mBinding.viewPager.setCurrentItem(0);
        }

    }

    @Override
    protected void onEvent() {

    }
}
