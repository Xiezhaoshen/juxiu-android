package com.example.family_lib.fragment;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.benben.frame.base.upload.IUploadView;
import com.benben.frame.base.upload.UpLoadPresenter;
import com.benben.frame.base.utils.StringUtils;
import com.benben.mvp.BaseMVPFragment;
import com.benben.picture.selectgvimage.picture.ImageLoaderUtils;
import com.benben.picture.selectgvimage.picture.PictureSelectorTools;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.example.family_lib.FamilyPresenter;
import com.example.family_lib.R;
import com.example.family_lib.activity.FamilyMineActivity;
import com.example.family_lib.activity.FamilyResultActivity;
import com.example.family_lib.bean.FamilyInfoBean;
import com.example.family_lib.databinding.FragmentFamilyCreateGuildBinding;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnResultCallbackListener;
import com.tencent.qcloud.tuicore.util.ToastUtil;

import java.util.ArrayList;
import java.util.List;

/**
 * 公会主页 - 创建公会（NestedScrollView 根布局）
 */
public class FamilyCreateGuildFragment extends BaseMVPFragment<FragmentFamilyCreateGuildBinding> {

    private static final int GUILD_TYPE_VIDEO = 1;
    private static final int GUILD_TYPE_AUDIO = 2;

    private FamilyPresenter mPresenter;
    private UpLoadPresenter mLoadPresenter;
    private String mPictureStr;
    private int mGuildType = GUILD_TYPE_VIDEO;

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_family_create_guild;
    }

    @Override
    protected void onInitView() {
        initPresenter();
        setGuildType(GUILD_TYPE_VIDEO);
    }

    @Override
    protected void onEvent() {
        mBinding.ivHeader.setOnClickListener(v -> selectHeader());
        mBinding.llChangeAvatar.setOnClickListener(v -> selectHeader());
        mBinding.tvTypeVideo.setOnClickListener(v -> setGuildType(GUILD_TYPE_VIDEO));
        mBinding.tvTypeAudio.setOnClickListener(v -> setGuildType(GUILD_TYPE_AUDIO));
        mBinding.tvSubmit.setOnClickListener(v -> submit());
    }

    private void setGuildType(int type) {
        mGuildType = type;
        mBinding.tvTypeVideo.setSelected(type == GUILD_TYPE_VIDEO);
        mBinding.tvTypeAudio.setSelected(type == GUILD_TYPE_AUDIO);
    }

    private void selectHeader() {
        AppDialogUtils.selectorHeadPicture(mActivity, new OnResultCallbackListener<LocalMedia>() {
            @Override
            public void onResult(ArrayList<LocalMedia> pathList) {
                List<String> pictureStrList = PictureSelectorTools.getPictureStrList(pathList);
                if (pictureStrList != null && !pictureStrList.isEmpty()) {
                    mPictureStr = pictureStrList.get(0);
                    ImageLoaderUtils.display(mActivity, mBinding.ivHeader, mPictureStr);
                }
            }

            @Override
            public void onCancel() {
            }
        });
    }

    private void submit() {
        String name = mBinding.etName.getText().toString().trim();
        String content = mBinding.etContent.getText().toString().trim();
        String peopleNumber = mBinding.etPeopleNumber.getText().toString().trim();
        String userName = mBinding.etUserName.getText().toString().trim();
        String userPhone = mBinding.etUserPhone.getText().toString().trim();

        if (StringUtils.isEmpty(mPictureStr)) {
            ToastUtil.toastShortMessage(getString(R.string.family_guild_toast_select_avatar));
            return;
        }
        if (StringUtils.isEmpty(name)) {
            ToastUtil.toastShortMessage(getString(R.string.family_guild_toast_input_name));
            return;
        }
        if (StringUtils.isEmpty(peopleNumber)) {
            ToastUtil.toastShortMessage(getString(R.string.family_guild_toast_input_people_num));
            return;
        }
        if (StringUtils.isEmpty(userName)) {
            ToastUtil.toastShortMessage(getString(R.string.family_guild_toast_input_contact));
            return;
        }
        if (StringUtils.isEmpty(userPhone)) {
            ToastUtil.toastShortMessage(getString(R.string.family_guild_toast_input_phone));
            return;
        }
        if (StringUtils.isEmpty(content)) {
            ToastUtil.toastShortMessage(getString(R.string.family_guild_toast_input_intro));
            return;
        }

        if (mPictureStr.contains("http")) {
            doCreate();
            return;
        }
        List<String> list = new ArrayList<>();
        list.add(mPictureStr);
        mLoadPresenter.upload(list);
    }

    private void doCreate() {
        String name = mBinding.etName.getText().toString().trim();
        String content = mBinding.etContent.getText().toString().trim();
        String peopleNumber = mBinding.etPeopleNumber.getText().toString().trim();
        String userName = mBinding.etUserName.getText().toString().trim();
        String userPhone = mBinding.etUserPhone.getText().toString().trim();
        mPresenter.getFamilyCreate(mPictureStr, name, peopleNumber, userName, userPhone, content, mGuildType);
    }

    private void initPresenter() {
        mLoadPresenter = new UpLoadPresenter();
        mLoadPresenter.setBaseView(new IUploadView() {
            @Override
            public void release() {
            }

            @Override
            public void setUploadPaths(List<String> path) {
                mPictureStr = path.get(0);
                doCreate();
            }
        });
        mLoadPresenter.setContext((AppCompatActivity) mActivity);

        mPresenter = new FamilyPresenter(mActivity, new FamilyPresenter.PresenterView() {
            @Override
            public void onFail(String errorMsg) {
            }

            @Override
            public void getFamilyCreateSuccess(String response) {
                ToastUtils.showShort(R.string.family_guild_toast_create_success);
                mPresenter.getFamilyApply();
            }

            @Override
            public void getFamilyApplySuccess(FamilyInfoBean response) {
                if (response == null) {
                    return;
                }
                //状态（0审核中 1审核通过 2审核拒绝）
                if (response.getStatus() == 0 || response.getStatus() == 2) {//审核中
                    openActivity(FamilyResultActivity.class);
                    getActivity().finish();
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putString("mFamilyId", response.getId());
                    openActivity(FamilyMineActivity.class, bundle);
                }
            }
        });
    }
}
