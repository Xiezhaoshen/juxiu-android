package com.benben.frame.user.activity;

import android.content.Context;
import android.content.Intent;

import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.user.R;
import com.benben.frame.user.bean.AuthenticationBean;
import com.benben.frame.user.bean.CertificationBean;
import com.benben.frame.user.databinding.ActivityCertificationInfoLayoutBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.benben.widget.pictureshow.BigImageUtils;
import com.blankj.utilcode.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/11/16
 * Time: 11:49
 * 项目名称：基础框架
 * 类名称：CertificationInfoActivity
 */
public class CertificationInfoActivity extends BaseMVPActivity<ActivityCertificationInfoLayoutBinding> {


    public static void toIntent(Context context) {
        Intent intent = new Intent(context, CertificationInfoActivity.class);
        context.startActivity(intent);
    }


    @Override
    protected int onLayoutId() {
        return R.layout.activity_certification_info_layout;
    }

    /* 选择的身份证  */
    private int selectPosition;

    /*是否重新提交*/
    private boolean isReset = false;
    private boolean isSubmiting = false;

    @Override
    protected void onInitView() {
        getCertification();
    }

    private void getCertification() {
        mPresenter.addPost2(BaseRequestApi.URL_REAL_CERT_INFO, new ICallback<CertificationBean>() {
            @Override
            public void onSuccess(CertificationBean response) {
                String realName = response.getRealName();
                StringBuilder sbRealName = new StringBuilder();
                for (int i = 0; i < realName.length(); i++) {
                    if (i == 0 || i == realName.length() - 1) {
                        sbRealName.append(realName.substring(i, i + 1));
                    } else {
                        sbRealName.append("*");
                    }
                }

                mBinding.tvName.setText(sbRealName.toString());
                String phone = response.getMobile();
                StringBuilder sbPhone = new StringBuilder();
                for (int i = 0; i < phone.length(); i++) {
                    if (i > 2 && i < 7) {
                        sbPhone.append("*");
                    } else {
                        sbPhone.append(phone.substring(i, i + 1));
                    }
                }
                mBinding.tvPhone.setText(sbPhone.toString());

                StringBuilder sbCardNum = new StringBuilder();
                String cardNum = response.getCardNum();
                if (StringUtils.isEmpty(cardNum)) {
                    sbCardNum.append("");
                } else {
                    if (cardNum.length() > 2) {
                        sbCardNum.append(cardNum.substring(0, 1));
                        for (int i = 1; i < cardNum.length() - 1; i++) {
                            sbCardNum.append("*");
                        }
                        sbCardNum.append(cardNum.substring(cardNum.length() - 1, cardNum.length()));
                    }else{
                        sbCardNum.append(cardNum);
                    }
                }

                mBinding.tvIdCard.setText(sbCardNum.toString());
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });

    }

    @Override

    protected void onEvent() {
//        click(mBinding.ivIdCardBack,o -> {
//            List<String> list = new ArrayList<>();
//            list.add(mBinding.getAuthenticationBean().getIdCardSide());
//            BigImageUtils.showBigImage(this,0,list);
//        });
//        click(mBinding.ivIdCardFront,o -> {
//            List<String> list = new ArrayList<>();
//            list.add(mBinding.getAuthenticationBean().getIdCardFront());
//            BigImageUtils.showBigImage(this,0,list);
//        });
//    }
    }


//    public void setData(AuthenticationBean response) {
//        mBinding.setAuthenticationBean(response != null ? response : new AuthenticationBean());
//    }

    @Override
    public void onError() {
        super.onError();
    }
}
