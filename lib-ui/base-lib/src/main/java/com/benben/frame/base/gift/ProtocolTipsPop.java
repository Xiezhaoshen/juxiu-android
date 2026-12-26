package com.benben.frame.base.gift;

import android.content.Context;
import android.text.Html;
import android.text.method.ScrollingMovementMethod;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.alibaba.android.arouter.launcher.ARouter;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.service.IChoosePayModeService;
import com.benben.widget.R;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.core.CenterPopupView;

/**
 * 首充协议确认弹窗。
 * 同意后固定 6 元直接弹出选择支付方式（跳过房间充值选项 {@link RoomChargePop}）。
 */
public class ProtocolTipsPop extends CenterPopupView {
    /** 首充固定金额（元），与「充值6元领取」文案一致 */
    private static final String FIRST_CHARGE_MONEY = "6";

    private final String configValue;

    public ProtocolTipsPop(@NonNull Context context, String configValue) {
        super(context);
        this.configValue = configValue;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_protocol_tips;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        TextView tvContent = findViewById(R.id.tv_content);
        TextView tvAgree = findViewById(R.id.tv_agree);
        TextView tvCancel = findViewById(R.id.tv_cancel);
        tvContent.setMovementMethod(ScrollingMovementMethod.getInstance());
        tvContent.setText(Html.fromHtml(configValue));
        tvAgree.setOnClickListener(view -> {
            IChoosePayModeService service = (IChoosePayModeService) ARouter.getInstance()
                    .build(RoutePathCommon.SERVICE_CHOOSE_PAY_MODE)
                    .navigation();
            if (service == null) {
                ToastUtils.showShort("支付组件未就绪");
                return;
            }
            service.showChoosePayModeAndPay(FIRST_CHARGE_MONEY);
            dismiss();
        });
        tvCancel.setOnClickListener(view -> dismiss());
    }
}
