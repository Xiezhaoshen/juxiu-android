package com.benben.room.pop;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;

import androidx.annotation.NonNull;

import com.benben.basecommon.bean.MessageEvent;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.ConfigValueBean;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.bean.InviteRoomPkBean;
import com.benben.room.bean.PkInfoBean;
import com.benben.room.bean.RoomDetailsBean;
import com.benben.room.databinding.PopInviteRoomPkBinding;
import com.benben.room.widget.room.RoomDataManager;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.BottomPopupView;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 跨房pk邀请弹窗
 */
public class InviteRoomPkPop extends BottomPopupView {

    private final InviteRoomPkBean inviteRoomPkBean;
    private RoomDetailsBean selectedPkRoom;
    private PopInviteRoomPkBinding mBinding;

    public InviteRoomPkPop(@NonNull Context context, InviteRoomPkBean inviteRoomPkBean, int type) {
        super(context);
        this.inviteRoomPkBean = inviteRoomPkBean;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_invite_room_pk;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        EventBus.getDefault().register(this);
        mBinding = PopInviteRoomPkBinding.bind(getPopupImplView());
        // 视频房间也要允许自定义PK时长：
        // 原来视频房(roomType==1)会把整行隐藏，只能走配置里的固定选项，
        // 用户无法自己输入时长。这里统一显示，视频/音频都可用输入框设定。
        mBinding.llPkDuration.setVisibility(View.VISIBLE);
        //邀请房间跨房pk
        mBinding.ivBlueAvatar.setOnClickListener(v -> {
            if (inviteRoomPkBean != null) {
                return;
            }
            SelectPkRoomPop selectPkRoomPop = new SelectPkRoomPop(v.getContext(), roomDetailsBean -> {
                if (roomDetailsBean != null) {
                    selectedPkRoom = roomDetailsBean;
                    mBinding.tvBlueRoomName.setText(roomDetailsBean.getUserName());
                    ImageLoader.loadNetImage(mBinding.ivBlueAvatar.getContext(), roomDetailsBean.getUserAvatar(), mBinding.ivBlueAvatar);
                    mBinding.tvStartRoomPk.setEnabled(true);
                }
            }, Collections.emptySet(), null, RoomDataManager.getInstance().getRoomDetails().getDirectType());
            new XPopup.Builder(getContext())
                    .enableDrag(false)
                    .autoFocusEditText(false)
                    // 弹窗接近全屏高，若随键盘上移会把顶部搜索框顶出屏幕
                    .moveUpToKeyboard(false)
                    .asCustom(selectPkRoomPop)
                    .show();
        });
        mBinding.tvStartRoomPk.setOnClickListener(view -> {
            if (inviteRoomPkBean == null && selectedPkRoom == null) {
                ToastUtils.showShort("请先选择要PK的主播");
                return;
            }
            int roomType = RoomDataManager.getInstance().getRoomDetails().getRoomType();
            // 界面上有「PK时长」输入框时，以用户填写的为准（视频房间也一样）。
            // 之前视频房间直接忽略输入框去弹配置里的固定选项，
            // 用户改了输入框（比如 5 分钟）却仍按默认时长开 PK。
            int pkDurationMinutes = getPkDurationMinutes();
            if (pkDurationMinutes > 0) {
                startRoomPK(String.valueOf(pkDurationMinutes));
                return;
            }
            if (roomType == 1) {
                // 输入框为空/非法时，退回配置里的时长选项
                getConfigValueRequest("directPk", "pkCountChoose");
            }
        });
        if (inviteRoomPkBean != null) {
            // 主播昵称/头像优先，兼容服务端只下发房间标题/封面的情况
            mBinding.tvRedRoomName.setText(anchorName(inviteRoomPkBean.getUserName()));
            loadAnchorAvatar(mBinding.ivRedAvatar, inviteRoomPkBean.getUserAvatar());
            mBinding.tvBlueRoomName.setText(anchorName(inviteRoomPkBean.getInviteUserName()));
            loadAnchorAvatar(mBinding.ivBlueAvatar, inviteRoomPkBean.getInviteUserAvatar());
        } else {
            RoomDetailsBean myRoom = RoomDataManager.getInstance().getRoomDetails();
            mBinding.tvRedRoomName.setText(myRoom.getUserName());
            loadAnchorAvatar(mBinding.ivRedAvatar, myRoom.getUserAvatar());
            mBinding.ivBlueAvatar.setImageResource(R.mipmap.ava_default);
            mBinding.tvBlueRoomName.setText("");
        }
        mBinding.tvStartRoomPk.setEnabled(inviteRoomPkBean != null || selectedPkRoom != null);
    }

    /**
     * 主播昵称优先，为空时回退房间标题
     */
    private static String anchorName(String anchorName) {
        return ObjectUtils.isEmpty(anchorName) ? "主播" : anchorName;
    }

    /**
     * 主播头像优先，为空时回退房间封面
     */
    private static void loadAnchorAvatar(ImageView avatarView, String anchorAvatar) {
        ImageLoader.loadNetImage(avatarView.getContext(), anchorAvatar, R.mipmap.ava_default, avatarView);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMessage(MessageEvent message) {
        int type = message.getType();
        if (type == MessageEvent.CANCEL_INVITE_PK) {
            dismiss();
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    public void startRoomPK(String pkTime) {
        RoomDetailsBean myRoom = RoomDataManager.getInstance().getRoomDetails();
        int roomType = myRoom.getRoomType();
        String redDirectId;
        String blueDirectId;
        String redUserId;
        String blueUserId;
        if (inviteRoomPkBean != null) {
            redDirectId = inviteRoomPkBean.getDirectId();
            blueDirectId = inviteRoomPkBean.getInviteDirectId();
            redUserId = inviteRoomPkBean.getUserId();
            blueUserId = inviteRoomPkBean.getInviteUserId();
        } else if (selectedPkRoom != null) {
            redDirectId = myRoom.getId();
            blueDirectId = selectedPkRoom.getId();
            redUserId = myRoom.getUserId();
            blueUserId = selectedPkRoom.getUserId();
        } else {
            return;
        }
        // 兜底：pkTime 为空时读界面上的时长，避免不传时长导致服务端用默认值（30 秒）
        if (ObjectUtils.isEmpty(pkTime)) {
            int fallbackMinutes = getPkDurationMinutes();
            if (fallbackMinutes > 0) {
                pkTime = String.valueOf(fallbackMinutes);
            }
        }
        if (ObjectUtils.isEmpty(pkTime)) {
            ToastUtils.showShort("请先设置PK时长");
            return;
        }
        Map<String, Object> params = new HashMap<>();
        params.put("directId", myRoom.getId());
        params.put("pkType", roomType == 1 ? 3 : 2);
        params.put("redDirectIds", redDirectId);
        params.put("blueDirectIds", blueDirectId);
        params.put("redUserIds", redUserId);
        params.put("blueUserIds", blueUserId);
        if (ObjectUtils.isNotEmpty(pkTime)) {
            params.put("pkCountdown", pkTime);
        }
        ProRequest.get(getActivity())
                .addParams(params)
                .setUrl(BaseRequestApi.URL_START_PK)
                .build()
                .postAsync(new ICallback<PkInfoBean>() {
                    @Override
                    public void onSuccess(PkInfoBean response) {
                        dismiss();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        ToastUtils.showShort(ObjectUtils.isEmpty(errorMsg) ? "开始PK失败" : errorMsg);
                    }
                });

    }

    private int getPkDurationMinutes() {
        int minutes;
        try {
            minutes = Integer.parseInt(mBinding.etPkDuration.getText().toString().trim());
        } catch (NumberFormatException error) {
            ToastUtils.showShort("\u8bf7\u8f93\u5165PK\u65f6\u957f");
            return -1;
        }
        if (minutes < 1 || minutes > 60) {
            ToastUtils.showShort("PK\u65f6\u957f\u9700\u8bbe\u7f6e\u4e3a1\u5206\u949f\u81f360\u5206\u949f");
            return -1;
        }
        return minutes;
    }

    private void getConfigValueRequest(String configGroup, String configKey) {
        ProRequest.get(getActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_CONFIG_VALUE))
                .addParam("configGroup", configGroup)
                .addParam("configName", configKey)
                .build().getAsync(new ICallback<ConfigValueBean>() {
                    @Override
                    public void onSuccess(ConfigValueBean response) {
                        if (response != null) {
                            String configValue = response.getConfigValue();
                            if (configValue != null) {
                                List<String> split = List.of(configValue.split(","));
                                SingleColumnPop singleColumnPop = new SingleColumnPop(getContext(), "PK时长", split);
                                singleColumnPop.setChooseProvinceListener(content -> startRoomPK(content));
                                new XPopup.Builder(getContext()).enableDrag(false).asCustom(singleColumnPop).show();
                            }
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });
    }
}
