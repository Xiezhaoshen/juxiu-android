package com.benben.frame.user.activity;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;

import androidx.annotation.NonNull;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.frame.LoginRequestApi;
import com.benben.frame.base.BaseRequest.CodePresenter;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.upload.IUploadView;
import com.benben.frame.base.upload.UpLoadPresenter;
import com.benben.frame.user.R;
import com.benben.frame.user.bean.AuthenticationBean;
import com.benben.frame.user.databinding.ActivityCertificationLayoutBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.benben.picture.selectgvimage.picture.PictureSelectorTools;
import com.benben.utils.AppDialogUtils;
import com.benben.basecommon.BenBenTools;
import com.benben.utils.PerMissionMannger;
import com.benben.utils.PermissionToolUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.github.gzuliyujiang.wheelpicker.contract.OnAddressPickedListener;
import com.github.gzuliyujiang.wheelpicker.entity.CityEntity;
import com.github.gzuliyujiang.wheelpicker.entity.CountyEntity;
import com.github.gzuliyujiang.wheelpicker.entity.ProvinceEntity;
import com.hjq.permissions.OnPermissionCallback;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnResultCallbackListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * author : yzhg
 * 包名: com.benben.cheerup.activity.certification
 * 时间: 2023-09-19 18:37
 * 描述：实名认证页面
 */
@Route(path = RoutePathCommon.ACTIVITY_CERTIFICATION)
public class CertificationActivity extends BaseMVPActivity<ActivityCertificationLayoutBinding> implements  IUploadView {
    UpLoadPresenter upLoadPresenter;
    private boolean isAgree;

    public static void toIntent(Context context) {
        Intent intent = new Intent(context, CertificationActivity.class);
        context.startActivity(intent);
    }


    @Override
    protected int onLayoutId() {
        return R.layout.activity_certification_layout;
    }

    /* 选择的身份证  */
    private int selectPosition;

    /*是否重新提交*/
    private boolean isReset = false;
    private boolean isSubmiting = false;

    @Override
    protected void onInitView() {

        CodePresenter.getInstance().init(mPresenter, mBinding.etCode, mBinding.tvGetCode);


        mBinding.setDefaultImage(R.mipmap.ic_card_add);
        //默认身份证照片
        mBinding.ivIdCardBack.setImageResource(R.mipmap.ic_card_add);
        mBinding.ivIdCardFront.setImageResource(R.mipmap.ic_card_add);
        mBinding.setAuthenticationBean(new AuthenticationBean());
        upLoadPresenter = new UpLoadPresenter();
        upLoadPresenter.setBaseView(this);
        upLoadPresenter.setContext(this);
        mBinding.setAuthenticationBean(new AuthenticationBean());
        mBinding.setEnabled(true);
        //选择身份证反面
        click(mBinding.ivIdCardFront, o -> {
            boolean enabled = mBinding.getEnabled();
            if (!enabled) {
                return;
            }
            selectPosition = 0;

            PermissionToolUtils.getInstance().requestPicture(CertificationActivity.this, SelectMimeType.ofImage(), new OnPermissionCallback() {
                @Override
                public void onGranted(@NonNull List<String> permissions, boolean allGranted) {
                    if(allGranted) {
                        PermissionToolUtils.getInstance().putOpenPicture(true);
                        PictureSelectorTools.goPhotoAlbumActivity(CertificationActivity.this, SelectMimeType.ofImage(), 1, null, picTrueSelectListener);
                    }
                }
                @Override
                public void onDenied(@NonNull List<String> permissions, boolean doNotAskAgain) {
                    if(doNotAskAgain) PerMissionMannger.goToSetting(CertificationActivity.this);
                }
            });


        });
        //选择身份证正面
        click(mBinding.ivIdCardBack, o -> {
            boolean enabled = mBinding.getEnabled();
            if (!enabled) {
                return;
            }
            selectPosition = 1;

            PermissionToolUtils.getInstance().requestPicture(CertificationActivity.this, SelectMimeType.ofImage(), new OnPermissionCallback() {
                @Override
                public void onGranted(@NonNull List<String> permissions, boolean allGranted) {
                    if(allGranted) {
                        PermissionToolUtils.getInstance().putOpenPicture(true);
                        PictureSelectorTools.goPhotoAlbumActivity(CertificationActivity.this, SelectMimeType.ofImage(), 1, null, picTrueSelectListener);
                    }
                }
                @Override
                public void onDenied(@NonNull List<String> permissions, boolean doNotAskAgain) {
                    if(doNotAskAgain) PerMissionMannger.goToSetting(CertificationActivity.this);
                }
            });

        });
        click(mBinding.tvAddress,o -> {
            AppDialogUtils.showAddressDialog(this, new OnAddressPickedListener() {
                @Override
                public void onAddressPicked(ProvinceEntity province, CityEntity city, CountyEntity county) {
                    mBinding.getAuthenticationBean().setProvince(province.getName());
                    mBinding.getAuthenticationBean().setCity(city.getName());
                    mBinding.getAuthenticationBean().setCounty(county.getName());
                }
            });
        });
        //获取实名认证接口
        requestAuthentication();

        //提交实名认证
        click(mBinding.butSubmit, o -> submitAuthentication());

        getCertification();

        click(mBinding.llAgree,o -> {
            showAgree();
        });


        click(mBinding.ivIdMy,o -> {

            selectPosition = 2;

            PermissionToolUtils.getInstance().requestCamera(CertificationActivity.this, new OnPermissionCallback() {
                @Override
                public void onGranted(@NonNull List<String> permissions, boolean allGranted) {
                    if (allGranted) {
                        PictureSelectorTools.goTakePhotosNoActivity(CertificationActivity.this, 1 , picTrueSelectListener);
                        PermissionToolUtils.getInstance().putOpenCamera(true);
                    }
                }

                @Override
                public void onDenied(@NonNull List<String> permissions, boolean doNotAskAgain) {
                    if(doNotAskAgain) PerMissionMannger.goToSetting(CertificationActivity.this);
                }
            });
        });

    }

    private void getCertification() {

    }

    private void showAgree() {
        isAgree = !isAgree;
        mBinding.ivAgree.setImageResource(isAgree?R.mipmap.ic_check:R.mipmap.ic_check_no);
    }

    private void requestAuthentication() {

    }

    private void submitAuthentication() {
//            if(!isAgree){
//                toast("请阅读并同意《实名认证协议》");
//                return;
//            }
        //判空
        AuthenticationBean authenticationBean = mBinding.getAuthenticationBean();
        if (authenticationBean == null) return;

        if (TextUtils.isEmpty(authenticationBean.getRealName())) {
            toast(mBinding.etInputName.getHint().toString());
            return;
        }
        if (TextUtils.isEmpty(authenticationBean.getRealMobile())) {
            toast(mBinding.etInputPhone.getHint().toString());
            return;
        }
        if (!BenBenTools.phoneCheck(authenticationBean.getRealMobile())) {
            toast("电话号码格式不正确");
            return;
        }

        if (TextUtils.isEmpty(authenticationBean.getCode())) {
            toast(mBinding.etCode.getHint().toString());
            return;
        }
        if (TextUtils.isEmpty(authenticationBean.getIdCard())) {
            toast(mBinding.etInputIdCard.getHint().toString());
            return;
        }

        if (TextUtils.isEmpty(authenticationBean.getIdCardFront())) {
            toast("请选择身份证正面照片");
            return;
        }
        if (TextUtils.isEmpty(authenticationBean.getIdCardSide())) {
            toast("请选择身份证反面照片");
            return;
        }
        List<String> list = new ArrayList<>();

        if (!authenticationBean.getIdCardSide().contains("http")){
            if(authenticationBean.isIdCardFrontLocation())list.add(authenticationBean.getIdCardSide());
            if(authenticationBean.isIdCardFrontLocation())list.add(authenticationBean.getIdCardFront());
            if(authenticationBean.isCardHandLocation())list.add(authenticationBean.getCardHand());
        }
        if(list.size()>0){
            upLoadPresenter.upload(list);
        }else {
            submit(authenticationBean);
        }
    }

    private void submit(AuthenticationBean authenticationBean) {

        Map<String, Object> params = new HashMap<>();
        params.put("mobile", authenticationBean.getRealMobile());
        params.put("captcha", authenticationBean.getCode());
        params.put("realName",authenticationBean.getRealName());
        params.put("cardBack", authenticationBean.getIdCardSide());
        params.put("cardFront",authenticationBean.getIdCardFront());
        params.put("cardNum",authenticationBean.getIdCard());
        params.put("cardHand",authenticationBean.getCardHand());
        mPresenter.addJsonPost2(LoginRequestApi.URL_ID_APPLY, params, new ICallback<String>() {
            @Override
            public void onSuccess(String response) {
                routeActivity(RoutePathCommon.ACTIVITY_CERTIFICATION_RESULT);
                finish();
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });

    }

    private OnResultCallbackListener<LocalMedia> picTrueSelectListener = new OnResultCallbackListener<LocalMedia>() {
        @Override
        public void onResult(ArrayList<LocalMedia> result) {

            if (result != null && result.size() > 0) {
                String pictureStrList = PictureSelectorTools.getPictureStrList(result.get(0));
                AuthenticationBean authenticationBean = mBinding.getAuthenticationBean();
                if (authenticationBean == null) return;
                if (selectPosition == 0) {
                    authenticationBean.setIdCardFrontLocation(true);
                    authenticationBean.setIdCardFront(pictureStrList);
                } else if (selectPosition == 1){
                    authenticationBean.setIdCardSideLocation(true);
                    authenticationBean.setIdCardSide(pictureStrList);
                } else if (selectPosition == 2) {
                    authenticationBean.setCardHandLocation(true);
                    authenticationBean.setCardHand(pictureStrList);
                }
            } else {
                toast("选择图片失败");
            }
        }

        @Override
        public void onCancel() {

        }
    };


    @Override

    protected void onEvent() {
        mBinding.tvGetCode.setOnClickListener(v -> {
            String phone = mBinding.etInputPhone.getText().toString();
            //校验内容为空
            if (TextUtils.isEmpty(phone)) {
                ToastUtils.showShort("请输入手机号");
                return ;
            }

            if (!BenBenTools.phoneCheck(phone)) {
                ToastUtils.showShort(getResources().getString(com.benben.frame.base.R.string.phone_error));
                return ;
            }

            CodePresenter.getInstance().codeRequest(phone, "11");
        });
    }

    @Override
    public void setUploadPaths(List<String> path) {
        //判空
        AuthenticationBean authenticationBean = mBinding.getAuthenticationBean();
        if(path.size()==3){
            authenticationBean.setIdCardSide(path.get(0));
            authenticationBean.setIdCardFront(path.get(1));
            authenticationBean.setCardHand(path.get(2));
        }else {
            if(authenticationBean.isIdCardFrontLocation()) authenticationBean.setIdCardFront(path.get(0));
            if(authenticationBean.isIdCardSideLocation()) authenticationBean.setIdCardSide(path.get(0));
            if(authenticationBean.isCardHandLocation()) authenticationBean.setCardHand(path.get(0));
        }

        submit(authenticationBean);
    }


    public void success() {
        openActivity(CertificationResultActivity.class);
        finish();
    }

    public void setData(AuthenticationBean response) {
        mBinding.setAuthenticationBean(response!=null?response:new AuthenticationBean());
    }

    @Override
    public void onError() {
        super.onError();
    }
}
