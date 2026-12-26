package com.benben.room.pop;


import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.alibaba.android.arouter.launcher.ARouter;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.commonRequest.AgreementUtils;
import com.benben.frame.base.manager.AccountManger;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.TurntableLotteryAdapter;
import com.benben.room.bean.LotteryResultBean;
import com.benben.room.bean.NewTurntableListBean;
import com.benben.widget.turntable.TurntableWheelView;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.material.tabs.TabLayout;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.BottomPopupView;

import java.util.List;
import java.util.Map;

/**
 * 抽奖-大转盘
 */
public class TurntablePop extends BottomPopupView {

    private final List<NewTurntableListBean> data;
    private NewTurntableListBean newTurntableListBean;
    private com.benben.room.databinding.PopTurntableBinding mBinding;
    private TurntableLotteryAdapter turntableLotteryAdapter;
    private boolean isStart = false;//是否开启抽奖
    private TurntableWheelView<NewTurntableListBean.TurnplateGoodsListDTO> wheelView;
    private List<LotteryResultBean> result;
    private boolean isStartWheel = false;

    public TurntablePop(Context context, List<NewTurntableListBean> data) {
        super(context);
        this.data = data;
        if (ObjectUtils.isNotEmpty(data)) {
            newTurntableListBean = data.get(0);
        }
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_turntable;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = DataBindingUtil.bind(getPopupImplView());
        initAdapter();
        initTab();
        initClick();
        mBinding.ivBg.measure(0, 0);
        mBinding.ivTitle.measure(0, 0);
//        Glide.with(mBinding.ivBg.getContext())
//                .asGif()
//                .skipMemoryCache(true)
//                .diskCacheStrategy(DiskCacheStrategy.AUTOMATIC)
//                .load("file:///android_asset/game/ic_turntable_content_pop_bg.gif")
//                .override(mBinding.ivBg.getMeasuredWidth(), mBinding.ivBg.getMeasuredHeight())
//                .listener(new RequestListener<GifDrawable>() {
//                    @Override
//                    public boolean onLoadFailed(@Nullable GlideException e, @Nullable Object model, @NonNull Target<GifDrawable> target, boolean isFirstResource) {
//                        return false;
//                    }
//
//                    @Override
//                    public boolean onResourceReady(@NonNull GifDrawable resource, @NonNull Object model, Target<GifDrawable> target, @NonNull DataSource dataSource, boolean isFirstResource) {
//                        resource.setLoopCount(Integer.MAX_VALUE);
//                        resource.start();
//                        return false;
//                    }
//                }).into(mBinding.ivBg);
//        Glide.with(mBinding.ivTitle.getContext())
//                .asGif()
//                .skipMemoryCache(true)
//                .diskCacheStrategy(DiskCacheStrategy.AUTOMATIC)
//                .load("file:///android_asset/game/ic_turntable_title.gif")
//                .override(mBinding.ivTitle.getMeasuredWidth(), mBinding.ivTitle.getMeasuredHeight())
//                .listener(new RequestListener<GifDrawable>() {
//                    @Override
//                    public boolean onLoadFailed(@Nullable GlideException e, @Nullable Object model, @NonNull Target<GifDrawable> target, boolean isFirstResource) {
//                        return false;
//                    }
//
//                    @Override
//                    public boolean onResourceReady(@NonNull GifDrawable resource, @NonNull Object model, Target<GifDrawable> target, @NonNull DataSource dataSource, boolean isFirstResource) {
//                        resource.setLoopCount(Integer.MAX_VALUE);
//                        resource.start();
//                        return false;
//                    }
//                }).into(mBinding.ivTitle);
        userExtend();
    }

    private void initTab() {
        if (ObjectUtils.isNotEmpty(data)) {
            for (NewTurntableListBean datum : data) {
                mBinding.tabLayout.addTab(mBinding.tabLayout.newTab().setCustomView(getTabView(datum)));
            }
            mBinding.tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
                @Override
                public void onTabSelected(TabLayout.Tab tab) {
                    updateTabTextColor(tab, true);
                }

                @Override
                public void onTabUnselected(TabLayout.Tab tab) {
                    updateTabTextColor(tab, false);
                }

                @Override
                public void onTabReselected(TabLayout.Tab tab) {

                }
            });
        }
        if (mBinding.tabLayout.getTabCount() > 0) {
            updateTabTextColor(mBinding.tabLayout.getTabAt(0), true);
        }
    }

    private void updateTabTextColor(TabLayout.Tab tab, boolean isSelected) {
        if (tab != null && tab.getCustomView() != null) {
            TextView textView = tab.getCustomView().findViewById(R.id.tv_title);
            textView.setTextColor(ColorUtils.getColor(
                    isSelected ? R.color.color_FFFFFF : R.color.color_FFFFFF_30
            ));
            if (isSelected && ObjectUtils.isNotEmpty(data)) {
                int position = tab.getPosition();
                newTurntableListBean = data.get(position);
                mBinding.wheel.removeAllViews();
                initData();
            }
        }
    }

    private void initClick() {
        mBinding.ivClose.setOnClickListener(view -> dismiss());
        mBinding.ivLotteryButton.setOnClickListener(v -> {
            if (isStart) {
                NewTurntableListBean.TurnplateGoldListDTO selectItem = turntableLotteryAdapter.getSelectItem();
                if (selectItem == null) {
                    ToastUtils.showShort("请选择抽奖次数");
                    return;
                }
                if (data == null) {
                    return;
                }
                if (isStartWheel) {
                    return;
                }
                lottery(this, Integer.parseInt(selectItem.getCount()), newTurntableListBean.getId());
            }
        });
        mBinding.tvTurntableRecord.setOnClickListener(v -> {
            TurntableRecordPop turntableRecordPop = new TurntableRecordPop(getActivity());
            new XPopup.Builder(getActivity()).enableDrag(false).asCustom(turntableRecordPop).show();
        });
        mBinding.llRecharge.setOnClickListener(v -> {
            ARouter.getInstance().build(RoutePathCommon.ACTIVITY_RECHARGE)
                    .navigation();
        });
        mBinding.ivTurntableTips.setOnClickListener(v -> {
            AgreementUtils.getConfig(getActivity(), "抽奖说明", 42);
        });
        mBinding.tvRecords.setOnClickListener(view -> {
            TurntableRecordPop turntableRecordPop = new TurntableRecordPop(getActivity());
            new XPopup.Builder(getActivity()).enableDrag(false).asCustom(turntableRecordPop).show();
        });
    }

    private void initData() {
        if (newTurntableListBean != null) {
            int isStart = newTurntableListBean.getIsStart();
            TurntablePop.this.isStart = isStart == 1;
            if (isStart == 0) {//未开启抽奖
                mBinding.ivLotteryButton.setImageResource(R.mipmap.ic_lottery_bg_no);
                mBinding.tvTime.setVisibility(View.VISIBLE);
                mBinding.tvTime.setText(String.format("下次开启时间\n%s", newTurntableListBean.getStartTime()));
            } else {
                mBinding.ivLotteryButton.setImageResource(R.mipmap.ic_turntable_button);
                mBinding.tvTime.setVisibility(View.GONE);
            }
            if (ObjectUtils.isNotEmpty(newTurntableListBean.getTurnplateGoodsList()) && TurntablePop.this.isStart) {
                wheelView = new TurntableWheelView<>(getContext(), newTurntableListBean.getTurnplateGoodsList());
                wheelView.setBackgroundResource(R.mipmap.ic_turntable_content_bg);
                mBinding.wheel.addView(wheelView);
                wheelView.setListener(new TurntableWheelView.RotateListener<NewTurntableListBean.TurnplateGoodsListDTO>() {
                    @Override
                    public void value(NewTurntableListBean.TurnplateGoodsListDTO data) {

                    }

                    @Override
                    public void endRotate() {
                        TurntableResultPop turntableResultPop = new TurntableResultPop(getContext(), result);
                        new XPopup.Builder(getActivity()).enableDrag(false).asCustom(turntableResultPop).show();
                        isStartWheel = false;
                    }
                });
            }
            turntableLotteryAdapter.setList(newTurntableListBean.getTurnplateGoldList());
        }
    }

    private void initAdapter() {
        mBinding.recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() {
            @Override
            public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                int itemCount = parent.getAdapter().getItemCount();
                if (childAdapterPosition == 0) {
                    outRect.left = SizeUtils.dp2px(16);
                    outRect.right = SizeUtils.dp2px(10);
                } else if (childAdapterPosition == itemCount) {
                    outRect.right = SizeUtils.dp2px(16);
                } else {
                    outRect.right = SizeUtils.dp2px(10);
                }
            }
        });
        mBinding.recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        turntableLotteryAdapter = new TurntableLotteryAdapter();
        mBinding.recyclerView.setAdapter(turntableLotteryAdapter);
        turntableLotteryAdapter.setOnItemClickListener((adapter, view, position) -> turntableLotteryAdapter.setSelectItem(position));
    }

    public void startLottery(List<LotteryResultBean> data) {
        this.result = data;
        if (ObjectUtils.isNotEmpty(data)) {
            boolean isStart = false;
            LotteryResultBean lotteryResultBean = data.get(0);
            String id = lotteryResultBean.getId();
            List<NewTurntableListBean.TurnplateGoodsListDTO> turnplateGoodsList = this.newTurntableListBean.getTurnplateGoodsList();
            for (int i = 0; i < turnplateGoodsList.size(); i++) {
                String id1 = turnplateGoodsList.get(i).getId();
                if (id.equals(id1)) {
                    wheelView.rotate(i + 1);
                    isStart = true;
                    break;
                }
            }
            if (!isStart) {
                wheelView.rotate(1);
            }
            isStartWheel = true;
        }
    }

    public void lottery(TurntablePop turntablePop, int lotteryNum, String turnplateId) {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ROOM_LOTTERY))
                .addParam("num", lotteryNum)
                .addParam("turnplateId", turnplateId)
                .setLoading(true)
                .build().postAsync(new ICallback<List<LotteryResultBean>>() {
                    @Override
                    public void onSuccess(List<LotteryResultBean> response) {
                        turntablePop.startLottery(response);
                        userExtend();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    private View getTabView(NewTurntableListBean turntableListBean) {
        View inflate = LayoutInflater.from(getActivity()).inflate(R.layout.item_turntable_points, null);
        TextView tvTabName = inflate.findViewById(R.id.tv_title);
        tvTabName.setText(String.format("%s积分区", turntableListBean.getGoldNum()));
        return inflate;
    }

    private void userExtend() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.URL_USER_EXTEND_DETAIL)
                .addParam("toUserId", AccountManger.getInstance().getUserInfo().getUserId())
                .build().getAsync(new ICallback<Map<String, String>>(false) {
                    @Override
                    public void onSuccess(Map<String, String> response) {
                        String pointNum = ObjectUtils.isEmpty(response.get("pointNum")) ? "0" : response.get("pointNum");
                        mBinding.tvPoints.setText("当前积分 " + pointNum);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }
}
