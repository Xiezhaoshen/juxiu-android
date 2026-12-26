package com.benben.room.activity;

import android.app.Activity;
import android.content.Intent;

import androidx.annotation.Nullable;

import com.benben.frame.base.app.BaseRequestApi;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.SelectRoomTypeAdapter;
import com.benben.bean.RoomTagBean;
import com.benben.room.bean.RoomTypeBean;
import com.benben.room.bean.SelectRoomTypeBean;
import com.benben.room.databinding.ActivityChangeRoomBinding;
import com.benben.room.widget.room.RoomDataManager;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * 更换房间类型
 */
public class ChangeRoomActivity extends BaseMVPActivity<ActivityChangeRoomBinding> {
    private SelectRoomTypeAdapter mAdapter;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_change_room;
    }

    @Override
    protected void onInitView() {
        initAdapter();
        getRoomTypeData();
    }

    private void initAdapter() {
        mAdapter = new SelectRoomTypeAdapter();
        mBinding.recyclerView.setAdapter(mAdapter);
        mAdapter.setSelectItemListener(item -> {
            String roomType = item.getRoomType();
            if ("3".equals(roomType)) {
                mBinding.tvNext.setText("选择标签");
            } else {
                mBinding.tvNext.setText("确认更换");
            }
        });
    }

    @Override
    protected void onEvent() {
        mBinding.tvNext.setOnClickListener(v -> {
            RoomTypeBean.DirectTypeListDTO selectItem = mAdapter.getSelectItem();
            if (selectItem == null) {
                return;
            }
            String roomType = selectItem.getRoomType();
            if ("3".equals(roomType)) {
                openActivityForResult(SelectLabelActivity.class, 1002);
            } else {
                changeRoomType(selectItem.getId(), "");
            }
        });
    }

    /**
     * 获取房间类型数据
     */
    private void getRoomTypeData() {
        ProRequest.get(this)
                .setUrl(BaseRequestApi.URL_ROOM_TYPE_BUSINESS)
                .build()
                .getAsync(new ICallback<List<RoomTypeBean.DirectTypeListDTO>>() {
                    @Override
                    public void onSuccess(List<RoomTypeBean.DirectTypeListDTO> response) {
                        if (ObjectUtils.isNotEmpty(response)) {
                            List<SelectRoomTypeBean> data = new ArrayList<>();
                            SelectRoomTypeBean selectRoomTypeBean = new SelectRoomTypeBean(SelectRoomTypeBean.TYPE_TITLE, "营业厅", "1");
                            selectRoomTypeBean.setContents(response);
                            data.add(selectRoomTypeBean);
                            SelectRoomTypeBean contents = new SelectRoomTypeBean(SelectRoomTypeBean.TYPE_CONTENT, "", "");
                            contents.setContents(response);
                            data.add(contents);
                            mAdapter.setList(data);
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    private void changeRoomType(String roomType, String tagId) {
        ProRequest.get(this)
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .addParam("typeId", roomType)
                .addParam("tagId", tagId)
                .setUrl(BaseRequestApi.URL_ROOM_CHANGE_TYPE)
                .build()
                .getAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("操作成功");
                        finish();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == Activity.RESULT_OK) {
            if (requestCode == 1002) {
                if (data != null) {
                    RoomTagBean bgBean = (RoomTagBean) data.getSerializableExtra("label");
                    if (bgBean != null) {
                        String tagId = bgBean.getId();
                        RoomTypeBean.DirectTypeListDTO selectItem = mAdapter.getSelectItem();
                        if (selectItem == null) {
                            return;
                        }
                        changeRoomType(selectItem.getId(), tagId);
                    }
                }
            }
        }
    }
}
