package com.benben.frame.wallet.binding;

import com.benben.frame.wallet.WalletRequestApi;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.adapter.MyBankAdapter;
import com.benben.frame.wallet.bean.BaseBankBean;
import com.benben.frame.wallet.bean.MyBaseBankBean;
import com.benben.frame.wallet.databinding.ActivityBankListBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.benben.widget.customrecyclerview.BaseCustomRecyclerView;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2024/2/26
 * Time: 14:59
 * 项目名称：基础框架
 * 类名称：银行卡列表
 */
public class BankListActivity extends BaseMVPActivity<ActivityBankListBinding> {
    private MyBankAdapter mAdapter;

    private void initAdapter() {
        // 初始化评价列表的适配器
        mAdapter = new MyBankAdapter();
        mBinding.crv.setAdapter(mAdapter);
        mBinding.crv.setRefreshListener(new BaseCustomRecyclerView.RefreshListener() {
            @Override
            public void refresh(int page) {
                getData(page);
            }

            @Override
            public void load(int page) {
                getData(page);
            }
        });

    }

    private void getData(int page) {
        Map<String, Object> params = new HashMap<>();
        params.put("pageSize", 10);
        params.put("pageNum", page);
        mPresenter.addGet2(WalletRequestApi.URL_MY_BANK, params, new ICallback<List<MyBaseBankBean>>() {

            @Override
            public void onSuccess(List<MyBaseBankBean> response) {
                List<BaseBankBean> list = new ArrayList<>();
                list.addAll(response);
                mAdapter.addNewData(list);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }
    @Override
    protected int onLayoutId() {
        return R.layout.activity_bank_list;
    }

    @Override
    protected void onInitView() {
        mBinding.crv.setEmPtyView(R.mipmap.ic_bank_empty,
                getResources().getString(R.string.bank_empty));
        initAdapter();
    }

    @Override
    protected void onEvent() {

    }
}
