package com.benben.room.pop;

import android.content.Context;

import androidx.annotation.NonNull;

import com.benben.frame.base.commonRequest.AgreementUtils;
import com.benben.room.R;
import com.benben.room.databinding.PopInvitePkBinding;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.BottomPopupView;

/**
 * 语聊房-选择pk方式
 */
public class InvitePkPop extends BottomPopupView {

    private PopInvitePkBinding mBinding;

    public InvitePkPop(@NonNull Context context) {
        super(context);
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_invite_pk;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopInvitePkBinding.bind(getPopupImplView());
        mBinding.tvRule.setOnClickListener(v -> {
            AgreementUtils.getConfigByGroup(getActivity(),"PK规则","pkRule","directPk");
        });
        //房内pk
        mBinding.llRoomPk.setOnClickListener(v -> {
            PkModePop pkModePop = new PkModePop(getContext());
            new XPopup.Builder(getContext()).enableDrag(false).autoFocusEditText(false).asCustom(pkModePop).show();
            dismiss();
        });
        //跨房pk
        mBinding.llRoomStraddlePk.setOnClickListener(v -> {
            InviteRoomPkPop roomPkPop = new InviteRoomPkPop(getContext(), null, 1);
            new XPopup.Builder(getContext()).enableDrag(false).autoFocusEditText(false).asCustom(roomPkPop).show();
            dismiss();
        });
    }
}
