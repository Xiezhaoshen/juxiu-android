package com.example.family_lib.activity;

import android.view.View;

import com.allen.library.helper.ShapeBuilder;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.frame.base.upload.IUploadView;
import com.benben.frame.base.upload.UpLoadPresenter;
import com.benben.frame.base.utils.StringUtils;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.picture.selectgvimage.picture.ImageLoaderUtils;
import com.benben.picture.selectgvimage.picture.PictureSelectorTools;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.example.family_lib.FamilyPresenter;
import com.example.family_lib.FamilyRequestApi;
import com.example.family_lib.R;
import com.example.family_lib.bean.FamilyApplyBean;
import com.example.family_lib.databinding.ActivityFamilyCreateBinding;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnResultCallbackListener;
import com.tencent.qcloud.tuicore.util.ToastUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 公会审核结果
 */
public class FamilyResultActivity extends BaseMVPActivity<ActivityFamilyCreateBinding> {
    private UpLoadPresenter mLoadPresenter;
    private FamilyPresenter mPresenter;
    private boolean isEdit = false;
    private String pictureStr;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_family_create;
    }

    @Override
    protected void onInitView() {
        setCenterTitle("公会");
        mBinding.etContent.setEnabled(false);
        mBinding.etName.setEnabled(false);
        mBinding.etPeopleNumber.setEnabled(false);
        mBinding.etUserName.setEnabled(false);
        mBinding.etUserPhone.setEnabled(false);
        mBinding.ivCamera.setVisibility(View.GONE);
        mBinding.etType.setEnabled(false);
        mBinding.ivHeader.setEnabled(false);
        mBinding.tvSubmit.setVisibility(View.GONE);
        getFamilyInfo();
        initPresenter();
    }

    @Override
    protected void onEvent() {
        mBinding.ivHeader.setOnClickListener(v -> {
            AppDialogUtils.selectorHeadPicture(this, new OnResultCallbackListener<LocalMedia>() {
                @Override
                public void onResult(ArrayList<LocalMedia> pathList) {
                    List<String> pictureStrList = PictureSelectorTools.getPictureStrList(pathList);
                    //封装的图片请求
                    if (pictureStrList != null && pictureStrList.size() > 0) {
                        pictureStr = pictureStrList.get(0);
                        ImageLoaderUtils.display(getBaseContext(), mBinding.ivHeader, pictureStr);

                        List<String> list = new ArrayList<>();
                        list.add(pictureStr);
                        mLoadPresenter.upload(list);
                    }
                }

                @Override
                public void onCancel() {

                }
            });
        });
        mBinding.tvSubmit.setOnClickListener(v -> {
            if (!isEdit) {
                isEdit = true;
                mBinding.tvSubmit.setText("重新提交");
                mBinding.etContent.setEnabled(true);
                mBinding.etName.setEnabled(true);
                mBinding.etPeopleNumber.setEnabled(true);
                mBinding.etUserName.setEnabled(true);
                mBinding.etUserPhone.setEnabled(true);
                mBinding.ivHeader.setEnabled(true);
                mBinding.llExamStatus.setVisibility(View.GONE);
                return;
            }
            String name = mBinding.etName.getText().toString().trim();
            String content = mBinding.etContent.getText().toString();
            String peopleNumber = mBinding.etPeopleNumber.getText().toString();
            String userName = mBinding.etUserName.getText().toString();
            String userPhone = mBinding.etUserPhone.getText().toString();

            if (StringUtils.isEmpty(pictureStr)) {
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

            if (pictureStr.contains("http")) {
                mPresenter.getFamilyCreate(pictureStr, name, peopleNumber, userName, userPhone, content);
                return;
            }
            List<String> list = new ArrayList<>();
            list.add(pictureStr);
            mLoadPresenter.upload(list);
        });
    }

    public void getFamilyInfo() {
        Map<String, Object> params = new HashMap<>();
        ProRequest.get(mActivity).setUrl(FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_INFO_PROGRESS))
                .addParams(params)
                .build().getAsync(true, new ICallback<FamilyApplyBean>() {
                    @Override
                    public void onSuccess(FamilyApplyBean response) {
                        if (response == null) {
                            return;
                        }
                        setData(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }

    private void setData(FamilyApplyBean bean) {
        if (bean == null) {
            return;
        }
        mBinding.etType.setText(bean.getType() == 1 ? "视频公会" : "音频公会");
        pictureStr = bean.getAvatar();
        ImageLoader.loadNetImage(mActivity, pictureStr, R.mipmap.ava_default, mBinding.ivHeader);
        int status = bean.getStatus();
        mBinding.llExamStatus.setVisibility(View.VISIBLE);
        ShapeBuilder builder = mBinding.llExamStatus.getShapeBuilder();
        if (ObjectUtils.isEmpty(builder)) {
            builder = new ShapeBuilder();
        }
        builder.setShapeCornersRadius(SizeUtils.dp2px(8));
        //状态（0审核中 1审核通过 2审核拒绝）
        if (status == 0) {//审核中
            mBinding.tvExamStatus.setText("审核中");
            builder.setShapeSolidColor(ColorUtils.getColor(R.color.color_FFBF6D_20));
            mBinding.tvExamStatus.setTextColor(ColorUtils.getColor(R.color.color_FF8F00));
            mBinding.ivExamStatus.setImageResource(R.mipmap.ic_exam_progress);
        } else if (status == 1) {//审核通过
            mBinding.tvExamStatus.setText("审核通过");
            builder.setShapeSolidColor(ColorUtils.getColor(R.color.color_07C160_10));
            mBinding.tvExamStatus.setTextColor(ColorUtils.getColor(R.color.color_07C160));
            mBinding.ivExamStatus.setImageResource(R.mipmap.ic_exam_success);
        } else if (status == 2) {//审核失败
            mBinding.tvReason.setVisibility(View.VISIBLE);
            mBinding.tvExamStatus.setText("审核未通过");
            builder.setShapeSolidColor(ColorUtils.getColor(R.color.color_E74A49_10));
            mBinding.tvExamStatus.setTextColor(ColorUtils.getColor(R.color.color_E74A49));
            mBinding.ivExamStatus.setImageResource(R.mipmap.ic_exam_fail);
            mBinding.tvReason.setText(String.format("拒绝原因：%s", bean.getRefusalCause()));


            isEdit = false;

            mBinding.tvSubmit.setVisibility(View.VISIBLE);
            mBinding.tvSubmit.setText("重新编辑");
        }
        builder.into(mBinding.llExamStatus);
        String name = bean.getName();
        mBinding.etName.setText(name);
        int memberNum = bean.getAnchorNum();
        mBinding.etPeopleNumber.setText(String.format("%s", memberNum));
        String linkman = bean.getLinkman();
        mBinding.etUserName.setText(linkman);
        String contactWay = bean.getContactWay();
        mBinding.etUserPhone.setText(contactWay);
        String introduce = bean.getIntro();
        mBinding.etContent.setText(introduce);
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
                finish();
                getFamilyInfo();
            }
        });
    }
}
