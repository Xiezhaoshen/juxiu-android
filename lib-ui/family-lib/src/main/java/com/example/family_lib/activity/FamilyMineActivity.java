package com.example.family_lib.activity;

import android.graphics.Typeface;
import android.os.Bundle;
import android.util.Log;
import android.view.View;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.viewpager.widget.ViewPager;

import com.alibaba.android.arouter.utils.TextUtils;
import com.benben.adapter.ListBean;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.basecommon.recycle.BaseFragmentAdapter;
import com.benben.dialog.CommonDialog;
import com.benben.dialog.InputNameDialog;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.manager.AccountManger;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.activity.ChatRoomActivity;
import com.benben.room.activity.CreateRoomActivity;
import com.benben.room.bean.RoomDetailsBean;
import com.benben.utils.AppDialogUtils;
import com.benben.widget.EqualSpacingItemDecoration;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.StringUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.example.family_lib.FamilyPresenter;
import com.example.family_lib.R;
import com.example.family_lib.adapter.FamilyRoomAdapter;
import com.example.family_lib.bean.FamilyInfoBean;
import com.example.family_lib.bean.FamilyRoomBean;
import com.example.family_lib.databinding.ActivityFamilyMineBinding;
import com.example.family_lib.fragment.FamilyDetailsFragment1;
import com.example.family_lib.fragment.FamilyFlowFragment;
import com.example.family_lib.pop.AnchorAgreementPop;
import com.example.family_lib.pop.FamilyMineSettingPop;
import com.lxj.xpopup.XPopup;
import com.tencent.qcloud.tuicore.util.ToastUtil;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 创建日期   2022/9/30 18:27
 *
 * @author jiangxiangyang
 * @类说明
 */
public class FamilyMineActivity extends BaseMVPActivity<ActivityFamilyMineBinding> {

    private FamilyRoomAdapter mAdapter;
    private FamilyMineSettingPop mSettingPop;
    private FamilyPresenter mPresenter;
    private String mFamilyId;
    private int mPage = 1;
    private FamilyInfoBean familyInfoBean;


    @Override
    protected int onLayoutId() {
        return R.layout.activity_family_mine;
    }


    @Override
    protected boolean isDarkFont() {
        return true;
    }

    @Override
    protected void onInitView() {
        mFamilyId = getIntent().getStringExtra("mFamilyId");
        Log.e("ywh", "mFamilyId---" + mFamilyId);
        initViewPager();
        //  initViewPager();
        initAdapter();
        initPresenter();
        mPresenter.getFamilyInfo(mFamilyId);
//        mPresenter.getFamilyRoomList(mFamilyId, mPage);

        getChatRoomList();
    }

    @Override
    protected void onResume() {
        super.onResume();
        mPage = 1;
        if (mPresenter != null) {
            mPresenter.getFamilyInfo(mFamilyId);
        }
    }

    private void initPresenter() {
        mPresenter = new FamilyPresenter(mActivity, new FamilyPresenter.PresenterView() {
            @Override
            public void onFail(String errorMsg) {

            }

            @Override
            public void getFamilyInfoSuccess(FamilyInfoBean data) {
                Log.e("ywh", "FamilyInfoBean===========" + data.getIntro());
                initFamilyInfo(data);
                mPresenter.getApplyCount(mFamilyId);
            }

            @Override
            public void getFamilyApplyCountSuccess(String count) {
                if (!TextUtils.isEmpty(count) && !count.equals("0")) {
                    mBinding.tvFamilyApply.setText(count + "");
                } else {
                    mBinding.tvFamilyApply.setText("0");
                }
            }

            @Override
            public void getFamilyRoomListSuccess(List<FamilyRoomBean> data, String total) {
                if (data != null && data.size() > 0) {
                    //   initData(data);
                    mAdapter.setNewInstance(data);
                    mBinding.tvRoomTitle.setText(String.format("（%s）", total));
                } else {
                    //   initData(new ArrayList<>());
                    mAdapter.setNewInstance(new ArrayList<>());
                    mBinding.tvRoomTitle.setText("（0）");
                }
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
                Map<String, String> params = new HashMap<>();
                params.put("directId", roomId);
                EventBus.getDefault().post(new MessageEvent<>(MessageEvent.GO_ROOM, params));
            }
        });
    }

    private void initFamilyInfo(FamilyInfoBean data) {
        familyInfoBean = data;
        Log.e("ywh", "FamilyInfoBean-----------" + data.getIntro());
        ImageLoader.loadNetImage(mActivity, BaseRequestApi.getImageUrl(data.getAvatar()), mBinding.ivHeader);
        mBinding.tvType.setText(data.getType() == 1 ? "视频公会" : "音频公会");
        mBinding.tvType.setVisibility(View.VISIBLE);
        mBinding.tvName.setText(data.getName() + "");
        mBinding.tvId.setText("ID：" + data.getShowId() + "");
        mBinding.tvTime.setText(data.getCreateTime() + "创建");

        mBinding.tvUserNum.setText(data.getUserNum() + "人");

        mBinding.tvNum.setText("(" + data.getUserNum() + "人)");
        //简介
        mBinding.tvIntroduce.setText(data.getIntro() + "");


        if (AccountManger.getInstance().getUserInfo().getId().equals(data.getUserId())) {
            mBinding.ivMore.setVisibility(View.VISIBLE);
            mBinding.rightTitle.setVisibility(View.GONE);
            mBinding.llFamilyApply.setVisibility(View.VISIBLE);
            mBinding.ivEdit.setVisibility(View.VISIBLE);
            mBinding.tvOpenRoom.setVisibility(View.GONE);
        } else if (AccountManger.getInstance().getUserInfo().getUnionType() == 2) {
            mBinding.ivMore.setVisibility(View.GONE);
            mBinding.rightTitle.setVisibility(View.GONE);
            mBinding.llFamilyApply.setVisibility(View.VISIBLE);
            mBinding.ivEdit.setVisibility(View.GONE);
            mBinding.tvOpenRoom.setVisibility(View.GONE);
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
            }
            String unionId = AccountManger.getInstance().getUserInfo().getUnionId();
            if (!TextUtils.isEmpty(unionId)) {
                mBinding.tvSubmit.setVisibility(View.GONE);
            }
        }


        //identity 用户身份: 0-族长 1-已加入 2-未加入 3-已提交申请
//        if ("0".equals(data.getRole())) {
//            mBinding.ivMore.setVisibility(View.VISIBLE);
//            mBinding.rightTitle.setVisibility(View.GONE);
//            mBinding.llFamilyApply.setVisibility(View.VISIBLE);
//            mBinding.ivEdit.setVisibility(View.VISIBLE);
//            mBinding.tvOpenRoom.setVisibility(View.VISIBLE);
//        } else if ("1".equals(data.getRole())) {
//            mBinding.llFamilyApply.setVisibility(View.GONE);
//            mBinding.rightTitle.setVisibility(View.VISIBLE);
//            mBinding.ivMore.setVisibility(View.GONE);
//            mBinding.ivEdit.setVisibility(View.GONE);
//            mBinding.rightTitle.setText("退出");
//            mBinding.rightTitle.setTextColor(getResources().getColor(R.color.white));
//        } else if ("2".equals(data.getRole())) {
//            mBinding.llFamilyApply.setVisibility(View.GONE);
//            mBinding.rightTitle.setVisibility(View.GONE);
//            mBinding.ivEdit.setVisibility(View.GONE);
//
//            //我的公会
//            if (!StringUtils.isEmpty(AccountManger.getInstance().getUserInfo().getUnionId()) && !"0".equals(AccountManger.getInstance().getUserInfo().getUnionId())) {
//                mBinding.tvSubmit.setVisibility(View.GONE);
//            } else {
//                mBinding.tvSubmit.setText("申请加入");
//                mBinding.tvSubmit.setVisibility(View.VISIBLE);
//            }
//        } else if ("3".equals(data.getRole())) {
//            mBinding.llFamilyApply.setVisibility(View.GONE);
//            mBinding.rightTitle.setVisibility(View.GONE);
//            mBinding.ivEdit.setVisibility(View.GONE);
//
//            mBinding.tvSubmit.setText("已申请，待审核");
//            mBinding.tvSubmit.setVisibility(View.VISIBLE);
//        }


//

//        ArrayList<String> strings = new ArrayList<>();
//        strings.add(String.format("公会主播(%d人)", data.getMemberNum()));
//        strings.add("收益统计");
//        strings.add("分成记录");
//        String[] stringArray = strings.toArray(new String[0]);
//        mBinding.tab.setViewPager(mBinding.vpContent, stringArray);
    }

    private BaseFragmentAdapter mFragmentAdapter;

    private void initViewPager() {
        FamilyDetailsFragment1 fragment = FamilyDetailsFragment1.getInstance(mFamilyId);
        FamilyFlowFragment fragment1 = new FamilyFlowFragment(mFamilyId);
        mFragmentAdapter = new BaseFragmentAdapter(getSupportFragmentManager());
        mBinding.vpContent.setAdapter(mFragmentAdapter);
        mBinding.vpContent.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
                setTab(position);
//                for (int i = 0; i < mBinding.tab.getTabCount(); i++) {
//                    if (position == i) {
//                        mBinding.tab.getTitleView(position).setTextSize(18f);
//                    } else {
//                        mBinding.tab.getTitleView(i).setTextSize(16f);
//                    }
//                }

            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });


        mFragmentAdapter.add(fragment);
        mFragmentAdapter.add(fragment1);
//        mFragmentAdapter.add(familyRoomFlowFragment);
//        mFragmentAdapter.add(fragment2);


        mFragmentAdapter.notifyDataSetChanged();
        mBinding.vpContent.setOffscreenPageLimit(3);
//        ArrayList<String> strings = new ArrayList<>();
//        strings.add("公会主播");
//        strings.add("收益统计");
////        strings.add("分成记录");
//        String[] stringArray = strings.toArray(new String[0]);
//        mBinding.tab.setViewPager(mBinding.vpContent, stringArray);
//        mBinding.tab.getTitleView(0).setTextSize(18f);
//        mBinding.tab.getTitleView(0).setTypeface(Typeface.DEFAULT_BOLD);

//        ArrayList<String> strings = new ArrayList<>();
//        strings.add(String.format("公会主播(%d人)", data.getUserNum()));
//        strings.add("收益统计");
//        strings.add("分成记录");
//        String[] stringArray = strings.toArray(new String[0]);
//        mBinding.tab.setViewPager(mBinding.vpContent, stringArray);

    }


    public void setTab(int position) {
        switch (position) {
            case 0:
                mBinding.tvAnchor.setTextColor(getColor(R.color.main_color));
                mBinding.tvAnchor.setTextSize(18f);
                mBinding.tvAnchor.setTypeface(Typeface.DEFAULT_BOLD);
                mBinding.tvNum.setTextColor(getColor(R.color.main_color));
                mBinding.tvNum.setTextSize(14f);
                mBinding.tvNum.setTypeface(Typeface.DEFAULT_BOLD);
                mBinding.tvFlow.setTextColor(getColor(R.color.color_FFFFFF_70));
                mBinding.tvFlow.setTextSize(16f);
                mBinding.tvFlow.setTypeface(null);
                mBinding.tvRoomFlow.setTextColor(getColor(R.color.color_FFFFFF_70));
                mBinding.tvRoomFlow.setTextSize(16f);
                mBinding.tvRoomFlow.setTypeface(null);
                break;
            case 1:
                mBinding.tvAnchor.setTextColor(getColor(R.color.color_FFFFFF_70));
                mBinding.tvAnchor.setTextSize(16f);
                mBinding.tvAnchor.setTypeface(null);
                mBinding.tvNum.setTextColor(getColor(R.color.color_FFFFFF_70));
                mBinding.tvNum.setTextSize(12f);
                mBinding.tvNum.setTypeface(null);
                mBinding.tvFlow.setTextColor(getColor(R.color.main_color));
                mBinding.tvFlow.setTextSize(18f);
                mBinding.tvFlow.setTypeface(Typeface.DEFAULT_BOLD);
                mBinding.tvRoomFlow.setTextColor(getColor(R.color.color_FFFFFF_70));
                mBinding.tvRoomFlow.setTextSize(16f);
                mBinding.tvRoomFlow.setTypeface(null);
                break;
            case 2:
                mBinding.tvAnchor.setTextColor(getColor(R.color.color_FFFFFF_70));
                mBinding.tvAnchor.setTextSize(16f);
                mBinding.tvAnchor.setTypeface(null);
                mBinding.tvNum.setTextColor(getColor(R.color.color_FFFFFF_70));
                mBinding.tvNum.setTextSize(12f);
                mBinding.tvNum.setTypeface(null);
                mBinding.tvFlow.setTextColor(getColor(R.color.color_FFFFFF_70));
                mBinding.tvFlow.setTextSize(16f);
                mBinding.tvFlow.setTypeface(null);
                mBinding.tvRoomFlow.setTextColor(getColor(R.color.main_color));
                mBinding.tvRoomFlow.setTextSize(18f);
                mBinding.tvRoomFlow.setTypeface(Typeface.DEFAULT_BOLD);
                break;

        }
    }

    private void initAdapter() {
        mAdapter = new FamilyRoomAdapter(1);
        mBinding.recyclerView.setLayoutManager(new GridLayoutManager(mActivity, 2) {
            @Override
            public boolean canScrollVertically() {
                return false;
            }
        });
        mBinding.recyclerView.addItemDecoration(new EqualSpacingItemDecoration(2, SizeUtils.dp2px(12), false));
        mBinding.recyclerView.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            FamilyRoomBean records = mAdapter.getItem(position);

            if (AccountManger.getInstance().getUserInfo() == null) {
                ToastUtils.showShort("未登录，请先登录");
                return;
            }
            //                if (records.getIsPassword() == 0 || records.getUserId().equals(AccountManger.getInstance().getUserId())) {
            //                    mPresenter.getOpenRoom(records.getId());
            //                } else {
            //                    RoomSetPassPop roomSetPassPop = new RoomSetPassPop(mActivity, mAdapter.getData().get(position).getId());
            //                    roomSetPassPop.showPop(pass -> roomPassCheck(records.getId(), pass));
            //                }

//            if (records.getDirectStatus() == 0) {
//                Map<String, String> params = new HashMap<>();
//                params.put("directId", records.getId());
//                EventBus.getDefault().post(new MessageEvent<>(MessageEvent.GO_ROOM, params));
//            } else {
//                AppDialogUtils.showTwoBTDialog("是否开启房间？", () -> {
//                    mPresenter.getOpenRoom(records.getId());
//                });
//            }
            Map<String, String> params = new HashMap<>();
            params.put("directId", records.getId());
            EventBus.getDefault().post(new MessageEvent<>(MessageEvent.GO_ROOM, params));
        });
    }

    //校验密码进入直播间
    public void roomPassCheck(String directId, String password) {
        Map<String, Object> params = new HashMap<>();
        params.put("directId", directId);
        params.put("password", password);
        ProRequest.get(this).addParams(params).setUrl(BaseRequestApi.URL_ROOM_PASS_CHECK).build().postAsync(new ICallback<Object>(true) {
            @Override
            public void onSuccess(Object response) {
                mPresenter.getOpenRoom(directId);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    @Override
    protected void onEvent() {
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
                        case 2:
                            Bundle bundleSet = new Bundle();
                            bundleSet.putString("index", mFamilyId);
                            openActivity(FamilyMineSettingActivity.class, bundleSet);
                            break;
                        case 3:
//                            //转让
//                            Bundle bundleUser2 = new Bundle();
//                            bundleUser2.putString("index", mFamilyId);
//                            bundleUser2.putString("indexType", "3");
//                            openActivity(FamilyUserActivity.class, bundleUser2);

                            //设置管理员
                            Bundle bundleManager = new Bundle();
                            bundleManager.putString("mFamilyId", mFamilyId);
                            openActivity(FamilyManagerActivity.class, bundleManager);


                            break;
                        case 4:
                            //邀请成员
                            Bundle bundle1 = new Bundle();
                            bundle1.putString("mFamilyId", mFamilyId);
                            openActivity(FamilyInviteMemberActivity.class, bundle1);

                            break;
                        case 5:
                            AppDialogUtils.showTwoBTDialog("确认解散公会？", new CommonDialog.OnClickListener() {
                                @Override
                                public void rightOnClick() {
                                    mPresenter.setFamilyClose(mFamilyId);
                                }
                            });

                            break;
                    }
                });
            }
            mSettingPop.show();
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
        mBinding.llRoomList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Bundle bundle1 = new Bundle();
                bundle1.putString("mFamilyId", mFamilyId);
                openActivity(FamilyRoomListActivity.class, bundle1);
            }
        });
        click(mBinding.llFamilyApply, o -> {
            Bundle bundle1 = new Bundle();
            bundle1.putString("mFamilyId", mFamilyId);

            openActivity(FamilyApplyNoteActivity.class, bundle1);
        });

        mBinding.tvOpenRoom.setOnClickListener(v -> {
            openActivity(CreateRoomActivity.class);
        });

        mBinding.ivEdit.setOnClickListener(v -> {
            //公会简介
            if (AccountManger.getInstance().getUserInfo().getUserId().equals(familyInfoBean.getUserId())) {
                InputNameDialog inputDialog = new InputNameDialog(mActivity, "编辑公会简介", R.style.Dialog);
                inputDialog.setmOnTextSendListener(new InputNameDialog.OnTextSendListener() {
                    @Override
                    public void onTextSend(String msg) {
                        if (StringUtils.isEmpty(msg)) {
                            ToastUtil.toastShortMessage("公会简介不能为空");
                        } else {
                            mPresenter.setFamilyIntro(mFamilyId, msg);
                        }
                    }

                    @Override
                    public void dismiss() {
                    }
                });
                inputDialog.show();
            }
        });

        mBinding.tvAnchor.setOnClickListener(view -> {
            setTab(0);
            mBinding.vpContent.setCurrentItem(0);
        });

        mBinding.tvNum.setOnClickListener(view -> {
            setTab(0);
            mBinding.vpContent.setCurrentItem(0);
        });

        mBinding.tvFlow.setOnClickListener(view -> {
            setTab(1);
            mBinding.vpContent.setCurrentItem(1);
        });
        mBinding.tvRoomFlow.setOnClickListener(v -> {
            setTab(2);
            mBinding.vpContent.setCurrentItem(2);
        });
    }

    @Override
    protected boolean isUseEventBus() {
        return true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void message(MessageEvent event) {
        if (event.getType() == MessageEvent.REFRESH_FAMILY_USER) {
            mPresenter.getFamilyInfo(mFamilyId);
            mPage = 1;
            mPresenter.getFamilyRoomList(mFamilyId, mPage);
        } else if (event.getType() == MessageEvent.REFRESH_FAMILY_MAKEOVER) {
            finish();
        }
    }

    private void getChatRoomList() {
        ProRequest.get(FamilyMineActivity.this)
                .addParam("pageNum", 1)
                .addParam("pageSize", 3)
                .addParam("unionId", mFamilyId)
                .setUrl(BaseRequestApi.URL_CHAT_LIST)
                .build()
                .postAsync(new ICallback<ListBean<FamilyRoomBean>>(false) {
                    @Override
                    public void onSuccess(ListBean<FamilyRoomBean> response) {
                        List<FamilyRoomBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        mAdapter.setList(rows);

                        mBinding.tvRoomNum.setText("(" + response.getTotal() + ")");
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

}
