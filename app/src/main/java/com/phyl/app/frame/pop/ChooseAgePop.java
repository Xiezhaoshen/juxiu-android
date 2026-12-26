package com.phyl.app.frame.pop;

import android.content.Context;
import android.util.Log;
import android.view.Gravity;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;

import com.phyl.app.R;
import com.benben.frame.base.pop.BasePopup;
import com.phyl.app.databinding.PopUserAgeBinding;
import com.github.gzuliyujiang.wheelview.contract.OnWheelChangedListener;
import com.github.gzuliyujiang.wheelview.widget.WheelView;

import java.util.ArrayList;
import java.util.List;

public class ChooseAgePop extends BasePopup {

    private List<Integer> ageList = new ArrayList<>();

    private int startAge = 18;
    private int endAge = 18;

    private PopUserAgeBinding mBinding;
    public ChooseAgePop(Context context) {
        super(context);

        setPopupGravity(Gravity.BOTTOM);
        setContentView(R.layout.pop_user_age);
    }


    @Override
    public void onViewCreated(@NonNull View contentView) {
        super.onViewCreated(contentView);

        mBinding = DataBindingUtil.bind(getContentView());

        setData();

        mBinding.age1.setData(ageList);
        mBinding.age2.setData(ageList);


        mBinding.age1.setOnWheelChangedListener(new OnWheelChangedListener(){

            @Override
            public void onWheelScrolled(WheelView view, int offset) {

            }

            @Override
            public void onWheelSelected(WheelView view, int position) {
                Log.e("ywh","年龄1---"+ageList.get(position));
                startAge = ageList.get(position);
            }

            @Override
            public void onWheelScrollStateChanged(WheelView view, int state) {

            }

            @Override
            public void onWheelLoopFinished(WheelView view) {

            }
        });

        mBinding.age2.setOnWheelChangedListener(new OnWheelChangedListener(){

            @Override
            public void onWheelScrolled(WheelView view, int offset) {

            }

            @Override
            public void onWheelSelected(WheelView view, int position) {
                Log.e("ywh","年龄2---"+ageList.get(position));
                endAge = ageList.get(position);
            }

            @Override
            public void onWheelScrollStateChanged(WheelView view, int state) {

            }

            @Override
            public void onWheelLoopFinished(WheelView view) {

            }
        });



        mBinding.tvCancel.setOnClickListener(v -> {
            dismiss();
        });

        mBinding.tvConfirm.setOnClickListener(v -> {
            if (startAge >= endAge){
                showToast("年龄范围不正确");
            }
            mChooseAgeListener.chooseAge(startAge,endAge);
            dismiss();
        });


    }

    private void setData() {
        ageList.clear();
        for (int i = 18; i<= 70;i++){
            ageList.add(i);
        }
    }



    public interface ChooseAgeListener{
        void chooseAge(int startAge,int endAge);
    }

    private ChooseAgeListener mChooseAgeListener;
    public void setChooseAgeListener(ChooseAgeListener chooseAgeListener){
        this.mChooseAgeListener = chooseAgeListener;
    }
}
