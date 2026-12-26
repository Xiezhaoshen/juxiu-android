package com.benben.room.pop;

import android.content.Context;

import androidx.annotation.NonNull;

import com.benben.frame.base.app.BaseRequestApi;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.EndPkAdapter;
import com.benben.room.bean.InviteRoomPkBean;
import com.benben.room.bean.PkEndCaseListBean;
import com.benben.room.bean.PkInfoBean;
import com.benben.room.databinding.PopEndPkBinding;
import com.benben.room.widget.room.RoomDataManager;
import com.benben.widget.EqualSpacingItemDecoration;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.BottomPopupView;

import java.util.ArrayList;
import java.util.List;

/**
 * 结束pk选择原因
 */
public class EndPkPop extends BottomPopupView {

    private PopEndPkBinding mBinding;
    private EndPkAdapter endPkAdapter;

    public EndPkPop(@NonNull Context context) {
        super(context);
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_end_pk;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopEndPkBinding.bind(getPopupImplView());
        mBinding.ivClose.setOnClickListener(v -> dismiss());
        initAdapter();
        getPkEndCase();
        mBinding.tvEndPk.setOnClickListener(view -> endPk(false));
        mBinding.tvAgain.setOnClickListener(view -> againPk());
    }

    private void initAdapter() {
        mBinding.rvContent.addItemDecoration(new EqualSpacingItemDecoration(2, SizeUtils.dp2px(8), false));
        endPkAdapter = new EndPkAdapter();
        mBinding.rvContent.setAdapter(endPkAdapter);
        endPkAdapter.setOnItemClickListener((adapter, view, position) -> endPkAdapter.setSelect(position));
    }

    private void getPkEndCase() {
        ProRequest.get(getActivity())
                .setUrl(BaseRequestApi.URL_PK_END_CASE)
                .build()
                .getAsync(new ICallback<List<PkEndCaseListBean>>() {
                    @Override
                    public void onSuccess(List<PkEndCaseListBean> response) {
                        if (response == null) {
                            response = new ArrayList<>();
                        }
                        endPkAdapter.setList(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    /**
     * 结束pk
     */
    public void endPk(boolean isAgain) {
        PkEndCaseListBean select = endPkAdapter.getSelect();
        if (select == null) {
            ToastUtils.showShort("请选择结束原因");
            return;
        }
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.URL_PK_END)
                .addParam("pkId", RoomDataManager.getInstance().getPkInfoBean().getPkId())
                .addParam("endCause", select.getId())
                .build().getAsync(new ICallback<Object>(true) {
                    @Override
                    public void onSuccess(Object response) {
                        if (isAgain) {
                            InvitePkPop invitePkPop = new InvitePkPop(getContext());
                            new XPopup.Builder(getContext()).enableDrag(false).autoFocusEditText(false).asCustom(invitePkPop).show();
                        }
                        dismiss();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }

    private void againPk() {
        PkInfoBean pkInfoBean = RoomDataManager.getInstance().getPkInfoBean();
        if (pkInfoBean == null) {
            ToastUtils.showShort("PK已结束");
            dismiss();
            return;
        }
        int pkType = pkInfoBean.getPkType();
        if (pkType == 3||pkType==2) {
            String inviteDirectId = "";
            String inviteDirectTitle = "";
            String inviteDirectAvatar = "";
            String inviteDirectUserId = "";
            List<PkInfoBean.DirectPkUserListDTO> directPkUserList = pkInfoBean.getDirectPkUserList();
            for (PkInfoBean.DirectPkUserListDTO directPkUserListDTO : directPkUserList) {
                String directId = directPkUserListDTO.getDirectId();
                if (!directId.equals(RoomDataManager.getInstance().getRoomDetails().getId())) {
                    inviteDirectId = directId;
                    inviteDirectTitle = directPkUserListDTO.getUserName();
                    inviteDirectAvatar = directPkUserListDTO.getUserAvatar();
                    inviteDirectUserId = directPkUserListDTO.getUserId();
                    break;
                }
            }
            InviteRoomPkBean inviteRoomPkBean = new InviteRoomPkBean();
            inviteRoomPkBean.setDirectId(RoomDataManager.getInstance().getRoomDetails().getId());
            inviteRoomPkBean.setDirectImage(RoomDataManager.getInstance().getRoomDetails().getImage());
            inviteRoomPkBean.setDirectTitle(RoomDataManager.getInstance().getRoomDetails().getTitle());
            inviteRoomPkBean.setUserAvatar(RoomDataManager.getInstance().getRoomDetails().getUserAvatar());
            inviteRoomPkBean.setUserName(RoomDataManager.getInstance().getRoomDetails().getUserName());
            inviteRoomPkBean.setUserId(RoomDataManager.getInstance().getRoomDetails().getUserId());
            inviteRoomPkBean.setInviteDirectId(inviteDirectId);
            inviteRoomPkBean.setInviteDirectImage(inviteDirectAvatar);
            inviteRoomPkBean.setInviteDirectTitle(inviteDirectTitle);
            inviteRoomPkBean.setInviteUserAvatar(inviteDirectAvatar);
            inviteRoomPkBean.setInviteUserName(inviteDirectTitle);
            inviteRoomPkBean.setInviteUserId(inviteDirectUserId);
            InviteRoomPkPop inviteRoomPkPop = new InviteRoomPkPop(ActivityUtils.getTopActivity(), inviteRoomPkBean, 1);
            new XPopup.Builder(ActivityUtils.getTopActivity()).enableDrag(false).asCustom(inviteRoomPkPop).show();
        } else {
            PkModePop pkModePop = new PkModePop(getContext());
            new XPopup.Builder(getContext()).enableDrag(false).autoFocusEditText(false).asCustom(pkModePop).show();
        }
        dismiss();
    }
}
