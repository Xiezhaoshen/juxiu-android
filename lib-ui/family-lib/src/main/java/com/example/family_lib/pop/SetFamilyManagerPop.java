package com.example.family_lib.pop;

import android.content.Context;
import android.view.Gravity;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;

import com.benben.frame.base.R;
import com.benben.frame.base.databinding.PopSelectTimeBinding;
import com.benben.frame.base.databinding.PopSetManagerBinding;
import com.benben.frame.base.pop.BasePopup;


public class SetFamilyManagerPop extends BasePopup {

    private PopSetManagerBinding mBinding;

    private int type = 1;//房主  2、管理员 3、员工

    public SetFamilyManagerPop(Context context,int type) {
        super(context);
        this.type = type;
        setPopupGravity(Gravity.BOTTOM);
        setContentView(createPopupById(R.layout.pop_set_manager));
    }


    @Override
    public void onViewCreated(@NonNull View contentView) {
        super.onViewCreated(contentView);
        mBinding = DataBindingUtil.bind(getContentView());
        if (type == 3){
            mBinding.tvSet.setText("设置管理员");
        }else{
            mBinding.tvSet.setText("移除管理员");
        }

        mBinding.tvSet.setOnClickListener(view -> {
            if (setFamilyManagerListener != null){
                setFamilyManagerListener.setManagerType();
                dismiss();
            }
        });
        mBinding.tvSendGold.setOnClickListener(view -> {
            if (setFamilyManagerListener != null){
                setFamilyManagerListener.sendGold();
                dismiss();
            }
        });
    }

    private SetFamilyManagerListener setFamilyManagerListener;
    public void onSetFamilyManagerListener(SetFamilyManagerListener setFamilyManagerListener){
        this.setFamilyManagerListener = setFamilyManagerListener;
    }

    public interface SetFamilyManagerListener{
        void setManagerType();
        void sendGold();
    }
}
