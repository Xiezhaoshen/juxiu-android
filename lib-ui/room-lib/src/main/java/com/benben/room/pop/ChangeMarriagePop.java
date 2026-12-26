package com.benben.room.pop;

import android.content.Context;

import androidx.annotation.NonNull;

import com.benben.bean.RoomSeatBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.utils.StringUtils;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.ChangeRoomSelectUserAdapter;
import com.benben.room.databinding.PopChangeMarriageRoomBinding;
import com.benben.room.widget.room.RoomDataManager;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.core.CenterPopupView;

import java.util.ArrayList;
import java.util.List;

/**
 * 转换相亲房选择用户
 */
public class ChangeMarriagePop extends CenterPopupView {

    private final List<RoomSeatBean> roomSeatBeans;
    private com.benben.room.databinding.PopChangeMarriageRoomBinding mBinding;
    private ChangeRoomSelectUserAdapter changeRoomSelectUserAdapter;

    public ChangeMarriagePop(@NonNull Context context, List<RoomSeatBean> roomSeatBeans) {
        super(context);
        ArrayList<RoomSeatBean> objects = new ArrayList<>();
        if (ObjectUtils.isNotEmpty(roomSeatBeans)) {
            for (RoomSeatBean roomSeatBean : roomSeatBeans) {
                int userIdentity = roomSeatBean.getUserIdentity();
                if (userIdentity > 0 && ObjectUtils.isNotEmpty(roomSeatBean.getUserId())) {
                    roomSeatBean.setSelect(false);
                    objects.add(roomSeatBean);
                }
            }
        }
        this.roomSeatBeans = objects;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_change_marriage_room;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopChangeMarriageRoomBinding.bind(getPopupImplView());
        initAdapter();
        mBinding.cancel.setOnClickListener(v -> dismiss());
        mBinding.sure.setOnClickListener(v -> {
            List<RoomSeatBean> selectItem = changeRoomSelectUserAdapter.getSelectItem();
            if (ObjectUtils.isEmpty(selectItem)) {
                return;
            }
            if (selectItem.size() < 2) {
                return;
            }
            List<String> ids = new ArrayList<>();
            for (RoomSeatBean roomSeatBean : selectItem) {
                String userId = roomSeatBean.getUserId();
                ids.add(userId);
            }
            String userIds = StringUtils.listToString(ids);
            toMarry(userIds);
        });
    }

    private void initAdapter() {
        changeRoomSelectUserAdapter = new ChangeRoomSelectUserAdapter();
        mBinding.recyclerView.setAdapter(changeRoomSelectUserAdapter);
        changeRoomSelectUserAdapter.setOnItemClickListener((adapter, view, position) -> {
            changeRoomSelectUserAdapter.setSelectItem(position);
            List<RoomSeatBean> selectItem = changeRoomSelectUserAdapter.getSelectItem();
            mBinding.tv1.setText(String.format("选择麦位用户（%s/2）", selectItem.size()));
        });
        changeRoomSelectUserAdapter.setList(roomSeatBeans);
    }

    private void toMarry(String toUserIds) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .addParam("toUserIds", toUserIds)
                .setUrl(BaseRequestApi.URL_ROOM_TO_MARRY)
                .build()
                .getAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("转换成功");
                        dismiss();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }
}
