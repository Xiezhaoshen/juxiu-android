package com.benben.room.widget.room;

import static com.benben.frame.base.app.BaseRequestApi.URL_HEADER_EFFECTS;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;

import com.benben.basecommon.common.BigDecimalUtils;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.RoomSeatBean;
import com.benben.bean.SvgaGiftBean;
import com.benben.frame.base.manager.AccountManger;
import com.benben.room.R;
import com.benben.room.bean.OperateWheatBean;
import com.benben.room.bean.PlanetSetBean;
import com.benben.room.bean.PlanetStatusBean;
import com.benben.room.bean.RoomDetailsBean;
import com.benben.room.bean.UpWheatBean;
import com.benben.room.databinding.ItemRoomPlanetWheatBinding;
import com.benben.room.databinding.LayoutPlentRoomBinding;
import com.benben.room.pop.OperateWheatPop;
import com.benben.room.pop.PlanetRelationResultPop;
import com.benben.room.widget.room.interfaces.PlanetListener;
import com.benben.room.widget.room.interfaces.RoomWheatListener;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.XPopup;
import com.tencent.trtc.TRTCCloudDef;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;


/**
 * 星球房
 */
public class PlanetRoomView extends LayoutRoomView {
    private Map<Integer, ItemRoomPlanetWheatBinding> mWheatViews;
    private com.benben.room.databinding.LayoutPlentRoomBinding mBinding;
    private final int[] wheatId = new int[]{
            R.id.item_wheat_0, R.id.item_wheat_1, R.id.item_wheat_2, R.id.item_wheat_3, R.id.item_wheat_4,
            R.id.item_wheat_5, R.id.item_wheat_6, R.id.item_wheat_7, R.id.item_wheat_8, R.id.item_wheat_9,
            R.id.item_wheat_10
    };
    private RoomWheatListener listener;
    private boolean isShowGiftNum;
    private int stage;
    private PlanetListener planetListener;
    private final Handler mHandle = new Handler(Looper.getMainLooper());
    private boolean planetResult = false;

    public PlanetRoomView(@NonNull Context context) {
        super(context);
        initView(context);
    }

    public PlanetRoomView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        initView(context);
    }

    public PlanetRoomView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initView(context);
    }

    public PlanetRoomView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        initView(context);
    }

    private void initView(Context context) {
        mWheatViews = new HashMap<>();
        mBinding = LayoutPlentRoomBinding.inflate(LayoutInflater.from(context), this, true);
        View view = mBinding.getRoot();
        for (int i = 0; i < wheatId.length; i++) {
            ItemRoomPlanetWheatBinding itemRoomPlanetWheatBinding = DataBindingUtil.bind(view.findViewById(wheatId[i]));
            if (itemRoomPlanetWheatBinding != null) {
                int finalI = i;
                itemRoomPlanetWheatBinding.getRoot().setOnClickListener(view1 -> {
                    List<RoomSeatBean> roomSeatBeans = RoomDataManager.getInstance().getRoomSeatBeans();
                    RoomSeatBean roomSeatBean = roomSeatBeans.get(finalI);
                    if (roomSeatBean != null) {
                        clickWheat(roomSeatBean);
                    }
                });
                itemRoomPlanetWheatBinding.tvAssist.setOnClickListener(view2 -> {
                    List<RoomSeatBean> roomSeatBeans = RoomDataManager.getInstance().getRoomSeatBeans();
                    RoomSeatBean roomSeatBean = roomSeatBeans.get(finalI);
                    if (roomSeatBean != null && ObjectUtils.isNotEmpty(ObjectUtils.isNotEmpty(roomSeatBean.getUserId()))) {
                        if (listener != null) {
                            listener.sendGift(roomSeatBean);
                        }
                    }
                });
            }
            mWheatViews.put(i, itemRoomPlanetWheatBinding);
        }
        isShowGiftNum = "1".equals(RoomDataManager.getInstance().getRoomDetails().getShowGiftNum());
        initData();
        initClick();
        initListener();
    }

    private void clickWheat(RoomSeatBean item) {
        int userIdentity = RoomDataManager.getInstance().getRoomDetails().getUserIdentity();
        //用户端点击麦位
        int isSeal = item.getIsSeal();
        int barleyNum = item.getBarleyNum();
        if ((barleyNum > 0 && barleyNum < 10) && stage == 2) {
            if (ObjectUtils.isNotEmpty(item.getUserId())) {
                if (listener != null) {
                    listener.onUserCard(item.getUserId());
                }
            }
            return;
        }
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
        if (ObjectUtils.isEmpty(wheatItem)) {
            if(ObjectUtils.isEmpty(item.getUserId())){
                return;
            }
            //打开名片
            if (listener != null) {
                listener.onUserCard(item.getUserId());
            }
            return;
        }
        OperateWheatPop operateWheatPop = getOperateWheatPop(wheatItem, item);
        new XPopup.Builder(getContext()).enableDrag(false).asCustom(operateWheatPop).show();
    }

    private List<OperateWheatBean> getWheatItem(RoomSeatBean item, int userIdentity) {
        List<OperateWheatBean> data = new ArrayList<>();
        String userId = item.getUserId();
        int isSeal = item.getIsSeal();
        int itemUserIdentity = item.getUserIdentity();
        String automatic = RoomDataManager.getInstance().getRoomDetails().getAutomatic();
        boolean inWheat = RoomDataManager.getInstance().isInWheat();
        int roomType = RoomDataManager.getInstance().getRoomDetails().getRoomType();
        int barleyNum = item.getBarleyNum();
        if (userIdentity == 2) {
            if (ObjectUtils.isEmpty(userId)) {
                if (roomType == 100 && barleyNum == 1) {
                    return data;
                }
                if (!inWheat) {
                    data.add(new OperateWheatBean(0, "1".equals(automatic) ? "上麦" : "申请上麦"));
                }
            } else if (AccountManger.getInstance().getUserInfo().getUserId().equals(userId)) {
                data.add(new OperateWheatBean(1, "下麦旁听"));
            }
        } else if (userIdentity == 1) {
            if (ObjectUtils.isEmpty(userId)) {
                if (roomType == 100 && barleyNum == 1) {
                    return data;
                }
                if (!inWheat) {
                    data.add(new OperateWheatBean(0, "上麦"));
                }
                data.add(new OperateWheatBean(3, "邀请上麦"));
            } else if (AccountManger.getInstance().getUserInfo().getUserId().equals(userId)) {
                data.add(new OperateWheatBean(5, "个人名片"));
                data.add(new OperateWheatBean(6, "清除礼物值"));
                data.add(new OperateWheatBean(1, "下麦旁听"));
            } else if (RoomDataManager.getInstance().getRoomDetails().getUserId().equals(userId)) {
                data.add(new OperateWheatBean(5, "个人名片"));
                data.add(new OperateWheatBean(6, "清除礼物值"));
            }
        } else if (userIdentity == 0) {
            if (ObjectUtils.isEmpty(userId)) {
                if (roomType == 100 && barleyNum == 1) {
                    return data;
                }
                if (!inWheat) {
                    data.add(new OperateWheatBean(0, "上麦"));
                }
                data.add(new OperateWheatBean(3, "邀请上麦"));
            } else if (AccountManger.getInstance().getUserInfo().getUserId().equals(userId)) {
                data.add(new OperateWheatBean(5, "个人名片"));
                data.add(new OperateWheatBean(6, "清除礼物值"));
            } else if (itemUserIdentity == 1) {
                data.add(new OperateWheatBean(5, "个人名片"));
                data.add(new OperateWheatBean(6, "清除礼物值"));
            }
        }
        return data;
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
            }
        });
        return operateWheatPop;
    }

    private void initData() {
        if (RoomDataManager.getInstance().getRoomDetails().getStage() == 1) {
            PlanetStatusBean planetStatusBean = new PlanetStatusBean();
            planetStatusBean.setStage(RoomDataManager.getInstance().getRoomDetails().getStage());
            setStage(planetStatusBean);
        }
    }

    /**
     * 阶段更新
     *
     * @param planetStatusBean
     */
    private void setStage(PlanetStatusBean planetStatusBean) {
        RoomDetailsBean roomDetails = RoomDataManager.getInstance().getRoomDetails();
        int stage = roomDetails.getStage();
        mBinding.itemTips.tv1.setSelected(stage == 1);
        mBinding.itemTips.tv2.setSelected(stage == 2);
        mBinding.itemTips.tv3.setSelected(stage == 3);
        if (roomDetails.getUserIdentity() == 0) {
            mBinding.llBt.setVisibility(View.VISIBLE);
            mBinding.tvDelayed.setVisibility(stage == 1 ? View.GONE : View.VISIBLE);
            mBinding.tvNextStage.setVisibility(VISIBLE);
            if (stage == 1) {
                mBinding.tvNextStage.setText("开始");
            } else if (stage == 2) {
                setCardiacValue(planetStatusBean.getHeartRateValue());
            } else if (stage == 3) {
                mBinding.tvNextStage.setText("关系设置");
            }
        } else {
            mBinding.llBt.setVisibility(View.GONE);
        }
        mBinding.ivDownTime.setVisibility(GONE);
        setWheatLocation();
        if ((stage == 2 || stage == 3)
                && ObjectUtils.isNotEmpty(planetStatusBean.getResidueTime())
                && BigDecimalUtils.compare(planetStatusBean.getResidueTime(), "0") == 1) {
            mHandle.removeCallbacksAndMessages(null);
            mBinding.itemTips.llTime.setVisibility(View.VISIBLE);
            String formattedDuration = getFormattedDuration(planetStatusBean.getResidueTime());
            mBinding.itemTips.tvTime.setText(formattedDuration);
            mHandle.postDelayed(new Runnable() {
                @Override
                public void run() {
                    long residueTimeLong = planetStatusBean.getResidueTimeLong();
                    residueTimeLong--;
                    planetStatusBean.setResidueTimeLong(residueTimeLong);
                    String formattedDuration = getFormattedDuration(planetStatusBean.getResidueTime());
                    if (residueTimeLong <= 0) {
                        mBinding.ivDownTime.setVisibility(GONE);
                        mBinding.itemTips.llTime.setVisibility(View.INVISIBLE);
                        mHandle.removeCallbacksAndMessages(null);
                    } else {
                        if (residueTimeLong <= 3) {
                            if (mBinding.ivDownTime.getVisibility() == GONE) {
                                mBinding.ivDownTime.setVisibility(View.VISIBLE);
                            }
                            if (residueTimeLong == 3) {
                                mBinding.ivDownTime.setImageResource(R.mipmap.ic_planet_time_3);
                            } else if (residueTimeLong == 2) {
                                mBinding.ivDownTime.setImageResource(R.mipmap.ic_planet_time_2);
                            } else {
                                mBinding.ivDownTime.setImageResource(R.mipmap.ic_planet_time_1);
                            }
                        }
                        mBinding.itemTips.tvTime.setText(formattedDuration);
                        mHandle.postDelayed(this, 1000);
                    }
                }
            }, 1000);
        } else {
            mBinding.ivDownTime.setVisibility(GONE);
            if (!"".equals(planetStatusBean.getResidueTime())) {
                mBinding.itemTips.llTime.setVisibility(View.INVISIBLE);
                mHandle.removeCallbacksAndMessages(null);
            }
        }
        List<RoomSeatBean> roomSeatBeans = RoomDataManager.getInstance().getRoomSeatBeans();
        for (int i = 0; i < roomSeatBeans.size(); i++) {
            if (i >= 1 && i < 7) {
                RoomSeatBean roomSeatBean = roomSeatBeans.get(i);
                if (ObjectUtils.isNotEmpty(roomSeatBean.getUserId())) {
                    ItemRoomPlanetWheatBinding itemRoomPlanetWheatBinding = mWheatViews.get(roomSeatBean.getBarleyNum());
                    if (itemRoomPlanetWheatBinding != null) {
                        itemRoomPlanetWheatBinding.tvAssist.setVisibility(stage == 2 ? View.VISIBLE : GONE);
                    }
                }
            }
        }
    }

    /**
     * 设置心动值
     *
     * @param heartRateValue
     */
    public void setCardiacValue(List<String> heartRateValue) {
        if (ObjectUtils.isNotEmpty(heartRateValue)) {
            for (int i = 0; i < heartRateValue.size(); i++) {
                String value = heartRateValue.get(i);
                if (i == 0) {
                    mBinding.layoutCardiac1.tvPlanetValue.setText(value);
                } else if (i == 1) {
                    mBinding.layoutCardiac2.tvPlanetValue.setText(value);
                } else if (i == 2) {
                    mBinding.layoutCardiac3.tvPlanetValue.setText(value);
                }
            }
            Collections.sort(heartRateValue, (o1, o2) -> Double.compare(Double.parseDouble(o2), Double.parseDouble(o1)));
            String s = heartRateValue.get(0);
            if (BigDecimalUtils.compare(s, "0") == 1) {
                mBinding.tvNextStage.setText("下一阶段");
                planetResult = true;
            } else {
                mBinding.tvNextStage.setText("牵手失败");
                planetResult = false;
            }
        }


    }

    private void setWheatLocation() {
        if (this.stage == RoomDataManager.getInstance().getRoomDetails().getStage()) {
            return;
        }
        stage = RoomDataManager.getInstance().getRoomDetails().getStage();
        if (RoomDataManager.getInstance().getRoomDetails().getStage() == 2) {
            mBinding.layoutCardiac1.getRoot().setVisibility(VISIBLE);
            mBinding.layoutCardiac2.getRoot().setVisibility(VISIBLE);
            mBinding.layoutCardiac3.getRoot().setVisibility(VISIBLE);
            ViewGroup.MarginLayoutParams layoutWheat1 = (ViewGroup.MarginLayoutParams) mBinding.itemWheat1.getRoot().getLayoutParams();
            layoutWheat1.rightMargin = SizeUtils.dp2px(-25);
            mBinding.itemWheat1.getRoot().setLayoutParams(layoutWheat1);
            ViewGroup.MarginLayoutParams layoutWheat2 = (ViewGroup.MarginLayoutParams) mBinding.itemWheat6.getRoot().getLayoutParams();
            layoutWheat2.leftMargin = SizeUtils.dp2px(-25);
            mBinding.itemWheat6.getRoot().setLayoutParams(layoutWheat2);

            ConstraintLayout.LayoutParams layoutWheat5 = (ConstraintLayout.LayoutParams) mBinding.itemWheat5.getRoot().getLayoutParams();
            layoutWheat5.endToEnd = ConstraintLayout.LayoutParams.UNSET;
            layoutWheat5.startToEnd = mBinding.layoutCardiac2.getRoot().getId();
            layoutWheat5.setMarginStart(SizeUtils.dp2px(-25));
            mBinding.itemWheat5.getRoot().setLayoutParams(layoutWheat5);

            ConstraintLayout.LayoutParams layoutWheat3 = (ConstraintLayout.LayoutParams) mBinding.itemWheat3.getRoot().getLayoutParams();
            layoutWheat3.setMarginStart(0);
            layoutWheat3.setMarginEnd(0);
            layoutWheat3.topToTop = mBinding.ivBg.getId();
            layoutWheat3.startToStart = ConstraintLayout.LayoutParams.UNSET;
            layoutWheat3.endToStart = mBinding.itemWheat4.getRoot().getId();
            mBinding.itemWheat3.getRoot().setLayoutParams(layoutWheat3);

            ConstraintLayout.LayoutParams layoutWheat4 = (ConstraintLayout.LayoutParams) mBinding.itemWheat4.getRoot().getLayoutParams();
            layoutWheat4.setMarginEnd(0);
            mBinding.itemWheat4.getRoot().setLayoutParams(layoutWheat4);
        } else {
            mBinding.layoutCardiac1.getRoot().setVisibility(GONE);
            mBinding.layoutCardiac2.getRoot().setVisibility(GONE);
            mBinding.layoutCardiac3.getRoot().setVisibility(GONE);
            mBinding.layoutCardiac1.tvPlanetValue.setText("0");
            mBinding.layoutCardiac2.tvPlanetValue.setText("0");
            mBinding.layoutCardiac3.tvPlanetValue.setText("0");
            ViewGroup.MarginLayoutParams layoutWheat1 = (ViewGroup.MarginLayoutParams) mBinding.itemWheat1.getRoot().getLayoutParams();
            layoutWheat1.rightMargin = SizeUtils.dp2px(30);
            mBinding.itemWheat1.getRoot().setLayoutParams(layoutWheat1);
            ViewGroup.MarginLayoutParams layoutWheat2 = (ViewGroup.MarginLayoutParams) mBinding.itemWheat6.getRoot().getLayoutParams();
            layoutWheat2.leftMargin = SizeUtils.dp2px(30);
            mBinding.itemWheat6.getRoot().setLayoutParams(layoutWheat2);

            ConstraintLayout.LayoutParams layoutWheat5 = (ConstraintLayout.LayoutParams) mBinding.itemWheat5.getRoot().getLayoutParams();
            layoutWheat5.endToEnd = ConstraintLayout.LayoutParams.PARENT_ID;
            layoutWheat5.startToEnd = ConstraintLayout.LayoutParams.UNSET;
            layoutWheat5.setMarginStart(SizeUtils.dp2px(0));
            mBinding.itemWheat5.getRoot().setLayoutParams(layoutWheat5);


            ConstraintLayout.LayoutParams layoutWheat3 = (ConstraintLayout.LayoutParams) mBinding.itemWheat3.getRoot().getLayoutParams();
            layoutWheat3.setMarginStart(SizeUtils.dp2px(80));
            layoutWheat3.topToTop = ConstraintLayout.LayoutParams.UNSET;
            layoutWheat3.startToStart = ConstraintLayout.LayoutParams.PARENT_ID;
            layoutWheat3.endToStart = ConstraintLayout.LayoutParams.UNSET;
            mBinding.itemWheat3.getRoot().setLayoutParams(layoutWheat3);

            ConstraintLayout.LayoutParams layoutWheat4 = (ConstraintLayout.LayoutParams) mBinding.itemWheat4.getRoot().getLayoutParams();
            layoutWheat4.setMarginEnd(SizeUtils.dp2px(80));
            mBinding.itemWheat4.getRoot().setLayoutParams(layoutWheat4);
        }
    }

    private void initListener() {
        RoomDataManager.getInstance().setLiveRoomListener(new RoomDataManager.LiveRoomListener() {
            @Override
            public void clearAllWheat(List<RoomSeatBean> roomSeatBeans) {
                setWheatAllInfo(roomSeatBeans);
            }

            @Override
            public void upWheat(UpWheatBean upWheatBean) {
                updateItem(upWheatBean.getPosition(), upWheatBean.getWheatList());
            }

            @Override
            public void onDownWheat(UpWheatBean upWheatBean) {
                updateItem(upWheatBean.getPosition(), upWheatBean.getWheatList());
            }

            @Override
            public void onClosedWheat(int type, String wheatId) {
                updateItem(type, wheatId);
            }

            @Override
            public void onShowGiftNum(String showGiftNum) {
                setShowGiftNum("1".equals(showGiftNum));
            }

            @Override
            public void updateWheatData(List<RoomSeatBean> data) {
                setWheatInfo(data);
            }

            @Override
            public void onShowWheatAperture(ArrayList<TRTCCloudDef.TRTCVolumeInfo> userVolumeInfo) {
                isShowAvatarAperture(userVolumeInfo);
            }

            @Override
            public void onMicStatus(String userId, boolean isOpenMic) {
                setMicStatus(userId, isOpenMic);
            }

            @Override
            public void switchWheat(RoomSeatBean from, RoomSeatBean to) {
                PlanetRoomView.this.switchWheat(from, to);
            }

            @Override
            public void showWheatGif(String wheatId, String userId, String gifUrl) {
                PlanetRoomView.this.showWheatGif(gifUrl, wheatId, userId);
            }

            @Override
            public void changePlanetState(PlanetStatusBean planetStatusBean) {
                setStage(planetStatusBean);
            }

            @Override
            public void setHeartRate(PlanetSetBean planetSetBean) {
                PlanetRelationResultPop planetRelationResultPop = new PlanetRelationResultPop(getContext(), planetSetBean);
                new XPopup.Builder(getContext()).enableDrag(false).asCustom(planetRelationResultPop).show();
            }

            @Override
            public void setPlanetResult(PlanetStatusBean planetResult) {

            }

            @Override
            public void setCardiacValue(List<String> heartRateValue) {
                PlanetRoomView.this.setCardiacValue(heartRateValue);
            }
        });
    }

    private void initClick() {
        mBinding.tvNextStage.setOnClickListener(view -> {
            if (planetListener != null) {
                if (stage == 1) {//邂逅阶段，点击开始下一阶段
                    planetListener.onPlanetClicked("1", "1");
                } else if (stage == 2) {//心动阶段，开始下一阶段
                    if (planetResult) {
                        planetListener.onPlanetClicked("2", "1");
                    } else {
                        planetListener.handFailed();
                    }

                } else if (stage == 3) {//关系设置
                    planetListener.openSetRelation();
                }
            }
        });
        mBinding.tvDelayed.setOnClickListener(view -> {
            if (planetListener != null) {
                planetListener.onPlanetClicked(String.valueOf(stage), "2");
            }
        });
    }

    public void setWheatData(List<RoomSeatBean> roomSeatBeans) {
        for (RoomSeatBean roomSeatBean : roomSeatBeans) {
            int barleyNum = roomSeatBean.getBarleyNum();
            ItemRoomPlanetWheatBinding itemRoomPlanetWheatBinding = mWheatViews.get(barleyNum);
            if (itemRoomPlanetWheatBinding != null) {
                setWheatView(roomSeatBean, itemRoomPlanetWheatBinding);
            }
        }
    }

    /**
     * 设置麦位数据
     *
     * @param seatBean
     * @param itemRoomWheatBinding
     */
    private void setWheatView(RoomSeatBean seatBean, ItemRoomPlanetWheatBinding itemRoomWheatBinding) {
        if (itemRoomWheatBinding == null) {
            return;
        }
        String userId = seatBean.getUserId();
        //当前麦位没有用户上麦
        if (ObjectUtils.isEmpty(userId)) {
            itemRoomWheatBinding.ivWheatGif.setImageDrawable(null);
            itemRoomWheatBinding.ivWheatGif.setVisibility(View.GONE);
            itemRoomWheatBinding.ivMicStatus.setVisibility(View.GONE);
            itemRoomWheatBinding.ivRoomHell.setVisibility(View.GONE);
            itemRoomWheatBinding.tvAssist.setVisibility(INVISIBLE);
            itemRoomWheatBinding.tvNum.setVisibility(GONE);
            itemRoomWheatBinding.tvUserName.setVisibility(GONE);
            int barleyNum = seatBean.getBarleyNum();
            if (barleyNum == 0) {
                itemRoomWheatBinding.tvUserName.setVisibility(VISIBLE);
                itemRoomWheatBinding.tvUserName.setText("主持位");
            } else {
                if (seatBean.getBarleyNum() != 10) {
                    itemRoomWheatBinding.tvUserName.setVisibility(VISIBLE);
                    itemRoomWheatBinding.tvNum.setVisibility(VISIBLE);
                    itemRoomWheatBinding.tvNum.setText(String.format("%s", barleyNum));
                    itemRoomWheatBinding.tvUserName.setText("空闲麦位");
                } else {
                    itemRoomWheatBinding.tvNum.setVisibility(GONE);
                    itemRoomWheatBinding.tvUserName.setVisibility(GONE);
                }
            }
            //是否封麦
            int isSeal = seatBean.getIsSeal();
            if (isSeal == 0) {
                itemRoomWheatBinding.ivAvatar.setImageResource(R.mipmap.ic_room_plent_def_wheat);
            } else {
                itemRoomWheatBinding.ivAvatar.setImageResource(R.mipmap.icon_room_lock_wheat);
            }
            itemRoomWheatBinding.llGiftNum.setVisibility(View.INVISIBLE);
            itemRoomWheatBinding.ivSvga.stopPlayAnim();
            itemRoomWheatBinding.ivAvatarAperture.stopPlayAnim();
            itemRoomWheatBinding.ivSvga.setVisibility(View.INVISIBLE);
            itemRoomWheatBinding.ivAvatarAperture.setVisibility(View.INVISIBLE);
        } else {
            if (seatBean.getBarleyNum() >= 1 && seatBean.getBarleyNum() <= 7) {
                itemRoomWheatBinding.tvAssist.setVisibility(stage == 2 ? View.VISIBLE : INVISIBLE);
            } else {
                itemRoomWheatBinding.tvAssist.setVisibility(GONE);
            }
            itemRoomWheatBinding.ivMicStatus.setVisibility(View.VISIBLE);
            itemRoomWheatBinding.ivMicStatus.setSelected(seatBean.getIsOpen() == 1);
            if (seatBean.getUserIdentity() == 0) {
                boolean b = RoomDataManager.getInstance().getRoomDetails().getDirectType() == 1;
                itemRoomWheatBinding.ivRoomHell.setVisibility(b ? View.VISIBLE : View.GONE);
                itemRoomWheatBinding.tvNum.setVisibility(View.GONE);
            } else {
                int barleyNum = seatBean.getBarleyNum();
                itemRoomWheatBinding.tvNum.setVisibility(View.VISIBLE);
                itemRoomWheatBinding.tvNum.setText(String.format("%s", barleyNum));
                itemRoomWheatBinding.ivRoomHell.setVisibility(View.GONE);
            }
            itemRoomWheatBinding.tvUserName.setText(seatBean.getNickname());
            ImageLoader.loadNetImage(itemRoomWheatBinding.ivAvatar.getContext(), seatBean.getAvatar(), R.mipmap.ava_default, itemRoomWheatBinding.ivAvatar);
            itemRoomWheatBinding.llGiftNum.setVisibility(isShowGiftNum ? View.VISIBLE : View.INVISIBLE);
            itemRoomWheatBinding.tvGiftNum.setText(seatBean.getGiftNum());
            String avatarFrameImage = seatBean.getAvatarFrameEffects();
            String speakStopEffects = seatBean.getSpeakStopEffects();
            if (ObjectUtils.isEmpty(speakStopEffects)) {
                speakStopEffects = URL_HEADER_EFFECTS;
                seatBean.setSpeakStopEffects(speakStopEffects);
            }
            if (ObjectUtils.isNotEmpty(speakStopEffects)) {
                itemRoomWheatBinding.ivAvatarAperture.loadEffect(new SvgaGiftBean(speakStopEffects, ""));
            }
            itemRoomWheatBinding.ivAvatarAperture.setVisibility(View.INVISIBLE);
            if (ObjectUtils.isNotEmpty(avatarFrameImage)) {
                itemRoomWheatBinding.ivSvga.setVisibility(View.VISIBLE);
                itemRoomWheatBinding.ivSvga.loadEffect(new SvgaGiftBean(avatarFrameImage, ""));
            } else {
                itemRoomWheatBinding.ivSvga.setVisibility(View.INVISIBLE);
            }
            if (ObjectUtils.isNotEmpty(seatBean.getWheatGifs())) {
                loadGif(seatBean, itemRoomWheatBinding.ivWheatGif);
            } else {
                itemRoomWheatBinding.ivWheatGif.setImageDrawable(null);
                itemRoomWheatBinding.ivWheatGif.setVisibility(View.GONE);
            }
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) itemRoomWheatBinding.llGiftNum.getLayoutParams();
            if (seatBean.getBarleyNum() == 0 || seatBean.getBarleyNum() == 10) {
                layoutParams.topToBottom = itemRoomWheatBinding.tvUserName.getId();
                layoutParams.topToTop = ConstraintLayout.LayoutParams.UNSET;
            } else {
                layoutParams.topToTop = ConstraintLayout.LayoutParams.PARENT_ID;
                layoutParams.topToBottom = ConstraintLayout.LayoutParams.UNSET;
            }
        }
        itemRoomWheatBinding.tvUserIdentity.setVisibility(seatBean.getBarleyNum() == 0 || seatBean.getBarleyNum() == 10 ? View.VISIBLE : View.GONE);
        if (seatBean.getBarleyNum() == 0) {
            itemRoomWheatBinding.tvUserIdentity.setText("主持人");
        } else if (seatBean.getBarleyNum() == 10) {
            itemRoomWheatBinding.tvUserIdentity.setText("嘉宾");
        }
        itemRoomWheatBinding.ivMicStatus.setVisibility(seatBean.getBarleyNum() == 0 || seatBean.getBarleyNum() == 10 ? View.GONE : itemRoomWheatBinding.ivMicStatus.getVisibility());
    }

    public void setRoomListener(RoomWheatListener listener) {
        this.listener = listener;
    }

    public void setPlanetListener(PlanetListener planetListener) {
        this.planetListener = planetListener;
    }

    /**
     * 更新单条数据
     *
     * @param position
     * @param data
     */
    public void updateItem(int position, List<RoomSeatBean> data) {
        for (RoomSeatBean datum : data) {
            int barleyNum1 = datum.getBarleyNum();
            if (barleyNum1 == position) {
                ItemRoomPlanetWheatBinding itemRoomWheatBinding = mWheatViews.get(barleyNum1);
                setWheatView(datum, itemRoomWheatBinding);
            }
        }
    }

    /**
     * 解，封麦位
     *
     * @param type
     * @param wheatId
     */
    public void updateItem(int type, String wheatId) {
        List<RoomSeatBean> roomSeatBeans = RoomDataManager.getInstance().getRoomSeatBeans();
        for (RoomSeatBean roomSeatBean : roomSeatBeans) {
            String id = roomSeatBean.getId();
            if (wheatId.equals(id)) {
                int barleyNum = roomSeatBean.getBarleyNum();
                ItemRoomPlanetWheatBinding itemRoomWheatBinding = mWheatViews.get(barleyNum);
                roomSeatBean.setIsSeal(type);
                if (itemRoomWheatBinding != null) {
                    if (type == 0) {
                        itemRoomWheatBinding.ivAvatar.setImageResource(R.mipmap.ic_room_default_wheat);
                    } else {
                        itemRoomWheatBinding.ivAvatar.setImageResource(R.mipmap.icon_room_lock_wheat);
                    }
                }
                break;
            }
        }
    }

    /**
     * 是否显示礼物值
     *
     * @param isShowGiftNum
     */
    public void setShowGiftNum(boolean isShowGiftNum) {
        this.isShowGiftNum = isShowGiftNum;
        List<RoomSeatBean> roomSeatBeans = RoomDataManager.getInstance().getRoomSeatBeans();
        for (RoomSeatBean roomSeatBean : roomSeatBeans) {
            int barleyNum = roomSeatBean.getBarleyNum();
            ItemRoomPlanetWheatBinding mWheatView = mWheatViews.get(barleyNum);
            if (mWheatView != null) {
                String userId = roomSeatBean.getUserId();
                if (ObjectUtils.isEmpty(userId)) {
                    mWheatView.llGiftNum.setVisibility(View.INVISIBLE);
                } else {
                    mWheatView.llGiftNum.setVisibility(isShowGiftNum ? View.VISIBLE : View.INVISIBLE);
                    mWheatView.tvGiftNum.setText(roomSeatBean.getGiftNum());
                }
            }
        }
    }

    /**
     * 更新礼物值
     *
     * @param data
     */
    public void setWheatInfo(List<RoomSeatBean> data) {
        List<RoomSeatBean> roomSeatBeans = RoomDataManager.getInstance().getRoomSeatBeans();
        for (RoomSeatBean dataItem : roomSeatBeans) {
            int barleyNum = dataItem.getBarleyNum();
            ItemRoomPlanetWheatBinding mWheatView = mWheatViews.get(barleyNum);
            if (mWheatView != null) {
                mWheatView.tvGiftNum.setText(dataItem.getGiftNum());
            }
        }

    }

    /**
     * 是否显示光圈
     *
     * @param items
     */
    public void isShowAvatarAperture(ArrayList<TRTCCloudDef.TRTCVolumeInfo> items) {
        List<RoomSeatBean> roomSeatBeans = RoomDataManager.getInstance().getRoomSeatBeans();
        for (TRTCCloudDef.TRTCVolumeInfo item : items) {
            String userId = item.userId;
            int volume = item.volume;
            for (RoomSeatBean roomSeatBean : roomSeatBeans) {
                if (userId.equals(roomSeatBean.getUserId())) {
                    int barleyNum = roomSeatBean.getBarleyNum();
                    roomSeatBean.setShowAvatarAperture(volume >= 20);
                    ItemRoomPlanetWheatBinding itemRoomWheatBinding = mWheatViews.get(barleyNum);
                    if (itemRoomWheatBinding != null) {
                        String speakStopEffects = roomSeatBean.getSpeakStopEffects();
                        if (ObjectUtils.isNotEmpty(speakStopEffects) && roomSeatBean.isShowAvatarAperture()) {
                            if (itemRoomWheatBinding.ivAvatarAperture.getVisibility() != View.VISIBLE) {
                                itemRoomWheatBinding.ivAvatarAperture.setVisibility(View.VISIBLE);
                                itemRoomWheatBinding.ivAvatarAperture.loadEffect(new SvgaGiftBean(speakStopEffects, ""));
                            }
                        } else {
                            itemRoomWheatBinding.ivAvatarAperture.setVisibility(View.INVISIBLE);
                        }
                        break;
                    }
                }
            }
        }
    }

    public void setMicStatus(String userId, boolean isOpenMic) {
        List<RoomSeatBean> roomSeatBeans = RoomDataManager.getInstance().getRoomSeatBeans();
        for (int i = 0; i < roomSeatBeans.size(); i++) {
            RoomSeatBean roomSeatBean = roomSeatBeans.get(i);
            if (roomSeatBean.getUserId().equals(userId)) {
                ItemRoomPlanetWheatBinding itemRoomWheatBinding = mWheatViews.get(roomSeatBean.getBarleyNum());
                if (itemRoomWheatBinding != null) {
                    roomSeatBean.setIsOpen(isOpenMic ? 1 : 0);
                    itemRoomWheatBinding.ivMicStatus.setSelected(roomSeatBean.getIsOpen() == 1);
                    String speakStopEffects = roomSeatBean.getSpeakStopEffects();
                    if (ObjectUtils.isNotEmpty(speakStopEffects) && roomSeatBean.isShowAvatarAperture() && roomSeatBean.getIsOpen() == 1) {
                        if (itemRoomWheatBinding.ivAvatarAperture.getVisibility() != View.VISIBLE) {
                            itemRoomWheatBinding.ivAvatarAperture.setVisibility(View.VISIBLE);
                            itemRoomWheatBinding.ivAvatarAperture.loadEffect(new SvgaGiftBean(speakStopEffects, ""));
                        }
                    } else {
                        itemRoomWheatBinding.ivAvatarAperture.setVisibility(View.INVISIBLE);
                    }
                    break;
                }
            }
        }
    }

    /**
     * 切换麦位
     *
     * @param from
     * @param to
     */
    public void switchWheat(RoomSeatBean from, RoomSeatBean to) {
        List<RoomSeatBean> roomSeatBeans = RoomDataManager.getInstance().getRoomSeatBeans();
        LinkedList<String> wheatGifs = new LinkedList<>();
        for (int i = 0; i < roomSeatBeans.size(); i++) {
            wheatGifs = roomSeatBeans.get(i).getWheatGifs();
            String id = roomSeatBeans.get(i).getId();
            if (id.equals(from.getId())) {
                setWheatView(from, mWheatViews.get(i));
                break;
            }
        }
        for (int i = 0; i < roomSeatBeans.size(); i++) {
            String id = roomSeatBeans.get(i).getId();
            if (id.equals(to.getId())) {
                to.setWheatGifs(wheatGifs);
                setWheatView(to, mWheatViews.get(i));
                break;
            }
        }
    }

    public void showWheatGif(String gifUrl, String wheatId, String userId) {
        List<RoomSeatBean> roomSeatBeans = RoomDataManager.getInstance().getRoomSeatBeans();
        for (int i = 0; i < roomSeatBeans.size(); i++) {
            RoomSeatBean roomSeatBean = roomSeatBeans.get(i);
            String id = roomSeatBean.getId();
            if (wheatId.equals(id) && userId.equals(roomSeatBean.getUserId())) {
                roomSeatBean.addWheatGif(gifUrl);
                ItemRoomPlanetWheatBinding itemRoomWheatBinding = mWheatViews.get(roomSeatBean.getBarleyNum());
                if (roomSeatBean.getWheatGifs().size() == 1 && itemRoomWheatBinding != null) {
                    loadGif(roomSeatBean, itemRoomWheatBinding.ivWheatGif);
                }
                break;
            }
        }
    }

    public String getFormattedDuration(String duration) {
        try {
            long totalSeconds = Long.parseLong(duration);
            long hours = totalSeconds / 3600;
            long minutes = (totalSeconds % 3600) / 60;
            long seconds = totalSeconds % 60;
            return String.format("%02d:%02d:%02d", hours, minutes, seconds);
        } catch (NumberFormatException e) {
            return "00:00:00"; // 异常处理返回默认值
        }
    }

    public void setWheatAllInfo(List<RoomSeatBean> data) {
        for (RoomSeatBean datum : data) {
            int barleyNum = datum.getBarleyNum();
            ItemRoomPlanetWheatBinding itemRoomPlanetWheatBinding = mWheatViews.get(barleyNum);
            setWheatView(datum, itemRoomPlanetWheatBinding);
        }
    }

    @Override
    protected void onDetachedFromWindow() {
        mHandle.removeCallbacksAndMessages(null);
        super.onDetachedFromWindow();
    }
}
