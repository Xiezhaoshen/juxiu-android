package com.phyl.app.frame.ui.mine.fragment;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.benben.adapter.CompanyImageAdapter;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.BannerItemBean;
import com.benben.bean.SvgaGiftBean;
import com.benben.dome.settings.FeedBackActivity;
import com.benben.dome.settings.SettingActivity;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.WebViewActivity;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.ConfigByGroupBean;
import com.benben.frame.base.bean.UserInfo;
import com.benben.frame.base.commonRequest.AgreementUtils;
import com.benben.frame.base.commonRequest.UserRequestUtils;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.base.utils.AuditVersionHelper;
import com.benben.frame.dynamic.DynamicMineActivity;
import com.benben.frame.user.activity.CertificationInfoActivity;
import com.benben.frame.user.activity.InviteCenterActivity;
import com.benben.frame.user.activity.MineRoomRecordsActivity;
import com.benben.frame.user.activity.MyAttentionActivity;
import com.benben.frame.user.activity.MyVisitorActivity;
import com.benben.frame.user.activity.PersonalNewActivity;
import com.benben.frame.user.activity.UserDetailsActivity;
import com.benben.frame.user.bean.CertificationBean;
import com.benben.frame.user.utils.CommonUtil;
import com.benben.frame.wallet.activity.UserWalletActivity;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.widget.EqualSpacingItemDecoration;
import com.benben.widget.UserDetailsLabelView;
import com.benben.widget.pictureshow.BigImageUtils;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.example.family_lib.FamilyRequestApi;
import com.example.family_lib.activity.FamilyGuildHomeActivity;
import com.example.family_lib.activity.FamilyMineActivity;
import com.example.family_lib.activity.FamilyMineRoomActivity;
import com.example.family_lib.activity.FamilyResultActivity;
import com.example.family_lib.bean.FamilyInfoBean;
import com.phyl.app.R;
import com.phyl.app.databinding.FragmentMineNewBinding;
import com.phyl.app.frame.ui.mine.activity.AuthCoreActivity;
import com.phyl.app.frame.ui.mine.activity.CommonProblemActivity;
import com.phyl.app.frame.ui.mine.activity.DressHomeActivity;
import com.phyl.app.frame.ui.mine.activity.AnchorCenterActivity;
import com.phyl.app.frame.ui.mine.activity.MineRoomActivity;
import com.phyl.app.frame.ui.mine.activity.MyDressActivity;
import com.phyl.app.frame.ui.mine.activity.MyLevelActivity;
import com.phyl.app.frame.ui.mine.activity.PointsDetailsActivity;
import com.phyl.app.frame.ui.mine.activity.UserNobilityActivity;
import com.phyl.app.frame.ui.mine.adapter.SettingItemAdapter;
import com.phyl.app.frame.ui.mine.bean.SettingItemBean;
import com.tencent.qcloud.tuikit.tuichat.bean.ChatInfo;
import com.tencent.qcloud.tuikit.tuichat.classicui.page.TUIC2CChatActivity;
import com.tencent.qgame.animplayer.util.ScaleType;
import com.youth.banner.indicator.RectangleIndicator;
import com.youth.banner.listener.OnBannerListener;

import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import io.reactivex.rxjava3.functions.Consumer;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2022/4/25
 * Time: 14:27
 * 项目名称：base-demo
 * 类名称：CustomerServiceFragment
 */
public class MineFragment extends BaseMVPFragment<FragmentMineNewBinding> {
    /** 正式版：含贵族爵位 */
    // 「我的房间」「开播记录」「我的推广」已合并进「主播中心」页面，此处不再单列
    private String[] commonlyTitle = new String[]{"我的等级", "贵族爵位", "我的动态", "我的装扮", "主播中心", "公会广场"};
    private int[] commonlyIcon = new int[]{R.mipmap.ic_setting_level, R.mipmap.ic_setting_nobility,
            R.mipmap.ic_setting_dynamic, R.mipmap.ic_setting_dress, R.mipmap.ic_setting_anchor_center, R.mipmap.ic_setting_family};
    /** 审核版：隐藏贵族爵位 */
    private final String[] commonlyTitleAudit = new String[]{"我的等级", "我的动态", "我的装扮", "主播中心", "公会广场"};
    private final int[] commonlyIconAudit = new int[]{R.mipmap.ic_setting_level,
            R.mipmap.ic_setting_dynamic, R.mipmap.ic_setting_dress, R.mipmap.ic_setting_anchor_center, R.mipmap.ic_setting_family};
    private final String[] moreTitle = new String[]{"认证中心", "在线客服", "意见反馈", "平台教学"};
    private final int[] moreIcon = new int[]{R.mipmap.ic_setting_auth, R.mipmap.ic_setting_server, R.mipmap.ic_setting_faceback,
            R.mipmap.ic_setting_teaching};
    private SettingItemAdapter commonlyAdapter;

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_mine_new;
    }

    @Override
    protected void onInitView() {
        initAdapter();
        setCommonlyAdapter();
        mBinding.ivHeard.setScaleType(ScaleType.FIT_CENTER);
        // 审核版隐藏「贵族爵位」入口（商店审核）
        AuditVersionHelper.check(this::applyCommonlyMenuForAudit);
    }

    private void initAdapter() {
        mBinding.llMoreSetting.tvTitle.setVisibility(VISIBLE);
        mBinding.llMoreSetting.tvTitle.setText("更多服务");
        mBinding.llCommonlySetting.tvTitle.setVisibility(VISIBLE);
        mBinding.llCommonlySetting.tvTitle.setText("我的服务");

        List<SettingItemBean> moreData = new ArrayList<>();
        for (int i = 0; i < moreTitle.length; i++) {
            SettingItemBean settingItemBean = new SettingItemBean(i, moreTitle[i], moreIcon[i]);
            moreData.add(settingItemBean);
        }
        mBinding.llMoreSetting.recyclerView.setLayoutManager(new LinearLayoutManager(mContext));
        SettingItemAdapter moreAdapter = new SettingItemAdapter(moreData, false);
        mBinding.llMoreSetting.recyclerView.setAdapter(moreAdapter);
        moreAdapter.setOnItemClickListener((adapter, view, position) -> {
            SettingItemBean item = moreAdapter.getItem(position);
            int type = item.getResId();
            moreSettingIntent(type);
        });
    }

    private void getData(boolean isShowLoading) {
        UserRequestUtils.getInstance(mPresenter).getUserInfo(AccountManger.getInstance().getUserId(), new ICallback<UserInfo>(isShowLoading) {
            @Override
            public void onSuccess(UserInfo response) {
                int adolescentModel = AccountManger.getInstance().getUserInfo().getAdolescentModel();
                response.setAdolescentModel(adolescentModel);
                AccountManger.getInstance().setUserInfo(response);
                initData(response);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }


    private void initData(UserInfo userInfo) {
        ImageLoader.loadNetImage(getContext(), userInfo.getAvatar(), R.mipmap.ava_default, mBinding.ivUserAvatar);

        String avatarFrameImage = userInfo.getAvatarFrameEffects();
        if (!TextUtils.isEmpty(avatarFrameImage)) {
            mBinding.ivHeard.loadEffect(new SvgaGiftBean(avatarFrameImage, ""));
        } else {
            mBinding.ivHeard.stopPlayAnim();
        }

        String colorTone = userInfo.getColorTone();
        if (ObjectUtils.isNotEmpty(colorTone)) {
            mBinding.tvUserName.setTextColor(ColorUtils.string2Int(colorTone));
            mBinding.tvUserSignature.setTextColor(ColorUtils.string2Int(colorTone));
        } else {
            mBinding.tvUserName.setTextColor(ColorUtils.getColor(R.color.white));
            mBinding.tvUserSignature.setTextColor(ColorUtils.getColor(com.benben.frame.user.R.color.future_text_secondary));
        }
        mBinding.tvUserName.setText(userInfo.getNickname());


//        if (ObjectUtils.isNotEmpty(userInfo.getKingName())) {
//            mBinding.tvUserLvNobility.setVisibility(View.VISIBLE);
//            mBinding.tvUserLvNobility.setText(userInfo.getKingName());
//        } else {
//            mBinding.tvUserLvNobility.setVisibility(View.GONE);
//        }


//        if (ObjectUtils.isNotEmpty(userInfo.getHomeProvince())) {
//            mBinding.tvAddress.setVisibility(View.VISIBLE);
//            mBinding.tvAddress.setText(userInfo.getHomeProvince());
//        } else {
//            mBinding.tvAddress.setVisibility(View.GONE);
//        }


        mBinding.tvUserSignature.setText(String.format("个性签名：%s", ObjectUtils.isEmpty(userInfo.getSignature()) ? "" : userInfo.getSignature()));
        //	是否靓号（0.否，1.是）
        if (userInfo.getIsPretty() == 1) {
            mBinding.tvIdNum.setText(String.format("靓号：%s", userInfo.getShowId()));
            mBinding.tvIdNum.setTextColor(getResources().getColor(R.color.color_3276FE));
//            mBinding.tvPrettyNumber.setText(userInfo.getBoundNumber());
//            ImageLoader.loadNetImage(getContext(), userInfo.getBoundNumberImage(), mBinding.ivPrettyBg);
//            mBinding.llPrettyNumber.setVisibility(View.VISIBLE);
//            mBinding.llUserId.setVisibility(View.GONE);
        } else {
//            mBinding.llPrettyNumber.setVisibility(View.GONE);
//            mBinding.llUserId.setVisibility(View.VISIBLE);

            mBinding.tvIdNum.setText(String.format("靓号：%s", userInfo.getShowId()));
            mBinding.tvIdNum.setTextColor(getResources().getColor(R.color.future_text_secondary));
        }


        mBinding.tvVisitorNum.setText(userInfo.getVisitorNum());
        mBinding.tvFollowNum.setText(userInfo.getAttentionNum());
        mBinding.tvFansNum.setText(userInfo.getFansNum());

//        mBinding.tvAge.setText(userInfo.getAge());
        //头像框
//        if (ObjectUtils.isNotEmpty(userInfo.getGarlandEffects())) {
//            mBinding.ivHeard.setVisibility(View.VISIBLE);
//            SvgaImageUtils.getInstance().showHeader(mBinding.ivHeard.getContext(), userInfo.getGarlandEffects(), mBinding.ivHeard);
//        } else if (ObjectUtils.isNotEmpty(userInfo.getGarlandImage())) {
//            mBinding.ivHeard.setVisibility(View.VISIBLE);
//            ImageLoader.loadNetImage(mBinding.ivHeard.getContext(), userInfo.getGarlandImage(), mBinding.ivHeard);
//        } else {
//            mBinding.ivHeard.setVisibility(View.INVISIBLE);
//        }
        if (ObjectUtils.isNotEmpty(userInfo.getHomePageImage()) && userInfo.getHomePageImage().contains("http")) {
            ImageLoader.loadNetImage(mBinding.ivImageTab.getContext(), userInfo.getHomePageImage(), mBinding.ivImageTab);
        } else {
            mBinding.ivImageTab.setImageResource(R.drawable.ui_brand_mark);
        }
//        if (TextUtils.isEmpty(userInfo.getVoiceUrl())) {
//            mBinding.llVoice.setVisibility(GONE);
//        } else {
//            mBinding.llVoice.setVisibility(VISIBLE);
//            int duration = AudioPlayer.getInstance().getDuration(userInfo.getVoiceUrl());
//            mBinding.tvVoiceTime.setText(duration / 1000 + "S");
//        }
        List<UserDetailsLabelView.LabelItem> imageList = new ArrayList<>();
        //爵位：peerageImageEffects 强制 VAP，peerageImage 静图兜底
        String peerageImage = userInfo.getPeerageImage();
        String peerageEffects = userInfo.getPeerageImageEffects();
        if (ObjectUtils.isNotEmpty(peerageEffects) || ObjectUtils.isNotEmpty(peerageImage)) {
            UserDetailsLabelView.LabelItem peerageItem =
                    new UserDetailsLabelView.LabelItem(true, true, peerageImage);
            peerageItem.setEffectUrl(peerageEffects);
            imageList.add(peerageItem);
        }

        //财富等级
        if (ObjectUtils.isNotEmpty(userInfo.getWealthImage())) {
            String consumeImage = userInfo.getWealthImage();
            imageList.add(new UserDetailsLabelView.LabelItem(false, true, consumeImage));
        }
        //魅力等级
        if (ObjectUtils.isNotEmpty(userInfo.getCharmImage())) {
            String consumeImage = userInfo.getCharmImage();
            imageList.add(new UserDetailsLabelView.LabelItem(false, true, consumeImage));
        }
        if (ObjectUtils.isNotEmpty(userInfo.getLabelImage())) {
            String consumeImage = userInfo.getLabelImage();
            imageList.add(new UserDetailsLabelView.LabelItem(false, true, consumeImage));
        }
        //铭牌
        if (ObjectUtils.isNotEmpty(userInfo.getNameplateName())) {
            String nameplateImage = userInfo.getNameplateImage();
            String nameplateName = userInfo.getNameplateName();
            imageList.add(new UserDetailsLabelView.LabelItem(false, nameplateImage, nameplateName,
                    ColorUtils.getColor(com.benben.frame.user.R.color.color_063A52), 7, 0, 0));
        }
        String unionName = userInfo.getUnionName();
        if (ObjectUtils.isNotEmpty(unionName)) {
            imageList.add(new UserDetailsLabelView.LabelItem(false, unionName,
                    ColorUtils.getColor(R.color.color_063A52), 10, 10, 10,
                    R.drawable.shape_main_8radius, SizeUtils.dp2px(2), SizeUtils.dp2px(2)));
        }
        mBinding.llTipsView.refreshItems(imageList);
        mBinding.llTipsView.setVisibility(ObjectUtils.isEmpty(imageList) ? GONE : VISIBLE);
        mBinding.tvGoldNum.setText(userInfo.getIntegralNum());
        mBinding.tvDiamondNum.setText(userInfo.getDiamondNum());
    }

    public void setBannerList() {
        mBinding.banner.setBannerRound(20);
        mBinding.banner.setVisibility(VISIBLE);
        mBinding.banner.setIndicator(new RectangleIndicator(mActivity));

        CompanyImageAdapter imageAdapter = new CompanyImageAdapter(new ArrayList<>(), mBinding.getRoot().getContext());

        mBinding.banner.addBannerLifecycleObserver(getActivity());
        mBinding.banner.setAdapter(imageAdapter);
        mBinding.banner.start();

        imageAdapter.setOnBannerListener((OnBannerListener) (object, position) -> {

            BannerItemBean data = imageAdapter.getData(position);
            int skipType = data.getSkipType();
            switch (skipType) {
                case 2:
                    Intent intent = new Intent(mActivity, WebViewActivity.class);
                    intent.putExtra("title", "");
                    intent.putExtra("url", data.getContent());
                    mActivity.startActivity(intent);
                    break;
                case 3:
                    Intent intent2 = new Intent(mActivity, WebViewActivity.class);
                    intent2.putExtra("title", "");
                    intent2.putExtra("url", data.getBusiness());
                    mActivity.startActivity(intent2);
                    break;
                case 4:
                    break;
                default:
                    ArrayList<String> ShowImages = new ArrayList<>();
                    ShowImages.add(data.imageUrl());
                    BigImageUtils.showBigImage(mActivity, 0, ShowImages);
            }
        });
    }

    @Override
    protected void onEvent() {
        click(mBinding.llWalletGold, new Consumer<>() {
            @Override
            public void accept(Object o) throws Throwable {
                Bundle bundle = new Bundle();
                bundle.putInt("type", 1);
                openActivity(UserWalletActivity.class, bundle);
            }
        });
        click(mBinding.llWalletDiamond, o -> {
            Bundle bundle = new Bundle();
            bundle.putInt("type", 2);
            openActivity(UserWalletActivity.class, bundle);
        });
        /**
         * 个人信息
         */
        click(mBinding.ivUserAvatar, o -> {
            Bundle bundle = new Bundle();
            bundle.putString("userId", AccountManger.getInstance().getUserInfo().getUserId());
            openActivity(UserDetailsActivity.class, bundle);
        });
        /**
         * 我的访客(谁踩过我)
         */
        click(mBinding.llVisitor, o -> {
            Bundle bundle = new Bundle();
            bundle.putInt("type", 1);
            bundle.putString("userId", AccountManger.getInstance().getUserInfo().getUserId());
            openActivity(MyVisitorActivity.class, bundle);
        });
        /**
         * 我的关注
         */
        click(mBinding.llFollow, o -> {
            Bundle bundle = new Bundle();
            bundle.putInt("type", 1);
            bundle.putString("userId", AccountManger.getInstance().getUserInfo().getUserId());
            openActivity(MyAttentionActivity.class, bundle);
        });
        /**
         * 我的粉丝
         */
        click(mBinding.llFans, o -> {
            Bundle bundle = new Bundle();
            bundle.putInt("type", 2);
            bundle.putString("userId", AccountManger.getInstance().getUserInfo().getUserId());
            openActivity(MyAttentionActivity.class, bundle);
        });
        /**
         * 复制id
         */
        click(mBinding.llUserId, o -> {
            CommonUtil.copy((AppCompatActivity) getActivity(), mBinding.tvIdNum.getText().toString().trim());
            ToastUtils.showShort("复制成功");
        });
        click(mBinding.ivSetting, o -> openActivity(SettingActivity.class));
        ;
    }

    //审核状态：1审核中 2通过 3拒绝
    private void showAuthenticationType(int auditStatus, CertificationBean response) {
        switch (auditStatus) {
            case 1:
                routeActivity(RoutePathCommon.ACTIVITY_CERTIFICATION_RESULT);
                break;
            case 2:
                openActivity(CertificationInfoActivity.class);
                break;
            case 3:
                Bundle bundle = new Bundle();
                bundle.putString("reason", response.getFailReason() + "");
                routeActivity(RoutePathCommon.ACTIVITY_CERTIFICATION_RESULT, bundle);
                break;
            default:
                routeActivity(RoutePathCommon.ACTIVITY_CERTIFICATION_RESULT);
                break;
        }
    }

    @Override
    public boolean isEventBus() {
        return true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void messageEvent(MessageEvent event) {
        if (event.getType() == MessageEvent.REFRESH_MINE
                || event.getType() == MessageEvent.PAY_SUCCESS
                || event.getType() == MessageEvent.REFRESH_DRESS) {
            getData(false);
        }else if(event.getType() == MessageEvent.REFRESH_FAMILY){
            String unionId = AccountManger.getInstance().getUserInfo().getUnionId();
            if (ObjectUtils.isNotEmpty(unionId)) {
                getFamilyInfo(unionId);
            } else {
                openActivity(FamilyGuildHomeActivity.class);
            }
        }
    }

    public void refresh() {
        getData(true);
    }

    @Override
    public void onResume() {
        super.onResume();
        getData(false);
    }

    /**
     * 常用功能点击
     *
     * @param type
     */
    private void commonlySettingIntent(int type) {

    }

    /**
     * 进入主播中心。
     * <p>
     * 只有已认证成为主播（user_extend.union_id 非空，即已加入公会）的用户才能进入；
     * 未认证时直接提示、不打开页面，避免「页面已打开再弹失败提示」的糟糕体验。
     */
    private void enterAnchorCenter() {
        com.benben.frame.base.bean.UserInfo info = AccountManger.getInstance().getUserInfo();
        boolean isAnchor = info != null && ObjectUtils.isNotEmpty(info.getUnionId());
        if (!isAnchor) {
            ToastUtils.showShort("请先认证成为主播");
            return;
        }
        openActivity(AnchorCenterActivity.class);
    }

    /**
     * 更多功能点击
     */
    private void moreSettingIntent(int type) {
        if (type == R.mipmap.ic_setting_my_room) {//我的房间
            openActivity(MineRoomActivity.class);
        } else if (type == R.mipmap.ic_setting_family) {//我的工会
            String unionId = AccountManger.getInstance().getUserInfo().getUnionId();
            if (ObjectUtils.isNotEmpty(unionId)) {
                getFamilyInfo(unionId);
            } else {
                openActivity(FamilyGuildHomeActivity.class);
            }
        } else if (type == R.mipmap.ic_setting_dynamic) {//我的动态
            DynamicMineActivity.start(getContext(), AccountManger.getInstance().getUserId());
        } else if (type == R.mipmap.ic_setting_auth) {//实名认证
            openActivity(AuthCoreActivity.class);
        } else if (type == R.mipmap.ic_setting_anchor_center) {//主播中心
            // 未认证成为主播（未加入公会）的用户点不进去，只提示
            enterAnchorCenter();
        } else if (type == R.mipmap.ic_setting_points) {//我的积分
            PointsDetailsActivity.Companion.startActivity(ActivityUtils.getTopActivity());
        } else if (type == R.mipmap.ic_setting_server) {//在线客服
            getConfig(getActivity(), "在线客服");
        } else if (type == R.mipmap.ic_setting_teaching) {//平台教学
            AgreementUtils.getConfig(mActivity, "平台教学", 51);
        } else if (type == R.mipmap.ic_setting_problem) {//常见问题
            Bundle bundle = new Bundle();
            bundle.putString("type", "1");
            openActivity(CommonProblemActivity.class, bundle);
        } else if (type == R.mipmap.ic_setting_faceback) {//意见反馈
            openActivity(FeedBackActivity.class);
        } else if (type == R.mipmap.ic_setting) {//系统设置
            openActivity(SettingActivity.class);
        } else if (type == R.mipmap.ic_setting_details) {
            openActivity(PersonalNewActivity.class);
        } else if (type == R.mipmap.ic_setting_level) {//我的等级
            openActivity(MyLevelActivity.class);
        } else if (type == R.mipmap.ic_setting_nobility) {//贵族爵位
            openActivity(UserNobilityActivity.class);
        } else if (type == R.mipmap.ic_setting_dress) {//个性装扮
//            openActivity(InviteFriendsActivity.class);
            openActivity(MyDressActivity.class);
        } else if (type == R.mipmap.ic_setting_wallet) {//我的钱包
            openActivity(UserWalletActivity.class);
        } else if (type == R.mipmap.ic_setting_room_records) {
            openActivity(MineRoomRecordsActivity.class);
        }
    }


    public void getConfig(Activity mActivity, String name) {
        ProRequest.get(mActivity).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_GET_AGREEMENT))
                .addParam("configName", "platformKf")
                .addParam("configGroup", "platformKf")
                .build().getAsync(new ICallback<ConfigByGroupBean>() {
                    @Override
                    public void onSuccess(ConfigByGroupBean response) {
                        if (TextUtils.isEmpty(response.getConfigValue())) {
                            ToastUtils.showShort("暂无客服");
                            return;
                        }
                        if (AccountManger.getInstance().getUserInfo() == null) {
                            ToastUtils.showShort("未登录，请先登录");
                            return;
                        }
                        if (AccountManger.getInstance().getUserInfo().getAdolescentModel() == 1) {
                            ToastUtils.showShort("青少年模式已开启，暂不能使用该功能");
                            return;
                        }
                        //            isSay();
                        Intent intent = new Intent(ActivityUtils.getTopActivity(), TUIC2CChatActivity.class);
                        intent.putExtra("chatId", response.getConfigValue() + "");
                        intent.putExtra("chatName", name);
                        intent.putExtra("isAdmin", 1);
                        intent.putExtra("chatType", ChatInfo.TYPE_C2C);
                        ActivityUtils.getTopActivity().startActivity(intent);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        ToastUtils.showShort(errorMsg);
                    }
                });
    }

    /**
     * @param isAudit true=审核版，常用服务去掉「贵族爵位」
     */
    private void applyCommonlyMenuForAudit(boolean isAudit) {
        if (isAudit) {
            commonlyTitle = commonlyTitleAudit;
            commonlyIcon = commonlyIconAudit;
        }
        setCommonlyAdapter();
    }

    private void setCommonlyAdapter() {
        if (commonlyAdapter == null) {
            mBinding.llCommonlySetting.recyclerView.addItemDecoration(new EqualSpacingItemDecoration(4, SizeUtils.dp2px(8), false));
            commonlyAdapter = new SettingItemAdapter(new ArrayList<>(), true);
            mBinding.llCommonlySetting.recyclerView.setAdapter(commonlyAdapter);
            commonlyAdapter.setOnItemClickListener((adapter, view, position) -> {
                SettingItemBean item = commonlyAdapter.getItem(position);
                int type = item.getResId();
                moreSettingIntent(type);
            });
        }
        List<SettingItemBean> commonlyData = new ArrayList<>();
        for (int i = 0; i < commonlyTitle.length; i++) {
            SettingItemBean settingItemBean = new SettingItemBean(i, commonlyTitle[i], commonlyIcon[i]);
            commonlyData.add(settingItemBean);
        }
        commonlyAdapter.setList(commonlyData);
    }

    public void getFamilyInfo(String familyId) {
        Map<String, Object> params = new HashMap<>();
        params.put("unionId", familyId);
        ProRequest.get(mActivity).setUrl(FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_INFO))
                .addParams(params)
                .build().getAsync(true, new ICallback<FamilyInfoBean>() {
                    @Override
                    public void onSuccess(FamilyInfoBean response) {
                        int status = response.getStatus();
                        int type = response.getIdentity();
                        if (type == 3) {
                            Bundle bundle1 = new Bundle();
                            bundle1.putString("mFamilyId", response.getId());
                            openActivity(FamilyMineRoomActivity.class, bundle1);
                        } else if (type == 2 || type == 1) {
                            if (type == 1 && status != 1) {
                                Bundle bundle1 = new Bundle();
                                bundle1.putString("unionId", response.getId());
                                openActivity(FamilyResultActivity.class, bundle1);
                                return;
                            }
                            Bundle bundle1 = new Bundle();
                            bundle1.putString("mFamilyId", response.getId());
                            openActivity(FamilyMineActivity.class, bundle1);
                        } else {
                            openActivity(FamilyGuildHomeActivity.class);
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        openActivity(FamilyGuildHomeActivity.class);
                    }
                });
    }
}
