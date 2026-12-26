package com.benben.room.widget.room;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.bean.PatEndDetailsBean;
import com.benben.bean.PatUserBean;
import com.benben.bean.RoomSeatBean;
import com.benben.bean.StartPatBean;
import com.benben.frame.base.manager.AccountManger;
import com.benben.room.R;
import com.benben.room.adapter.Wheat9Adapter;
import com.benben.room.adapter.Wheat9AuctionAdapter;
import com.benben.room.adapter.Wheat9KtvDefaultAdapter;
import com.benben.room.bean.OperateWheatBean;
import com.benben.room.bean.PkInfoBean;
import com.benben.room.bean.RoomDetailsBean;
import com.benben.room.bean.UpWheatBean;
import com.benben.room.pop.OperateWheatPop;
import com.benben.room.pop.PatUserPop;
import com.benben.room.widget.room.interfaces.RoomWheatListener;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.XPopup;
import com.tencent.trtc.TRTCCloudDef;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 多人语聊房
 */
public class Room9View extends FrameLayout {

    private com.benben.room.databinding.Layout9RoomBinding mBinding;
    public Wheat9AuctionAdapter wheat9AuctionAdapter;
    public Wheat9Adapter wheat9Adapter;
    private Context context;
    private RoomWheatListener listener;
    private Wheat9KtvDefaultAdapter wheat9KtvDefaultAdapter;

    public Room9View(@NonNull Context context) {
        super(context);
        initView(context);
    }

    public Room9View(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        initView(context);
    }

    public Room9View(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initView(context);
    }

    public Room9View(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        initView(context);
    }

    private void initView(Context context) {
        this.context = context;
        mBinding = DataBindingUtil.inflate(LayoutInflater.from(context), R.layout.layout_9_room, this, true);
        initAdapter();
        initListener();
    }

    private void initListener() {
        RoomDataManager.getInstance().setLiveRoomListener(new RoomDataManager.LiveRoomListener() {
            @Override
            public void clearAllWheat(List<RoomSeatBean> roomSeatBeans) {
                if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 100) {
                    wheat9AuctionAdapter.setWheatAllInfo(roomSeatBeans);
                } else if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 4) {
                    wheat9KtvDefaultAdapter.setWheatAllInfo(roomSeatBeans);
                } else {
                    wheat9Adapter.setWheatAllInfo(roomSeatBeans);
                }
            }

            @Override
            public void upWheat(UpWheatBean upWheatBean) {
                if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 100) {
                    wheat9AuctionAdapter.updateItem(upWheatBean.getUser_id(), upWheatBean.getWheatList(), 1);
                } else if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 4) {
                    wheat9KtvDefaultAdapter.updateItem(upWheatBean.getUser_id(), upWheatBean.getWheatList(), 1);
                } else {
                    wheat9Adapter.updateItem(upWheatBean.getUser_id(), upWheatBean.getWheatList(), 1);
                }
            }

            @Override
            public void onDownWheat(UpWheatBean upWheatBean) {
                // W-A3：position==-1 时仍需按 userId/wheatList 刷新，避免幽灵麦
                RoomDetailsBean roomDetails = RoomDataManager.getInstance().getRoomDetails();
                if (roomDetails == null) {
                    return;
                }
                List<RoomSeatBean> wheatList = upWheatBean.getWheatList();
                if (ObjectUtils.isEmpty(wheatList)) {
                    wheatList = upWheatBean.getBarleyList();
                }
                if (ObjectUtils.isEmpty(wheatList)) {
                    return;
                }
                String userId = upWheatBean.getUser_id();
                if (ObjectUtils.isEmpty(userId)) {
                    userId = upWheatBean.getUserId();
                }
                if (roomDetails.getRoomType() == 100) {
                    wheat9AuctionAdapter.updateItem(userId, wheatList, 2);
                } else if (roomDetails.getRoomType() == 4) {
                    wheat9KtvDefaultAdapter.updateItem(userId, wheatList, 2);
                } else {
                    wheat9Adapter.updateItem(userId, wheatList, 2);
                }
            }

            @Override
            public void onClosedWheat(int type, String wheatId) {
                if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 100) {
                    wheat9AuctionAdapter.updateItem(type, wheatId);
                } else if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 4) {
                    wheat9KtvDefaultAdapter.updateItem(type, wheatId);
                } else {
                    wheat9Adapter.updateItem(type, wheatId);
                }
            }

            @Override
            public void onShowGiftNum(String showGiftNum) {
                if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 100) {
                    wheat9AuctionAdapter.setShowGiftNum("1".equals(showGiftNum));
                } else if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 4) {
                    wheat9KtvDefaultAdapter.setShowGiftNum("1".equals(showGiftNum));
                } else {
                    wheat9Adapter.setShowGiftNum("1".equals(showGiftNum));
                }
            }

            @Override
            public void updateWheatData(List<RoomSeatBean> data) {
                if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 100) {
                    wheat9AuctionAdapter.setWheatInfo(data);
                } else if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 4) {
                    wheat9KtvDefaultAdapter.setWheatInfo(data);
                } else {
                    wheat9Adapter.setWheatInfo(data);
                }
            }

            @Override
            public void onShowWheatAperture(ArrayList<TRTCCloudDef.TRTCVolumeInfo> userVolumeInfo) {
                if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 100) {
                    wheat9AuctionAdapter.isShowAvatarAperture(userVolumeInfo);
                } else if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 4) {
                    wheat9KtvDefaultAdapter.isShowAvatarAperture(userVolumeInfo);
                } else if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 3) {
                    wheat9Adapter.isShowAvatarAperture(userVolumeInfo);
                }
            }

            @Override
            public void onMicStatus(String userId, boolean isOpenMic) {
                if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 100) {
                    wheat9AuctionAdapter.setMicStatus(userId, isOpenMic);
                } else if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 4) {
                    wheat9KtvDefaultAdapter.setMicStatus(userId, isOpenMic);
                } else {
                    wheat9Adapter.setMicStatus(userId, isOpenMic);
                }
            }

            @Override
            public void onSetAdmin(String userId, int userIdentity) {
                // 仅标准 9 麦布局（item_room_wheat）有管理角标
                if (wheat9Adapter != null) {
                    wheat9Adapter.setUserIdentity(userId, userIdentity);
                }
            }

            @Override
            public void switchWheat(RoomSeatBean from, RoomSeatBean to) {
                if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 100) {
                    wheat9AuctionAdapter.switchWheat(from, to);
                } else if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 4) {
                    wheat9KtvDefaultAdapter.switchWheat(from, to);
                } else {
                    wheat9Adapter.switchWheat(from, to);
                }
            }

            @Override
            public void showWheatGif(String wheatId, String userId, String gifUrl) {
                if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 100) {
                    wheat9KtvDefaultAdapter.showWheatGif(gifUrl, wheatId, userId);
                } else if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 4) {
                    wheat9KtvDefaultAdapter.showWheatGif(gifUrl, wheatId, userId);
                } else {
                    wheat9Adapter.showWheatGif(gifUrl, wheatId, userId);
                }
            }

            @Override
            public void startAuction(StartPatBean startPatBean) {
                if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 100 && wheat9AuctionAdapter != null) {
                    wheat9AuctionAdapter.setPatDetail(startPatBean.getPatDetail());
                }
            }

            @Override
            public void endAuction(PatEndDetailsBean patEndDetailsBean) {
                if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 100 && wheat9AuctionAdapter != null) {
                    wheat9AuctionAdapter.setPatDetail(null);
                }
            }

            @Override
            public void onPatUserList(List<PatUserBean> barleyListBean) {
                if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 100 && wheat9AuctionAdapter != null) {
                    wheat9AuctionAdapter.setPatUser(barleyListBean);
                }
            }

            @Override
            public void setPatDetails(StartPatBean.PatDetailDTO response) {
                if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 100 && wheat9AuctionAdapter != null) {
                    wheat9AuctionAdapter.setPatDetail(response);
                }
            }

            @Override
            public void setPkInfo() {
                boolean pkMode = RoomDataManager.getInstance().isPKMode();
                if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 2
                        && wheat9Adapter != null) {
                    wheat9Adapter.refreshAudioPkHostHeader();
                }
                PkInfoBean pkInfoBean = RoomDataManager.getInstance().getPkInfoBean();
                if (pkInfoBean != null && pkMode && pkInfoBean.getPkType() == 1) {
                    List<PkInfoBean.DirectPkUserListDTO> directPkUserList = pkInfoBean.getDirectPkUserList();
                    if (ObjectUtils.isNotEmpty(directPkUserList)) {
                        wheat9Adapter.setPkWheatInfo(directPkUserList);
                    }
                } else {
                    wheat9Adapter.setPkWheatInfo(null);
                }
            }
        });
    }

    private void initAdapter() {
        RoomDetailsBean roomDetails = RoomDataManager.getInstance().getRoomDetails();
        int roomType = roomDetails.getRoomType();
        if (roomType == 4) {
            //KTV
            setKtvWheatAdapter();
        } else if (roomType == 3) {
            //小窝
            initDefaultWheat();
        } else if (roomType == 2) {
            //音频
            initDefaultWheat();
        }
    }

    /**
     * 默认麦位
     */
    private void initDefaultWheat() {
        String showGiftNum = RoomDataManager.getInstance().getRoomDetails().getShowGiftNum();
        wheat9Adapter = new Wheat9Adapter("1".equals(showGiftNum));
        mBinding.recyclerView.setAdapter(wheat9Adapter);
        GridLayoutManager layoutManager = new GridLayoutManager(getContext(), 4);
        layoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() {
            @Override
            public int getSpanSize(int position) {
                if (position == 0) {
                    return layoutManager.getSpanCount();
                }
                return 1;
            }
        });
        mBinding.recyclerView.setLayoutManager(layoutManager);
        wheat9Adapter.setOnWheatClickListener(new Wheat9Adapter.OnWheatClickListener() {
            @Override
            public void onWheatClick(RoomSeatBean seatBean) {
                clickWheat(seatBean);
            }

            @Override
            public void onBlindTips(String config) {

            }
        });
    }

    /**
     * 切换拍卖房
     */
    public void switchAuctionRoom() {
        String showGiftNum = RoomDataManager.getInstance().getRoomDetails().getShowGiftNum();
        wheat9AuctionAdapter = new Wheat9AuctionAdapter("1".equals(showGiftNum));
        mBinding.recyclerView.setAdapter(wheat9AuctionAdapter);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(context, 4);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() {
            @Override
            public int getSpanSize(int position) {
                int itemViewType = wheat9AuctionAdapter.getItemViewType(position);
                return itemViewType == Wheat9AuctionAdapter.VIEW_TYPE_AUCTION ? 3 : 1;
            }
        });
        while (mBinding.recyclerView.getItemDecorationCount() > 0) {
            mBinding.recyclerView.removeItemDecorationAt(0);
        }
        mBinding.recyclerView.addItemDecoration(itemDecoration2);
        mBinding.recyclerView.setLayoutManager(gridLayoutManager);
        wheat9AuctionAdapter.setOnWheatClickListener(new Wheat9AuctionAdapter.OnWheatClickListener() {
            @Override
            public void onWheatClick(RoomSeatBean seatBean) {
                if ("-1".equals(seatBean.getId())) {
                    return;
                }
                clickWheat(seatBean);
            }

            @Override
            public void onPatUserClick(StartPatBean.PatDetailDTO patDetailDTO) {
                if (patDetailDTO != null) {
                    String id = patDetailDTO.getId();
                    PatUserPop patUserPop = new PatUserPop(getContext(), id);
                    new XPopup.Builder(getContext()).enableDrag(false).asCustom(patUserPop).show();
                }
            }
        });
    }

    /**
     * 点击麦位
     *
     * @param item
     */
    private void clickWheat(RoomSeatBean item) {
//        if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 4 && item.getBarleyNum() != 0) {
//            clickRadioWheat(item);
//        } else {
        int userIdentity = RoomDataManager.getInstance().getRoomDetails().getUserIdentity();
        //用户端点击麦位
        int isSeal = item.getIsSeal();
        //如果麦位已被封闭
        if (userIdentity == 2) {
            RoomSeatBean myRoomSeatBean = RoomDataManager.getInstance().getMyRoomSeatBean();
            if (ObjectUtils.isNotEmpty(myRoomSeatBean)) {
                String id = myRoomSeatBean.getId();
                if (!item.getId().equals(id) && ObjectUtils.isNotEmpty(item.getUserId())) {
                    if (listener != null) {
                        listener.onUserCard(item.getUserId());
                    }
                    return;
                }
            }
            if (isSeal == 1) {
                ToastUtils.showShort("麦位已封闭");
                return;
            }
        }

        List<OperateWheatBean> wheatItem = getWheatItem(item, userIdentity);
        if (ObjectUtils.isEmpty(wheatItem) && ObjectUtils.isNotEmpty(item.getUserId())) {
            //打开名片
            if (listener != null) {
                listener.onUserCard(item.getUserId());
            }
            return;
        }
        if (ObjectUtils.isEmpty(wheatItem)) {
            return;
        }
        OperateWheatPop operateWheatPop = getOperateWheatPop(wheatItem, item);
        new XPopup.Builder(getContext()).enableDrag(false).asCustom(operateWheatPop).show();
//        }
    }

    /**
     * 电台房点击麦位
     *
     * @param item
     */
    private void clickRadioWheat(RoomSeatBean item) {
        String boundUserId = item.getBoundUserId();
        String userId = item.getUserId();
        int userIdentity = RoomDataManager.getInstance().getRoomDetails().getUserIdentity();
        List<OperateWheatBean> data = new ArrayList<>();
        if (ObjectUtils.isNotEmpty(userId)) {
            if (AccountManger.getInstance().getUserInfo().getUserId().equals(userId)) {
                if (userIdentity != 2) {
                    data.add(new OperateWheatBean(5, "个人名片"));
                    data.add(new OperateWheatBean(6, "清除礼物值"));
                }
                data.add(new OperateWheatBean(1, "下麦旁听"));
            } else {
                if (userIdentity != 2) {
                    if (item.getUserIdentity() != 2) {
                        data.add(new OperateWheatBean(5, "个人名片"));
                        data.add(new OperateWheatBean(6, "清除礼物值"));
                    } else {
                        if (listener != null) {
                            listener.onUserCard(item.getUserId());
                        }
                    }
                } else {
                    if (listener != null) {
                        listener.onUserCard(item.getUserId());
                    }
                }
            }
        } else {
            if (ObjectUtils.isNotEmpty(boundUserId)) {
                if (AccountManger.getInstance().getUserInfo().getUserId().equals(boundUserId)) {
                    if (listener != null && RoomDataManager.getInstance().getMyRoomSeatBean() == null) {
                        listener.onUserWheat(item.getBarleyNum());
                    }
                }
            } else {
                if (userIdentity != 2) {
                    RoomSeatBean myRoomSeatBean = RoomDataManager.getInstance().getMyRoomSeatBean();
                    RoomSeatBean exit = RoomDataManager.getInstance().isExit();
                    if (myRoomSeatBean == null && exit != null) {
                        data.add(new OperateWheatBean(7, "购买麦位"));
                    }
                    if (exit != null) {
                        data.add(new OperateWheatBean(3, "邀请上麦"));
                    }
                } else {
                    if (listener != null) {
                        listener.buyWheat(item.getBarleyNum(), item.getId());
                        return;
                    }
                }
            }
        }
        if (ObjectUtils.isNotEmpty(data)) {
            OperateWheatPop operateWheatPop = getOperateWheatPop(data, item);
            new XPopup.Builder(getContext()).enableDrag(false).asCustom(operateWheatPop).show();
        }
    }

    /**
     * 麦位操作弹窗
     *
     * @param wheatItem
     * @param item
     * @return
     */
    private @NonNull OperateWheatPop getOperateWheatPop(List<OperateWheatBean> wheatItem, RoomSeatBean item) {
        OperateWheatPop operateWheatPop = new OperateWheatPop(getContext(), wheatItem);
        operateWheatPop.setListener(bean -> {
            int id = bean.getId();
            switch (id) {
                case 0://申请上麦
                    if (AccountManger.getInstance().getUserInfo().getAdolescentModel() == 1) {
                        ToastUtils.showShort("青少年模式已开启，暂不能使用该功能");
                        return;
                    }
                    if (listener != null) {
                        listener.onUserWheat(item.getBarleyNum());
                        operateWheatPop.dismiss();
                    }
                    break;
                case 1://下麦旁听
                    if (listener != null) {
                        listener.onUserDownWheat(item.getUserId());
                        operateWheatPop.dismiss();
                    }
                    break;
                case 2://解/封麦
                    if (listener != null) {
                        listener.closedSeat(item.getId());
                        operateWheatPop.dismiss();
                    }
                    break;
                case 3://邀请上麦
                    if (listener != null) {
                        int isSeal = item.getIsSeal();
                        if (isSeal == 1) {
                            ToastUtils.showShort("请先解封麦位");
                            return;
                        }
                        listener.onUserInviteWheat(item);
                        operateWheatPop.dismiss();
                    }
                    break;
                case 4://切换麦位
                    if (listener != null) {
                        if (RoomDataManager.getInstance().isPKMode()) {
                            ToastUtils.showShort("正在PK中");
                            return;
                        }
                        int isSeal = item.getIsSeal();
                        if (isSeal == 1) {
                            ToastUtils.showShort("该麦位已封闭");
                            return;
                        }
                        AppDialogUtils.showTwoBTDialog("提示", "是否切换到该麦位？", "取消", "确认", () -> {
                            listener.switchWheat(item.getBarleyNum());
                            operateWheatPop.dismiss();
                        });
                    }
                    break;
                case 5://个人名片
                    if (listener != null) {
                        listener.onUserCard(item.getUserId());
                        operateWheatPop.dismiss();
                    }
                    break;
                case 6://清除礼物值
                    if (listener != null) {
                        listener.clearGiftValue(item.getUserId());
                        operateWheatPop.dismiss();
                    }
                    break;
                case 7://购买麦位
                    if (AccountManger.getInstance().getUserInfo().getAdolescentModel() == 1) {
                        ToastUtils.showShort("青少年模式已开启，暂不能使用该功能");
                        return;
                    }
                    if (listener != null) {
                        listener.buyWheat(item.getBarleyNum(), item.getId());
                        operateWheatPop.dismiss();
                    }
                    break;
            }
        });
        return operateWheatPop;
    }

    /**
     * 设置麦位数据
     *
     * @param seatBeans
     */
    public void setWheatData(List<RoomSeatBean> seatBeans) {
        if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 100) {
            if (wheat9AuctionAdapter == null) {
                switchAuctionRoom();
            }
            RoomSeatBean roomSeatBean = new RoomSeatBean();
            roomSeatBean.setId("-2");
            ArrayList<RoomSeatBean> roomSeatBeans1 = new ArrayList<>(seatBeans);
            Collections.swap(roomSeatBeans1, 0, 1);
            roomSeatBeans1.add(1, roomSeatBean);
            wheat9AuctionAdapter.setList(roomSeatBeans1);
            mBinding.clContent.setPadding(10, 0, 10, 0);
        } else if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 4) {
            //KTV模式：必须用入参排序，勿只读 Manager（BaseRoomView 可能尚未 setRoomSeatBeans）
            if (wheat9KtvDefaultAdapter == null) {
                setKtvWheatAdapter();
            }
            seatBeans = sortKtvObjects(seatBeans);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) mBinding.recyclerView.getLayoutParams();
            layoutParams.height = 0;
            ViewGroup.LayoutParams clContentLayoutParams = mBinding.clContent.getLayoutParams();
            clContentLayoutParams.height = ViewGroup.LayoutParams.MATCH_PARENT;
            mBinding.clContent.setLayoutParams(clContentLayoutParams);
            mBinding.recyclerView.setLayoutParams(layoutParams);
            wheat9KtvDefaultAdapter.setList(seatBeans);
        } else {
            if (wheat9Adapter == null) {
                initDefaultWheat();
            }
            if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 7) {
                RoomSeatBean roomSeatBean = new RoomSeatBean();
                roomSeatBean.setId("-1");
                roomSeatBean.setBarleyNum(-1);
                seatBeans.add(1, roomSeatBean);
            }
            GridLayoutManager gridLayoutManager = getGridLayoutManager(seatBeans);
            mBinding.recyclerView.setLayoutManager(gridLayoutManager);
            wheat9Adapter.setList(seatBeans);
            ViewGroup.LayoutParams layoutParams = mBinding.clContent.getLayoutParams();
            layoutParams.height = seatBeans.size() <= 2 ? LayoutParams.MATCH_PARENT : ViewGroup.LayoutParams.WRAP_CONTENT;
            mBinding.clContent.setLayoutParams(layoutParams);
            mBinding.clContent.setPadding(0, seatBeans.size() == 5 ? SizeUtils.dp2px(31) : 0, 0, 0);
        }
    }

    private @NonNull GridLayoutManager getGridLayoutManager(List<RoomSeatBean> list) {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), list.size() < 4 ? 2 : 4);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() {
            @Override
            public int getSpanSize(int position) {
                if (list.size() != 2) {
                    if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 7) {
                        if (position == 0 || position == 1) {
                            return gridLayoutManager.getSpanCount();
                        }
                    } else {
                        if (position == 0) {
                            return gridLayoutManager.getSpanCount();
                        }
                    }
                }
                return 1;
            }
        });
        while (mBinding.recyclerView.getItemDecorationCount() > 0) {
            mBinding.recyclerView.removeItemDecorationAt(0);
        }
        mBinding.recyclerView.addItemDecoration(itemDecoration);
        return gridLayoutManager;
    }

    private final RecyclerView.ItemDecoration itemDecoration = new RecyclerView.ItemDecoration() {
        @Override
        public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
            int itemCount = parent.getAdapter().getItemCount();
            if (itemCount == 3) {
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                if (childAdapterPosition == 1) {
                    outRect.left = SizeUtils.dp2px(22);
                } else if (childAdapterPosition == 2) {
                    outRect.right = SizeUtils.dp2px(22);
                }
            } else if (itemCount == 2) {
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                if (childAdapterPosition == 0) {
                    outRect.left = SizeUtils.dp2px(22);
                } else {
                    outRect.right = SizeUtils.dp2px(22);
                }
            }
        }
    };
    private final RecyclerView.ItemDecoration itemDecoration2 = new RecyclerView.ItemDecoration() {
        @Override
        public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
            int childAdapterPosition = parent.getChildAdapterPosition(view);
            int itemViewType = wheat9AuctionAdapter.getItemViewType(childAdapterPosition);
            if (childAdapterPosition == 0 || itemViewType == Wheat9AuctionAdapter.VIEW_TYPE_AUCTION) {
                outRect.top = SizeUtils.dp2px(10);
            }
            outRect.bottom = SizeUtils.dp2px(4);
            if (itemViewType != Wheat9AuctionAdapter.VIEW_TYPE_AUCTION) {
                int spanCount = ((GridLayoutManager) parent.getLayoutManager()).getSpanCount();
                if (childAdapterPosition % spanCount == 2 || childAdapterPosition == 0) {//第一列
                    outRect.left = SizeUtils.dp2px(4);
                }
            }
            outRect.right = SizeUtils.dp2px(4);
        }
    };

    /**
     * 更新显示礼物值状态
     *
     * @param showGiftNum
     */
    public void setShowGiftNum(String showGiftNum) {
        wheat9Adapter.setShowGiftNum("1".equals(showGiftNum));
    }

    /**
     * 点击麦位效果
     *
     * @param item
     * @param userIdentity
     * @return
     */
    private List<OperateWheatBean> getWheatItem(RoomSeatBean item, int userIdentity) {
        List<OperateWheatBean> data = new ArrayList<>();
        String userId = item.getUserId();
        int isSeal = item.getIsSeal();
        int barleyNum = item.getBarleyNum();
        int roomType = RoomDataManager.getInstance().getRoomDetails().getRoomType();
        int itemUserIdentity = item.getUserIdentity();
        String automatic = RoomDataManager.getInstance().getRoomDetails().getAutomatic();
        boolean inWheat = RoomDataManager.getInstance().isInWheat();
        if (userIdentity == 2) {
            if (ObjectUtils.isEmpty(userId)) {
                if (barleyNum == 1 && roomType == 100) {
                    return data;
                }
                if (!inWheat) {
                    data.add(new OperateWheatBean(0, "1".equals(automatic) ? "上麦" : "申请上麦"));
                }
                if (inWheat && isSeal == 0) {
                    data.add(new OperateWheatBean(4, "切换麦位"));
                }
            } else if (AccountManger.getInstance().getUserInfo().getUserId().equals(userId)) {
                data.add(new OperateWheatBean(1, "下麦旁听"));
            }
        } else if (userIdentity == 1) {
            if (ObjectUtils.isEmpty(userId)) {
                if (barleyNum == 1 && roomType == 100) {
                    return data;
                }
                if (!inWheat) {
                    data.add(new OperateWheatBean(0, "上麦"));
                }
//                else {
//                    data.add(new OperateWheatBean(4, "切换麦位"));
//                }
                data.add(new OperateWheatBean(2, isSeal == 1 ? "解封此座位" : "封闭此座位", isSeal));
                data.add(new OperateWheatBean(3, "邀请上麦"));
            } else if (AccountManger.getInstance().getUserInfo().getUserId().equals(userId)) {
//                data.add(new OperateWheatBean(5, "个人名片"));
//                data.add(new OperateWheatBean(6, "清除礼物值"));
//                data.add(new OperateWheatBean(1, "下麦旁听"));
            } else if (RoomDataManager.getInstance().getRoomDetails().getUserId().equals(userId)) {
//                data.add(new OperateWheatBean(5, "个人名片"));
//                data.add(new OperateWheatBean(6, "清除礼物值"));
            }
        } else if (userIdentity == 0) {
            if (ObjectUtils.isEmpty(userId)) {
                if (barleyNum == 1 && roomType == 100) {
                    return data;
                }
                if (!inWheat) {
                    data.add(new OperateWheatBean(0, "上麦"));
                } else {
                    data.add(new OperateWheatBean(4, "切换麦位"));
                }
                data.add(new OperateWheatBean(2, isSeal == 1 ? "解封此座位" : "封闭此座位", isSeal));
                data.add(new OperateWheatBean(3, "邀请上麦"));
            } else if (AccountManger.getInstance().getUserInfo().getUserId().equals(userId)) {
                data.add(new OperateWheatBean(1, "下麦旁听"));
//                data.add(new OperateWheatBean(5, "个人名片"));
//                data.add(new OperateWheatBean(6, "清除礼物值"));
            } else if (itemUserIdentity == 1) {
//                data.add(new OperateWheatBean(5, "个人名片"));
//                data.add(new OperateWheatBean(6, "清除礼物值"));
            }
        }
        return data;
    }

    /**
     * KTV模式麦位排序（1,2,4,6,3,5,7；barleyNum 为 0-based）
     * 必须使用入参列表：退房 clearData 后再进时 Manager 可能仍为空。
     */
    private ArrayList<RoomSeatBean> sortKtvObjects(List<RoomSeatBean> source) {
        int[] targetOrder = {1, 2, 4, 6, 3, 5, 7};
        ArrayList<RoomSeatBean> sortedObjects = new ArrayList<>();
        if (ObjectUtils.isEmpty(source)) {
            return sortedObjects;
        }
        for (int targetBarleyNum : targetOrder) {
            for (RoomSeatBean bean : source) {
                if (bean.getBarleyNum() == targetBarleyNum - 1) {
                    sortedObjects.add(bean);
                    break;
                }
            }
        }
        return sortedObjects;
    }

    /**
     * KTV模式麦位列表
     */
    private void setKtvWheatAdapter() {
        wheat9KtvDefaultAdapter = new Wheat9KtvDefaultAdapter("1".equals(RoomDataManager.getInstance().getRoomDetails().getShowGiftNum()), true);
        mBinding.recyclerView.setAdapter(wheat9KtvDefaultAdapter);
        GridLayoutManager layoutManager = new GridLayoutManager(getContext(), 3, GridLayoutManager.HORIZONTAL, false);
        layoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() {
            @Override
            public int getSpanSize(int position) {
                if (position == 0) {
                    return layoutManager.getSpanCount();
                } else if (wheat9KtvDefaultAdapter.getData().size() == 2) {
                    return layoutManager.getSpanCount();
                }
                return 1;
            }
        });
        mBinding.recyclerView.setLayoutManager(layoutManager);
        wheat9KtvDefaultAdapter.setOnWheatClickListener(new Wheat9KtvDefaultAdapter.OnWheatClickListener() {
            @Override
            public void onWheatClick(RoomSeatBean seatBean) {
                clickWheat(seatBean);
            }

            @Override
            public void onBlindTips(String config) {

            }
        });
    }

    public void setRoomListener(RoomWheatListener listener) {
        this.listener = listener;
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }
}
