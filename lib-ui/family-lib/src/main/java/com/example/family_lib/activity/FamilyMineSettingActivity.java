package com.example.family_lib.activity;

import com.benben.frame.base.BaseGoto;
import com.benben.frame.base.bean.ConfigValueBean;
import com.benben.mvp.BaseMVPActivity;
import com.example.family_lib.FamilyPresenter;
import com.example.family_lib.R;
import com.example.family_lib.bean.FamilyInfoBean;
import com.example.family_lib.databinding.ActivityHomeFamilyMineSettingBinding;

/**
 * 创建日期   2022/10/5 16:07
 *
 * @author jiangxiangyang
 * @类说明
 */
public class FamilyMineSettingActivity extends BaseMVPActivity<ActivityHomeFamilyMineSettingBinding> {

    private String          mFamilyId;
    private FamilyPresenter mPresenter;
    private int             mIsOpen = 1;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_home_family_mine_setting;
    }


    @Override
    protected void onEvent() {

    }

    @Override
    protected void onInitView() {

        mFamilyId = getIntent().getStringExtra("index");
        initPresenter();

        mBinding.rlCheck.setOnClickListener(v -> {
            mBinding.rlCheck.setEnabled(false);
            if (mIsOpen == 1) {
                mPresenter.setFamilyOpen(mFamilyId, 0);
            } else {
                mPresenter.setFamilyOpen(mFamilyId, 1);
            }
        });
//        mBinding.rlFamilyRule.setOnClickListener(view -> {
//            mPresenter.getConfigValueRequest("ghRelationDesc", "ghRelationDesc");
//        });
//        mBinding.rlFamilyDirectRule.setOnClickListener(view -> {
//            mPresenter.getConfigValueRequest("zcRelationDesc", "zcRelationDesc");
//        });
//        mBinding.rlFamilyDirectRule2.setOnClickListener(view -> {
//            mPresenter.getConfigValueRequest("hostRule", "hostRule");
//        });
    }

    private void initPresenter() {
        mPresenter = new FamilyPresenter(mActivity, new FamilyPresenter.PresenterView() {
            @Override
            public void onFail(String errorMsg) {
                mBinding.rlCheck.setEnabled(true);
            }

            @Override
            public void getConfigValue(ConfigValueBean response) {
//                RoomNoticeWebPop roomNoticePop = new RoomNoticeWebPop(mActivity, response.getConfigValue(), 4);
//                roomNoticePop.showPopupWindow();

                BaseGoto.toWebView(mActivity, response.getTitle(), response.getConfigValue());
            }

            @Override
            public void getFamilyInfoSuccess(FamilyInfoBean data) {
                mBinding.rlCheck.setEnabled(true);
                //isExamine 是否需要审核（0否 1是）
                mIsOpen = data.getIsJoin();
                if (mIsOpen == 1) {
                    mBinding.ivCheck.setImageResource(R.mipmap.icon_box_checked);
                } else {
                    mBinding.ivCheck.setImageResource(R.mipmap.ic_switch_off);
                }
            }

            @Override
            public void setFamilyOpenSuccess(String msg) {
                mBinding.rlCheck.setEnabled(true);

                if (mIsOpen == 1) {
                    mIsOpen = 0;
                } else {
                    mIsOpen = 1;
                }

                if (mIsOpen == 1) {
                    mBinding.ivCheck.setImageResource(R.mipmap.icon_box_checked);
                } else {
                    mBinding.ivCheck.setImageResource(R.mipmap.ic_switch_off);
                }
            }
        });
        mPresenter.getFamilyInfo(mFamilyId);
    }
}
