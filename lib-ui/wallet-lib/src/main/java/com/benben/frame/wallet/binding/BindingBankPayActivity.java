package com.benben.frame.wallet.binding;

import static com.benben.basecommon.bean.MessageEvent.BIND_WITHDRAW_ACCOUNT;

import android.content.Intent;
import android.text.TextUtils;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.frame.base.BaseRequest.CodePresenter;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.BankCardBean;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.bean.WalletBean;
import com.benben.frame.wallet.databinding.ActivityBinbingBankPayBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ToastUtils;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.HashMap;
import java.util.Map;


/**
 * @Author yangxin
 * @Description 绑定银行
 * @CreateTime 2021/6/29 9:53
 * @E-Mail try2017yx@163.com
 * @Version 1.0
 */
@Route(path = RoutePathCommon.ACTIVITY_BINDING_BANK_PAY)
public class BindingBankPayActivity extends BaseMVPActivity<ActivityBinbingBankPayBinding> {

    private String bankID;
    private WalletBean data;
    private BankCardBean bankCard;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_binbing_bank_pay;
    }

    @Override
    protected void onInitView() {
        CodePresenter.getInstance().init(mPresenter, mBinding.edtCode, mBinding.getCode);
        Intent intent = getIntent();
        bankCard = (BankCardBean) intent.getSerializableExtra("bankCard");
        if (bankCard != null) {
            bindInfo(bankCard);
        }
    }

    @Override
    protected void onEvent() {
        click(mBinding.tvConfirm, o -> {
            submit();
        });
        click(mBinding.getCode, o -> {
            CodePresenter.getInstance().codeRequest(AccountManger.getInstance().getPhone(),
                    "8");
        });
    }

    private void submit() {
        if (TextUtils.isEmpty(mBinding.edName.getText())) {
            toast("请输入银行名称");
            return;
        }
        if (TextUtils.isEmpty(mBinding.edBankName.getText())) {
            toast("请输入银行名称");
            return;
        }
        if (TextUtils.isEmpty(mBinding.edBankNumber.getText())) {
            toast(getResources().getString(R.string.please_bank_account));
            return;
        }
        if (TextUtils.isEmpty(mBinding.edBankStartName.getText())) {
            toast(getResources().getString(R.string.please_bank_deposit_name));
            return;
        }
        if (!isValidCardNumber(mBinding.edBankNumber.getText().toString())) {
            toast("请输入正确的银行卡号");
            return;
        }
        if (bankCard != null) {
            editBank();
        } else {
            bindingBank();
        }
    }

    private void bindingBank() {
        Map<String, Object> params = new HashMap<>();
        params.put("cardBankName", mBinding.edBankName.getText().toString());//请输入银行名称
        params.put("cardBankNo", mBinding.edBankNumber.getText().toString());
        params.put("cardRealName", mBinding.edName.getText().toString());
        params.put("cardBankOpening", mBinding.edBankStartName.getText().toString());
        ProRequest.get(this).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_BIND_BANK)).addParams(params).build().postAsync(new ICallback<Object>() {
            @Override
            public void onSuccess(Object response) {
                EventBus.getDefault().post(new MessageEvent(BIND_WITHDRAW_ACCOUNT));
                ToastUtils.showShort("绑定成功");
                finish();
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }


    private void editBank() {
        Map<String, Object> params = new HashMap<>();
        params.put("cardBankName", mBinding.edBankName.getText().toString());//请输入银行名称
        params.put("cardBankNo", mBinding.edBankNumber.getText().toString());
        params.put("cardRealName", mBinding.edName.getText().toString());
        params.put("cardBankOpening", mBinding.edBankStartName.getText().toString());
        params.put("createTime", bankCard.getCreateTime());
        params.put("id", bankCard.getId());
        params.put("userId", bankCard.getUserId());
        ProRequest.get(this).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_USER_BANK_EDIT)).addParams(params).build().postAsync(new ICallback<Object>() {
            @Override
            public void onSuccess(Object response) {
                EventBus.getDefault().post(new MessageEvent(BIND_WITHDRAW_ACCOUNT));
                ToastUtils.showShort("编辑成功");
                finish();
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    public void bindSuccess() {
        finish();
    }

    public void bindInfo(BankCardBean data) {
        if (data != null) {
            mBinding.edBankName.setText(data.getCardBankName());
            mBinding.edName.setText(data.getCardRealName());
            mBinding.edBankNumber.setText(data.getCardBankNo());
            mBinding.edBankStartName.setText(data.getCardBankOpening());
        }
    }

    @Override
    protected boolean isUseEventBus() {
        return true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void message(MessageEvent event) {
        if (event.getType() == MessageEvent.BANK_NAME_SELECTOR) {
//            mBinding.bankName.setRightText((String) event.getData());
            bankID = event.getContent();
        }
    }


    /**
     * 校验银行卡号是否合法
     *
     * @param cardNumber 银行卡号
     * @return true: 合法, false: 不合法
     */
    public boolean isValidCardNumber(String cardNumber) {
        if (cardNumber == null || cardNumber.length() < 16 || cardNumber.length() > 19) {
            return false; // 长度不合法
        }
        return checkLuhn(cardNumber); // 使用Luhn算法校验
    }

    /**
     * Luhn算法校验
     *
     * @param cardNumber 银行卡号
     * @return true: 校验通过, false: 校验失败
     */
    private boolean checkLuhn(String cardNumber) {
        int sum = 0;
        boolean alternate = false;
        for (int i = cardNumber.length() - 1; i >= 0; i--) {
            int digit = Character.getNumericValue(cardNumber.charAt(i));
            if (alternate) {
                digit *= 2;
                if (digit > 9) {
                    digit = (digit % 10) + 1;
                }
            }
            sum += digit;
            alternate = !alternate;
        }
        return (sum % 10 == 0);
    }
}
