package com.benben.frame.wallet.binding;

import android.content.Context;
import android.content.Intent;

import com.benben.basecommon.bean.MessageEvent;
import com.benben.frame.wallet.WalletRequestApi;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.adapter.BankAdapter;
import com.benben.frame.wallet.bean.BaseBankBean;
import com.benben.frame.wallet.databinding.ActivityBankListNameBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.benben.widget.customrecyclerview.BaseCustomRecyclerView;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2024/2/26
 * Time: 14:17
 * 项目名称：基础框架
 * 类名称：银行列表
 */
public class BankListNameActivity extends BaseMVPActivity<ActivityBankListNameBinding> {
        public static void  toIntent(Context context){
                Intent intent = new Intent(context,BankListNameActivity.class);
                context.startActivity(intent);
            }
    private BankAdapter mAdapter;

    private void initAdapter() {
        // 初始化评价列表的适配器
        mAdapter = new BankAdapter();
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
        mPresenter.addGet2(WalletRequestApi.URL_BANK_LIST, params, new ICallback<List<BaseBankBean>>() {

            @Override
            public void onSuccess(List<BaseBankBean> response) {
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
        return R.layout.activity_bank_list_name;
    }

    @Override
    protected void onInitView() {
        initAdapter();
    }

    @Override
    protected void onEvent() {
        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            EventBus.getDefault().post(new MessageEvent(MessageEvent.BANK_NAME_SELECTOR,
                    mAdapter.getData().get(position).bankName(),
                    mAdapter.getData().get(position).bankID()));
            finish();
        });
    }
}
