package com.benben.frame.wallet.pop;

import android.content.Context;
import android.view.Gravity;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.frame.base.pop.BasePopup;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.databinding.PopAddWxBinding;
import com.blankj.utilcode.util.LogUtils;

public class AddWxPop extends BasePopup {

    private String number = "";
    private String image = "";
    private PopAddWxBinding mBinding;

    public AddWxPop(Context context, String number, String image) {
        super(context);
        this.number = number;
        this.image = image;
        setPopupGravity(Gravity.CENTER);
        setContentView(R.layout.pop_add_wx);
    }


    @Override
    public void onViewCreated(@NonNull View contentView) {
        super.onViewCreated(contentView);
        mBinding = DataBindingUtil.bind(getContentView());
        mBinding.tvWx.setText(number);
        ImageLoader.loadNetImage(getContext(), image, mBinding.ivCode);
        mBinding.ivClose.setOnClickListener(v -> {
            dismiss();
        });
    }
}
