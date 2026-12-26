package com.benben.frame.user.activity;

import static android.view.View.GONE;
import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;
import static com.benben.bean.UserFriendInfoBean.TYPE_FRIEND;
import static com.benben.bean.UserFriendInfoBean.TYPE_NORMAL;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.launcher.ARouter;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.basecommon.common.BigDecimalUtils;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.SvgaGiftBean;
import com.benben.bean.UserDetailsBean;
import com.benben.bean.UserFriendInfoBean;
import com.benben.dialog.CommonDialog;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.base.pop.RelieveBlackPop;
import com.benben.frame.base.upload.IUploadView;
import com.benben.frame.base.upload.UpLoadPresenter;
import com.benben.frame.base.utils.AudioPlayer;
import com.benben.frame.base.utils.StringUtils;
import com.benben.frame.dynamic.DynamicDetailsActivity;
import com.benben.frame.dynamic.DynamicMineActivity;
import com.benben.frame.dynamic.adapter.RecommendDynamicAdapter;
import com.benben.frame.dynamic.bean.DynamicBean;
import com.benben.frame.user.R;
import com.benben.frame.user.adapter.UserFriendListAdapter;
import com.benben.frame.user.adapter.UserGiftChildAdapter;
import com.benben.frame.user.adapter.UserPhotoAdapter;
import com.benben.frame.user.bean.MyGiftListBean;
import com.benben.frame.user.bean.UserReliveStatusBean;
import com.benben.frame.user.databinding.ActivityUserDetailsBinding;
import com.benben.frame.user.pop.DynamicMorePop;
import com.benben.frame.user.pop.PeerageTipsPop;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.picture.selectgvimage.picture.ImageLoaderUtils;
import com.benben.picture.selectgvimage.picture.PictureSelectorTools;
import com.benben.utils.AppDialogUtils;
import com.benben.utils.ImageSelectDialog;
import com.benben.widget.EqualSpacingItemDecoration;
import com.benben.widget.UserDetailsLabelView;
import com.benben.widget.XCollapsingToolbarLayout;
import com.benben.widget.pictureshow.BigImageUtils;
import com.benben.widget.selectimageview.UpdatePhotoInfo;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ClipboardUtils;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnResultCallbackListener;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.util.SmartGlideImageLoader;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.qcloud.tuikit.tuicallengine.TUICallDefine;
import com.tencent.qcloud.tuikit.tuicallkit.TUICallKit;
import com.tencent.qcloud.tuikit.tuichat.bean.ChatInfo;
import com.tencent.qcloud.tuikit.tuichat.classicui.page.TUIC2CChatActivity;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 我的主页
 */
@Route(path = RoutePathCommon.ACTIVITY_USER_DETAILS)
public class UserDetailsActivity extends BaseMVPActivity<ActivityUserDetailsBinding> implements XCollapsingToolbarLayout.OnScrimsListener {

    private String userId;
    private UserDetailsBean userDetailsBean;
    private int isEnter = -1;  //从聊天进入的话是为1
    private int isToFragment;
    private CountDownTimer mCountPlayTimer;
    private UpLoadPresenter upLoadPresenter;
    private UserPhotoAdapter userPhotoAdapter;
    private UserFriendListAdapter mAdapter;
    private RecommendDynamicAdapter adapter;
    private UserGiftChildAdapter giftAdapter;
    private int priceOptions = 1;//价格排序 -1倒序 1升序
    private int numOptions = 1;//数量排序 -1倒序 1升序
    private int lightType;//0:已点亮，1：未点亮

    public static void start(Context context, String userId, int isEnter) {
        Intent starter = new Intent(context, UserDetailsActivity.class);
        Bundle bundle1 = new Bundle();
        bundle1.putString("userId", userId);
        bundle1.putInt("isEnter", isEnter);
        starter.putExtras(bundle1);
        context.startActivity(starter);
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_user_details;
    }

    @Override
    protected boolean isDarkFont() {
        return false;
    }

    @Override
    protected void onInitView() {
        userId = getIntent().getStringExtra("userId");
        isEnter = getIntent().getIntExtra("isEnter", -1);
        //1：挚友关系，2拍拍关系
        isToFragment = getIntent().getIntExtra("isToFragment", -1);
        if (!TextUtils.isEmpty(userId) && userId.equals(AccountManger.getInstance().getUserInfo().getUserId())) {
            mBinding.llUserInfo.setVisibility(GONE);
            mBinding.llBottom.setVisibility(GONE);
            mBinding.ivMore.setVisibility(GONE);
            mBinding.tvFollow.setVisibility(GONE);
            mBinding.llVisitor.setVisibility(VISIBLE);
            mBinding.tvEdit.setVisibility(VISIBLE);
            mBinding.tvFollow.setVisibility(INVISIBLE);
        } else {
            mBinding.llUserInfo.setVisibility(GONE);
            mBinding.llBottom.setVisibility(VISIBLE);
            mBinding.tvFollow.setVisibility(VISIBLE);
            mBinding.ivMore.setVisibility(VISIBLE);
            mBinding.llVisitor.setVisibility(INVISIBLE);
            mBinding.tvEdit.setVisibility(INVISIBLE);
            mBinding.tvFollow.setVisibility(VISIBLE);
        }
        if (TextUtils.equals(AccountManger.getInstance().getUserInfo().getUserId(), userId)) {
            mBinding.ivPhotoAlbum.setVisibility(View.VISIBLE);
            mBinding.rvPhoto.setVisibility(GONE);
            upLoadPresenter = new UpLoadPresenter();
            upLoadPresenter.setBaseView(new IUploadView() {
                @Override
                public void release() {

                }

                @Override
                public void setUploadPaths(List<String> path) {
                    addAlbum(path);
                }
            });
            upLoadPresenter.setContext(this);
        } else {
            mBinding.ivPhotoAlbum.setVisibility(GONE);
            mBinding.rvPhoto.setVisibility(View.VISIBLE);
        }
        initAdapter();
//        mBinding.viewPager.setAdapter(new MainViewPagerAdapter(getSupportFragmentManager(), fragments));
//        mBinding.viewPager.addOnPageChangeListener(new MyOnPageChangeListener());
//        mBinding.viewPager.setOffscreenPageLimit(4);
//        if (isToFragment != -1) {
//            mBinding.viewPager.setCurrentItem(1);
//        } else {
//            mBinding.viewPager.setCurrentItem(0);
//        }
    }

    private void initAdapter() {
        mBinding.rvPhoto.addItemDecoration(new EqualSpacingItemDecoration(4, 10, false));
        userPhotoAdapter = new UserPhotoAdapter();
        mBinding.rvPhoto.setAdapter(userPhotoAdapter);
        userPhotoAdapter.setOnItemClickListener((adapter, view, position) -> {
            List<String> list = new ArrayList<>();
            List<UserDetailsBean.ImageListDTO> data = userPhotoAdapter.getData();
            for (UserDetailsBean.ImageListDTO datum : data) {
                list.add(datum.getImage());
            }
            RoundedImageView viewByPosition = (RoundedImageView) userPhotoAdapter.getViewByPosition(position, R.id.riv_image);
            new XPopup.Builder(this).asImageViewer(viewByPosition, list, new SmartGlideImageLoader()).show();
        });
        mBinding.rlFriend.addItemDecoration(new EqualSpacingItemDecoration(3, 16, false));
        mAdapter = new UserFriendListAdapter();
        mBinding.rlFriend.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            UserFriendInfoBean.FriendListDTO item = mAdapter.getItem(position);
            int itemType = item.getItemType();
            if (itemType == TYPE_FRIEND) {
                UserDetailsActivity.start(mBinding.getRoot().getContext(), item.getUserId(), 0);
            } else if (itemType == TYPE_NORMAL) {
                SelectFriendActivity.start(mBinding.getRoot().getContext(), 1);
            }
        });
        mBinding.rlDynamic.setLayoutManager(new LinearLayoutManager(this));
        adapter = new RecommendDynamicAdapter(AccountManger.getInstance().getUserInfo().getUserId());
        mBinding.rlDynamic.setAdapter(adapter);
        adapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                DynamicBean.Records item = UserDetailsActivity.this.adapter.getItem(position);
                Bundle bundle = new Bundle();
                bundle.putString("id", item.getId());
                openActivity(DynamicDetailsActivity.class, bundle);
            }
        });
        mBinding.rlGiftList.addItemDecoration(new EqualSpacingItemDecoration(5, 16, true));
        giftAdapter = new UserGiftChildAdapter(lightType);
        mBinding.rlGiftList.setAdapter(giftAdapter);
    }

    boolean isResume = false;

    @Override
    protected void onResume() {
        super.onResume();
        isResume = true;
        getUserInfo(false);
    }

    @Override
    protected void onStop() {
        super.onStop();
        isResume = false;

        if (mCountPlayTimer != null) {
            mCountPlayTimer.cancel();
            mCountPlayTimer = null;
        }

        if (AudioPlayer.getInstance().isPlaying()) {
            AudioPlayer.getInstance().pausePlay();
            mBinding.ivPlay.setImageResource(R.mipmap.img_voice_pause_small);
        }
    }

    private void getUserInfo(boolean isShowLoading) {
        Map<String, Object> params = new HashMap<>();
        params.put("toUserId", userId);
        if (mPresenter == null) {
            return;
        }
        String url;
        if (TextUtils.equals(AccountManger.getInstance().getUserInfo().getUserId(), userId)) {
            url = BaseRequestApi.HOME_USERINFO;
        } else {
            url = BaseRequestApi.URL_INDIVIDUALCENTER_PERSONALCENTER;
        }
        mPresenter.addGet2(url, params, new ICallback<UserDetailsBean>(isShowLoading) {
            @Override
            public void onSuccess(UserDetailsBean bean) {
                userDetailsBean = bean;
                setData(bean);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    private void setData(UserDetailsBean bean) {
        mBinding.tvUserName.setText(bean.getNickname());
        mBinding.tvUserId.setText(bean.getShowId());
        mBinding.tvAddress.setText(ObjectUtils.isEmpty(bean.getProvinceName()) ? "" : bean.getProvinceName());
        mBinding.tvVisitorNum.setText(bean.getVisitorNum());
        int sex = bean.getSex();
        mBinding.ivSex.setImageResource(sex == 2 ? R.mipmap.ic_sex_woman : R.mipmap.ic_sex_man);
        ImageLoaderUtils.display(getBaseContext(), mBinding.ivUserAvatar, bean.getAvatar());
        if (TextUtils.isEmpty(bean.getProvinceName())) {
            mBinding.tvAddress.setVisibility(View.GONE);
        } else {
            mBinding.tvAddress.setVisibility(View.VISIBLE);
            mBinding.tvAddress.setText(bean.getProvinceName());
        }

        mBinding.tvFansNum.setText(bean.getFansNum());
        mBinding.tvFollowNum.setText(bean.getAttentionNum());
        //用户标签
//        if (!AccountManger.getInstance().getUserInfo().getUserId().equals(userId)) {
//            String directId = bean.getDirectId();
//            mBinding.ivChatTips.setVisibility(ObjectUtils.isEmpty(directId) ? View.GONE : View.VISIBLE);
//        } else {
//            mBinding.ivChatTips.setVisibility(View.GONE);
//        }
        if (bean.getIsAtt() == 0) {
            mBinding.tvFollow.setText("+ 关注");
        } else {
            mBinding.tvFollow.setText("已关注");
        }

        // 该用户当前有进行中的直播间时，头像上显示「直播中」，点击直接进房
        String livingDirectId = bean.getDirectId();
        boolean isLiving = ObjectUtils.isNotEmpty(livingDirectId)
                && !TextUtils.equals(AccountManger.getInstance().getUserId(), userId);
        mBinding.tvLivingBadge.setVisibility(isLiving ? View.VISIBLE : View.GONE);

        //   //	语音状态：1未设置 2审核中 3已上传 4 审核未通过
        if (ObjectUtils.isNotEmpty(bean.getVoiceUrl())) {
            mBinding.clVoice.setVisibility(VISIBLE);
        } else {
            if (TextUtils.equals(AccountManger.getInstance().getUserId(), userId)) {
                mBinding.clVoice.setVisibility(VISIBLE);
            } else {
                mBinding.clVoice.setVisibility(GONE);
            }
        }

        mBinding.tvUserSignature.setText(String.format("个性签名：%s", ObjectUtils.isEmpty(bean.getSignature()) ? "" : bean.getSignature()));

        if (ObjectUtils.isNotEmpty(bean.getAvatarFrameEffects())) {
            mBinding.ivHeard.setVisibility(VISIBLE);
            mBinding.ivHeard.loadEffect(new SvgaGiftBean(bean.getAvatarFrameEffects(), ""));
        } else {
            mBinding.ivHeard.setVisibility(INVISIBLE);
        }
        String colorTone = bean.getColorTone();
        if (ObjectUtils.isNotEmpty(colorTone)) {
            mBinding.tvUserName.setTextColor(ColorUtils.string2Int(colorTone));
            mBinding.tvUserSignature.setTextColor(ColorUtils.string2Int(colorTone));
        } else {
            mBinding.tvUserName.setTextColor(ColorUtils.getColor(R.color.white));
            mBinding.tvUserSignature.setTextColor(ColorUtils.getColor(R.color.future_text_secondary));
        }
        int isPretty = bean.getIsPretty();
        if (isPretty == 0) {
            mBinding.tvId.setText("ID：");
            mBinding.tvId.setTextColor(ColorUtils.getColor(R.color.future_text_secondary));
            mBinding.tvUserId.setTextColor(ColorUtils.getColor(R.color.future_text_secondary));
        } else {
            mBinding.tvId.setText("靓号：");
            mBinding.tvId.setTextColor(ColorUtils.getColor(R.color.main_color));
            mBinding.tvUserId.setTextColor(ColorUtils.getColor(R.color.main_color));
        }
        ImageLoader.loadNetImage(mBinding.ivImageTab.getContext(), bean.getHomePageImage(), R.mipmap.ic_home_bg, mBinding.ivImageTab);


        List<UserDetailsLabelView.LabelItem> imageList = new ArrayList<>();
        //铭牌
        if (ObjectUtils.isNotEmpty(bean.getNameplateName())) {
            String nameplateImage = bean.getNameplateImage();
            String nameplateName = bean.getNameplateName();
            imageList.add(new UserDetailsLabelView.LabelItem(false, nameplateImage, nameplateName,
                    ColorUtils.getColor(R.color.main_color), 8, 0, 0));
        }
        String unionName = bean.getUnionName();
        if (ObjectUtils.isNotEmpty(unionName)) {
            imageList.add(new UserDetailsLabelView.LabelItem(false, unionName,
                    ColorUtils.getColor(R.color.main_color), 10, 10, 10,
                    R.drawable.shape_20_9cfddc_10, SizeUtils.dp2px(2), SizeUtils.dp2px(2)));
        }
        //爵位
        if (ObjectUtils.isNotEmpty(bean.getPeerageImage())) {
            String peerageImage = bean.getPeerageImage();
            imageList.add(new UserDetailsLabelView.LabelItem(true, true, peerageImage));
        }
        if (ObjectUtils.isNotEmpty(bean.getLabelImage())) {
            String consumeImage = bean.getLabelImage();
            imageList.add(new UserDetailsLabelView.LabelItem(false, true, consumeImage));
        }
        //财富等级
        if (ObjectUtils.isNotEmpty(bean.getWealthImage())) {
            String consumeImage = bean.getWealthImage();
            imageList.add(new UserDetailsLabelView.LabelItem(false, true, consumeImage));
        }
        //魅力等级
        if (ObjectUtils.isNotEmpty(bean.getCharmImage())) {
            String consumeImage = bean.getCharmImage();
            imageList.add(new UserDetailsLabelView.LabelItem(false, true, consumeImage));
        }
        if (ObjectUtils.isNotEmpty(bean.getKingName())) {
            String kingName = bean.getKingName();
            imageList.add(new UserDetailsLabelView.LabelItem(false, kingName,
                    ColorUtils.getColor(R.color.main_color), 10, 10, 10,
                    R.drawable.shape_20_9cfddc_10, SizeUtils.dp2px(2), SizeUtils.dp2px(2)));
        }
        if (ObjectUtils.isEmpty(imageList)) {
            mBinding.llTipsView.setVisibility(GONE);
        } else {
            mBinding.llTipsView.setVisibility(VISIBLE);
            mBinding.llTipsView.refreshItems(imageList);
        }
        if (TextUtils.isEmpty(bean.getVoiceUrl())) {
            mBinding.tvVoiceTime.setText("录制声音");
        } else {
            int duration = AudioPlayer.getInstance().getDuration(bean.getVoiceUrl());
            mBinding.tvVoiceTime.setText(duration / 1000 + "S");
        }
        mBinding.tvBirthday.setText(bean.getBirthday());
        String stature = bean.getStature();// 身高
        String weight = bean.getWeight();// 体重
        String speciality = bean.getSpeciality();// 兴趣
        String starSign = bean.getStarSign();// 星座
        List<String> userLabel = new ArrayList<>();
        if (ObjectUtils.isNotEmpty(starSign)) {
            userLabel.add(starSign);
        }
        if (ObjectUtils.isNotEmpty(stature)) {
            userLabel.add(String.format("身高：%scm", stature));
        }
        if (ObjectUtils.isNotEmpty(weight)) {
            userLabel.add(String.format("体重：%skg", weight));
        }
        if (ObjectUtils.isNotEmpty(speciality)) {
            userLabel.add(String.format("擅长：%s", speciality));
        }
        mBinding.tvInfoLabel.setLabels(userLabel);
        String friendInfo = bean.getInterestTagNames();
        if (!TextUtils.isEmpty(friendInfo)) {
            mBinding.tvInterestLabel.setVisibility(View.VISIBLE);
            String[] split = friendInfo.split(",");
            if (ObjectUtils.isNotEmpty(split)) {
                mBinding.tvInterestLabel.setLabels(Arrays.asList(split));
            }
        } else {
            mBinding.tvInterestLabel.setVisibility(View.INVISIBLE);
        }
        List<UserDetailsBean.ImageListDTO> albumImageList = bean.getImageList();
        if (TextUtils.equals(AccountManger.getInstance().getUserInfo().getUserId(), userId)) {
            showAlbum(albumImageList);
        } else {
            if (albumImageList == null) {
                albumImageList = new ArrayList<>();
            }
            if (userPhotoAdapter != null) {
                userPhotoAdapter.setList(albumImageList);
            }
        }
        getDonateList(false);
        getBestFriendInfo();
        getDynamicList();
    }

    private void showAlbum(List<UserDetailsBean.ImageListDTO> imageUrl) {
        List<UpdatePhotoInfo> updatePhotoInfos = new ArrayList<>();
        if (ObjectUtils.isNotEmpty(imageUrl)) {
            for (UserDetailsBean.ImageListDTO userAlbumBean : imageUrl) {
                String id = userAlbumBean.getId();
                String imgUrl = userAlbumBean.getImage();
                UpdatePhotoInfo updatePhotoInfo = new UpdatePhotoInfo(imgUrl, true);
                updatePhotoInfo.setNetId(id);
                updatePhotoInfos.add(updatePhotoInfo);
            }
            mBinding.ivPhotoAlbum.clearAll();
            mBinding.ivPhotoAlbum.setNetworkPhotoList(updatePhotoInfos);
        }
    }

    @Override
    protected void onEvent() {
        mBinding.tvEdit.setOnClickListener(view -> openActivity(PersonalNewActivity.class));
        mBinding.tvFriendAll.setOnClickListener(view -> MineBosomFriendActivity.Companion.stater(view.getContext(), userId));
        mBinding.tvDynamicAll.setOnClickListener(view -> DynamicMineActivity.start(view.getContext(), userId));
        mBinding.ivUserAvatar.setOnClickListener(v -> {
            if (userDetailsBean == null) {
                return;
            }
            if (TextUtils.isEmpty(userDetailsBean.getAvatar())) {
                return;
            }
            ArrayList<String> list = new ArrayList<>();
            list.add(userDetailsBean.getAvatar());
            BigImageUtils.showBigImage(ActivityUtils.getTopActivity(), 0, list);
        });

//        mBinding.ctlHomeBar.setOnScrimsListener(this);
        mBinding.imgBack.setOnClickListener(v -> {
            if (isEnter == 1) {
                Intent intent = new Intent(ActivityUtils.getTopActivity(), TUIC2CChatActivity.class);
                intent.putExtra("chatId", userId + "");
                if (userDetailsBean != null) {
                    intent.putExtra("chatName", userDetailsBean.getNickname());
                }
                intent.putExtra("chatType", ChatInfo.TYPE_C2C);
                startActivity(intent);
            }
            finish();
        });

        mBinding.llUserInfo.setOnClickListener(v -> {
            openActivity(PersonalNewActivity.class);
        });
        //访客
        mBinding.llVisitor.setOnClickListener(v -> openActivity(MyVisitorActivity.class));
        mBinding.llUserGreet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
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
                intent.putExtra("chatId", userId + "");
                if (userDetailsBean != null) {
                    intent.putExtra("chatName", userDetailsBean.getNickname());
                }
                intent.putExtra("chatType", ChatInfo.TYPE_C2C);
                startActivity(intent);
            }
        });
        mBinding.ivUserGreet.setOnClickListener(v -> {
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
            intent.putExtra("chatId", userId + "");
            if (userDetailsBean != null) {
                intent.putExtra("chatName", userDetailsBean.getNickname());
            }
            intent.putExtra("chatType", ChatInfo.TYPE_C2C);
            startActivity(intent);
        });

        mBinding.tvFollow.setOnClickListener(v -> {
            if (userDetailsBean == null) return;
//            String directId = userDetailsBean.getDirectId();
//            if (ObjectUtils.isNotEmpty(directId)) {
//                Map<String, String> params = new HashMap<>();
//                params.put("directId", directId);
//                params.put("userId", userId);
//                EventBus.getDefault().post(new MessageEvent<>(MessageEvent.GO_ROOM, params));
//            } else {
            if (userDetailsBean.getIsAtt() == 0) {
                addAttention(userId);
            } else {
                cancelAttention(userId);
            }
//            }
        });

        /*关注*/
        mBinding.llFollow.setOnClickListener(v -> {
            Bundle bundle = new Bundle();
            bundle.putInt("type", 1);
            bundle.putString("userId", userId);
            openActivity(MyAttentionActivity.class, bundle);
        });
        /*粉丝*/
        mBinding.llFans.setOnClickListener(v -> {
            Bundle bundle = new Bundle();
            bundle.putInt("type", 2);
            bundle.putString("userId", userId);
            openActivity(MyAttentionActivity.class, bundle);
        });

        mBinding.ivMore.setOnClickListener(v -> {
            if (userDetailsBean == null) return;
            showDynamicMore(userDetailsBean.getIsShielding());
        });

        mBinding.clVoice.setOnClickListener(v -> {
            if (userDetailsBean == null) {
                return;
            }
            if (TextUtils.equals(AccountManger.getInstance().getUserId(), userId)) {
                openActivity(VoiceIntroActivity.class);
                return;
            }
            if (TextUtils.isEmpty(userDetailsBean.getVoiceUrl())) {
                return;
            }
            if (AudioPlayer.getInstance().isPlaying()) {
                AudioPlayer.getInstance().stopPlay();
                mBinding.ivPlay.setImageResource(R.mipmap.img_voice_pause_small);

                int duration = AudioPlayer.getInstance().getDuration(userDetailsBean.getVoiceUrl());
                mBinding.tvVoiceTime.setText(duration / 1000 + "S");
                return;
            }
            initPlayTimer(userDetailsBean.getVoiceUrl());
            mBinding.ivPlay.setImageResource(R.mipmap.img_voice_play_small);
            AudioPlayer.getInstance().startPlay(userDetailsBean.getVoiceUrl(), new AudioPlayer.Callback() {
                @Override
                public void onCompletion(Boolean success) {
                    if (mCountPlayTimer != null) {
                        mCountPlayTimer.cancel();
                        mCountPlayTimer = null;
                    }
                    int duration = AudioPlayer.getInstance().getDuration(userDetailsBean.getVoiceUrl());
                    mBinding.tvVoiceTime.setText(duration / 1000 + "S");
                    mBinding.ivPlay.setImageResource(R.mipmap.img_voice_pause_small);
                }
            });
        });
        mBinding.llUserId.setOnClickListener(v -> {
            if (userDetailsBean != null) {
                ClipboardUtils.copyText(userDetailsBean.getShowId());
                ToastUtils.showShort("复制成功");
            }
        });
        mBinding.llTipsView.setOnItemListener(item -> {
            PeerageTipsPop peerageTipsPop = new PeerageTipsPop(mBinding.llTipsView.getContext(), item.getImageUrl(), item.getContent());
            new XPopup.Builder(mBinding.llTipsView.getContext()).enableDrag(false).asCustom(peerageTipsPop).show();
        });
        click(mBinding.ivChatTips, o -> {
            if (userDetailsBean != null) {
                String directId = userDetailsBean.getDirectId();
                String id = userDetailsBean.getId();
                Map<String, String> params = new HashMap<>();
                params.put("directId", directId);
                params.put("userId", id);
                EventBus.getDefault().post(new MessageEvent<>(MessageEvent.GO_ROOM, params));
            }
        });
        // 头像上的「直播中」标识：点击进入该用户的直播间
        click(mBinding.tvLivingBadge, o -> {
            if (userDetailsBean != null && ObjectUtils.isNotEmpty(userDetailsBean.getDirectId())) {
                Map<String, String> params = new HashMap<>();
                params.put("directId", userDetailsBean.getDirectId());
                params.put("userId", userDetailsBean.getId());
                EventBus.getDefault().post(new MessageEvent<>(MessageEvent.GO_ROOM, params));
            }
        });
        mBinding.rlPriceOptions.setOnClickListener(view -> {
            if (priceOptions == -1) {
                priceOptions = 1;
            } else {
                priceOptions = -1;
            }
            if (priceOptions == 1) {
                mBinding.ivPriceOptions.setImageResource(R.mipmap.icon_options_up);
            } else {
                mBinding.ivPriceOptions.setImageResource(R.mipmap.icon_options_down);
            }
            getDonateList(true);
        });
        mBinding.rlNumOptions.setOnClickListener(view -> {
            if (numOptions == -1) {
                numOptions = 1;
            } else {
                numOptions = -1;
            }
            if (numOptions == 1) {
                mBinding.ivNumOptions.setImageResource(R.mipmap.icon_options_up);
            } else {
                mBinding.ivNumOptions.setImageResource(R.mipmap.icon_options_down);
            }
            getDonateList(true);
        });
        mBinding.tvGiftLightenOn.setOnClickListener(view -> {
            lightType = 0;
            mBinding.tvGiftLightenOn.setBackgroundResource(R.drawable.shape_main_12radius);
            mBinding.tvGiftLightenOff.setBackgroundResource(0);
            getDonateList(true);
        });
        mBinding.tvGiftLightenOff.setOnClickListener(view -> {
            lightType = 1;
            mBinding.tvGiftLightenOn.setBackgroundResource(0);
            mBinding.tvGiftLightenOff.setBackgroundResource(R.drawable.shape_main_12radius);
            getDonateList(true);
        });
        mBinding.ivPhotoAlbum.setOnSelectImageClickListener((selectImageList, position) -> {
            ImageSelectDialog imageSelectDialog = new ImageSelectDialog(UserDetailsActivity.this, position);
            imageSelectDialog.setOnSelectTypeClick((type, position1) -> {
                if (type == 1) {//查看大图
                    mBinding.ivPhotoAlbum.showPreview(position);
                } else if (type == 2) {//删除
                    AppDialogUtils.showTwoBTDialog("", "确认删除图片？", "取消", "确定", () -> {
                        if (ObjectUtils.isNotEmpty(mBinding.ivPhotoAlbum.getSelectImageList())) {
                            deleteImage(mBinding.ivPhotoAlbum.getSelectImageList().get(position).getNetId());
                        }
                    });
                }
            });
            new XPopup.Builder(UserDetailsActivity.this).asCustom(imageSelectDialog).show();
        });
        // 点击图片区域开始添加的弹框
        mBinding.ivPhotoAlbum.setOnAddImageClickListener(() -> {
            AppDialogUtils.selectorPicture(UserDetailsActivity.this, 1, false, SelectMimeType.ofImage(), new OnResultCallbackListener<LocalMedia>() {
                @Override
                public void onResult(ArrayList<LocalMedia> pathList) {
                    List<String> selectImageList = PictureSelectorTools.getPictureStrList(pathList);
                    if (!selectImageList.isEmpty()) {
                        upLoadPresenter.upload(selectImageList);
                    }
                }

                @Override
                public void onCancel() {

                }
            });
        });
    }

    public void initPlayTimer(String voiceUrl) {
        if (TextUtils.isEmpty(voiceUrl)) {
            return;
        }
        long duration = AudioPlayer.getInstance().getDuration(voiceUrl);
        mCountPlayTimer = new CountDownTimer(duration, 1000) {
            @SuppressLint("SetTextI18n")
            @Override
            public void onTick(long millisUntilFinished) {
                int time = (int) (duration - millisUntilFinished) / 1000;
                mBinding.tvVoiceTime.setText(time + "S");
            }

            @Override
            public void onFinish() {
            }
        };
        mCountPlayTimer.start();
    }

    private void showDynamicMore(int shielding) {
        getReliveStatus(shielding);
    }

    private void showRelievePop(String userId, int shielding) {
        RelieveBlackPop relieveBlackPop = new RelieveBlackPop(this, shielding);
        relieveBlackPop.showPopupWindow();
        relieveBlackPop.setRelieveBlackListener(new RelieveBlackPop.RelieveBlackListener() {
            @Override
            public void onConfirm() {
                if (shielding == 0) {
                    addBlack(userId);
                } else {
                    relieveBlack(userId);
                }
            }
        });
    }

    private void addBlack(String userId) {
        Map<String, Object> params = new HashMap<>();
        params.put("shieldingUserId", userId);
        mPresenter.addPost2(BaseRequestApi.URL_ADD_BLACK, params, new ICallback<String>() {
            @Override
            public void onSuccess(String bean) {
                ToastUtils.showShort("拉黑成功");
                userDetailsBean.setIsShielding(1);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });

    }

    private void relieveBlack(String userId) {
        Map<String, Object> params = new HashMap<>();
        params.put("shieldingUserId", userId);
        mPresenter.addPost2(BaseRequestApi.URL_REMOVE_BLACKLIST, params, new ICallback<String>() {

            @Override
            public void onSuccess(String response) {
                ToastUtils.showShort("解除拉黑成功");
                userDetailsBean.setIsShielding(0);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    private void addAttention(String userId) {
        Map<String, Object> params = new HashMap<>();
        params.put("followUserId", userId);
        mPresenter.addPost2(BaseRequestApi.URL_ADD_ATTENTION, params, new ICallback<String>() {
            @Override
            public void onSuccess(String bean) {
                userDetailsBean.setFansNum(BigDecimalUtils.add(userDetailsBean.getFansNum(), "1").toString());
                userDetailsBean.setIsAtt(1);
                mBinding.tvFansNum.setText(userDetailsBean.getFansNum());
                if (userDetailsBean.getIsAtt() == 0) {
                    mBinding.tvFollow.setText("关注");
                } else {
                    mBinding.tvFollow.setText("已关注");
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    private void cancelAttention(String userId) {
        Map<String, Object> params = new HashMap<>();
        params.put("followUserId", userId);
        mPresenter.addPost2(BaseRequestApi.URL_CANCEL_ATTENTION, params, new ICallback<String>() {
            @Override
            public void onSuccess(String bean) {
                userDetailsBean.setFansNum(BigDecimalUtils.sub(userDetailsBean.getFansNum(), "1").toString());
                userDetailsBean.setIsAtt(0);
                mBinding.tvFansNum.setText(userDetailsBean.getFansNum());
                if (userDetailsBean.getIsAtt() == 0) {
                    mBinding.tvFollow.setText("关注");
                } else {
                    mBinding.tvFollow.setText("已关注");
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    @Override
    public void onScrimsStateChange(XCollapsingToolbarLayout layout, boolean shown) {

    }


    //审核状态：1审核中 2通过 3拒绝
    private void showAuthentication(int auditStatus) {
        switch (auditStatus) {
            case -1:
            case 0:
                AppDialogUtils.showTwoBTDialog("提示", "您当前没有进行实名认证，暂不能使用该功能，是否去认证", "取消", "确定", new CommonDialog.OnClickListener() {
                    @Override
                    public void leftOnClick() {

                    }

                    @Override
                    public void rightOnClick() {
                        ARouter.getInstance().build(RoutePathCommon.ACTIVITY_CERTIFICATION).navigation();
                    }
                });
                break;
            case 1:
                AppDialogUtils.showTwoBTDialog("提示", "您当前实名认证正在审核中，暂不能使用该功能", "取消", "确定", new CommonDialog.OnClickListener() {
                    @Override
                    public void leftOnClick() {

                    }

                    @Override
                    public void rightOnClick() {
                        routeActivity(RoutePathCommon.ACTIVITY_CERTIFICATION_RESULT);
                    }
                });
                break;
            case 3:
                AppDialogUtils.showTwoBTDialog("提示", "您当前的实名认证审核失败，暂不能使用该功能，是否去查看", "取消", "确定", new CommonDialog.OnClickListener() {
                    @Override
                    public void leftOnClick() {

                    }

                    @Override
                    public void rightOnClick() {
                        Bundle bundle = new Bundle();
                        bundle.putString("reason", "");
                        routeActivity(RoutePathCommon.ACTIVITY_CERTIFICATION_RESULT, bundle);
                    }
                });
                break;
        }
    }

    @Override
    protected void onDestroy() {
        AudioPlayer.getInstance().stopPlay();
        super.onDestroy();
    }

    public void isMoney(String userId, int type) {
        Map<String, Object> params = new HashMap<>();
        params.put("type", type);
        params.put("othUserId", userId);
        mPresenter.addPost2(BaseRequestApi.URL_IS_JUST, params, new ICallback<String>() {
            @Override
            public void onSuccess(String bean) {
                if (type == 3) {
                    TUICallKit.createInstance(getBaseContext()).call(userId, TUICallDefine.MediaType.Video);
                } else {
                    TUICallKit.createInstance(ActivityUtils.getTopActivity()).call(userId, TUICallDefine.MediaType.Audio);
                }

            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
                if (!TextUtils.isEmpty(errorCode) && errorCode.equals("66")) {
                    ToastUtils.showShort(errorMsg);
                }
            }
        });
    }

    private void isSay() {
        Map<String, Object> params = new HashMap<>();
        params.put("toUserId", userId);
        mPresenter.addGet2(BaseRequestApi.URL_IS_SAY, params, new ICallback<String>() {
            @Override
            public void onSuccess(String response) {

            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
            }
        });
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        if (isEnter == 1) {
            Intent intent = new Intent(ActivityUtils.getTopActivity(), TUIC2CChatActivity.class);
            intent.putExtra("chatId", userId + "");
            if (userDetailsBean != null) {
                intent.putExtra("chatName", userDetailsBean.getNickname());
            }
            intent.putExtra("chatType", ChatInfo.TYPE_C2C);
            startActivity(intent);
        } else {
            finish();
        }
    }

    private void getReliveStatus(int shielding) {
        ProRequest.get(this)
                .addParam("toUserId", userId)
                .setUrl(BaseRequestApi.URL_RELIVE_STATUS)
                .build()
                .getAsync(new ICallback<UserReliveStatusBean>(true) {
                    @Override
                    public void onSuccess(UserReliveStatusBean response) {
                        showDynamicMore(response, shielding);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        showDynamicMore(null, shielding);
                    }
                });
    }

    private void showDynamicMore(UserReliveStatusBean userReliveStatusBean, int shielding) {
        DynamicMorePop dynamicMorePop = new DynamicMorePop(UserDetailsActivity.this, shielding, userReliveStatusBean);
        dynamicMorePop.showPopupWindow();
        dynamicMorePop.setDynamicMoreListener(new DynamicMorePop.DynamicMoreListener() {
            @Override
            public void onReport() {
                Bundle bundle1 = new Bundle();
                bundle1.putString("userID", userId);
                bundle1.putInt("type", 1);
                routeActivity(RoutePathCommon.ACTIVITY_REPORT, bundle1);
                dynamicMorePop.dismiss();
            }

            @Override
            public void onAddBlack() {
                dynamicMorePop.dismiss();
                showRelievePop(userId, shielding);
            }

            @Override
            public void onRelieve(UserReliveStatusBean userReliveStatusBean) {
                int status = userReliveStatusBean.getStatus();
                if (status == 2) {//取消解除挚友关系
                    deleteReliveFriend();
                } else if (status == 1) {//解除挚友关系
                    AppDialogUtils.showTwoBTDialog("温馨提示", "解除关系会进入72小时冷静期，期间可以取消解除，72小时后会确定解除挚友关系，对方将从你的挚友列表消失，是否确定解除？", "取消", "确定", () -> addReliveFriend());
                }
            }
        });
    }

    /**
     * 申请解除挚友关系
     */
    private void addReliveFriend() {
        ProRequest.get(this)
                .addParam("toUserId", userId)
                .setUrl(BaseRequestApi.URL_RELIVE_ADD)
                .build()
                .postAsync(new ICallback<String>(true) {
                    @Override
                    public void onSuccess(String response) {
                        ToastUtils.showShort("已申请解除挚友关系");
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }

    private void deleteReliveFriend() {
        ProRequest.get(this)
                .addParam("toUserId", userId)
                .setUrl(BaseRequestApi.URL_RELIVE_DELETE)
                .build()
                .postAsync(new ICallback<String>(true) {
                    @Override
                    public void onSuccess(String response) {
                        ToastUtils.showShort("已取消申请解除挚友关系");
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }

    // 上传图片获取视频
    private void addAlbum(List<String> path) {
        String paths = StringUtils.listToString(path);
        Map<String, Object> params = new HashMap<>();
        params.put("image", paths);
        params.put("type", 1);// 类型（1.照片，2.视频
        mPresenter.addPost2(BaseRequestApi.URL_ADD_PHOTO, params, new ICallback<Object>() {
            @Override
            public void onSuccess(Object response) {
                ToastUtils.showShort("添加成功");
                getUserInfo(false);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    private void getDonateList(boolean isShowLoading) {
        Map<String, Object> params = new ArrayMap<>();
        params.put("toUserId", userId);
        String url = "";
        if (lightType == 0) {
            params.put("numSort", numOptions);
            params.put("priceSort", priceOptions);
            url = BaseRequestApi.URL_DONATE_LIST;
        } else {
            url = BaseRequestApi.URL_DONATE_LIST_NO;
        }
        mPresenter.addGet2(url, params, new ICallback<List<MyGiftListBean>>(isShowLoading) {
            @Override
            public void onSuccess(List<MyGiftListBean> rows) {
                if (rows == null) {
                    rows = new ArrayList<>();
                }
                giftAdapter.setList(rows, lightType);
                if (lightType == 0) {
                    mBinding.tvGiftLightenOn.setText("已点亮(" + rows.size() + ")");
                } else {
                    mBinding.tvGiftLightenOff.setText("未点亮(" + rows.size() + ")");
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    private void getBestFriendInfo() {
        Map<String, Object> params = new ArrayMap<>();
        params.put("toUserId", userId);
        mPresenter.addGet2(BaseRequestApi.URL_BEST_FRIEND, params, new ICallback<UserFriendInfoBean>(false) {
            @Override
            public void onSuccess(UserFriendInfoBean response) {
                setFriendList(response);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    private void setFriendList(UserFriendInfoBean response) {
        List<UserFriendInfoBean.FriendListDTO> friendList = response.getFriendList();
//        if (AccountManger.getInstance().getUserInfo().getUserId().equals(userId)) {
//            int friendNum = response.getFriendNum();
//            if (friendList == null) {
//                friendList = new ArrayList<>();
//            }
//            int size = friendList.size();
//            int i = friendNum - size;
//            if (i > 0) {
//                for (int j = 0; j < i; j++) {
//                    UserFriendInfoBean.FriendListDTO friendListDTO = new UserFriendInfoBean.FriendListDTO();
//                    friendListDTO.setUserId("-1");
//                    friendList.add(friendListDTO);
//                }
//            }
//            UserFriendInfoBean.FriendListDTO friendListDTO = new UserFriendInfoBean.FriendListDTO();
//            friendListDTO.setUserId("normal");
//            friendList.add(friendListDTO);
//            mAdapter.setNewInstance(friendList);
//        } else {
        mAdapter.setNewInstance(friendList);
//        }
    }

    public void getDynamicList() {
        Map<String, Object> params = new HashMap<>();
        params.put("toUserId", userId);
        params.put("pageNum", 1);
        params.put("pageSize", 1);
        mPresenter.addGet2(BaseRequestApi.URL_DYNAMIC_LIST, params, new ICallback<DynamicBean>() {
            @Override
            public void onSuccess(DynamicBean bean) {
                String total = bean.getTotal();
                mBinding.tvTitle2.setText("动态信息(" + total + ")");
                List<DynamicBean.Records> list = bean.getRecords();
                if (list == null) {
                    list = new ArrayList<>();
                }
                if (!list.isEmpty()) {
                    list = list.subList(0, 1);
                }
                adapter.setNewInstance(list);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    // 删除图片或者视频
    private void deleteImage(String id) {
        Map<String, Object> params = new HashMap<>();
        params.put("imageId", id);
        mPresenter.addPost2(BaseRequestApi.URL_DELETE_PHOTO, params, new ICallback<String>() {
            @Override
            public void onSuccess(String response) {
                ToastUtils.showShort("删除成功");
                mBinding.ivPhotoAlbum.remove(id);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }
}
