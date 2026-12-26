package com.benben.frame.base.gift;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.frame.base.R;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.ConfigByGroupBean;
import com.benben.frame.base.databinding.PopFirstChargeBinding;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.CenterPopupView;

import java.util.List;

/**
 * 首充弹窗
 */
public class FirstChargePop extends CenterPopupView {

    private com.benben.frame.base.databinding.PopFirstChargeBinding mBinding;
    private FirstGiftAdapter firstGiftAdapter;

    public FirstChargePop(@NonNull Context context) {
        super(context);
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_first_charge;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopFirstChargeBinding.bind(getPopupImplView());
        mBinding.tvToCharge.setOnClickListener(view -> {
            getConfig();
        });
        initAdapter();
        getFirstGift();
    }

    private void initAdapter() {
        mBinding.recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() {
            @Override
            public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
                super.getItemOffsets(outRect, view, parent, state);
                int itemCount = parent.getAdapter().getItemCount();
                if (itemCount > 2) {
                    outRect.left = SizeUtils.dp2px(12);
                } else if (itemCount == 2) {
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    outRect.left = childAdapterPosition == 1 ? 0 : SizeUtils.dp2px(12);
                } else {
                    outRect.left = 0;
                }
            }
        });
        firstGiftAdapter = new FirstGiftAdapter();
        mBinding.recyclerView.setAdapter(firstGiftAdapter);
    }

    private void getFirstGift() {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.URL_GIFT_FIRST_LIST).build().getAsync(new ICallback<List<FirstGiftBean>>(true) {
            @Override
            public void onSuccess(List<FirstGiftBean> bean) {
                firstGiftAdapter.setList(bean);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    public void getConfig() {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_GET_AGREEMENT))
                .addParam("configName", "rechargeService")
                .addParam("configGroup", "protocol")
                .build().getAsync(new ICallback<ConfigByGroupBean>() {
                    @Override
                    public void onSuccess(ConfigByGroupBean response) {
                        String configValue = response.getConfigValue();
                        ProtocolTipsPop protocolTipsPop = new ProtocolTipsPop(getContext(), ObjectUtils.isNotEmpty(configValue) ? configValue : "");
                        new XPopup.Builder(getContext()).enableDrag(false).asCustom(protocolTipsPop).show();
                        dismiss();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }
}
