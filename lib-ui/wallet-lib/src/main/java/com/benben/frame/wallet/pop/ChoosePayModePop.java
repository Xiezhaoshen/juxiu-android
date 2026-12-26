package com.benben.frame.wallet.pop;

import android.content.Context;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;

import com.benben.frame.base.pop.BasePopup;
import com.benben.frame.base.utils.AuditVersionHelper;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.databinding.PopChoosePayModeBinding;
import com.blankj.utilcode.util.ToastUtils;

/**
 * 选择支付方式
 * 审核版隐藏微信 / 支付宝（商店审核）
 */
public class ChoosePayModePop extends BasePopup {

    private PopChoosePayModeBinding mBinding;
    String payType = "";
    OnItemListener listener;
    /** 审核版无可用第三方支付渠道 */
    private boolean payChannelsVisible = true;

    public ChoosePayModePop(Context context, OnItemListener listener) {
        super(context);
        this.listener = listener;

        setPopupGravity(Gravity.BOTTOM);
        setContentView(R.layout.pop_choose_pay_mode);
    }

    @Override
    public void onViewCreated(@NonNull View contentView) {
        super.onViewCreated(contentView);
        mBinding = DataBindingUtil.bind(getContentView());

        mBinding.tvConfirm.setOnClickListener(v -> {
            if (!payChannelsVisible) {
                ToastUtils.showShort("暂不支持充值");
                return;
            }
            if (TextUtils.isEmpty(payType)) {
                ToastUtils.showShort("请选择支付方式");
                return;
            }
            listener.onItemSignin(payType);
            //PayResultActivity  支付结果页面
            dismiss();
        });
        mBinding.ivClose.setOnClickListener(v -> dismiss());
        mBinding.llAlipay.setOnClickListener(v -> {
            payType = "2";
            mBinding.ivAlipay.setImageResource(R.mipmap.ic_check);
            mBinding.ivWechat.setImageResource(R.mipmap.ic_check_no);
        });
        mBinding.llWechat.setOnClickListener(v -> {
            payType = "1";
            mBinding.ivAlipay.setImageResource(R.mipmap.ic_check_no);
            mBinding.ivWechat.setImageResource(R.mipmap.ic_check);
        });
        // 默认支付宝；审核判定完成后再按显隐校正
        payType = "2";
        mBinding.ivAlipay.setImageResource(R.mipmap.ic_check);
        mBinding.ivWechat.setImageResource(R.mipmap.ic_check_no);
        applyPayChannelVisibility(false);
        AuditVersionHelper.check(isAudit -> applyPayChannelVisibility(isAudit));
    }

    /**
     * @param isAudit true=审核版，隐藏微信/支付宝
     */
    private void applyPayChannelVisibility(boolean isAudit) {
        if (mBinding == null) {
            return;
        }
        payChannelsVisible = !isAudit;
        int visibility = isAudit ? View.GONE : View.VISIBLE;
        mBinding.llAlipay.setVisibility(visibility);
        mBinding.llWechat.setVisibility(visibility);
        if (isAudit) {
            payType = "";
            mBinding.ivAlipay.setImageResource(R.mipmap.ic_check_no);
            mBinding.ivWechat.setImageResource(R.mipmap.ic_check_no);
        } else if (TextUtils.isEmpty(payType)) {
            payType = "2";
            mBinding.ivAlipay.setImageResource(R.mipmap.ic_check);
            mBinding.ivWechat.setImageResource(R.mipmap.ic_check_no);
        }
    }

    public void setPrice(String s) {
        mBinding.tvConfirm.setText(s);
    }

    public interface OnItemListener {
        public void onItemSignin(String value);
    }

}