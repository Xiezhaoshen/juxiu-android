package com.benben.frame;

import android.text.TextUtils;
import android.view.View;

import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.bean.UserInfo;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.base.upload.IUploadView;
import com.benben.frame.base.upload.UpLoadPresenter;
import com.benben.frame.login.R;
import com.benben.frame.login.databinding.ActivitySelectHeaderBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.benben.picture.selectgvimage.picture.ImageLoaderUtils;
import com.benben.picture.selectgvimage.picture.PictureSelectorTools;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnResultCallbackListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SelectHeaderActivity extends BaseMVPActivity<ActivitySelectHeaderBinding> implements IUploadView {


    private String headImg;
    private UpLoadPresenter upLoadPresenter;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_select_header;
    }

    @Override
    protected void onInitView() {
        upLoadPresenter = new UpLoadPresenter();
        upLoadPresenter.setBaseView(this);
        upLoadPresenter.setContext(this);
    }

    @Override
    protected void onEvent() {

        mBinding.imgBack.setOnClickListener(v -> {
            finish();
        });

        mBinding.ivHeader.setOnClickListener(view -> {
            AppDialogUtils.selectorHeadPicture(SelectHeaderActivity.this, new OnResultCallbackListener<LocalMedia>() {
                @Override
                public void onResult(ArrayList<LocalMedia> pathList) {
                    List<String> pictureStrList = PictureSelectorTools.getPictureStrList(pathList);
                    //封装的图片请求
                    if (pictureStrList != null && pictureStrList.size() > 0) {
                        headImg = pictureStrList.get(0);
                        ImageLoaderUtils.display(getBaseContext(), mBinding.ivHeader, headImg);
                        mBinding.llHeader.setVisibility(View.GONE);
                    }
                }

                @Override
                public void onCancel() {

                }
            });
        });


        mBinding.tvNext.setOnClickListener(v -> {
            if (TextUtils.isEmpty(headImg)) {
                ToastUtils.showShort("请选择头像");
                return;
            }
            if (headImg.contains("http")) {
                editInfo(headImg);
            } else {
                List<String> list = new ArrayList<>();
                list.add(headImg);
                upLoadPresenter.upload(list, true);
            }
        });
        mBinding.tvSkip.setOnClickListener(v -> editInfo(""));

    }

    private void randomHead() {
        Map<String, Object> params = new HashMap<>();
        mPresenter.addGet2(LoginRequestApi.RANDOM_USER_AVATAR, params, new ICallback<String>() {
            @Override
            public void onSuccess(String response) {
                headImg = response;
                ImageLoaderUtils.display(getBaseContext(), mBinding.ivHeader, headImg);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }


    @Override
    public void setUploadPaths(List<String> path) {
        headImg = path.get(0);
        editInfo(headImg);
    }


    private void editInfo(String avatar) {
        Map<String, Object> params = new HashMap<>();
        params.put("avatar", avatar);
        mPresenter.addPost2(LoginRequestApi.URL_SAVE_USER_INFO, params, new ICallback<String>() {
            @Override
            public void onSuccess(String response) {
                if (ObjectUtils.isNotEmpty(avatar)) {
                    uploadImHeader(avatar);
                }
                UserInfo userInfo = AccountManger.getInstance().getUserInfo();
                userInfo.setAvatar(avatar);
                AccountManger.getInstance().setUserInfo(userInfo);
                routeActivity(RoutePathCommon.ACTIVITY_MAIN);

            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    private void uploadImHeader(String avatar) {

    }


}