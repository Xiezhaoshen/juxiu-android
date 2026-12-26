package com.phyl.app.frame.ui.mine.activity;

import android.view.View;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.basecommon.common.BigDecimalUtils;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.dialog.CommonDialog;
import com.phyl.app.R;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.commonRequest.AgreementUtils;
import com.benben.frame.base.manager.AccountManger;
import com.phyl.app.frame.bean.CoupleDetailsBean;
import com.phyl.app.databinding.ActivityMyCoupleBinding;
import com.phyl.app.frame.pop.PayRoseDialog;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.XPopup;

import java.util.HashMap;
import java.util.Map;

/**
 * 我的情侣
 */
@Route(path = RoutePathCommon.ACTIVITY_CP)
public class MyCoupleActivity extends BaseMVPActivity<ActivityMyCoupleBinding> {

    private String toUserId;
    private CoupleDetailsBean detailsBean;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_my_couple;
    }

    @Override
    protected void onInitView() {
        toUserId = getIntent().getStringExtra("userId");
        if (ObjectUtils.isEmpty(toUserId)) {
            ToastUtils.showShort("用户id不能为空");
        }
        getCoupleDetails();
    }

    @Override
    protected void onEvent() {
        mBinding.tvRelieve.setOnClickListener(v -> {
            if (detailsBean != null) {
                String toUserId = detailsBean.getToUserId();
                String liftRoseNum = "0";
                if (AccountManger.getInstance().getUserId().equals(toUserId)) {
                    liftRoseNum = detailsBean.getLiftRoseNum();
                } else {
                    liftRoseNum = detailsBean.getToLiftRoseNum();
                }
                if (BigDecimalUtils.compare(liftRoseNum, "0") > 0) {
                    PayRoseDialog payRoseDialog = new PayRoseDialog(v.getContext(), detailsBean);
                    payRoseDialog.setOnRefreshDataListener(this::getCoupleDetails);
                    new XPopup.Builder(v.getContext()).asCustom(payRoseDialog).show();
                } else {
                    AppDialogUtils.showTwoBTDialog("温馨提示", "解除CP后，此操作不可恢复", "取消", "确定", new CommonDialog.OnClickListener() {
                        @Override
                        public void leftOnClick() {

                        }

                        @Override
                        public void rightOnClick() {
                            girlRelieveCp();
                        }
                    });
                }

            }
        });
        mBinding.ivCoupleRule.setOnClickListener(v -> AgreementUtils.getConfig(MyCoupleActivity.this, "规则", 29));
    }

    private void getCoupleDetails() {
        Map<String, Object> params = new HashMap<>();
        if (ObjectUtils.isNotEmpty(toUserId)) {
            params.put("toUserId", toUserId);
        }
        mPresenter.addGet2(BaseRequestApi.URL_USER_CP_GET_CP_MESSAGE, params, new ICallback<CoupleDetailsBean>() {
            @Override
            public void onSuccess(CoupleDetailsBean response) {
                detailsBean = response;
                if (ObjectUtils.isEmpty(response)) {
                    mBinding.tvUserNameLeft.setText(AccountManger.getInstance().getUserName());
                    ImageLoader.loadNetImage(mBinding.ivUserAvatarLeft.getContext(), AccountManger.getInstance().getUserInfo().getAvatar(), R.mipmap.ava_default, mBinding.ivUserAvatarLeft);
                    mBinding.tvUserIdLeft.setText(String.format("ID:%s", AccountManger.getInstance().getUserInfo().getShowId()));
                    mBinding.clInfo.setVisibility(View.GONE);
                    mBinding.tvRelieve.setVisibility(View.GONE);
                    mBinding.ivUserAvatarRight.setImageResource(R.mipmap.ava_default);
                    mBinding.tvUserNameRight.setText("虚位以待");
                    mBinding.llPrettyNumberRight.setVisibility(View.GONE);
                    mBinding.tvUserIdRight.setVisibility(View.GONE);
                    mBinding.tvPrettyNumberRight.setText("");
                } else {
                    String toUserShowId = response.getToUserShowId();
                    if (ObjectUtils.isNotEmpty(toUserShowId)) {
                        mBinding.tvUserIdRight.setText("ID:" + toUserShowId);
                        mBinding.llPrettyNumberRight.setVisibility(View.GONE);
                        mBinding.tvUserIdRight.setVisibility(View.VISIBLE);
                    } else {
                        //                        mBinding.tvPrettyNumberLeft.setText(userShowId);
                        ImageLoader.loadNetImage(mBinding.ivPrettyBgRight.getContext(), "", mBinding.ivPrettyBgRight);
                        mBinding.llPrettyNumberRight.setVisibility(View.VISIBLE);
                        mBinding.tvUserIdRight.setVisibility(View.GONE);
                    }
                    String toUserAvatar = response.getToUserAvatar();
                    ImageLoader.loadNetImage(mBinding.ivUserAvatarRight.getContext(), toUserAvatar, R.mipmap.ava_default, mBinding.ivUserAvatarRight);

                    String userShowId = response.getUserShowId();
                    if (ObjectUtils.isNotEmpty(userShowId)) {
                        mBinding.tvUserIdLeft.setText("ID:" + userShowId);
                        mBinding.llPrettyNumberLeft.setVisibility(View.GONE);
                        mBinding.tvUserIdLeft.setVisibility(View.VISIBLE);
                    } else {
//                        mBinding.tvPrettyNumberLeft.setText(userShowId);
                        ImageLoader.loadNetImage(mBinding.ivPrettyBgLeft.getContext(), "", mBinding.ivPrettyBgLeft);
                        mBinding.llPrettyNumberLeft.setVisibility(View.VISIBLE);
                        mBinding.tvUserIdLeft.setVisibility(View.GONE);
                    }
                    String userAvatar = response.getUserAvatar();
                    ImageLoader.loadNetImage(mBinding.ivUserAvatarRight.getContext(), userAvatar, R.mipmap.ava_default, mBinding.ivUserAvatarLeft);

                    mBinding.clInfo.setVisibility(View.VISIBLE);
                    mBinding.tvRelieve.setVisibility(View.VISIBLE);

                    mBinding.tvInfoNameLeft.setText(response.getUserName());
                    mBinding.tvInfoNameRight.setText(response.getToUserName());
                    mBinding.tvUserNameLeft.setText(response.getUserName());
                    mBinding.tvUserNameRight.setText(response.getToUserName());

                    mBinding.tvCoupleInfoDuration.setText(String.format("相伴 %s 天", response.getCpDayNum()));
                    mBinding.tvDay.setText(String.format("%s在一起了", response.getCreateTime()));
                    mBinding.tvExpirationDate.setText(String.format("情侣有效期至 %s", ObjectUtils.isEmpty(response.getEndTime()) ? "永久" : response.getEndTime()));
                    if (AccountManger.getInstance().getUserId().equals(toUserId)) {
                        mBinding.tvRelieve.setVisibility(View.VISIBLE);
                    } else {
                        mBinding.tvRelieve.setVisibility(View.GONE);
                    }
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }


    private void girlRelieveCp() {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_USER_CP_GIRL_RELIEVE_CP))
                .addParam("liftRoseNum", detailsBean.getLiftRoseNum())
                .build().postAsync(new ICallback<String>() {

                    @Override
                    public void onSuccess(String response) {
                        ToastUtils.showShort("解除成功");
                        getCoupleDetails();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        if ("1".equals(errorCode)) {
                            ToastUtils.showShort("解除成功");
                            getCoupleDetails();
                        }
                    }
                });
    }
}
