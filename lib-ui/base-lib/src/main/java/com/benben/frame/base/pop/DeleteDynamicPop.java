package com.benben.frame.base.pop;

import android.content.Context;
import android.view.Gravity;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;

import com.benben.frame.base.R;
import com.benben.frame.base.databinding.PopDynamicDeleteBinding;


public class DeleteDynamicPop extends BasePopup {

    private PopDynamicDeleteBinding mBinding;

    public DeleteDynamicPop(Context context) {
        super(context);

        setPopupGravity(Gravity.BOTTOM);
        setContentView(createPopupById(R.layout.pop_dynamic_delete));

    }


    @Override
    public void onViewCreated(@NonNull View contentView) {
        super.onViewCreated(contentView);
        mBinding = DataBindingUtil.bind(getContentView());


        mBinding.tvDelete.setOnClickListener(v -> {
            deleteDynamicListener.onDelete();
            dismiss();
        });
    }

    private DeleteDynamicListener deleteDynamicListener;
    public void setDeleteDynamicListener(DeleteDynamicListener deleteDynamicListener){
        this.deleteDynamicListener = deleteDynamicListener;
    }

    public interface DeleteDynamicListener{
        void onDelete();
    }
}
