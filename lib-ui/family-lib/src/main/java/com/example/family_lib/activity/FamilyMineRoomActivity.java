package com.example.family_lib.activity;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;

import com.benben.adapter.ListBean;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.ConfigValueBean;
import com.benben.frame.base.manager.AccountManger;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.activity.ChatRoomActivity;
import com.benben.room.bean.RoomDetailsBean;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.example.family_lib.FamilyPresenter;
import com.example.family_lib.FamilyRequestApi;
import com.example.family_lib.R;
import com.example.family_lib.adapter.FamilyUserAdapter;
import com.example.family_lib.bean.FamilyInfoBean;
import com.example.family_lib.bean.FamilyRoomBean;
import com.example.family_lib.bean.ZhuboListBean;
import com.example.family_lib.databinding.ActivityFamilyMineRoomBinding;
import com.example.family_lib.pop.AnchorAgreementPop;
import com.example.family_lib.pop.FamilyMineSettingPop;
import com.example.family_lib.pop.OutFamilyApplyPop;
import com.lxj.xpopup.XPopup;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;
import com.tencent.qcloud.tuicore.util.ToastUtil;

import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 创建日期   2025/1/13 10:46
 *
 * @author bcai
 * @类说明
 */
public class FamilyMineRoomActivity extends BaseMVPActivity<ActivityFamilyMineRoomBinding> {

    //    private FamilyRoomAdapter mAdapter;
    private FamilyMineSettingPop mSettingPop;
    private FamilyPresenter mPresenter;
    private String mFamilyId;
    private int mPage = 1;
    private int page = 1;
    private FamilyUserAdapter mAdapter;
    private FamilyInfoBean familyInfoBean;

    @Override
    protected void onResume() {
        super.onResume();
        mPage = 1;
        if (mPresenter != null) {
            mPresenter.getFamilyInfo(mFamilyId);
            getFamilyPeople();
        }
    }

    @Override
    protected boolean isDarkFont() {
        return true;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_family_mine_room;
    }

    @Override
    protected void onEvent() {

        click(mBinding.llFamilyApply, o -> {
            Bundle bundle1 = new Bundle();
            bundle1.putString("mFamilyId", mFamilyId);

            openActivity(FamilyApplyNoteActivity.class, bundle1);

        });


        click(mBinding.rightTitle, o -> {
            showExitPop();
        });
    }

    @Override
    protected void onInitView() {
        mFamilyId = getIntent().getStringExtra("mFamilyId");

        mBinding.imgBack.setOnClickListener(v -> finish());
        mBinding.rightTitle.setOnClickListener(v -> {
            //            showTwoBtnDialog("是否确认退出公会？", new IDialogListener() {
            //                @Override
            //                public void rightClick() {
            //                    mPresenter.setFamilyCancel(mFamilyId);
            //                }
            //            });
        });
        mBinding.ivMore.setOnClickListener(v -> {
            if (mSettingPop == null) {
                mSettingPop = new FamilyMineSettingPop(mActivity);
                mSettingPop.setOnClickListener(to -> {
                    mSettingPop.dismiss();
                    switch (to) {
                        case 1:
                            //移除
                            Bundle bundleUser1 = new Bundle();
                            bundleUser1.putString("index", mFamilyId);
                            bundleUser1.putString("indexType", "2");
                            openActivity(FamilyUserActivity.class, bundleUser1);
                            break;
                        case 2:  //设置
                            Bundle bundleSet = new Bundle();
                            bundleSet.putString("index", mFamilyId);
                            openActivity(FamilyMineSettingActivity.class, bundleSet);
                            break;
                        case 4:  //邀请
//                            //转让
//                            Bundle bundleUser2 = new Bundle();
//                            bundleUser2.putString("index", mFamilyId);
//                            bundleUser2.putString("indexType", "3");
//                            openActivity(FamilyUserActivity.class, bundleUser2);
                            break;

                    }
                });
            }
            mSettingPop.show();
        });

        mBinding.llFamilyApply.setOnClickListener(v -> {
            //            Bundle bundleApply = new Bundle();
            //            bundleApply.putString("index", mFamilyId);
            //            openActivity(HomeFamilyApplyNoteActivity.class, bundleApply);
        });

        mBinding.tvSubmit.setOnClickListener(v -> {
            if (mBinding.tvSubmit.getText().toString().trim().equals("申请加入")) {
                int realNameStatus = AccountManger.getInstance().getUserInfo().getIsCertification();
                if (realNameStatus != 1) {
                    AppDialogUtils.showTwoBTDialog("提示", "请先进行实名认证", "取消", "确定", () -> routeActivity(RoutePathCommon.ACTIVITY_AUTH_REAL));
                    return;
                }
                AnchorAgreementPop anchorAgreementPop = new AnchorAgreementPop(mActivity);
                anchorAgreementPop.setOnSignListener(() -> mPresenter.getFamilyAdd(mFamilyId, 0));
                new XPopup.Builder(mActivity).enableDrag(false).asCustom(anchorAgreementPop).show();
            }
        });
        initAdapter();
        initPresenter();
    }

    private void initPresenter() {
        mPresenter = new FamilyPresenter(mActivity, new FamilyPresenter.PresenterView() {
            @Override
            public void onFail(String errorMsg) {

            }

            @Override
            public void getFamilyAddSuccess(String data, String familyId, int position) {
                //                Bundle bundleFamily = new Bundle();
                //                bundleFamily.putString("index", familyId);
                //                routeActivity(RoutePathCommon.ACTIVITY_HOME_FAMILY_MINE, bundleFamily);
                //                finish();
                toast("申请成功");
                if (familyInfoBean != null) {
                    familyInfoBean.setUserStatus(1);
                }

                mBinding.llFamilyApply.setVisibility(View.GONE);
                mBinding.rightTitle.setVisibility(View.GONE);
                mBinding.ivEdit.setVisibility(View.GONE);

                mBinding.tvSubmit.setText("已申请，待审核");
                mBinding.tvSubmit.setVisibility(View.VISIBLE);
            }

            @Override
            public void getFamilyInfoSuccess(FamilyInfoBean data) {
                initFamilyInfo(data);
            }

            @Override
            public void getFamilyRoomListSuccess(List<FamilyRoomBean> data, String total) {


            }

            @Override
            public void setFamilyIntroSuccess(String msg, String intro) {
                //简介
                mBinding.tvIntroduce.setText(intro + "");
            }

            @Override
            public void getRoomSuccess(RoomDetailsBean response) {
                ChatRoomActivity.start(mActivity, response);

                finish();
            }

            @Override
            public void getOpenRoomSuccess(String roomId) {
                mPresenter.getRoom(roomId);
            }

            @Override
            public void exitFamily(String response) {
                ToastUtil.toastShortMessage("已提交申请，请耐心等待公会审核");
                finish();
            }

            @Override
            public void forceFamily(Object response) {
                ToastUtils.showShort("已强制退出公会");
                finish();
            }
        });
        mPresenter.getFamilyInfo(mFamilyId);
        getFamilyPeople();
    }

    private void initFamilyInfo(FamilyInfoBean data) {
        //identity 用户身份: 0-族长 1-已加入 2-未加入 3-已提交申请

        familyInfoBean = data;
        mBinding.tvType.setText(data.getType() == 1 ? "视频公会" : "音频公会");
        mBinding.tvType.setVisibility(View.VISIBLE);
        ImageLoader.loadNetImage(mActivity, BaseRequestApi.getImageUrl(data.getAvatar()), mBinding.ivHeader);

        ImageLoader.loadNetImage(mActivity, BaseRequestApi.getImageUrl(data.getAvatar()), mBinding.ivHeader);

        mBinding.tvName.setText(data.getName() + "");
        mBinding.tvId.setText("ID：" + data.getShowId() + "");
        mBinding.tvTime.setText(data.getCreateTime() + "创建");

        mBinding.tvUserNum.setText(data.getUserNum() + "人");
        //简介
        mBinding.tvIntroduce.setText(data.getIntro() + "");

        if (AccountManger.getInstance().getUserInfo().getId().equals(data.getUserId())) {
            mBinding.ivMore.setVisibility(View.VISIBLE);
            mBinding.rightTitle.setVisibility(View.GONE);
            mBinding.llFamilyApply.setVisibility(View.VISIBLE);
            mBinding.ivEdit.setVisibility(View.VISIBLE);
        } else {
            //状态（0.未申请，1.申请中，2.已加入）
            switch (data.getUserStatus()) {
                case 0:
                    mBinding.llFamilyApply.setVisibility(View.GONE);
                    mBinding.rightTitle.setVisibility(View.GONE);
                    mBinding.ivEdit.setVisibility(View.GONE);
                    mBinding.tvSubmit.setText("申请加入");
                    mBinding.tvSubmit.setVisibility(View.VISIBLE);
                    break;
                case 1:
                    mBinding.llFamilyApply.setVisibility(View.GONE);
                    mBinding.rightTitle.setVisibility(View.GONE);
                    mBinding.ivEdit.setVisibility(View.GONE);

                    mBinding.tvSubmit.setText("已申请，待审核");
                    mBinding.tvSubmit.setVisibility(View.VISIBLE);
                    break;
                case 2:
                    mBinding.llFamilyApply.setVisibility(View.GONE);
                    mBinding.rightTitle.setVisibility(View.VISIBLE);
                    mBinding.ivMore.setVisibility(View.GONE);
                    mBinding.ivEdit.setVisibility(View.GONE);
                    mBinding.rightTitle.setText("退出");
                    mBinding.rightTitle.setTextColor(getResources().getColor(R.color.white));
                    break;
            }
        }


        ////	状态（0.未申请，1.申请中，2.已加入）
        if (data.getUserStatus() == 2) {
            mBinding.rightTitle.setText("解约");
            mBinding.rightTitle.setVisibility(View.VISIBLE);
        } else {
            mBinding.rightTitle.setVisibility(View.GONE);
        }
    }

    private void showExitPop() {
        getConfigValueRequest("union", "deductMoney");
    }

    public void getConfigValueRequest(String configGroup, String configKey) {
        ProRequest.get(mActivity).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_CONFIG_VALUE))
                .addParam("configGroup", configGroup)
                .addParam("configName", configKey)
                .build().getAsync(new ICallback<ConfigValueBean>() {
                    @Override
                    public void onSuccess(ConfigValueBean response) {
                        if ("deductMoney".equals(configKey)) {
                            OutFamilyApplyPop outFamilyApplyPop = new OutFamilyApplyPop(mActivity, response.getConfigValue());
                            outFamilyApplyPop.showPopupWindow();
                            outFamilyApplyPop.setListener(new OutFamilyApplyPop.OutFamilyApplyListener() {
                                @Override
                                public void onOutFamilyApply(int type) {
                                    if (type == 1) {
                                        mPresenter.forceFamily(mFamilyId);
                                    } else {
                                        mPresenter.exitFamily(mFamilyId);
                                    }
                                    outFamilyApplyPop.dismiss();
                                }
                            });
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });
    }

    private void initAdapter() {
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                mPage++;
                getFamilyPeople();
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                mPage = 1;
                mPresenter.getFamilyInfo(mFamilyId);
                getFamilyPeople();
            }
        });

        mBinding.rvList.setLayoutManager(new GridLayoutManager(mActivity, 5));

        mAdapter = new FamilyUserAdapter();
        mBinding.rvList.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                ZhuboListBean item = mAdapter.getItem(position);
                Bundle bundle = new Bundle();
                bundle.putString("userId", item.getId());
                routeActivity(RoutePathCommon.ACTIVITY_USER_DETAILS, bundle);
            }
        });
        //
        //        mAdapter.setOnItemClickListener((adapter, view, position) -> {
        //            if (mAdapter.getData().get(position).getIsPassword() == 0) {
        //                if (mAdapter.getData().get(position).getDirectStatus() == 1) {
        //                    mPresenter.getOpenRoom(mAdapter.getData().get(position).getId());
        //                } else {
        //                    mPresenter.getRoom(mAdapter.getData().get(position).getId());
        //                }
        //            } else {
        //                RoomSetPassPop roomSetPassPop = new RoomSetPassPop(mActivity, mAdapter.getData().get(position).getId());
        //                roomSetPassPop.showPopupWindow();
        //            }
        //        });
    }

    private void initData(List<ZhuboListBean> listBean) {
        if (listBean == null) {
            listBean = new ArrayList<>();
        }
        if (mBinding.refreshLayout != null) {
            mBinding.refreshLayout.finishRefresh();
            mBinding.refreshLayout.finishLoadMore();
        }
        if (mPage == 1) {
            mAdapter.setNewInstance(listBean);
        } else {
            mAdapter.addData(listBean);
        }

        if (listBean.size() < 10) {
            mBinding.refreshLayout.finishLoadMoreWithNoMoreData();
        } else {
            mBinding.refreshLayout.setEnableLoadMore(false);
        }

        if (mAdapter.getData().size() > 0) {
            mBinding.noData.setVisibility(View.GONE);
        } else {
            mBinding.noData.setVisibility(View.VISIBLE);
        }

    }

    private void getFamilyPeople() {
        Map<String, Object> params = new HashMap<>();
        params.put("pageNum", page);
        params.put("pageSize", 20);
        params.put("unionId", mFamilyId);
        ProRequest.get(this).setUrl(FamilyRequestApi.getUrl(FamilyRequestApi.URL_UNION_UNIONANCHORLIST))
                .addParams(params).build()
                .postAsync(new ICallback<ListBean<ZhuboListBean>>() {
                    @Override
                    public void onSuccess(ListBean<ZhuboListBean> response) {
                        mBinding.tvUserNum2.setText("公会人员（" + response.getTotal() + "）");
                        initData(response.getRows());
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(MessageEvent type) {
        //        if (type.getType() == Constants.EVENTBUS_FAMILY_USER) {//刷新页面
        //            try {
        //                for (int i = 0; i < mAdapter.getData().size(); i++) {
        //                    RecordsBean recordsBean = mAdapter.getData().get(i);
        //                    if (recordsBean.id.equals(type.getContent())) {
        //                        mAdapter.remove(recordsBean);
        //                    }
        //                }
        //            } catch (Exception e) {
        //                LogPlus.e(e);
        //            }
        //        } else if (type.getType() == Constants.EVENTBUS_FAMILY_MAKE_OVER) {
        //            mPresenter.getFamilyInfo(mFamilyId);
        //            mPage = 1;
        //            mPresenter.getFamilyUser(mFamilyId, mPage);
        //        }
    }

}
