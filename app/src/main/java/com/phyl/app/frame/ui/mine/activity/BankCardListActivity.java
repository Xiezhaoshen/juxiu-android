package com.phyl.app.frame.ui.mine.activity;

import android.os.Bundle;
import android.view.View;

import com.phyl.app.R;
import com.benben.frame.base.app.BaseRequestApi;
import com.phyl.app.databinding.ActivityBankCardListBinding;
import com.phyl.app.frame.ui.mine.adapter.BankCardAdapter;
import com.benben.frame.base.bean.BankCardBean;
import com.benben.frame.wallet.binding.BindingBankPayActivity;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.XPopup;

import java.util.ArrayList;
import java.util.List;

/**
 * 银行卡列表
 */
public class BankCardListActivity extends BaseMVPActivity<ActivityBankCardListBinding> {

    private BankCardAdapter bankCardAdapter;

    @Override
    protected void onResume() {
        super.onResume();
        bankList();
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_bank_card_list;
    }

    @Override
    protected void onInitView() {
        initAdapter();
    }

    private void initAdapter() {
        bankCardAdapter = new BankCardAdapter();
        mBinding.recyclerView.setAdapter(bankCardAdapter);
        mBinding.refreshLayout.setEnableRefresh(false);
        mBinding.refreshLayout.setEnableLoadMore(false);
        bankCardAdapter.setOnTipsClickListener((bankCardBean, builder, view) -> new XPopup.Builder(mActivity).hasShadowBg(false).isDarkTheme(true).atView(view).asAttachList(new String[]{"解除绑定"}, new int[]{}, (position, text) -> {
            AppDialogUtils.showTwoBTDialog("提示", "是否解除绑定该银行卡？", "取消", "确定", () -> deleteBank(bankCardBean.getId()));
        }).show());
        bankCardAdapter.setOnItemClickListener((adapter, view, position) -> {
            BankCardBean item = bankCardAdapter.getItem(position);
            Bundle bundle1 = new Bundle();
            bundle1.putSerializable("bankCard", item);
            openActivity(BindingBankPayActivity.class, bundle1);
        });
    }

    @Override
    protected void onEvent() {
        mBinding.bar.setOnRightClick(() -> openActivity(BindingBankPayActivity.class));
    }

    private void bankList() {
        ProRequest.get(this)
                .setUrl(BaseRequestApi.URL_USER_BANK_LIST)
                .build()
                .getAsync(new ICallback<List<BankCardBean>>() {
                    @Override
                    public void onSuccess(List<BankCardBean> response) {
                        if (response == null) {
                            response = new ArrayList<>();
                        }
                        mBinding.noData.setVisibility(ObjectUtils.isEmpty(response) ? View.VISIBLE : View.GONE);
                        bankCardAdapter.setList(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });
    }

    private void deleteBank(String id) {
        ProRequest.get(this)
                .setUrl(BaseRequestApi.URL_USER_BANK_DELETE)
                .addParam("ids", id)
                .build()
                .postAsync(new ICallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        ToastUtils.showShort("已解除绑定");
                        bankList();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });
    }
}
