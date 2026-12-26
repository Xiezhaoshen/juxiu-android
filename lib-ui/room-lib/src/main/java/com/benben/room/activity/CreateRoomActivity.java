package com.benben.room.activity;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.annotation.Nullable;

import com.benben.adapter.HomeGameMoreAdapter;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.GameCategoriesBean;
import com.benben.bean.RoomTagBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.ConfigValueBean;
import com.benben.frame.base.commonRequest.AgreementUtils;
import com.benben.frame.base.upload.IUploadView;
import com.benben.frame.base.upload.UpLoadPresenter;
import com.benben.frame.base.utils.permission.PermissionInterceptor;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.picture.selectgvimage.picture.PictureSelectorTools;
import com.benben.room.R;
import com.benben.room.bean.RoomBgBean;
import com.benben.room.bean.RoomDetailsBean;
import com.benben.room.databinding.ActivityCreateRoomBinding;
import com.benben.room.widget.RoomBackdropController;
import com.benben.utils.AppDialogUtils;
import com.benben.widget.EqualSpacingItemDecoration;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.AppUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.XXPermissions;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnResultCallbackListener;

import java.util.ArrayList;
import java.util.List;

/**
 * 房间信息创建
 */
public class CreateRoomActivity extends BaseMVPActivity<ActivityCreateRoomBinding> implements IUploadView {
    private UpLoadPresenter upLoadPresenter;
    private String imageCover;//房间封面
    private String directBackdropId = "";//背景id
    private String directTagsId = "";
    private final String[] mPermissionList = new String[]{Manifest.permission.RECORD_AUDIO};
    private HomeGameMoreAdapter homeGameMoreAdapter;
    private String roomShowId;
    private RoomBackdropController backdropController;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_create_room;
    }

    @Override
    protected void onInitView() {
        backdropController = new RoomBackdropController(mBinding.ivBackground, mBinding.flBackdropAnim);
        upLoadPresenter = new UpLoadPresenter();
        upLoadPresenter.setBaseView(this);
        upLoadPresenter.setContext(this);
        String directTypeId = getIntent().getStringExtra("directTypeId");
        roomShowId = getIntent().getStringExtra("roomId");
        if ("1".equals(directTypeId)) {
            mBinding.llRoomLabel.setVisibility(View.VISIBLE);
            mBinding.view.setVisibility(View.VISIBLE);
            mBinding.view1.setVisibility(View.VISIBLE);
            getConfigValueRequest("version", "version");
        } else if ("3".equals(directTypeId)) {
            mBinding.llRoomLabel.setVisibility(View.GONE);
            mBinding.llRoomPassword.setVisibility(View.GONE);
            mBinding.view.setVisibility(View.GONE);
            mBinding.view1.setVisibility(View.GONE);
            mBinding.llRoomGame.setVisibility(View.VISIBLE);
            initGameList();
        } else if ("4".equals(directTypeId)) {
            mBinding.view1.setVisibility(View.VISIBLE);
            mBinding.llRoomLabel.setVisibility(View.VISIBLE);
        }
        if ("5".equals(directTypeId)) {
            backdropController.setDefaultRes(R.mipmap.ic_default_room_bg_1);
            backdropController.clearToDefault();
        } else {
            backdropController.setDefaultRes(R.mipmap.ic_default_room_bg);
            backdropController.clearToDefault();
        }
    }

    private void initGameList() {
        mBinding.gameRecyclerview.addItemDecoration(new EqualSpacingItemDecoration(4, 12, true));
        homeGameMoreAdapter = new HomeGameMoreAdapter();
        mBinding.gameRecyclerview.setAdapter(homeGameMoreAdapter);
        homeGameMoreAdapter.setOnItemClickListener((adapter, view, position) -> homeGameMoreAdapter.setSelectItem(position));
        getGameList();
    }

    @Override
    protected void onEvent() {
        //房间背景
        mBinding.llRoomBg.setOnClickListener(v -> {
            Bundle bundle1 = new Bundle();
            if (ObjectUtils.isNotEmpty(directBackdropId)) {
                bundle1.putString("directBackdropId", directBackdropId);
            }
            openActivityForResult(ChangeRoomBgActivity.class, bundle1, 1001);
        });
        //房间标签
        mBinding.llRoomLabel.setOnClickListener(v -> openActivityForResult(SelectLabelActivity.class, 1002));
        //创建房间
        mBinding.tvCreate.setOnClickListener(v -> {
            getPermissions();
        });
        mBinding.ivCover.setOnClickListener(v -> AppDialogUtils.selectorPicture(v.getContext(), 1, true, SelectMimeType.ofImage(), new OnResultCallbackListener<LocalMedia>() {
            @Override
            public void onResult(ArrayList<LocalMedia> result) {
                if (ObjectUtils.isNotEmpty(result)) {
                    List<String> selectImageList = PictureSelectorTools.getPictureStrList(result);
                    if (!selectImageList.isEmpty()) {
                        upLoadPresenter.upload(selectImageList);
                    }
                }
            }

            @Override
            public void onCancel() {

            }
        }));
        mBinding.tvAgreement.setOnClickListener(v -> AgreementUtils.getConfig(CreateRoomActivity.this, "开播规则协议", 40));
        mBinding.ivBack.setOnClickListener(v -> finish());
    }

    private void releaseRoom() {
        boolean isCheck = mBinding.checkbox.isCheck();
        if (!isCheck) {
            ToastUtils.showShort("请先查看《开播协议》，同意后才能开播");
            return;
        }
        String directTypeId = getIntent().getStringExtra("directTypeId");
        String title = mBinding.edRoomName.getText().toString();
        if (ObjectUtils.isEmpty(title)) {
            ToastUtils.showShort("请输入房间标题");
            return;
        }
        if (ObjectUtils.isEmpty(imageCover)) {
            ToastUtils.showShort("请选择房间封面");
            return;
        }
        String directPassword = "";
        if (ObjectUtils.isNotEmpty(mBinding.etRoomPassword.getText())) {
            directPassword = mBinding.etRoomPassword.getText().toString();
        }
        if (mBinding.llRoomLabel.getVisibility() == View.VISIBLE) {
            if (ObjectUtils.isEmpty(directTagsId)) {
                ToastUtils.showShort("请选择房间标签");
                return;
            }
        }
        ProRequest.get(this)
                .addParam("directTypeId", directTypeId)
                .addParam("image", imageCover)
                .addParam("title", title)
                .addParam("directBackdropId", directBackdropId)
                .addParam("directPassword", directPassword)
                .addParam("directTagsId", directTagsId)
                .addParam("directShowId", ObjectUtils.isEmpty(roomShowId) ? "" : roomShowId)
                .setUrl(BaseRequestApi.URL_CREATE_ROOM)
                .build()
                .postAsync(new ICallback<RoomDetailsBean>() {
                    @Override
                    public void onSuccess(RoomDetailsBean response) {
                        ChatRoomActivity.start(mActivity, response);
                        finish();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    /**
     * 获取麦克风权限
     */
    private void getPermissions() {
        XXPermissions.with(this)
                .interceptor(new PermissionInterceptor())
                .permission(mPermissionList)
                .request(new OnPermissionCallback() {
                    @Override
                    public void onGranted(List<String> permissions, boolean all) {
                        if (all) {
                            releaseRoom();
                        }
                    }

                    @Override
                    public void onDenied(List<String> permissions, boolean never) {
                        ToastUtils.showShort("您的麦克风权限已被禁止，请到设置中打开相关权限");
                    }
                });

    }

    @Override
    public void setUploadPaths(List<String> path) {
        if (ObjectUtils.isNotEmpty(path)) {
            String s = path.get(0);
            CreateRoomActivity.this.imageCover = s;
            ImageLoader.loadNetImage(this, s, mBinding.ivCover);
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == Activity.RESULT_OK) {
            if (requestCode == 1001) {
                if (data != null) {
                    RoomBgBean bgBean = null;
                    if (data.getSerializableExtra("data") instanceof RoomBgBean) {
                        bgBean = (RoomBgBean) data.getSerializableExtra("data");
                    }
                    if (bgBean != null) {
                        directBackdropId = bgBean.getId();
                        String backdropName = bgBean.getBackdropName();
                        mBinding.tvBgName.setText(backdropName);
                        if (backdropController != null) {
                            backdropController.load(bgBean.getBackdropImg(), bgBean.getBackdropEffects());
                        }
                    } else {
                        String backdropId = data.getStringExtra("directBackdropId");
                        if (ObjectUtils.isNotEmpty(backdropId)) {
                            directBackdropId = backdropId;
                        }
                        if (backdropController != null) {
                            backdropController.load(
                                    data.getStringExtra("directBackdrop"),
                                    data.getStringExtra("backdropEffects")
                            );
                        }
                    }
                }
            } else if (requestCode == 1002) {
                if (data != null) {
                    RoomTagBean bgBean = (RoomTagBean) data.getSerializableExtra("label");
                    if (bgBean != null) {
                        String tagsTitle = bgBean.getTagsTitle();
                        directTagsId = bgBean.getId();
                        if (tagsTitle != null) {
                            mBinding.tvLabelName.setText(tagsTitle);
                        }
                    }
                }
            }
        }
    }

    private void getGameList() {
        ProRequest.get(this)
                .setUrl(BaseRequestApi.URL_GAME_LIST)
                .build()
                .getAsync(new ICallback<List<GameCategoriesBean>>(false) {
                    @Override
                    public void onSuccess(List<GameCategoriesBean> response) {
                        if (response == null) {
                            response = new ArrayList<>();
                        }
                        homeGameMoreAdapter.setList(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    public void getConfigValueRequest(String configGroup, String configKey) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_CONFIG_VALUE))
                .addParam("configGroup", configGroup).addParam("configName", configKey)
                .build()
                .getAsync(new ICallback<ConfigValueBean>(false, false) {
                    @Override
                    public void onSuccess(ConfigValueBean response) {
                        if (response != null) {
                            String configValue = response.getConfigValue();
                            if (ObjectUtils.isNotEmpty(configValue)) {
                                String appVersionCode = AppUtils.getAppVersionName();
                                mBinding.llRoomPassword.setVisibility(appVersionCode.equalsIgnoreCase(configValue) ? View.GONE : View.VISIBLE);
                            }
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (backdropController != null) {
            backdropController.setPlaybackEnabled(true);
        }
    }

    @Override
    protected void onPause() {
        if (backdropController != null) {
            backdropController.setPlaybackEnabled(false);
        }
        super.onPause();
    }

    @Override
    protected void onDestroy() {
        if (backdropController != null) {
            backdropController.release();
            backdropController = null;
        }
        super.onDestroy();
    }

}
