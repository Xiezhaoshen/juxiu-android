package com.benben.frame.base.gift;

import android.content.Context;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.bean.RelationListBean;
import com.benben.bean.RoomFriendStatusBean;
import com.benben.bean.RoomSeatBean;
import com.benben.frame.base.R;
import com.benben.frame.base.adapter.RoomFriendSelectAdapter;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.databinding.PopRoomFriendApplyBinding;
import com.benben.frame.base.utils.StringUtils;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.BottomPopupView;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RoomFriendApplyPop extends BottomPopupView {

    private final List<RoomSeatBean> roomSeatBean;
    private final String giftId;
    private final String giftNum;
    private final String directId;
    private RoomFriendSelectAdapter roomFriendSelectAdapter;
    private PopRoomFriendApplyBinding mBinding;

    public RoomFriendApplyPop(@NonNull Context context, List<RoomSeatBean> roomSeatBean, String giftId, String giftNum, String directId) {
        super(context);
        this.roomSeatBean = roomSeatBean;
        this.giftId = giftId;
        this.giftNum = giftNum;
        this.directId = ObjectUtils.isEmpty(directId) ? "" : directId;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_room_friend_apply;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopRoomFriendApplyBinding.bind(getPopupImplView());
        mBinding.ivClose.setOnClickListener(v -> dismiss());
        initAdapter();
        mBinding.tvSubmit.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                List<RoomSeatBean> friendStatusBeans = new ArrayList<>();
                for (RoomSeatBean datum : roomFriendSelectAdapter.getData()) {
                    RoomFriendStatusBean roomFriendStatusBean = datum.getRoomFriendStatusBean();
                    if (roomFriendStatusBean != null) {
                        int applyStatus = roomFriendStatusBean.getApplyStatus();
                        String relationId = roomFriendStatusBean.getRelationId();
                        //不是申请中并且是已经选择关系了
                        if (applyStatus != 0 && relationId != null && !"-1".equals(relationId)) {
                            friendStatusBeans.add(datum);
                        }
                    }
                }
                if (ObjectUtils.isEmpty(friendStatusBeans)) {
                    ToastUtils.showShort("请选择挚友关系");
                    return;
                }
                List<String> userIds = new ArrayList<>();
                List<String> relationIds = new ArrayList<>();
                for (RoomSeatBean friendStatusBean : friendStatusBeans) {
                    String userId = friendStatusBean.getUserId();
                    userIds.add(userId);
                    RoomFriendStatusBean roomFriendStatusBean = friendStatusBean.getRoomFriendStatusBean();
                    String relationId = roomFriendStatusBean.getRelationId();
                    relationIds.add(relationId);
                }
                String ids = StringUtils.listToString(userIds);
                String relaIds = StringUtils.listToString(relationIds);
                bestApply(ids, relaIds);
            }
        });
    }

    private void initAdapter() {
        roomFriendSelectAdapter = new RoomFriendSelectAdapter();
        mBinding.recyclerView.setAdapter(roomFriendSelectAdapter);
        roomFriendSelectAdapter.setList(roomSeatBean);
        roomFriendSelectAdapter.setOnSelectFriendListener((position, item) -> getRelationList(item, position));
    }

    /**
     * 关系列表
     */
    private void getRelationList(RoomSeatBean item, int position) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("type", 1)
                .setUrl(BaseRequestApi.URL_RELATION_LIST)
                .build()
                .getAsync(new ICallback<List<RelationListBean>>() {
                    @Override
                    public void onSuccess(List<RelationListBean> response) {
                        if (response == null) {
                            response = new ArrayList<>();
                        }
                        RelationListBean relationListBean = new RelationListBean();
                        relationListBean.setId("-1");
                        relationListBean.setName("请选择挚友关系");

                        RoomFriendStatusBean roomFriendStatusBean = item.getRoomFriendStatusBean();
                        if (roomFriendStatusBean == null) {
                            relationListBean.setSelect(true);
                        }
                        response.add(0, relationListBean);
                        if (ObjectUtils.isNotEmpty(roomFriendStatusBean)) {
                            String relationId = roomFriendStatusBean.getRelationId();
                            for (RelationListBean listBean : response) {
                                String id = listBean.getId();
                                listBean.setSelect(relationId.equals(id));
                            }
                        }
                        SelectFriendRelaItemPop selectFriendRelaItemPop = new SelectFriendRelaItemPop(getContext(), response, position, new SelectFriendRelaItemPop.OnSelectRelaListener() {
                            @Override
                            public void onSelect(int position, RelationListBean relationListBean) {
                                RoomSeatBean item1 = roomFriendSelectAdapter.getItem(position);
                                RoomFriendStatusBean roomFriendStatusBean1 = item1.getRoomFriendStatusBean();
                                if (roomFriendStatusBean1 == null) {
                                    roomFriendStatusBean1 = new RoomFriendStatusBean();
                                }
                                roomFriendStatusBean1.setApplyStatus(-1);
                                roomFriendStatusBean1.setRelationName(relationListBean.getName());
                                roomFriendStatusBean1.setRelationId(relationListBean.getId());
                                item1.setRoomFriendStatusBean(roomFriendStatusBean1);
                                roomFriendSelectAdapter.notifyItemChanged(position, "selectItem");
                            }
                        });
                        new XPopup.Builder(getContext()).enableDrag(false).asCustom(selectFriendRelaItemPop).show();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    /**
     * 申请关系
     */
    private void bestApply(String toUserIds, String relationIds) {
        Map<String, Object> params = new HashMap<>();
        params.put("goodsId", giftId);
        params.put("goodsNum", giftNum);
        params.put("relationId", relationIds);
        params.put("toUserId", toUserIds);
        params.put("type", 2);
        params.put("directId", directId);

        ProRequest.get(ActivityUtils.getTopActivity())
                .addParams(params)
                .setUrl(BaseRequestApi.URL_BEST_FRIEND_APPLY)
                .build()
                .getAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("已发送申请");
                        dismiss();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }
}
