package com.benben.frame.user.pop;

import android.content.Context;

import androidx.annotation.NonNull;

import com.alibaba.android.arouter.launcher.ARouter;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.user.R;
import com.benben.frame.user.databinding.PopPeerageTipsBinding;
import com.benben.widget.PeerageBadgeView;
import com.lxj.xpopup.core.CenterPopupView;

public class PeerageTipsPop extends CenterPopupView {
    private final String imgUrl;
    private final String name;
    private PeerageBadgeView peerageBadgeView;

    public PeerageTipsPop(@NonNull Context context, String imgUrl, String name) {
        super(context);
        this.imgUrl = imgUrl;
        this.name = name;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_peerage_tips;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        PopPeerageTipsBinding mBinding = PopPeerageTipsBinding.bind(getPopupImplView());
        peerageBadgeView = mBinding.ivPeerage;
        // 弹窗大图：非徽章条尺寸
        peerageBadgeView.bind(imgUrl, false);
        mBinding.tvPeerage.setText(name != null ? name : "");
        mBinding.tvOpenPeerage.setOnClickListener(view -> {
            ARouter.getInstance().build(RoutePathCommon.ACTIVITY_USER_NOBILITY)
                    .navigation();
            dismiss();
        });
    }

    @Override
    protected void onDismiss() {
        if (peerageBadgeView != null) {
            peerageBadgeView.clear();
        }
        super.onDismiss();
    }
}
