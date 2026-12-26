package com.example.family_lib.activity;

import android.os.Bundle;
import android.view.View;

import com.alibaba.android.arouter.utils.TextUtils;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.UserInfo;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.base.upload.IUploadView;
import com.benben.frame.base.upload.UpLoadPresenter;
import com.benben.frame.base.utils.StringUtils;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.picture.selectgvimage.picture.ImageLoaderUtils;
import com.benben.picture.selectgvimage.picture.PictureSelectorTools;
import com.benben.utils.AppDialogUtils;
import com.example.family_lib.FamilyPresenter;
import com.example.family_lib.FamilyRequestApi;
import com.example.family_lib.R;
import com.example.family_lib.bean.FamilyApplyBean;
import com.example.family_lib.bean.FamilyInfoBean;
import com.example.family_lib.databinding.ActivityFamilyCreateBinding;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnResultCallbackListener;
import com.tencent.qcloud.tuicore.util.ToastUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 创建公会
 * 创建日期   2022/10/5 14:18
 *
 * @author jiangxiangyang
 * @类说明
 */
public class FamilyCreateActivity extends BaseMVPActivity<ActivityFamilyCreateBinding> {

    private FamilyPresenter mPresenter;
    private UpLoadPresenter mLoadPresenter;
    private String pictureStr;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_family_create;
    }



    @Override
    protected void onInitView() {
        setCenterTitle("公会");
        mBinding.ivCamera.setVisibility(View.VISIBLE);
        initPresenter();


    }
    @Override
    protected void onEvent() {
        mBinding.ivHeader.setOnClickListener(v -> {
            selectHeader();
        });

        mBinding.tvSubmit.setOnClickListener(v -> {
            uploadData();
        });
    }

    private void uploadData() {
        String name = mBinding.etName.getText().toString().trim();
        String content = mBinding.etContent.getText().toString();
        String peopleNumber = mBinding.etPeopleNumber.getText().toString();
        String userName = mBinding.etUserName.getText().toString();
        String userPhone = mBinding.etUserPhone.getText().toString();

        if (TextUtils.isEmpty(pictureStr)){
            ToastUtil.toastShortMessage("请选择公会头像");
            return;
        }
        if (StringUtils.isEmpty(name)) {
            ToastUtil.toastShortMessage("请输入公会名称");
            return;
        }
        if (StringUtils.isEmpty(peopleNumber)) {
            ToastUtil.toastShortMessage("请输入主播人数");
            return;
        }
        if (StringUtils.isEmpty(userName)) {
            ToastUtil.toastShortMessage("请输入联系人");
            return;
        }
        if (StringUtils.isEmpty(userPhone)) {
            ToastUtil.toastShortMessage("请输入联系方式");
            return;
        }
        if (StringUtils.isEmpty(content)) {
            ToastUtil.toastShortMessage("请输入公会简介");
            return;
        }

        if (pictureStr.contains("http")){
            mPresenter.getFamilyCreate(pictureStr, name, peopleNumber, userName, userPhone, content);
            return;
        }
        List<String> list = new ArrayList<>();
        list.add(pictureStr);
        mLoadPresenter.upload(list);
    }

    private void selectHeader() {
        AppDialogUtils.selectorHeadPicture(this, new OnResultCallbackListener<LocalMedia>() {
            @Override
            public void onResult(ArrayList<LocalMedia> pathList) {
                List<String> pictureStrList = PictureSelectorTools.getPictureStrList(pathList);
                //封装的图片请求
                if (pictureStrList != null && pictureStrList.size() > 0) {
                    pictureStr = pictureStrList.get(0);
                    ImageLoaderUtils.display(getBaseContext(), mBinding.ivHeader, pictureStr);
                    mBinding.ivCamera.setVisibility(View.GONE);
                }
            }

            @Override
            public void onCancel() {

            }
        });
    }

    private void initPresenter() {
        mLoadPresenter = new UpLoadPresenter();
        mLoadPresenter.setBaseView(new IUploadView() {
            @Override
            public void release() {

            }

            @Override
            public void setUploadPaths(List<String> path) {
                pictureStr = path.get(0);

                String name = mBinding.etName.getText().toString().trim();
                String content = mBinding.etContent.getText().toString();
                String peopleNumber = mBinding.etPeopleNumber.getText().toString();
                String userName = mBinding.etUserName.getText().toString();
                String userPhone = mBinding.etUserPhone.getText().toString();
                mPresenter.getFamilyCreate(pictureStr, name, peopleNumber, userName, userPhone, content);
            }
        });
        mLoadPresenter.setContext(this);

        mPresenter = new FamilyPresenter(mActivity, new FamilyPresenter.PresenterView() {
            @Override
            public void onFail(String errorMsg) {
            }

            @Override
            public void getFamilyCreateSuccess(String response) {
                toast("创建成功，等待平台审核");

            }
        });
    }

    private void getUnionId() {
        ProRequest.get(this).setUrl(BaseRequestApi.URL_INDIVIDUALCENTER_PERSONALCENTER).build().postAsync(new ICallback<UserInfo>(true) {
            @Override
            public void onSuccess(UserInfo bean) {
                String unionId = bean.getUnionId();
                if (!StringUtils.isEmpty(unionId)) {
                    Bundle bundle1 = new Bundle();
                    bundle1.putString("unionId", unionId);
                    openActivity(FamilyResultActivity.class, bundle1);
                    finish();
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }
}
