package com.benben.frame.user.fragment;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.UserInfo;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.base.upload.IUploadView;
import com.benben.frame.base.upload.UpLoadPresenter;
import com.benben.frame.base.utils.StringUtils;
import com.benben.frame.user.R;
import com.benben.frame.user.adapter.UserPhotoAdapter;
import com.benben.frame.user.databinding.FragmentUserInfoBinding;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.noHttp.core.ICallback;
import com.benben.picture.selectgvimage.picture.PictureSelectorTools;
import com.benben.utils.AppDialogUtils;
import com.benben.utils.ImageSelectDialog;
import com.benben.widget.EqualSpacingItemDecoration;
import com.benben.widget.pictureshow.BigImageUtils;
import com.benben.widget.selectimageview.UpdatePhotoInfo;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnResultCallbackListener;
import com.lxj.xpopup.XPopup;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserInfoFragment extends BaseMVPFragment<FragmentUserInfoBinding> {

    private String userId;
    // 上传图片
    private UpLoadPresenter upLoadPresenter;
    private UserPhotoAdapter userPhotoAdapter;

    public UserInfoFragment() {

    }

    public UserInfoFragment(String userId) {
        super();
        this.userId = userId;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_user_info;
    }

    @Override
    protected void onInitView() {
        initAdapter();
        if (AccountManger.getInstance().getUserInfo().getUserId().equals(userId)) {
            mBinding.ivPhotoAlbum.setVisibility(View.VISIBLE);
            mBinding.rvPhoto.setVisibility(View.GONE);
            upLoadPresenter = new UpLoadPresenter();
            upLoadPresenter.setBaseView(new IUploadView() {
                @Override
                public void release() {

                }

                @Override
                public void setUploadPaths(List<String> path) {
                    addAlbum(path);
                }
            });
            upLoadPresenter.setContext((AppCompatActivity) getActivity());
        } else {
            mBinding.ivPhotoAlbum.setVisibility(View.GONE);
            mBinding.rvPhoto.setVisibility(View.VISIBLE);
        }
    }

    private void initAdapter() {
        mBinding.rvPhoto.addItemDecoration(new EqualSpacingItemDecoration(4, 10, false));
        userPhotoAdapter = new UserPhotoAdapter();
        mBinding.rvPhoto.setAdapter(userPhotoAdapter);
//        userPhotoAdapter.setOnItemClickListener((adapter, view, position) -> {
//            List<String> list = new ArrayList<>();
//            List<UserInfo.ImageList> data = userPhotoAdapter.getData();
//            for (UserInfo.ImageList datum : data) {
//                list.add(datum.getImage());
//            }
//            BigImageUtils.showBigImage((Activity) getContext(), position, list);
//        });
    }

    @Override
    protected void onEvent() {
        mBinding.ivPhotoAlbum.setOnSelectImageClickListener((selectImageList, position) -> {
            ImageSelectDialog imageSelectDialog = new ImageSelectDialog(mContext, position);
            imageSelectDialog.setOnSelectTypeClick((type, position1) -> {
                if (type == 1) {//查看大图
                    mBinding.ivPhotoAlbum.showPreview(position);
                } else if (type == 2) {//删除
                    AppDialogUtils.showTwoBTDialog("", "确认删除图片？", "取消", "确定", () -> {
                        if (ObjectUtils.isNotEmpty(mBinding.ivPhotoAlbum.getSelectImageList())) {
                            deleteImage(mBinding.ivPhotoAlbum.getSelectImageList().get(position).getNetId());
                        }
                    });
                }
            });
            new XPopup.Builder(mContext).asCustom(imageSelectDialog).show();
        });
        // 点击图片区域开始添加的弹框
        mBinding.ivPhotoAlbum.setOnAddImageClickListener(() -> {
            AppDialogUtils.selectorPicture(mContext, 1, false, SelectMimeType.ofImage(), new OnResultCallbackListener<LocalMedia>() {
                @Override
                public void onResult(ArrayList<LocalMedia> pathList) {
                    List<String> selectImageList = PictureSelectorTools.getPictureStrList(pathList);
                    if (!selectImageList.isEmpty()) {
                        upLoadPresenter.upload(selectImageList);
                    }
                }

                @Override
                public void onCancel() {

                }
            });
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        getUserInfo(false);
    }


    // 上传图片获取视频
    private void addAlbum(List<String> path) {
        String paths = StringUtils.listToString(path);
        Map<String, Object> params = new HashMap<>();
        params.put("image", paths);
        params.put("type", 1);// 类型（1.照片，2.视频
        mPresenter.addPost2(BaseRequestApi.URL_ADD_PHOTO, params, new ICallback<Object>() {
            @Override
            public void onSuccess(Object response) {
                ToastUtils.showShort("添加成功");
                getUserInfo(false);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    // 删除图片或者视频
    private void deleteImage(String id) {
        Map<String, Object> params = new HashMap<>();
        params.put("imageId", id);
        mPresenter.addPost2(BaseRequestApi.URL_DELETE_PHOTO, params, new ICallback<String>() {
            @Override
            public void onSuccess(String response) {
                ToastUtils.showShort("删除成功");
                mBinding.ivPhotoAlbum.remove(id);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    /**
     * 展示照片墙
     */
    private void showAlbum(List<UserInfo.ImageList> imageUrl) {
        List<UpdatePhotoInfo> updatePhotoInfos = new ArrayList<>();
        if (ObjectUtils.isNotEmpty(imageUrl)) {
            for (UserInfo.ImageList userAlbumBean : imageUrl) {
                String id = userAlbumBean.getId();
                String imgUrl = userAlbumBean.getImage();
                UpdatePhotoInfo updatePhotoInfo = new UpdatePhotoInfo(imgUrl, true);
                updatePhotoInfo.setNetId(id);
                updatePhotoInfos.add(updatePhotoInfo);
            }
            mBinding.ivPhotoAlbum.clearAll();
            mBinding.ivPhotoAlbum.setNetworkPhotoList(updatePhotoInfos);
        }
    }

    private void getUserInfo(boolean isShowLoading) {
        if (mPresenter == null) {
            return;
        }
        Map<String, Object> params = new HashMap<>();
        params.put("toUserId", userId);
        mPresenter.addGet2(BaseRequestApi.URL_INDIVIDUALCENTER_PERSONALCENTER, params, new ICallback<UserInfo>(isShowLoading) {
            @Override
            public void onSuccess(UserInfo bean) {
                setData(bean);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    private void setData(UserInfo bean) {
        if (bean != null) {
            mBinding.tvYear.setText(bean.getBirthday());
            mBinding.tvRenzheng.setText(bean.getIsCertification() == 1 ? "已认证" : "未认证");
            mBinding.ivRenzheng.setVisibility(bean.getIsCertification() == 1 ? View.VISIBLE : View.GONE);
            String stature = bean.getStature();// 身高
            String weight = bean.getWeight();// 体重
            String speciality = bean.getSpeciality();// 兴趣
            String starSign = bean.getStarSign();// 星座
            List<String> userLabel = new ArrayList<>();
            if (ObjectUtils.isNotEmpty(starSign)) {
                userLabel.add(starSign);
            }
            if (ObjectUtils.isNotEmpty(stature)) {
                userLabel.add(String.format("身高：%scm", stature));
            }
            if (ObjectUtils.isNotEmpty(weight)) {
                userLabel.add(String.format("体重：%skg", weight));
            }
            if (ObjectUtils.isNotEmpty(speciality)) {
                userLabel.add(String.format("擅长：%s", speciality));
            }
            if (ObjectUtils.isNotEmpty(userLabel)) {
                mBinding.labelsPeopleInfo.setLabels(userLabel);
            }
            String friendInfo = bean.getInterestTagNames();
            if (!TextUtils.isEmpty(friendInfo)) {
                mBinding.labelsFriends.setVisibility(View.VISIBLE);
                String[] split = friendInfo.split(",");
                if (ObjectUtils.isNotEmpty(split)) {
                    mBinding.labelsFriends.setLabels(Arrays.asList(split));
                }
            } else {
                mBinding.labelsFriends.setVisibility(View.INVISIBLE);
            }
            List<UserInfo.ImageList> imageList = bean.getImageList();
            if (AccountManger.getInstance().getUserInfo().getUserId().equals(userId)) {
                showAlbum(imageList);
            } else {
                if (imageList == null) {
                    imageList = new ArrayList<>();
                }
                if(userPhotoAdapter!=null){
//                    userPhotoAdapter.setList(imageList);
                }
            }
        }
    }
}
