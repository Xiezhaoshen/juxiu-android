package com.phyl.app.frame.pop;

import android.content.Context;
import android.view.Gravity;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;

import com.phyl.app.R;
import com.benben.frame.base.pop.BasePopup;
import com.phyl.app.databinding.PopUserFilterBinding;
import com.github.gzuliyujiang.wheelpicker.AddressPicker;

public class UserFilterPop extends BasePopup {

    private PopUserFilterBinding mBinding;
    private Context mContext;
    private AddressPicker addressPicker;
    int mstartAge = 0;
    int mendAge = 0;
    String maddress = "";

    public UserFilterPop(Context context) {
        super(context);
        this.mContext = context;

        setPopupGravity(Gravity.BOTTOM);
        setContentView(R.layout.pop_user_filter);
    }


    @Override
    public void onViewCreated(@NonNull View contentView) {
        super.onViewCreated(contentView);
        mBinding = DataBindingUtil.bind(getContentView());

        mBinding.ivClose.setOnClickListener(v -> {
            dismiss();
        });
        mBinding.tvSave.setOnClickListener(v -> {

            mChooseAgeListener.chooseAge(mstartAge,mendAge,maddress);
            dismiss();
        });
        mBinding.rlAge.setOnClickListener(v -> {
            showAgePop();
        });

        mBinding.rlAddress.setOnClickListener(v -> {
            showProvincePop();
        });

        mBinding.tvReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mstartAge=0;
                mendAge=0;
                maddress="";
                mBinding.tvAge.setText("");
                mBinding.tvAddress.setText("");
            }
        });

    }

    private void showProvincePop() {
        com.benben.frame.base.pop.ChooseProvincePop chooseProvincePop = new com.benben.frame.base.pop.ChooseProvincePop(mContext);
        chooseProvincePop.showPopupWindow();
        chooseProvincePop.setChooseProvinceListener(new com.benben.frame.base.pop.ChooseProvincePop.ChooseProvinceListener() {
            @Override
            public void chooseProvince(String address) {
                mBinding.tvAddress.setText(address);
                maddress=address;
            }
        });
    }


    private void showAgePop() {
        ChooseAgePop chooseAgePop = new ChooseAgePop(mContext);
        chooseAgePop.showPopupWindow();
        chooseAgePop.setChooseAgeListener(new ChooseAgePop.ChooseAgeListener() {
            @Override
            public void chooseAge(int startAge, int endAge) {
                mBinding.tvAge.setText(startAge + "~" + endAge);
                mstartAge=startAge;
                mendAge=endAge;
            }
        });
    }

    private ChooseFilterListener mChooseAgeListener;

    public void seFilterListener(ChooseFilterListener chooseAgeListener) {
        this.mChooseAgeListener = chooseAgeListener;
    }

    public interface ChooseFilterListener {
        void chooseAge(int startAge, int endAge, String address);
    }
}
