package com.benben.room.pop;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.alibaba.android.arouter.launcher.ARouter;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.bean.RoomSeatBean;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.PkModeAdapter;
import com.benben.room.bean.InviteRoomPkBean;
import com.benben.room.bean.PkInfoBean;
import com.benben.room.bean.RoomDetailsBean;
import com.benben.room.databinding.PopUserModePkBinding;
import com.benben.room.widget.room.RoomDataManager;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.BottomPopupView;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 多人pk方式
 */
public class PkModePop extends BottomPopupView {

    private PopUserModePkBinding mBinding;
    private PkModeAdapter blueAdapter;
    private PkModeAdapter redAdapter;
    private boolean videoPk;
    private boolean pkStarted;
    private final Set<String> acceptedNotifiedDirectIds = new HashSet<>();

    public PkModePop(@NonNull Context context) {
        super(context);
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_user_mode_pk;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        videoPk = isVideoRoom();
        if (videoPk) {
            RoomDataManager.getInstance().setMultiPkMode(false);
            RoomDataManager.getInstance().setMultiPkMode(true);
        }
        mBinding = PopUserModePkBinding.bind(getPopupImplView());
        initAdapter();
        if (videoPk) {
            EventBus.getDefault().register(this);
        }
        mBinding.llTips.setOnClickListener(v -> rebalanceTeams());
        mBinding.rvRed.setOnClickListener(v -> showMemberPicker(0));
        mBinding.rvBlue.setOnClickListener(v -> showMemberPicker(1));
        mBinding.ivSwitch.setOnClickListener(v -> switchMaster());
        mBinding.tvStartPk.setOnClickListener(view -> invitePkUser());
    }

    @Override
    public void onDestroy() {
        if (videoPk) {
            EventBus.getDefault().unregister(this);
            if (!pkStarted) {
                RoomDataManager.getInstance().setMultiPkMode(false);
            }
        }
        super.onDestroy();
    }

    private void initAdapter() {
        List<RoomSeatBean> roomSeatBeans = collectPkMembers();

        redAdapter = new PkModeAdapter(0);
        mBinding.rvRed.setAdapter(redAdapter);
        redAdapter.setOnItemClickListener((view, position) -> {
            if (view.getId() == R.id.tv_remove_invite) {
                removePendingInvite(redAdapter, position);
                return;
            }
            if (view.getId() == R.id.iv_contingent || view.getId() == R.id.tv_pk_contingent) {
                RoomSeatBean item = redAdapter.getItem(position);
                if (ObjectUtils.isEmpty(item.getUserId())
                        || view.getId() == R.id.tv_pk_contingent) {
                    showMemberPicker(0);
                } else {
                    moveMember(redAdapter, blueAdapter, position);
                }
            } else if (view.getId() == R.id.iv_avatar) {
                RoomSeatBean item = redAdapter.getItem(position);
                if (ObjectUtils.isNotEmpty(item.getUserId())) {
                    Bundle bundle = new Bundle();
                    bundle.putString("userId", item.getUserId());
                    bundle.putInt("isToFragment", 1);
                    ARouter.getInstance().build(RoutePathCommon.ACTIVITY_USER_DETAILS)
                            .with(bundle)
                            .navigation();
                } else {
                    showMemberPicker(0);
                }
            }
        });
        blueAdapter = new PkModeAdapter(1);
        mBinding.rvBlue.setAdapter(blueAdapter);
        blueAdapter.setOnItemClickListener((view, position) -> {
            if (view.getId() == R.id.tv_remove_invite) {
                removePendingInvite(blueAdapter, position);
                return;
            }
            if (view.getId() == R.id.iv_contingent || view.getId() == R.id.tv_pk_contingent) {
                RoomSeatBean item = blueAdapter.getItem(position);
                if (ObjectUtils.isEmpty(item.getUserId())
                        || view.getId() == R.id.tv_pk_contingent) {
                    showMemberPicker(1);
                } else {
                    moveMember(blueAdapter, redAdapter, position);
                }
            } else if (view.getId() == R.id.iv_avatar) {
                RoomSeatBean item = blueAdapter.getItem(position);
                if (ObjectUtils.isNotEmpty(item.getUserId())) {
                    Bundle bundle = new Bundle();
                    bundle.putString("userId", item.getUserId());
                    bundle.putInt("isToFragment", 1);
                    ARouter.getInstance().build(RoutePathCommon.ACTIVITY_USER_DETAILS)
                            .with(bundle)
                            .navigation();
                } else {
                    showMemberPicker(1);
                }
            }
        });
        List<RoomSeatBean> redSeatBeans = new ArrayList<>();
        List<RoomSeatBean> blueSeatBeans = new ArrayList<>();

        RoomSeatBean master = null;
        for (RoomSeatBean roomSeatBean : roomSeatBeans) {
            if (getHostUserId().equals(roomSeatBean.getUserId())) {
                master = roomSeatBean;
                break;
            }
        }
        if (master != null) {
            roomSeatBeans.remove(master);
            redSeatBeans.add(master);
        }
        for (RoomSeatBean roomSeatBean : roomSeatBeans) {
            if (roomSeatBean.getTeamSign() == 1) {
                blueSeatBeans.add(roomSeatBean);
            } else if (roomSeatBean.getTeamSign() == 0) {
                redSeatBeans.add(roomSeatBean);
            } else if (redSeatBeans.size() <= blueSeatBeans.size()) {
                redSeatBeans.add(roomSeatBean);
            } else {
                blueSeatBeans.add(roomSeatBean);
            }
        }

        blueAdapter.setData(blueSeatBeans);
        redAdapter.setData(redSeatBeans);
        redAdapter.addData(emptySlot());
        blueAdapter.addData(emptySlot());
        setupRecyclerView(mBinding.rvRed, redAdapter.getUserCount());
        setupRecyclerView(mBinding.rvBlue, blueAdapter.getUserCount());
        mBinding.ivSwitch.setSelected(redAdapter.getMasterData() != null
                || blueAdapter.getMasterData() != null);
    }

    private List<RoomSeatBean> collectPkMembers() {
        if (isVideoRoom()) {
            List<RoomSeatBean> hostMembers = new ArrayList<>();
            RoomDetailsBean details = RoomDataManager.getInstance().getRoomDetails();
            if (details != null && ObjectUtils.isNotEmpty(details.getUserId())) {
                RoomSeatBean host = new RoomSeatBean();
                host.setUserId(details.getUserId());
                host.setAvatar(details.getUserAvatar());
                host.setNickname(details.getUserName());
                host.setSex(details.getUserSex());
                host.setId("pk_host_" + details.getUserId());
                host.setDirectId(details.getId());
                host.setIsOpen(1);
                host.setTeamSign(0);
                hostMembers.add(host);
            }
            return hostMembers;
        }
        Map<String, RoomSeatBean> members = new LinkedHashMap<>();
        for (RoomSeatBean seat : RoomDataManager.getInstance().getRoomSeatBeans()) {
            if (seat != null && ObjectUtils.isNotEmpty(seat.getUserId())) {
                members.put(seat.getUserId(), seat);
            }
        }

        RoomDetailsBean details = RoomDataManager.getInstance().getRoomDetails();
        if (details != null) {
            List<RoomDetailsBean.UserDirectVOListDTO> onlineUsers =
                    RoomDataManager.getInstance().getOnlineUsers();
            if (ObjectUtils.isEmpty(onlineUsers)) {
                onlineUsers = details.getUserDirectVOList();
            }
            if (onlineUsers != null) {
                for (RoomDetailsBean.UserDirectVOListDTO user : onlineUsers) {
                    if (user == null || ObjectUtils.isEmpty(user.getUserId())
                            || !"1".equals(user.getIsBarley()) || members.containsKey(user.getUserId())) {
                        continue;
                    }
                    RoomSeatBean seat = new RoomSeatBean();
                    seat.setUserId(user.getUserId());
                    seat.setAvatar(user.getAvatar());
                    seat.setNickname(user.getNickname());
                    seat.setSex(user.getSex());
                    seat.setId("pk_" + user.getUserId());
                    seat.setIsOpen(1);
                    members.put(user.getUserId(), seat);
                }
            }
            List<RoomDetailsBean.UserDirectVOListDTO> roomUsers = details.getUserDirectVOList();
            if (roomUsers == null) {
                roomUsers = new ArrayList<>();
            }
            for (RoomDetailsBean.UserDirectVOListDTO user : roomUsers) {
                if (user == null || ObjectUtils.isEmpty(user.getUserId())
                        || !"1".equals(user.getIsBarley()) || members.containsKey(user.getUserId())) {
                    continue;
                }
                RoomSeatBean seat = new RoomSeatBean();
                seat.setUserId(user.getUserId());
                seat.setAvatar(user.getAvatar());
                seat.setNickname(user.getNickname());
                seat.setSex(user.getSex());
                seat.setId("pk_" + user.getUserId());
                seat.setIsOpen(1);
                members.put(user.getUserId(), seat);
            }
            String hostUserId = details.getUserId();
            if (ObjectUtils.isNotEmpty(hostUserId) && !members.containsKey(hostUserId)) {
                RoomSeatBean host = new RoomSeatBean();
                host.setUserId(hostUserId);
                host.setAvatar(details.getUserAvatar());
                host.setNickname(details.getUserName());
                host.setSex(details.getUserSex());
                host.setId("pk_host_" + hostUserId);
                host.setIsOpen(1);
                members.put(hostUserId, host);
            }
        }
        return new ArrayList<>(members.values());
    }

    private void showMemberPicker(int teamType) {
        if (videoPk) {
            showAnchorPicker(teamType);
            return;
        }
        List<RoomSeatBean> candidates = collectSelectableMembers();
        if (candidates.isEmpty()) {
            ToastUtils.showShort("暂无可加入的成员，请先邀请用户上麦或进入直播间");
            return;
        }
        SelectPkUserPop pop = new SelectPkUserPop(getContext(), candidates, member -> {
            PkModeAdapter target = teamType == 0 ? redAdapter : blueAdapter;
            if (!target.containsUser(member.getUserId())) {
                target.addData(0, member);
            }
            setupRecyclerView(mBinding.rvRed, redAdapter.getUserCount());
            setupRecyclerView(mBinding.rvBlue, blueAdapter.getUserCount());
        });
        new XPopup.Builder(getContext())
                .enableDrag(false)
                .autoFocusEditText(false)
                .asCustom(pop)
                .show();
    }

    private void showAnchorPicker(int teamType) {
        Set<String> excludedDirectIds = getAssignedDirectIds();
        SelectPkRoomPop pop = new SelectPkRoomPop(getContext(), room -> {
            if (redAdapter.containsDirectId(room.getId())
                    || blueAdapter.containsDirectId(room.getId())) {
                ToastUtils.showShort("\u8be5\u4e3b\u64ad\u5df2\u6dfb\u52a0");
                return;
            }
            PkModeAdapter target = teamType == 0 ? redAdapter : blueAdapter;
            RoomSeatBean anchor = fromAnchor(room);
            target.addData(0, anchor);
            RoomDataManager.getInstance().addMultiPkInvite(room.getId());
            setupRecyclerView(mBinding.rvRed, redAdapter.getUserCount());
            setupRecyclerView(mBinding.rvBlue, blueAdapter.getUserCount());
        }, excludedDirectIds, InviteRoomPkBean.PLACE_MULTI_PK, 0);
        new XPopup.Builder(getContext())
                .enableDrag(false)
                .autoFocusEditText(false)
                .moveUpToKeyboard(false)
                .asCustom(pop)
                .show();
    }

    private void removePendingInvite(PkModeAdapter adapter, int position) {
        if (position < 0 || position >= adapter.getData().size()) {
            return;
        }
        RoomSeatBean anchor = adapter.getItem(position);
        String invitedDirectId = anchor.getDirectId();
        if (ObjectUtils.isEmpty(invitedDirectId)) {
            return;
        }
        adapter.remove(position);
        ensurePlaceholder(adapter);
        RoomDataManager.getInstance().removeMultiPkInvite(invitedDirectId);
        setupRecyclerView(mBinding.rvRed, redAdapter.getUserCount());
        setupRecyclerView(mBinding.rvBlue, blueAdapter.getUserCount());
        cancelPendingInvite(invitedDirectId);
    }

    private void cancelPendingInvite(String invitedDirectId) {
        ProRequest.get(getActivity())
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .addParam("invitedDirectId", invitedDirectId)
                .setUrl(BaseRequestApi.URL_PK_CANCEL_INVITE)
                .build()
                .postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("\u5df2\u79fb\u9664\u4e3b\u64ad\u9080\u8bf7");
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        ToastUtils.showShort("\u5df2\u4ece\u9635\u8425\u79fb\u9664\uff0c\u53d6\u6d88\u539f\u9080\u8bf7\u5931\u8d25");
                    }
                });
    }

    private Set<String> getAssignedDirectIds() {
        Set<String> excludedDirectIds = new HashSet<>();
        for (RoomSeatBean seat : redAdapter.getData()) {
            if (ObjectUtils.isNotEmpty(seat.getDirectId())) {
                excludedDirectIds.add(seat.getDirectId());
            }
        }
        for (RoomSeatBean seat : blueAdapter.getData()) {
            if (ObjectUtils.isNotEmpty(seat.getDirectId())) {
                excludedDirectIds.add(seat.getDirectId());
            }
        }
        return excludedDirectIds;
    }

    private RoomSeatBean fromAnchor(RoomDetailsBean room) {
        RoomSeatBean seat = new RoomSeatBean();
        seat.setUserId(room.getUserId());
        seat.setAvatar(room.getUserAvatar());
        seat.setNickname(room.getUserName());
        seat.setSex(room.getUserSex());
        seat.setId("pk_anchor_" + room.getId());
        seat.setDirectId(room.getId());
        seat.setIsOpen(1);
        seat.setTeamSign(0);
        return seat;
    }

    private List<RoomSeatBean> collectSelectableMembers() {
        Map<String, RoomSeatBean> candidates = new LinkedHashMap<>();
        for (RoomSeatBean seat : collectPkMembers()) {
            candidates.put(seat.getUserId(), seat);
        }
        RoomDetailsBean details = RoomDataManager.getInstance().getRoomDetails();
        if (details != null && details.getUserDirectVOList() != null) {
            for (RoomDetailsBean.UserDirectVOListDTO user : details.getUserDirectVOList()) {
                if (user == null || ObjectUtils.isEmpty(user.getUserId())
                        || (!isVideoRoom() && !"1".equals(user.getIsBarley()))
                        || candidates.containsKey(user.getUserId())) {
                    continue;
                }
                candidates.put(user.getUserId(), fromUser(user));
            }
        }
        for (RoomDetailsBean.UserDirectVOListDTO user : RoomDataManager.getInstance().getOnlineUsers()) {
            if (user == null || ObjectUtils.isEmpty(user.getUserId())
                    || (!isVideoRoom() && !"1".equals(user.getIsBarley()))
                    || candidates.containsKey(user.getUserId())) {
                continue;
            }
            candidates.put(user.getUserId(), fromUser(user));
        }
        for (String selectedId : redAdapter.getPkUserData().split(",")) {
            candidates.remove(selectedId);
        }
        for (String selectedId : blueAdapter.getPkUserData().split(",")) {
            candidates.remove(selectedId);
        }
        List<RoomSeatBean> result = new ArrayList<>(candidates.values());
        result.removeIf(member -> ObjectUtils.isEmpty(member.getUserId()));
        return result;
    }

    private RoomSeatBean fromUser(RoomDetailsBean.UserDirectVOListDTO user) {
        RoomSeatBean seat = new RoomSeatBean();
        seat.setUserId(user.getUserId());
        seat.setAvatar(user.getAvatar());
        seat.setNickname(user.getNickname());
        seat.setSex(user.getSex());
        seat.setId("pk_user_" + user.getUserId());
        seat.setIsOpen(1);
        return seat;
    }

    private boolean isVideoRoom() {
        RoomDetailsBean details = RoomDataManager.getInstance().getRoomDetails();
        return details != null && details.getDirectType() == 0;
    }

    private void moveMember(PkModeAdapter from, PkModeAdapter to, int position) {
        RoomSeatBean member = from.remove(position);
        to.addData(member);
        ensurePlaceholder(from);
        ensurePlaceholder(to);
        setupRecyclerView(mBinding.rvRed, redAdapter.getUserCount());
        setupRecyclerView(mBinding.rvBlue, blueAdapter.getUserCount());
    }

    private void ensurePlaceholder(PkModeAdapter adapter) {
        for (RoomSeatBean item : adapter.getData()) {
            if (ObjectUtils.isEmpty(item.getUserId())) {
                return;
            }
        }
        adapter.addData(emptySlot());
    }

    private RoomSeatBean emptySlot() {
        RoomSeatBean placeholder = new RoomSeatBean();
        placeholder.setId("pk_placeholder");
        return placeholder;
    }

    private List<RoomSeatBean> collectAssignedMembers() {
        Map<String, RoomSeatBean> members = new LinkedHashMap<>();
        for (RoomSeatBean seat : redAdapter.getData()) {
            if (ObjectUtils.isNotEmpty(seat.getUserId())) {
                members.put(seat.getDirectId(), seat);
            }
        }
        for (RoomSeatBean seat : blueAdapter.getData()) {
            if (ObjectUtils.isNotEmpty(seat.getUserId())) {
                members.put(seat.getDirectId(), seat);
            }
        }
        return new ArrayList<>(members.values());
    }

    private String getHostUserId() {
        RoomDetailsBean details = RoomDataManager.getInstance().getRoomDetails();
        return details == null || details.getUserId() == null ? "" : details.getUserId();
    }

    private void setupRecyclerView(RecyclerView recyclerView, int itemCount) {
        GridLayoutManager layoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
        if (layoutManager == null) {
            layoutManager = new GridLayoutManager(recyclerView.getContext(), 2);
        }
        int spanCount;
        if (itemCount == 1) {
            spanCount = 1;
        } else if (itemCount <= 4 && itemCount >= 2) {
            spanCount = 2;
        } else {
            spanCount = 3;
        }
        layoutManager.setSpanCount(spanCount);
        recyclerView.setLayoutManager(layoutManager);
        int redItemCount = redAdapter.getUserCount();
        int blueAdapterItemCount = blueAdapter.getUserCount();
        mBinding.tvRedUser.setText(String.valueOf(redItemCount));
        mBinding.tvBlueUser.setText(String.valueOf(blueAdapterItemCount));
        boolean redStart = redAdapter.isStart();
        boolean blueStart = blueAdapter.isStart();
        boolean hasBothTeams = redStart && blueStart;
        boolean canStart = hasBothTeams;
        if (videoPk) {
            int pendingCount = 0;
            for (String directId : RoomDataManager.getInstance().getMultiPkInvitedDirectIds()) {
                if (!RoomDataManager.getInstance().isMultiPkInviteAccepted(directId)) {
                    pendingCount++;
                }
            }
            if (hasBothTeams) {
                canStart = canStart && pendingCount == 0;
                mBinding.tvStartPk.setText(pendingCount == 0
                        ? "\u5f00\u59cbPK"
                        : "\u7b49\u5f85\u4e3b\u64ad\u63a5\u53d7\u9080\u8bf7(" + pendingCount + ")");
            } else {
                mBinding.tvStartPk.setText("\u8bf7\u5148\u9009\u62e9\u7ea2\u84dd\u9635\u8425\u4e3b\u64ad");
            }
        }
        mBinding.tvStartPk.setEnabled(canStart);
    }

    private void switchMaster() {
        boolean participate = !mBinding.ivSwitch.isSelected();
        mBinding.ivSwitch.setSelected(participate);
        RoomSeatBean master = findHostMember();
        if (participate) {
            if (master != null && redAdapter.getMasterData() == null
                    && blueAdapter.getMasterData() == null) {
                redAdapter.addData(0, master);
            }
        } else {
            redAdapter.remove(master);
            blueAdapter.remove(master);
        }
        setupRecyclerView(mBinding.rvRed, redAdapter.getUserCount());
        setupRecyclerView(mBinding.rvBlue, blueAdapter.getUserCount());
    }

    private void rebalanceTeams() {
        List<RoomSeatBean> allMembers = videoPk ? collectAssignedMembers() : collectPkMembers();
        List<RoomSeatBean> redSeats = new ArrayList<>();
        List<RoomSeatBean> blueSeats = new ArrayList<>();
        boolean hostParticipates = mBinding.ivSwitch.isSelected();
        for (RoomSeatBean member : allMembers) {
            if (getHostUserId().equals(member.getUserId())) {
                if (hostParticipates) {
                    redSeats.add(member);
                }
            } else if (redSeats.size() <= blueSeats.size()) {
                redSeats.add(member);
            } else {
                blueSeats.add(member);
            }
        }
        if (redSeats.isEmpty() || blueSeats.isEmpty()) {
            ToastUtils.showShort("至少需要两位成员才能分配阵营");
            return;
        }
        redAdapter.setData(redSeats);
        blueAdapter.setData(blueSeats);
        redAdapter.addData(emptySlot());
        blueAdapter.addData(emptySlot());
        setupRecyclerView(mBinding.rvRed, redAdapter.getUserCount());
        setupRecyclerView(mBinding.rvBlue, blueAdapter.getUserCount());
        ToastUtils.showShort("已重新分配阵营");
    }

    private RoomSeatBean findHostMember() {
        String hostUserId = getHostUserId();
        for (RoomSeatBean seat : collectPkMembers()) {
            if (hostUserId.equals(seat.getUserId())) {
                return seat;
            }
        }
        return null;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMultiPkInviteChanged(MessageEvent message) {
        if (!videoPk || message == null
                || message.getType() != MessageEvent.MULTI_PK_INVITE_CHANGED) {
            return;
        }
        boolean removed = false;
        for (String directId : RoomDataManager.getInstance().getMultiPkRejectedDirectIds()) {
            removed = redAdapter.removeByDirectId(directId) || removed;
            removed = blueAdapter.removeByDirectId(directId) || removed;
        }
        if (removed) {
            ensurePlaceholder(redAdapter);
            ensurePlaceholder(blueAdapter);
            ToastUtils.showShort("\u4e3b\u64ad\u5df2\u62d2\u7eddPK\u9080\u8bf7");
        }
        for (String directId : RoomDataManager.getInstance().getMultiPkInvitedDirectIds()) {
            if (RoomDataManager.getInstance().isMultiPkInviteAccepted(directId)
                    && acceptedNotifiedDirectIds.add(directId)) {
                ToastUtils.showShort("\u4e3b\u64ad\u5df2\u63a5\u53d7PK\u9080\u8bf7");
            }
        }
        redAdapter.notifyDataSetChanged();
        blueAdapter.notifyDataSetChanged();
        setupRecyclerView(mBinding.rvRed, redAdapter.getUserCount());
        setupRecyclerView(mBinding.rvBlue, blueAdapter.getUserCount());
    }

    private void startVideoMultiPk() {
        int pkDurationSeconds = getPkDurationSeconds();
        if (pkDurationSeconds <= 0) {
            return;
        }
        String redDirectIds = redAdapter.getPkDirectIdData();
        if (ObjectUtils.isEmpty(redDirectIds)) {
            ToastUtils.showShort("\u8bf7\u81f3\u5c11\u9009\u62e9\u4e00\u4f4d\u7ea2\u961f\u4e3b\u64ad");
            return;
        }
        String blueDirectIds = blueAdapter.getPkDirectIdData();
        if (ObjectUtils.isEmpty(blueDirectIds)) {
            ToastUtils.showShort("\u8bf7\u81f3\u5c11\u9009\u62e9\u4e00\u4f4d\u84dd\u961f\u4e3b\u64ad");
            return;
        }
        for (String directId : RoomDataManager.getInstance().getMultiPkInvitedDirectIds()) {
            if (!RoomDataManager.getInstance().isMultiPkInviteAccepted(directId)) {
                ToastUtils.showShort("\u8fd8\u6709\u4e3b\u64ad\u672a\u63a5\u53d7PK\u9080\u8bf7");
                return;
            }
        }
        ProRequest.get(getActivity())
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .addParam("pkType", 3)
                .addParam("redDirectIds", redDirectIds)
                .addParam("blueDirectIds", blueDirectIds)
                .addParam("redUserIds", redAdapter.getPkUserData())
                .addParam("blueUserIds", blueAdapter.getPkUserData())
                .addParam("isOwner", mBinding.ivSwitch.isSelected() ? "1" : "0")
                .addParam("pkCountdownSeconds", pkDurationSeconds)
                .setUrl(BaseRequestApi.URL_START_PK)
                .build()
                .postAsync(new ICallback<PkInfoBean>() {
                    @Override
                    public void onSuccess(PkInfoBean response) {
                        pkStarted = true;
                        dismiss();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        ToastUtils.showShort(ObjectUtils.isEmpty(errorMsg)
                                ? "\u5f00\u542fPK\u5931\u8d25" : errorMsg);
                    }
                });
    }

    private void invitePkUser() {
        if (videoPk) {
            startVideoMultiPk();
            return;
        }
        int pkDurationSeconds = getPkDurationSeconds();
        if (pkDurationSeconds <= 0) {
            return;
        }
        String redPkUser = redAdapter.getPkUserData();
        if (ObjectUtils.isEmpty(redPkUser)) {
            return;
        }
        String bluePkUser = blueAdapter.getPkUserData();
        if (ObjectUtils.isEmpty(bluePkUser)) {
            return;
        }

        ProRequest.get(getActivity())
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .addParam("pkType", 1)
                .addParam("redDirectIds", RoomDataManager.getInstance().getRoomDetails().getId())
                .addParam("blueDirectIds", RoomDataManager.getInstance().getRoomDetails().getId())
                .addParam("redUserIds", redPkUser)
                .addParam("blueUserIds", bluePkUser)
                .addParam("isOwner", mBinding.ivSwitch.isSelected() ? "1" : "0")
                .addParam("pkCountdownSeconds", pkDurationSeconds)
                .setUrl(BaseRequestApi.URL_START_PK)
                .build()
                .postAsync(new ICallback<PkInfoBean>() {
                    @Override
                    public void onSuccess(PkInfoBean response) {
                        dismiss();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        ToastUtils.showShort(ObjectUtils.isEmpty(errorMsg) ? "开启PK失败" : errorMsg);
                    }
                });
    }

    private int getPkDurationSeconds() {
        int pkDurationMinutes;
        try {
            pkDurationMinutes = Integer.parseInt(
                    mBinding.etPkDuration.getText().toString().trim());
        } catch (NumberFormatException error) {
            ToastUtils.showShort("\u8bf7\u8f93\u5165PK\u65f6\u957f");
            return -1;
        }
        if (pkDurationMinutes < 1 || pkDurationMinutes > 60) {
            ToastUtils.showShort("PK\u65f6\u957f\u9700\u8bbe\u7f6e\u4e3a1\u5206\u949f\u81f360\u5206\u949f");
            return -1;
        }
        return pkDurationMinutes * 60;
    }
}
