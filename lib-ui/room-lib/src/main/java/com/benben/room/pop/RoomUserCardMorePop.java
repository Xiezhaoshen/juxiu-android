package com.benben.room.pop;

import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.alibaba.android.arouter.launcher.ARouter;
import com.benben.bean.UserDetailsBean;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.widget.room.RoomDataManager;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.core.AttachPopupView;

/**
 * 名片更多弹窗
 */
public class RoomUserCardMorePop extends AttachPopupView {
    private final UserDetailsBean detailsBean;
    private TextView tvBlack;

    public RoomUserCardMorePop(@NonNull Context context, UserDetailsBean detailsBean) {
        super(context);
        this.detailsBean = detailsBean;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_user_card_more;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        findViewById(R.id.tv_user_card_report).setOnClickListener(v -> {
            Bundle bundle1 = new Bundle();
            bundle1.putInt("type", 1);
            bundle1.putString("userID", detailsBean.getId());
            ARouter.getInstance().build(RoutePathCommon.ACTIVITY_REPORT)
                    .with(bundle1)
                    .navigation();
            dismiss();
        });
        tvBlack = findViewById(R.id.tv_black);
        int isShielding = detailsBean.getIsShielding();
        tvBlack.setText(isShielding == 1 ? "已拉黑" : "拉黑");
        tvBlack.setOnClickListener(v -> {
            if (isShielding == 0) {
                addBlack(detailsBean.getId());
            } else {
                cancelBlack(detailsBean.getId());
            }
        });
    }

    public void addBlack(String userId) {
        ProRequest.RequestBuilder shieldingUserId = ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ADD_BLACK))
                .addParam("shieldingUserId", userId);
        if (RoomDataManager.getInstance().getRoomDetails().getUserIdentity() != 2) {
            shieldingUserId
                    .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId());
        }
        shieldingUserId.build().postAsync(new ICallback<String>(true) {
            @Override
            public void onSuccess(String response) {
                ToastUtils.showShort("已拉黑");
                detailsBean.setIsShielding(1);
                dismiss();
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    public void cancelBlack(String userId) {
        ProRequest.RequestBuilder shieldingUserId = ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_CANCEL_BLACK))
                .addParam("shieldingUserId", userId);
        if (RoomDataManager.getInstance().getRoomDetails().getUserIdentity() != 2) {
            shieldingUserId.addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId());
        }
        shieldingUserId.build().postAsync(new ICallback<String>(true) {
            @Override
            public void onSuccess(String response) {
                ToastUtils.showShort("已解除拉黑");
                detailsBean.setIsShielding(0);
                dismiss();
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }
}
