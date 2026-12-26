package com.phyl.app.frame.pop;

import android.content.Context;

import androidx.annotation.NonNull;

import com.alibaba.android.arouter.launcher.ARouter;
import com.benben.basecommon.common.BigDecimalUtils;
import com.benben.dialog.CommonDialog;
import com.phyl.app.R;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.manager.AccountManger;
import com.phyl.app.frame.bean.CoupleDetailsBean;
import com.phyl.app.databinding.DialogPayBottomBinding;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ActivityUtils;
import com.lxj.xpopup.core.BottomPopupView;

public class PayRoseDialog extends BottomPopupView {

    private final CoupleDetailsBean detailsBean;
    private com.phyl.app.databinding.DialogPayBottomBinding mBinding;
    private OnRefreshDataListener listener;

    public PayRoseDialog(@NonNull Context context, CoupleDetailsBean detailsBean) {
        super(context);
        this.detailsBean = detailsBean;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.dialog_pay_bottom;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = DialogPayBottomBinding.bind(getPopupImplView());
        if (detailsBean != null) {
            String grade = detailsBean.getGrade();//情侣等级 1黄金情侣 2白金情侣 3星钻情侣
            String toUserId = detailsBean.getToUserId();
            String liftRoseNum = "0";
            if (AccountManger.getInstance().getUserId().equals(toUserId)) {
                liftRoseNum = detailsBean.getLiftRoseNum();
            } else {
                liftRoseNum = detailsBean.getToLiftRoseNum();
            }
            mBinding.tvPayRoesNum.setText(liftRoseNum + "（支）");
            if ("1".equals(grade)) {
                mBinding.tvPayInfo.setText("解除「黄金情侣」关系需要支付");
            } else if ("2".equals(grade)) {
                mBinding.tvPayInfo.setText("解除「白金情侣」关系需要支付");
            } else if ("3".equals(grade)) {
                mBinding.tvPayInfo.setText("解除「星钻情侣」关系需要支付");
            }
        }
        initEvent();
    }

    private void initEvent() {
        mBinding.flClose.setOnClickListener(v -> dismiss());
        mBinding.tvPayRose.setOnClickListener(v -> {
            AppDialogUtils.showTwoBTDialog("温馨提示", "解除CP后，此操作不可恢复", "取消", "确定", new CommonDialog.OnClickListener() {
                @Override
                public void leftOnClick() {

                }

                @Override
                public void rightOnClick() {
                    checkGirlRelieveCp(true);
                }
            });
        });
        checkGirlRelieveCp(false);
    }

    /*
     * 解除情侣星币校验
     */
    private void checkGirlRelieveCp(boolean isShow) {
        if (detailsBean == null) {
            return;
        }

        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ROOM_GET_USER_ROSE_NUM))
                .build().postAsync(new ICallback<Long>() {
                    @Override
                    public void onSuccess(Long response) {
                        if (isShow) {
                            String liftRoseNum = detailsBean.getLiftRoseNum();
                            int compare = BigDecimalUtils.compare(liftRoseNum, String.valueOf(response));
                            if (compare == 1) {
                                AppDialogUtils.showTwoBTDialog("提示", "您的星币不足，请充值", "取消", "去充值", new CommonDialog.OnClickListener() {
                                    @Override
                                    public void leftOnClick() {

                                    }

                                    @Override
                                    public void rightOnClick() {
                                        ARouter.getInstance().build(RoutePathCommon.ACTIVITY_RECHARGE)
                                                .navigation();
                                        dismiss();
                                    }
                                });
                            } else {
                                girlRelieveCp();
                            }
                        } else {
                            mBinding.tvRoseNum.setText(String.valueOf(response));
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
                        AppDialogUtils.showOneBTDialog("温馨提示", "成功解除情侣关系", "确定", new CommonDialog.OnClickListener() {
                            @Override
                            public void leftOnClick() {


                            }

                            @Override
                            public void rightOnClick() {
                                if (listener != null) {
                                    listener.onRefreshData();
                                }
                                PayRoseDialog.this.dismiss();
                            }
                        });
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    public void setOnRefreshDataListener(OnRefreshDataListener listener) {
        this.listener = listener;
    }

    public interface OnRefreshDataListener {
        void onRefreshData();
    }
}
