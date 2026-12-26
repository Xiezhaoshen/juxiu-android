package com.benben.frame.base.gift;

import static android.view.View.GONE;
import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;
import static com.benben.frame.base.app.BaseRequestApi.URL_SEND_LUCKY_BOX;

import android.graphics.PointF;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.InputType;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;

import com.alibaba.android.arouter.launcher.ARouter;
import com.benben.basecommon.widget.dialogfragment.BaseDialogFragment;
import com.benben.basecommon.widget.dialogfragment.ViewHolder;
import com.benben.bean.RelationListBean;
import com.benben.bean.RoomFriendStatusBean;
import com.benben.bean.RoomSeatBean;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.ConfigValueBean;
import com.benben.frame.base.commonRequest.AgreementUtils;
import com.benben.frame.base.gift.fragment.GiftBackPackFragment;
import com.benben.frame.base.gift.fragment.GiftCategoryFragment;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.base.utils.StringUtils;
import com.benben.frame.base.utils.AuditVersionHelper;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.utils.AppDialogUtils;
import com.benben.widget.R;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.AppUtils;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ScreenUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.material.tabs.TabLayout;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.interfaces.SimpleCallback;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 赠送礼物弹窗
 */
public class GiftPop extends BaseDialogFragment {
    private RecyclerView rvSelectUser;
    private LinearLayout llSelectUser;
    private TabLayout tabLayout;
    private ViewPager viewPager;
    private LinearLayout llGoldContent;
    private LinearLayout llSelectNum;
    private TextView tvGiftNum;
    private TextView tvGiftNumTitle;
    private TextView tvGiveGift;
    private TextView tvActivityDetails;
    private TextView tvGoldNum;
    private TextView tvLockTips;
    private TextView tvRecharge;
    private ImageView ivRecharge;
    private LinearLayout llGiftTips;
    private ConstraintLayout clActivityDetails;
    private ImageView ivSelectNum;
    private FrameLayout flFirstCharge;
    private GiftUserAdapter giftUserAdapter;
    private String directType;
    private String directId;
    private boolean isInWheat;
    private List<GiftCategory.GiftItem> data;
    private List<RoomSeatBean> roomSeatBeans;
    private List<GiftSendNumBean> giftSendNumBeans = new ArrayList<>();
    private onSendGiftListener listener;
    private LinkedHashMap<Integer, String> tableTitles;
    private TextView tv;
    private String categoryId;
    private PkInfoProvider pkInfoProvider;
    private boolean giftTabsInitialized = false;

    public void setPkInfoProvider(PkInfoProvider provider) {
        this.pkInfoProvider = provider;
    }

    public static GiftPop newInstance(String directType,
                                      String directId,
                                      boolean isInWheat,
                                      ArrayList<GiftCategory.GiftItem> data,
                                      List<RoomSeatBean> roomSeatBeans) {
        Bundle args = new Bundle();
        GiftPop fragment = new GiftPop();
        args.putString("directType", directType);
        args.putString("directId", directId);
        args.putBoolean("isInWheat", isInWheat);
        args.putSerializable("roomSeatBeans", (Serializable) roomSeatBeans);
        args.putParcelableArrayList("data", data);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onResume() {
        super.onResume();
        userExtend();
    }

    @Override
    public int setUpLayoutId() {
        return R.layout.pop_room_gift;
    }

    @Override
    public void convertView(ViewHolder holder, BaseDialogFragment dialog) {
        rvSelectUser = holder.getView(R.id.rv_select_user);
        llSelectUser = holder.getView(R.id.ll_select_user);
        llGoldContent = holder.getView(R.id.ll_gold_content);
        llSelectNum = holder.getView(R.id.ll_select_num);
        llGiftTips = holder.getView(R.id.ll_gift_tips);
        ivSelectNum = holder.getView(R.id.iv_select_num);
        tvGiftNum = holder.getView(R.id.tv_gift_num);
        tvGiftNumTitle = holder.getView(R.id.tv_gift_num_title);
        tabLayout = holder.getView(R.id.tab_layout);
        tvGiveGift = holder.getView(R.id.tv_give_gift);
        viewPager = holder.getView(R.id.view_pager);
        flFirstCharge = holder.getView(R.id.fl_first_charge);
        tvActivityDetails = holder.getView(R.id.tv_activity_details);
        tvGoldNum = holder.getView(R.id.tv_gold_num);
        tvRecharge = holder.getView(R.id.tv_recharge);
        ivRecharge = holder.getView(R.id.iv_recharge);
        tvLockTips = holder.getView(R.id.tv_lock_tips);
        clActivityDetails = holder.getView(R.id.cl_activity_details);
        tv = holder.getView(R.id.tv);
        Bundle arguments = getArguments();
        if (arguments != null) {
            directType = arguments.getString("directType", "");
            isInWheat = arguments.getBoolean("isInWheat", false);
            directId = arguments.getString("directId", "");
            data = arguments.getParcelableArrayList("data");
            roomSeatBeans = (List<RoomSeatBean>) arguments.getSerializable("roomSeatBeans");
        }
        if (roomSeatBeans == null) {
            roomSeatBeans = new ArrayList<>();
        }
        llSelectNum.measure(0, 0);
        getConfigValueRequest("version", "version");
        SelectionManager.getInstance().setListener(() -> {
            String count = SelectionManager.getInstance().getCount();
            if (ObjectUtils.isEmpty(count)) {
                count = "1";
            }
            tvGiftNum.setText(count);
        });
        initAdapter();
        initClick();
        getGiftSendNumList();
        // 审核版隐藏礼物面板充值入口（下游为微信/支付宝）
        applyRechargeEntryVisibility(false);
        AuditVersionHelper.check(this::applyRechargeEntryVisibility);
    }

    /**
     * @param isAudit true=审核版，隐藏「充值」文案/箭头与首充入口（保留余额展示）
     */
    private void applyRechargeEntryVisibility(boolean isAudit) {
        int visibility = isAudit ? GONE : VISIBLE;
        if (tvRecharge != null) {
            tvRecharge.setVisibility(visibility);
        }
        if (ivRecharge != null) {
            ivRecharge.setVisibility(visibility);
        }
        if (flFirstCharge != null) {
            flFirstCharge.setVisibility(visibility);
        }
        if (llGoldContent != null) {
            llGoldContent.setClickable(!isAudit);
            llGoldContent.setEnabled(!isAudit);
        }
    }

    private void initClick() {
        llSelectUser.setOnClickListener(v -> {
            //全选
            for (RoomSeatBean datum : giftUserAdapter.getData()) {
                datum.setSelect(!llSelectUser.isSelected());
            }
            giftUserAdapter.notifyItemRangeChanged(0, giftUserAdapter.getData().size(), "select");
            llSelectUser.setSelected(!llSelectUser.isSelected());
        });
        llGoldContent.setOnClickListener(view -> {
            //充值
//            RoomChargePop roomChargePop = new RoomChargePop(view.getContext());
//            new XPopup.Builder(view.getContext()).autoFocusEditText(false).enableDrag(false).asCustom(roomChargePop).show();
            if (tvRecharge != null && tvRecharge.getVisibility() != VISIBLE) {
                return;
            }
            if (AccountManger.getInstance().getUserInfo().getAdolescentModel() == 1) {
                ToastUtils.showShort("青少年模式已开启，暂不能使用该功能");
                return;
            }
            ARouter.getInstance().build(RoutePathCommon.ACTIVITY_RECHARGE).navigation();
        });
        llSelectNum.setOnClickListener(v -> {
            showSelectNum();
        });
        tvGiveGift.setOnClickListener(v -> {
            sendGift();
        });
        flFirstCharge.setOnClickListener(view -> {
            if (flFirstCharge.getVisibility() != VISIBLE) {
                return;
            }
            if (AccountManger.getInstance().getUserInfo().getAdolescentModel() == 1) {
                ToastUtils.showShort("青少年模式已开启，暂不能使用该功能");
                return;
            }
            FirstChargePop firstChargePop = new FirstChargePop(view.getContext());
            new XPopup.Builder(view.getContext())
                    .asCustom(firstChargePop)
                    .show();
            dismiss();
        });
        tvActivityDetails.setOnClickListener(v -> {
            if (!"2".equals(categoryId)) {
                ARouter.getInstance().build(RoutePathCommon.ACTIVITY_GIFT_EVENT)
                        .navigation();
            } else {
                AgreementUtils.getConfig(getActivity(), "福袋活动规则", 48);
            }
        });
    }

    private void initAdapter() {
        rvSelectUser.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        giftUserAdapter = new GiftUserAdapter();
        rvSelectUser.setAdapter(giftUserAdapter);
        giftUserAdapter.setOnItemClickListener((adapter, view, position) -> {
            RoomSeatBean item = giftUserAdapter.getItem(position);
            item.setSelect(!item.isSelect());
            giftUserAdapter.notifyItemChanged(position, "select");
            llSelectUser.setSelected(giftUserAdapter.getSelect().size() == roomSeatBeans.size());
        });
        setRoomSeatData();
    }

    private void initViewPager(String configValue) {
        if (giftTabsInitialized) {
            return;
        }
        giftTabsInitialized = true;
        List<GiftCategory> categories = new ArrayList<>();
        String appVersionCode = AppUtils.getAppVersionName();

        //1.普通礼物，2.福袋礼物，3.贵族礼物，4.挚友礼物，5.结婚房专属礼物，-1.背包
        tableTitles = new LinkedHashMap<>();
        if (ObjectUtils.isNotEmpty(directId)) {
            tableTitles.put(1, "普通礼物");
//            tableTitles.put(2, "福袋礼物");
//            tableTitles.put(3, "贵族礼物");
//            tableTitles.put(4, "挚友礼物");
            if (!appVersionCode.equalsIgnoreCase(configValue)) {
                tableTitles.put(-1, "背包");
            }
        } else {
            tableTitles.put(1, "普通礼物");
//            tableTitles.put(3, "贵族礼物");
//            tableTitles.put(4, "挚友礼物");
        }
//        if ("7".equals(directType) && isInWheat) {
//            tableTitles.put(5, "专属礼物");
//        }
        for (Map.Entry<Integer, String> entry : tableTitles.entrySet()) {
            Integer key = entry.getKey();
            String value = entry.getValue();
            TabLayout.Tab tab = tabLayout.newTab().setCustomView(getTabView(value, key == 1));
            tabLayout.addTab(tab);
            if (key == -1) {
                categories.add(new GiftCategory(value, directId, "-1", new ArrayList<>()));
            } else {
                categories.add(new GiftCategory(value, directId, key.toString(), generateGifts(key.toString())));
            }
        }

        GiftCategoryPagerAdapter giftCategoryPagerAdapter = new GiftCategoryPagerAdapter(getChildFragmentManager(), categories);
        viewPager.setAdapter(giftCategoryPagerAdapter);
        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
                setSelectTab(position, categories);
            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                setSelectTab(tab.getPosition(), categories);
                viewPager.setCurrentItem(tab.getPosition());
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {

            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {

            }
        });
        viewPager.setOffscreenPageLimit(Math.max(1, tableTitles.size() - 1));
        if (!categories.isEmpty()) {
            setSelectTab(0, categories);
        }
    }

    class GiftCategoryPagerAdapter extends FragmentStatePagerAdapter {
        private final List<GiftCategory> categories;

        public GiftCategoryPagerAdapter(@NonNull FragmentManager fm, List<GiftCategory> categories) {
            super(fm);
            this.categories = categories;
        }

        @NonNull
        @Override
        public Fragment getItem(int position) {
            GiftCategory category = categories.get(position);
            if ("-1".equals(category.getCategoryId())) {
                return GiftBackPackFragment.newInstance(category);
            }
            return GiftCategoryFragment.newInstance(category);
        }

        @Override
        public int getCount() {
            return tableTitles.size();
        }
    }

    private List<GiftCategory.GiftItem> generateGifts(String type) {
        List<GiftCategory.GiftItem> gifts = new ArrayList<>();
        if (data != null) {
            for (GiftCategory.GiftItem datum : data) {
                String giftType = datum.getGiftType();
                if (giftType.equals(type)) {
                    datum.setGiftType(type);
                    gifts.add(datum);
                }
            }
        }
        return gifts;
    }

    private View getTabView(String title, boolean isSelect) {
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.item_gift_table, null);
        TextView tvTabName = inflate.findViewById(R.id.tv_gift_tab_name);
        View view = inflate.findViewById(R.id.iv);
        tvTabName.setText(title);
        view.setVisibility(isSelect ? VISIBLE : INVISIBLE);
        tvTabName.setTypeface(isSelect ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
        tvTabName.setTextColor(isSelect ? ColorUtils.getColor(R.color.main_color) : ColorUtils.getColor(R.color.future_text_secondary));
        return inflate;
    }

    private void setSelectTab(int position, List<GiftCategory> categories) {
        for (int i = 0; i < tabLayout.getTabCount(); i++) {
            TabLayout.Tab tab = tabLayout.getTabAt(i);
            if (tab != null && tab.getCustomView() != null) {
                View inflate = tab.getCustomView();
                View view = inflate.findViewById(R.id.iv);
                TextView tvTabName = inflate.findViewById(R.id.tv_gift_tab_name);
                view.setVisibility(position == i ? VISIBLE : INVISIBLE);
                tvTabName.setTypeface(position == i ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
                tvTabName.setTextColor(position == i ? ColorUtils.getColor(R.color.main_color) : ColorUtils.getColor(R.color.future_text_secondary));
            }
        }
        GiftCategory giftCategory = categories.get(position);
//        iv.setVisibility("2".equals(giftCategory.getCategoryId()) ? INVISIBLE : VISIBLE);
//        tv.setVisibility("2".equals(giftCategory.getCategoryId()) ? INVISIBLE : VISIBLE);
        tvLockTips.setVisibility("2".equals(giftCategory.getCategoryId()) ? VISIBLE : INVISIBLE);
        String newCategoryId = giftCategory.getCategoryId();
        if ("-1".equals(newCategoryId) || "-1".equals(categoryId)) {
            if (categoryId == null || !newCategoryId.equals(categoryId)) {
                SelectionManager.getInstance().setSelectedItem(null);
                SelectionManager.getInstance().setItemCount("1");
                if (tvGiftNum != null) {
                    tvGiftNum.setText("1");
                }
            }
        }
        categoryId = newCategoryId;
//        if (clActivityDetails.getVisibility() == INVISIBLE) {
//            clActivityDetails.setVisibility(VISIBLE);
//        }
    }

    private GiftBackPackFragment findBackPackFragment() {
        for (Fragment fragment : getChildFragmentManager().getFragments()) {
            if (fragment instanceof GiftBackPackFragment) {
                return (GiftBackPackFragment) fragment;
            }
        }
        return null;
    }

    private void getGiftSendNumList() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_GIFT_SEND_NUM_LIST))
                .build().getAsync(new ICallback<List<GiftSendNumBean>>(false) {
                    @Override
                    public void onSuccess(List<GiftSendNumBean> response) {
                        if (response == null) {
                            response = new ArrayList<>();
                        }
                        if (ObjectUtils.isNotEmpty(giftSendNumBeans)) {
                            GiftSendNumBean giftSendNumBean = giftSendNumBeans.get(0);
                            String num = giftSendNumBean.getNum();
                            tvGiftNum.setText(num);
                            SelectionManager.getInstance().setCount(num);
                        } else {
                            tvGiftNum.setText("1");
                            SelectionManager.getInstance().setCount("1");
                        }
                        List<String> counts = new ArrayList<>();
                        for (GiftSendNumBean giftSendNumBean : response) {
                            counts.add(giftSendNumBean.getNum());
                        }
                        SelectionManager.getInstance().setCounts(counts);
                        giftSendNumBeans = response;
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        tvGiftNum.setText("1");
                        SelectionManager.getInstance().setCount("1");
                    }
                });
    }

    public void sendGift() {
        GiftCategory.GiftItem selectedItem = SelectionManager.getInstance().getSelectedItem();
        if (AccountManger.getInstance().getUserInfo().getAdolescentModel() == 1) {
            ToastUtils.showShort("青少年模式已开启，暂不能使用该功能");
            return;
        }
        if (ObjectUtils.isEmpty(selectedItem)) {
            ToastUtils.showShort("请选择赠送礼物");
            return;
        }
        List<RoomSeatBean> select = giftUserAdapter.getSelect();
        if (ObjectUtils.isEmpty(select)) {
            ToastUtils.showShort("请选择赠送对象");
            return;
        }
        // 对齐完整版：背包与商城统一走面板数量（llSelectNum / GiftNumPop），不再在赠送时弹输入框
        send();
    }

    private void send() {
        GiftCategory.GiftItem selectedItem = SelectionManager.getInstance().getSelectedItem();
        List<RoomSeatBean> select = giftUserAdapter.getSelect();
        ArrayList<String> objects = new ArrayList<>();
        for (RoomSeatBean roomSeatBean : select) {
            String userId = roomSeatBean.getUserId();
            objects.add(userId);
        }
        String receiveUserId = StringUtils.listToString(objects);
        String giftId = selectedItem.getId();
        String giftNum = SelectionManager.getInstance().getCount();
        if (ObjectUtils.isEmpty(giftNum)) {
            giftNum = "1";
        }
        String giftType = selectedItem.getGiftType();
        if ("4".equals(giftType)) {//挚友礼物选择挚友关系
            if (select.size() > 1) {
                ToastUtils.showShort("挚友礼物一次最多可选一人赠送");
                return;
            }
//            giveBestGift(giftId, giftNum, receiveUserId, select);
            getRelationList(selectedItem, roomSeatBeans.get(0), giftNum);
        } else {
            Map<String, Object> params = new HashMap<>();
            String url;
            if ("2".equals(giftType)) {
                params.put("luckyBoxId", giftId);
                params.put("luckyBoxNum", giftNum);
                url = URL_SEND_LUCKY_BOX;
            } else if ("-1".equals(giftType)) {
                params.put("knapsackId", selectedItem.getKnapsackId());
                params.put("goodsNum", giftNum);
                url = BaseRequestApi.URL_GIFT_BACKPACK_SEND;
            } else {
                params.put("goodsNum", giftNum);
                params.put("goodsId", giftId);
                url = BaseRequestApi.URL_SEND_GIFT;
            }
            params.put("directId", directId);
            params.put("othUserIds", receiveUserId);
            String currentPkId = "";
            if (pkInfoProvider != null) {
                currentPkId = pkInfoProvider.getPkId();
            }
            if (ObjectUtils.isNotEmpty(currentPkId)) {
                params.put("pkId", currentPkId);
            }
            ProRequest.get(ActivityUtils.getTopActivity())
                    .setUrl(url)
                    .addParams(params)
                    .setLoading(true)
                    .build().getAsync(true, new ICallback<String>(true) {

                        @Override
                        public void onSuccess(String response) {
                            ToastUtils.showShort("赠送成功");
                            userExtend();
                            if ("-1".equals(giftType)) {
                                refreshBackPackList();
                            }
                            if (listener != null) {
                                listener.sendGift(selectedItem);
                            }
                            dismiss();
                        }

                        @Override
                        public void onFail(String errorCode, String errorMsg) {

                        }
                    });
        }
    }

    private void showSelectNum() {
        GiftNumPop giftNumPop = new GiftNumPop(llSelectNum.getContext(), giftSendNumBeans, bean -> {
            String id = bean.getId();
            if ("-1".equals(id)) {
                // 背包自定义数量上限取库存；商城仍最多 10000
                GiftCategory.GiftItem selectedItem = SelectionManager.getInstance().getSelectedItem();
                int max = 10000;
                String hintMax = "10000";
                if (selectedItem != null && selectedItem.isBackPack()
                        && ObjectUtils.isNotEmpty(selectedItem.getGoodsNum())) {
                    try {
                        int goodsNum = Integer.parseInt(selectedItem.getGoodsNum());
                        if (goodsNum > 0) {
                            max = goodsNum;
                            hintMax = selectedItem.getGoodsNum();
                        }
                    } catch (NumberFormatException ignored) {
                    }
                }
                AppDialogUtils.showInputTwoDialog("礼物数量", "请输入数量，最多" + hintMax, "", "取消", "确定", InputType.TYPE_CLASS_NUMBER, 5, 1, max, content -> {
                    if (ObjectUtils.isNotEmpty(content)) {
                        SelectionManager.getInstance().setCount(content);
                        tvGiftNum.setText(content);
                    }
                });
            } else {
                SelectionManager.getInstance().setCount(bean.getNum());
                tvGiftNum.setText(bean.getNum());
            }
        });
        PointF pointF = new PointF();
        pointF.x = llSelectNum.getX() + (float) llSelectNum.getMeasuredHeight() / 2;
        pointF.y = ScreenUtils.getAppScreenHeight() - llSelectNum.getY() - (float) llSelectNum.getMeasuredHeight();
        new XPopup.Builder(llSelectNum.getContext()).atPoint(pointF).hasShadowBg(false).setPopupCallback(new SimpleCallback() {
            @Override
            public void onDismiss(BasePopupView popupView) {
                super.onDismiss(popupView);
                ivSelectNum.animate()
                        .rotation(0f)
                        .setDuration(300)
                        .start();
            }
        }).asCustom(giftNumPop).show();
        ivSelectNum.post(() -> {
            float rotation = ivSelectNum.getRotation();
            ivSelectNum.animate()
                    .rotation(rotation + 180f)
                    .setDuration(150)
                    .start();
        });
    }

    private void userExtend() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.URL_USER_EXTEND_DETAIL)
                .addParam("toUserId", AccountManger.getInstance().getUserInfo().getUserId())
                .build().getAsync(new ICallback<Map<String, String>>(false) {
                    @Override
                    public void onSuccess(Map<String, String> response) {
                        String integralNum = ObjectUtils.isEmpty(response.get("integralNum")) ? "0" : response.get("integralNum");
                        tvGoldNum.setText(integralNum);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    /**
     * 背包礼物赠送成功后刷新背包列表，并清空当前选中态
     */
    private void refreshBackPackList() {
        SelectionManager.getInstance().setSelectedItem(null);
        SelectionManager.getInstance().setItemCount("1");
        if (tvGiftNum != null) {
            tvGiftNum.setText("1");
        }
        GiftBackPackFragment backPackFragment = findBackPackFragment();
        if (backPackFragment != null) {
            backPackFragment.refresh();
        }
    }

    public interface onSendGiftListener {
        void sendGift(GiftCategory.GiftItem item);
    }

    public void setOnSendGiftListener(onSendGiftListener listener) {
        this.listener = listener;
    }

    private void setRoomSeatData() {
        if (roomSeatBeans.size() == 1) {
            for (RoomSeatBean roomSeatBean : roomSeatBeans) {
                roomSeatBean.setSelect(true);
            }
            llSelectUser.setSelected(true);
        }
        giftUserAdapter.setList(roomSeatBeans);
    }

    /**
     * 赠送挚友礼物校验
     *
     * @param giftId
     * @param giftNum
     * @param othUserIds
     * @param select
     */
    private void giveBestGift(String giftId, String giftNum, String othUserIds, List<RoomSeatBean> select) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.URL_GIVE_GIFT_BEST)
                .addParam("goodsId", giftId)
                .addParam("goodsNum", giftNum)
                .addParam("othUserIds", othUserIds)
                .build()
                .getAsync(new ICallback<List<RoomFriendStatusBean>>() {
                    @Override
                    public void onSuccess(List<RoomFriendStatusBean> response) {
                        if (ObjectUtils.isNotEmpty(response)) {
                            for (RoomFriendStatusBean roomFriendStatusBean : response) {
                                for (RoomSeatBean seatBean : select) {
                                    String seatBeanUserId = seatBean.getUserId();
                                    String userId = roomFriendStatusBean.getUserId();
                                    String toUserId = roomFriendStatusBean.getToUserId();
                                    if (userId.equals(seatBeanUserId) || toUserId.equals(seatBeanUserId)) {
                                        seatBean.setRoomFriendStatusBean(roomFriendStatusBean);
                                    }
                                }
                            }
                            for (RoomSeatBean seatBean : select) {
                                if (seatBean.getRoomFriendStatusBean() == null) {
                                    RoomFriendStatusBean roomFriendStatusBean = new RoomFriendStatusBean();
                                    roomFriendStatusBean.setApplyStatus(-1);
                                    roomFriendStatusBean.setRelationId("-1");
                                    roomFriendStatusBean.setRelationName("请选择挚友关系");
                                    seatBean.setRoomFriendStatusBean(roomFriendStatusBean);
                                }
                            }
                        } else {
                            for (RoomSeatBean seatBean : select) {
                                RoomFriendStatusBean roomFriendStatusBean = new RoomFriendStatusBean();
                                roomFriendStatusBean.setApplyStatus(-1);
                                roomFriendStatusBean.setRelationName("请选择挚友关系");
                                roomFriendStatusBean.setRelationId("-1");
                                seatBean.setRoomFriendStatusBean(roomFriendStatusBean);
                            }
                        }
                        RoomFriendApplyPop roomFriendApplyPop = new RoomFriendApplyPop(ActivityUtils.getTopActivity(), select, giftId, giftNum, directId);
                        new XPopup.Builder(ActivityUtils.getTopActivity()).enableDrag(false).asCustom(roomFriendApplyPop).show();
                        dismissAllowingStateLoss();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });

    }

    public void getConfigValueRequest(String configGroup, String configKey) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_CONFIG_VALUE))
                .addParam("configGroup", configGroup).addParam("configName", configKey)
                .build()
                .getAsync(new ICallback<ConfigValueBean>(false, false) {
                    @Override
                    public void onSuccess(ConfigValueBean response) {
                        String configValue = "";
                        if (response != null && ObjectUtils.isNotEmpty(response.getConfigValue())) {
                            configValue = response.getConfigValue();
                        }
                        initViewPager(configValue);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        initViewPager("");
                    }

                });
    }

    /**
     * 关系列表
     *
     * @param giftNum
     */
    private void getRelationList(GiftCategory.GiftItem selectedItem, RoomSeatBean item, String giftNum) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("type", 1)
                .setUrl(BaseRequestApi.URL_RELATION_LIST)
                .build()
                .getAsync(new ICallback<List<RelationListBean>>() {
                    @Override
                    public void onSuccess(List<RelationListBean> response) {
                        if (ObjectUtils.isNotEmpty(response)) {
                            response.get(0).setSelect(true);
                        }
                        RoomGiveFriendPop roomGiveFriendPop = new RoomGiveFriendPop(ActivityUtils.getTopActivity(), selectedItem, item, response, giftNum, directId);
                        new XPopup.Builder(ActivityUtils.getTopActivity()).asCustom(roomGiveFriendPop).show();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    /**
     * PK 信息实时提供接口，用于在发送礼物时获取最新 pkId/pkStatus
     */
    public interface PkInfoProvider {
        String getPkId();

        String getPkStatus();
    }

    @Override
    public void onDestroy() {
        SelectionManager.getInstance().onDestroy();
        super.onDestroy();
    }
}
