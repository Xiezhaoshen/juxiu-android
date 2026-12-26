package com.example.family_lib.pop;

import android.content.Context;
import android.view.Gravity;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;

import com.benben.frame.base.pop.BasePopup;
import com.blankj.utilcode.util.ToastUtils;
import com.example.family_lib.R;
import com.example.family_lib.databinding.PopOutFamilyApplyBinding;

public class OutFamilyApplyPop extends BasePopup {

    private final String configValue;
    private PopOutFamilyApplyBinding mBinding;
    private int type = 0;

    public OutFamilyApplyPop(Context context, String configValue) {
        super(context);
        this.configValue = configValue;
        setPopupGravity(Gravity.CENTER);
        setContentView(createPopupById(R.layout.pop_out_family_apply));
    }


    @Override
    public void onViewCreated(@NonNull View contentView) {
        super.onViewCreated(contentView);
        mBinding = DataBindingUtil.bind(getContentView());
        mBinding.tvPayTitle.setText("立即解约(" + configValue + "星币)");
        mBinding.clCompulsionExit.setOnClickListener(view -> {
            type = 2;
            mBinding.clCompulsionExit.setBackgroundResource(R.drawable.shape_stroke_main_8radius);
            mBinding.clPayExit.setBackgroundResource(R.drawable.shape_363636_8radius);
        });

        mBinding.clPayExit.setOnClickListener(view -> {
            type = 1;
            mBinding.clCompulsionExit.setBackgroundResource(R.drawable.shape_363636_8radius);
            mBinding.clPayExit.setBackgroundResource(R.drawable.shape_stroke_main_8radius);
        });

        mBinding.tvConfirm.setOnClickListener(view -> {
            if (type == 0) {
                ToastUtils.showShort("请选择解约方式");
                return;
            }

            if (listener != null) {
                listener.onOutFamilyApply(type);
            }
        });

        mBinding.tvCancel.setOnClickListener(view -> {
            dismiss();
        });
    }

    private OutFamilyApplyListener listener;

    public void setListener(OutFamilyApplyListener listener) {
        this.listener = listener;
    }

    public interface OutFamilyApplyListener {
        void onOutFamilyApply(int type);
    }
}
