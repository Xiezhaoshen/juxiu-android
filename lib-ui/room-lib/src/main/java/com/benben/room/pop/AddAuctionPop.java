package com.benben.room.pop;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;

import androidx.annotation.NonNull;

import com.benben.basecommon.bean.MessageEvent;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.PatDurationListBean;
import com.benben.bean.RelationListBean;
import com.benben.dialog.CommonDialog;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.activity.CustomRelationActivity;
import com.benben.room.adapter.PatDurationAdapter;
import com.benben.room.adapter.PatRelationshipAdapter;
import com.benben.room.bean.GiftListBean;
import com.benben.room.databinding.PopPublishSaleBinding;
import com.benben.room.widget.room.RoomDataManager;
import com.benben.utils.AppDialogUtils;
import com.benben.widget.EqualSpacingItemDecoration;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.BottomPopupView;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

/**
 * 添加拍拍关系
 */
public class AddAuctionPop extends BottomPopupView {

    private com.benben.room.databinding.PopPublishSaleBinding mBinding;
    private PatRelationshipAdapter patRelationshipAdapter;
    private PatDurationAdapter patDurationAdapter;
    private GiftListBean giftListBean;

    public AddAuctionPop(@NonNull Context context) {
        super(context);
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_publish_sale;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopPublishSaleBinding.bind(getPopupImplView());
        initView();
        initAdapter();
        initData();
    }

    private void initData() {
        getRelationList(true);
        getPatDuration();
    }

    private void initView() {
        EventBus.getDefault().register(this);
        mBinding.edFlowTime.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                try {
                    int value = Integer.parseInt(editable.toString());
                    if (value < 1) {
                        mBinding.edFlowTime.setText("1");
                    } else if (value > 99) {
                        mBinding.edFlowTime.setText("99");
                    }
                } catch (NumberFormatException e) {
                    // 处理异常情况
                }
            }
        });
        mBinding.ivClose.setOnClickListener(view -> dismiss());
        mBinding.tvCancel.setOnClickListener(view -> dismiss());
        mBinding.tvAddPat.setOnClickListener(view -> addPat());
        mBinding.flPatGift.setOnClickListener(view -> {
            AddPatGiftPop addPatGiftPop = new AddPatGiftPop(getContext());
            addPatGiftPop.setOnAddGiftListener(giftListBean -> {
                AddAuctionPop.this.giftListBean = giftListBean;
                if (giftListBean != null) {
                    mBinding.llPatGift.setVisibility(GONE);
                    mBinding.clPatGift.setVisibility(VISIBLE);
                    String count = giftListBean.getCount();
                    String name = giftListBean.getName();
                    String image = giftListBean.getImage();
                    mBinding.tvGiftName.setText(name);
                    mBinding.tvCount.setText(count);
                    ImageLoader.loadNetImage(getContext(), image, mBinding.ivGiftImage);
                } else {
                    mBinding.llPatGift.setVisibility(VISIBLE);
                    mBinding.clPatGift.setVisibility(GONE);
                }
            });
            new XPopup.Builder(getContext()).enableDrag(false).asCustom(addPatGiftPop).show();
        });

    }

    private void initAdapter() {
        mBinding.recyclerView.addItemDecoration(new EqualSpacingItemDecoration(4, 8, false));
        mBinding.rvTime.addItemDecoration(new EqualSpacingItemDecoration(4, 8, false));
        patRelationshipAdapter = new PatRelationshipAdapter();
        mBinding.recyclerView.setAdapter(patRelationshipAdapter);
        patRelationshipAdapter.setOnItemClickListener((adapter, view, position) -> {
            RelationListBean item = patRelationshipAdapter.getItem(position);
            String id = item.getId();
            if ("-1".equals(id)) {
                CustomRelationActivity.start(getContext());
            } else {
                patRelationshipAdapter.setSelected(position);
            }
        });
        patRelationshipAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            if (view.getId() == R.id.iv_delete) {
                AppDialogUtils.showTwoBTDialog("温馨提示", "是否删除？", "取消", "确定", () -> {
                    String id = patRelationshipAdapter.getItem(position).getId();
                    deletePatRelationship(id, position);
                });
            }
        });
        patDurationAdapter = new PatDurationAdapter();
        mBinding.rvTime.setAdapter(patDurationAdapter);
        patDurationAdapter.setOnItemClickListener((adapter, view, position) -> {
            patDurationAdapter.setSelected(position);
        });
    }

    private void deletePatRelationship(String id, int position) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("relationId", id)
                .setUrl(BaseRequestApi.URL_DELETE_RELATION)
                .build()
                .getAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("删除成功");
                        patRelationshipAdapter.removeAt(position);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    /**
     * 关系列表
     */
    private void getRelationList(boolean isShowLoading) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("type", 2)
                .setUrl(BaseRequestApi.URL_RELATION_LIST)
                .build()
                .getAsync(new ICallback<List<RelationListBean>>(isShowLoading) {
                    @Override
                    public void onSuccess(List<RelationListBean> response) {
                        if (response == null) {
                            response = new ArrayList<>();
                        }
                        RelationListBean relationListBean = new RelationListBean();
                        relationListBean.setName("自定义");
                        relationListBean.setId("-1");
                        response.add(response.size(), relationListBean);
                        patRelationshipAdapter.setList(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    private void getPatDuration() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.URL_ROOM_TO_PAT_DURATION)
                .build()
                .getAsync(new ICallback<List<PatDurationListBean>>() {
                    @Override
                    public void onSuccess(List<PatDurationListBean> response) {
                        if (response == null) {
                            response = new ArrayList<>();
                        }
                        patDurationAdapter.setList(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    private void addPat() {
        RelationListBean item = patRelationshipAdapter.getSelected();
        if (item == null) {
            ToastUtils.showShort("请选择拍拍关系");
            return;
        }
        PatDurationListBean selected = patDurationAdapter.getSelected();
        if (selected == null) {
            ToastUtils.showShort("请选择有效期");
            return;
        }
        if (ObjectUtils.isEmpty(mBinding.edFlowTime.getText())) {
            ToastUtils.showShort("请输入竞拍时长");
            return;
        }
        if (giftListBean == null) {
            ToastUtils.showShort("请选择竞拍礼物");
            return;
        }
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("auctionDuration", mBinding.edFlowTime.getText().toString())
                .addParam("dayNum", selected.getMinuteNum())
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .addParam("giftId", giftListBean.getId())
                .addParam("giftNum", giftListBean.getCount())
                .addParam("relationId", item.getId())
                .addParam("type", 1)
                .setUrl(BaseRequestApi.URL_ROOM_TO_PAT_APPLY)
                .build().postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("发起成功");
                        dismiss();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent(MessageEvent event) {
        if (event.getType() == MessageEvent.REFRESH_RELATION) {
            getRelationList(false);
        }
    }

    @Override
    public void onDestroy() {
        EventBus.getDefault().unregister(this);
        super.onDestroy();
    }
}
