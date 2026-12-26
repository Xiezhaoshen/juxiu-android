package com.benben.frame.base.pop;

import android.content.Context;
import android.view.Gravity;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;

import com.benben.frame.base.R;
import com.benben.frame.base.databinding.PopRelieveBlackBinding;

/**
 * 解除拉黑提醒
 */
public class RelieveBlackPop extends BasePopup{

    PopRelieveBlackBinding mBinding;
    private int shielding;


    public RelieveBlackPop(Context context, int shielding) {
        super(context);
        this.shielding = shielding;
        setPopupGravity(Gravity.BOTTOM);
        setContentView(createPopupById(R.layout.pop_relieve_black));

    }

    @Override
    public void onViewCreated(@NonNull View contentView) {
        super.onViewCreated(contentView);
        mBinding = DataBindingUtil.bind(getContentView());


        if (shielding == 0){
            mBinding.tvTips.setText("拉黑后将无法收到对方私信\n" +
                    "确认要拉黑ta吗？");
        }else if (shielding == 1){
            mBinding.tvTips.setText("取消拉黑后将能够收到对方私信\n" +
                    "确认要解除拉黑吗？");
        }
        mBinding.tvConfirm.setOnClickListener(v -> {
            relieveBlackListener.onConfirm();
            dismiss();
        });

        mBinding.tvCancel.setOnClickListener(v -> {
            dismiss();
        });

    }



    private RelieveBlackListener relieveBlackListener;
    public void setRelieveBlackListener(RelieveBlackListener relieveBlackListener){
        this.relieveBlackListener = relieveBlackListener;
    }
    public interface RelieveBlackListener{
        void onConfirm();
    }
}
