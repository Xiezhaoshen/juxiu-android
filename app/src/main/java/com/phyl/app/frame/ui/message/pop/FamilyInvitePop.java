package com.phyl.app.frame.ui.message.pop;

import android.content.Context;
import android.view.Gravity;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;

import com.benben.frame.base.pop.BasePopup;
import com.phyl.app.frame.ui.message.bean.SystemMessageBean;
import com.benben.picture.selectgvimage.picture.ImageLoaderUtils;
import com.example.family_lib.R;
import com.example.family_lib.databinding.PopInviteFamilyApplyBinding;

public class FamilyInvitePop extends BasePopup {

    private PopInviteFamilyApplyBinding mBinding;
    private SystemMessageBean.Records records;

    public FamilyInvitePop(Context context, SystemMessageBean.Records records) {
        super(context);
        this.records = records;
        setPopupGravity(Gravity.CENTER);
        setContentView(createPopupById(R.layout.pop_invite_family_apply));
    }


    @Override
    public void onViewCreated(@NonNull View contentView) {
        super.onViewCreated(contentView);
        mBinding = DataBindingUtil.bind(getContentView());

        ImageLoaderUtils.display(getContext(), mBinding.rivHeader, records.getImgUrl());
        mBinding.tvContent.setText(records.getSubtitle());


        mBinding.tvCancel.setOnClickListener(view -> {
            dismiss();
        });
        mBinding.tvAgree.setOnClickListener(view -> {
            if (familyInvitePopListener != null){
                familyInvitePopListener.onAgree();
            }
            dismiss();
        });
    }

    FamilyInvitePopListener familyInvitePopListener;
    public void setFamilyInvitePopListener(FamilyInvitePopListener familyInvitePopListener){
        this.familyInvitePopListener = familyInvitePopListener;
    }
    public interface FamilyInvitePopListener{
        void onAgree();
    }
}
