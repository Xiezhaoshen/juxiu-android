package com.benben.room.activity;

import android.os.Bundle;

import com.benben.frame.base.app.BaseRequestApi;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.SelectRoomTypeAdapter;
import com.benben.room.bean.RoomTypeBean;
import com.benben.room.bean.SelectRoomTypeBean;
import com.benben.room.databinding.ActivitySelectRoomTypeBinding;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * 创建房间-选择房间类型
 */
public class SelectRoomTypeActivity extends BaseMVPActivity<ActivitySelectRoomTypeBinding> {

    private SelectRoomTypeAdapter mAdapter;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_select_room_type;
    }

    @Override
    protected void onInitView() {
        initAdapter();
//        mBinding.tvRoomId.setText(AccountManger.getInstance().getUserInfo().getShowId());
        getRoomTypeData();
        getRoomId();
    }


    private void initAdapter() {
        mAdapter = new SelectRoomTypeAdapter();
        mBinding.recyclerView.setAdapter(mAdapter);
    }


    @Override
    protected void onEvent() {
        mBinding.tvNext.setOnClickListener(v -> {
            RoomTypeBean.DirectTypeListDTO selectItem = mAdapter.getSelectItem();
            if (selectItem == null) {
                ToastUtils.showShort("请选择房间类型");
                return;
            }
            String id = selectItem.getId();
            releaseJudgment(id);
        });
    }

    /**
     * 获取房间类型数据
     */
    private void getRoomTypeData() {
        ProRequest.get(this)
                .setUrl(BaseRequestApi.URL_ROOM_TYPE)
                .build()
                .getAsync(new ICallback<List<RoomTypeBean>>() {
                    @Override
                    public void onSuccess(List<RoomTypeBean> response) {
                        if (ObjectUtils.isNotEmpty(response)) {
                            List<SelectRoomTypeBean> data = new ArrayList<>();
                            for (RoomTypeBean roomTypeBean : response) {
                                int directType = roomTypeBean.getDirectType();
                                List<RoomTypeBean.DirectTypeListDTO> directTypeList = roomTypeBean.getDirectTypeList();
                                if (directType == 0) {
                                    SelectRoomTypeBean selectRoomTypeBean = new SelectRoomTypeBean(SelectRoomTypeBean.TYPE_TITLE, "个人房", String.valueOf(directType));
                                    data.add(selectRoomTypeBean);
                                    if (ObjectUtils.isNotEmpty(directTypeList)) {
                                        SelectRoomTypeBean contents = new SelectRoomTypeBean(SelectRoomTypeBean.TYPE_CONTENT, "", "");
                                        contents.setContents(directTypeList);
                                        data.add(contents);
                                    }
                                } else if (directType == 1) {
                                    SelectRoomTypeBean selectRoomTypeBean = new SelectRoomTypeBean(SelectRoomTypeBean.TYPE_TITLE, "营业厅", String.valueOf(directType));
                                    data.add(selectRoomTypeBean);
                                    if (ObjectUtils.isNotEmpty(directTypeList)) {
                                        SelectRoomTypeBean contents = new SelectRoomTypeBean(SelectRoomTypeBean.TYPE_CONTENT, "", String.valueOf(directType));
                                        contents.setContents(directTypeList);
                                        data.add(contents);
                                    }
                                }
                            }
                            mAdapter.setNewInstance(data);
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    /**
     * 开播权限校验
     *
     * @param id
     */
    private void releaseJudgment(String id) {
        ProRequest.get(this)
                .addParam("directTypeId", id)
                .setUrl(BaseRequestApi.URL_ROOM_RELEASE_JUDGMENT)
                .build()
                .postAsync(new ICallback<Object>(true, false) {
                    @Override
                    public void onSuccess(Object response) {
                        Bundle bundle1 = new Bundle();
                        bundle1.putString("directTypeId", id);
                        bundle1.putString("roomId", mBinding.tvRoomId.getText().toString());
                        openActivity(CreateRoomActivity.class, bundle1);
                        finish();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        AppDialogUtils.showOneBTDialog("温馨提示", errorMsg, "确定", () -> {

                        });
                    }
                });
    }

    private void getRoomId() {
        ProRequest.get(this)
                .setUrl(BaseRequestApi.URL_GET_ROOM_ID)
                .build()
                .postAsync(new ICallback<String>(false) {
                    @Override
                    public void onSuccess(String response) {
                        mBinding.tvRoomId.setText(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }
}
