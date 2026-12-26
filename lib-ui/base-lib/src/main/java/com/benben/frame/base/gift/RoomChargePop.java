package com.benben.frame.base.gift;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;

import androidx.annotation.NonNull;

import com.alibaba.android.arouter.launcher.ARouter;
import com.benben.bean.UserDetailsBean;
import com.benben.frame.base.R;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.commonRequest.AgreementUtils;
import com.benben.frame.base.databinding.PopChargeRoomBinding;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.base.pop.InputCustomPricePop;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.widget.EqualSpacingItemDecoration;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.BottomPopupView;
import com.lxj.xpopup.interfaces.SimpleCallback;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 充值選項彈窗
 */
public class RoomChargePop extends BottomPopupView {

    private PopChargeRoomBinding mBinding;
    private RechargeGoldAdapter rechargeGoldAdapter;

    public RoomChargePop(@NonNull Context context) {
        super(context);
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_charge_room;

    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopChargeRoomBinding.bind(getPopupImplView());
        initAdapter();
        int length = "已阅读并同意".length();
        SpannableStringBuilder stringBuilder = SpannableStringBuilder.valueOf("已阅读并同意");
        stringBuilder.append("《平台充值协议》").setSpan(new ForegroundColorSpan(ColorUtils.getColor(R.color.main_color)), length, length + "《平台充值协议》".length(), SpannableStringBuilder.SPAN_INCLUSIVE_EXCLUSIVE);
        stringBuilder.setSpan(new ClickableSpan() {
            @Override
            public void onClick(@NonNull View view) {
                AgreementUtils.getConfig(ActivityUtils.getTopActivity(), "充值服务协议", 25);
            }

            @Override
            public void updateDrawState(@NonNull TextPaint ds) {
                ds.setColor(ColorUtils.getColor(R.color.future_text_secondary));
                ds.setUnderlineText(false);
            }
        }, length, length + "《平台充值协议》".length(), SpannableStringBuilder.SPAN_INCLUSIVE_EXCLUSIVE);
        mBinding.tvCheck.setText(stringBuilder);
        mBinding.tvCheck.setMovementMethod(LinkMovementMethod.getInstance());
        mBinding.tvCheck.setHighlightColor(Color.TRANSPARENT);
        mBinding.tvCharge.setOnClickListener(view -> toCharge());
        getConfigData();
        getUserInfo();
    }

    private void initAdapter() {
        mBinding.recyclerView.addItemDecoration(new EqualSpacingItemDecoration(3, 11, false));
        rechargeGoldAdapter = new RechargeGoldAdapter();
        mBinding.recyclerView.setAdapter(rechargeGoldAdapter);
        rechargeGoldAdapter.setOnItemClickListener((adapter, view, position) -> {
            MoneyToRoseBean item = rechargeGoldAdapter.getItem(position);
            String id = item.getId();
            if ("-1".equals(id)) {
                InputCustomPricePop inputCustomPricePop = new InputCustomPricePop(getContext());
                inputCustomPricePop.setOnConfirmClickListener(price -> {
                    boolean isCheck = mBinding.checkView.isCheck();
                    if (!isCheck) {
                        ToastUtils.showShort("请阅读并同意《充值服务协议》");
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("money", price);
                    bundle.putString("refuelingId", "");
                    bundle.putInt("type", 1);
                    ARouter.getInstance().build(RoutePathCommon.ACTIVITY_ORDER_PAY)
                            .with(bundle)
                            .navigation();
                    dismiss();
                });
                new XPopup.Builder(getContext()).enableDrag(false).setPopupCallback(new SimpleCallback() {
                    @Override
                    public void onDismiss(BasePopupView popupView) {
                        super.onDismiss(popupView);
                        KeyboardUtils.hideSoftInput(inputCustomPricePop);
                    }
                }).moveUpToKeyboard(true).asCustom(inputCustomPricePop).show();
            } else {
                rechargeGoldAdapter.setSelectItem(position);
            }
        });
    }

    private void getConfigData() {
        Map<String, Object> params = new HashMap<>();
        params.put("type", 1);
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.URL_RECHARGE_QUERYRECHARGEMENU)
                .addParams(params).build()
                .getAsync(new ICallback<List<MoneyToRoseBean>>() {
                    @Override
                    public void onSuccess(List<MoneyToRoseBean> response) {
                        if (response == null) {
                            response = new ArrayList<>();
                        }
                        MoneyToRoseBean moneyToRoseBean = new MoneyToRoseBean();
                        moneyToRoseBean.setId("-1");
                        response.add(moneyToRoseBean);
                        rechargeGoldAdapter.setList(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    private void toCharge() {
//        int realNameStatus = AccountManger.getInstance().getUserInfo().getIsCertification();
//        if (realNameStatus != 1) {
//            AppDialogUtils.showTwoBTDialog("提示", "请先进行实名认证", "取消", "确定", () -> ARouter.getInstance().build(RoutePathCommon.ACTIVITY_AUTH_REAL).navigation());
//            return;
//        }
        if (AccountManger.getInstance().getUserInfo().getAdolescentModel() == 1) {
            ToastUtils.showShort("青少年模式已开启，暂不能使用该功能");
            return;
        }
        boolean isCheck = mBinding.checkView.isCheck();
        if (!isCheck) {
            ToastUtils.showShort("请阅读并同意《充值服务协议》");
            return;
        }
        MoneyToRoseBean selectItem = rechargeGoldAdapter.getSelectItem();
        if (ObjectUtils.isEmpty(selectItem)) {
            ToastUtils.showShort("请选择充值金额");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("money", selectItem.getMoney());
        bundle.putString("refuelingId", selectItem.getId());
        bundle.putInt("type", 1);
        ARouter.getInstance().build(RoutePathCommon.ACTIVITY_ORDER_PAY)
                .with(bundle)
                .navigation();
        dismiss();
    }

    private void getUserInfo() {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.HOME_USERINFO).build().getAsync(new ICallback<UserDetailsBean>(false) {
            @Override
            public void onSuccess(UserDetailsBean bean) {
                String integralNum = bean.getIntegralNum();
                if (ObjectUtils.isEmpty(integralNum)) {
                    integralNum = "0";
                }
                mBinding.tvGoldNum.setText("余额：" + integralNum);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

}
