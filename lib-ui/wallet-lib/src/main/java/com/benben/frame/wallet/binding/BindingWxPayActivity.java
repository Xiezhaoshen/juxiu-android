package com.benben.frame.wallet.binding;

import static com.benben.basecommon.bean.MessageEvent.BIND_WITHDRAW_ACCOUNT;

import android.text.TextUtils;
import android.util.ArrayMap;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.frame.wallet.WalletRequestApi;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.upload.IUploadView;
import com.benben.frame.base.upload.UpLoadPresenter;
import com.benben.frame.wallet.bean.AccountBean;
import com.benben.frame.wallet.bean.BindingAccDetailsBean;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.benben.basecommon.BenBenTools;
import com.benben.frame.base.BaseRequest.CodePresenter;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.databinding.ActivityBindingWxPayBinding;
import com.benben.widget.selectimageview.UpdatePhotoInfo;

import org.greenrobot.eventbus.EventBus;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * @Author yangxin
 * @Description 绑定微信收款码
 * @CreateTime 2021/6/29 9:53
 * @E-Mail try2017yx@163.com
 * @Version 1.0
 */
@Route(path = RoutePathCommon.ACTIVITY_BINDING_WX_PAY)
public class BindingWxPayActivity extends BaseMVPActivity<ActivityBindingWxPayBinding> implements IUploadView {

    private String          qrCode = "";
    private UpdatePhotoInfo photoInfo;
    private String          imgUrl;
    UpLoadPresenter upLoadPresenter;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_binding_wx_pay;
    }

    @Override
    protected void onInitView() {
        upLoadPresenter = new UpLoadPresenter();
        upLoadPresenter.setBaseView(this);
        upLoadPresenter.setContext(this);
        if (mBinding.tvPhone != null) {
            mBinding.tvPhone.setText(BenBenTools.encryptionPhone(AccountManger.getInstance().getUserInfo().userPhone()));
        }
        CodePresenter.getInstance().init(mPresenter, mBinding.edtCode, mBinding.tvCode);
        getBindInfo();
    }

    @Override
    protected void onEvent() {
        click(mBinding.tvCode, o -> {
            CodePresenter.getInstance().codeRequest(AccountManger.getInstance().getUserInfo().userPhone(), "11");
        });

        click(mBinding.tvConfirm, o -> {
            submit();
        });
    }

    private void submit() {
        String name = mBinding.etName.getText().toString();
        String code = mBinding.edtCode.getText().toString().trim();
        String account = mBinding.etAccount.getText().toString().trim();

        if (BenBenTools.isStringEmpty(mBinding.edtCode.getText().toString())) {
            toast(getResources().getString(R.string.please_enter_verification_code));
            return;
        }
        if (TextUtils.isEmpty(name)) {
            toast(mBinding.etName.getHint().toString());
            return;
        }
        if (TextUtils.isEmpty(code)) {
            toast(mBinding.edtCode.getHint().toString());
            return;
        }
        //        if (TextUtils.isEmpty(account)) {
        //            toast(mBinding.etAccount.getHint().toString());
        //            return;
        //        }
        List<String> selectsImageList = mBinding.ivCodeImg.getSelectsImageList();
        List<String> netList = mBinding.ivCodeImg.getNetList();
        if (netList.size() == 0 && selectsImageList.size() == 0) {
            toast(getResources().getString(R.string.please_upload_wx_code));
            return;
        }
        if (selectsImageList.size() > 0) {
            upLoadPresenter.upload(selectsImageList);
        } else {
            submitData();
        }
    }

    private void submitData() {
        Map<String, Object> params = new HashMap<>();
        params.put("mobile", AccountManger.getInstance().getUserInfo().getMobile());
        params.put("accountName", mBinding.etName.getText().toString());
        params.put("captcha", mBinding.edtCode.getText().toString());
        params.put("qrCode", qrCode);
        params.put("type", "2");

        mPresenter.addPost2(WalletRequestApi.URL_BINDING_PAY, params, new ICallback<String>(false) {
            @Override
            public void onSuccess(String response) {
                toast(getResources().getString(R.string.binding_success));
                EventBus.getDefault().post(new MessageEvent(BIND_WITHDRAW_ACCOUNT));
                finish();

            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    private void getBindInfo() {
        Map<String, Object> params = new ArrayMap<>();
        mPresenter.addGet2(BaseRequestApi.URL_WALLET, params, new ICallback<BindingAccDetailsBean>() {
            @Override
            public void onSuccess(BindingAccDetailsBean response) {
                qrCode = response.getWxQrCode();
                mBinding.etName.setText(response.getWxName());
                if (!TextUtils.isEmpty(response.getWxQrCode()))
                    mBinding.ivCodeImg.setNetworkUrl(response.getWxQrCode());
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }


    @Override
    public void setUploadPaths(List<String> path) {
        qrCode = path.get(0);
        submitData();
    }

}
