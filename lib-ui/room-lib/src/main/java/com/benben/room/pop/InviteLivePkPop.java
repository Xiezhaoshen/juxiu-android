package com.benben.room.pop;

import android.content.Context;

import androidx.annotation.NonNull;

import com.benben.frame.base.commonRequest.AgreementUtils;
import com.benben.room.R;
import com.benben.room.databinding.PopInvitePkLiveBinding;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.BottomPopupView;

/**
 * 直播房-选择pk方式
 */
public class InviteLivePkPop extends BottomPopupView {

    private PopInvitePkLiveBinding mBinding;

    public InviteLivePkPop(@NonNull Context context) {
        super(context);
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_invite_pk_live;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopInvitePkLiveBinding.bind(getPopupImplView());
        mBinding.tvRule.setOnClickListener(v -> {
            AgreementUtils.getConfigByGroup(getActivity(), "PK规则", "livePkRule", "directPk");
        });
        //邀请pk
        mBinding.llRoomPk.setOnClickListener(v -> {
            InviteRoomPkPop roomPkPop = new InviteRoomPkPop(getContext(), null,1);
            new XPopup.Builder(getContext()).enableDrag(false).autoFocusEditText(false).asCustom(roomPkPop).show();
            dismiss();
        });
        //搜索pk
        mBinding.llRoomStraddlePk.setOnClickListener(v -> {
            InviteRoomPkPop roomPkPop = new InviteRoomPkPop(getContext(), null,2);
            new XPopup.Builder(getContext()).enableDrag(false).autoFocusEditText(false).asCustom(roomPkPop).show();
            dismiss();
        });
        mBinding.llMultiPk.setOnClickListener(v -> {
            PkModePop pkModePop = new PkModePop(getContext());
            new XPopup.Builder(getContext()).enableDrag(false).autoFocusEditText(false)
                    .asCustom(pkModePop).show();
            dismiss();
        });
    }
}
