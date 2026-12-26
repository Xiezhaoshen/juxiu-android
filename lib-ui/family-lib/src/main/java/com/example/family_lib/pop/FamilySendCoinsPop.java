package com.example.family_lib.pop;

import android.content.Context;
import android.view.Gravity;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;

import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.UserInfo;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.base.pop.BasePopup;
import com.benben.frame.base.utils.StringUtils;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ActivityUtils;
import com.example.family_lib.R;
import com.example.family_lib.databinding.PopFamilySendCoinsBinding;
import com.tencent.qcloud.tuicore.util.ToastUtil;

/**
 * 创建日期   2025/1/17 14:46
 *
 * @author bcai
 * @类说明
 */
public class FamilySendCoinsPop extends BasePopup {

    private PopFamilySendCoinsBinding mBinding;
    private Context mContext;
    private String roomId;
    private String userId;

    public FamilySendCoinsPop(Context context) {
        super(context);
        this.mContext = context;

        setPopupGravity(Gravity.BOTTOM);
        setContentView(R.layout.pop_family_send_coins);
    }

    @Override
    public void onViewCreated(@NonNull View contentView) {
        super.onViewCreated(contentView);

        mBinding = DataBindingUtil.bind(getContentView());

        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_INDIVIDUALCENTER_PERSONALCENTER))
                .setLoading(true)
                .addParam("toUserId", AccountManger.getInstance().getUserId())
                .build().getAsync(new ICallback<UserInfo>() {
                    @Override
                    public void onSuccess(UserInfo bean) {
                        AccountManger.getInstance().setUserInfo(bean);
                        mBinding.tvBalance.setText("星币余额：" + bean.getIntegralNum());
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });

        mBinding.ivClose.setOnClickListener(view -> {
            dismiss();
        });

        mBinding.tvSend.setOnClickListener(view -> {
            String input = mBinding.etInput.getText().toString();
            if (StringUtils.isEmpty(input)) {
                ToastUtil.toastShortMessage("请输入金额");
                return;
            }
            if (onListener != null) {
                onListener.onClick(input);
            }
        });
    }


    private OnListener onListener;

    public void setOnListener(OnListener onListener) {
        this.onListener = onListener;
    }

    public interface OnListener {
        void onClick(String input);
    }
}
