package com.benben.room.activity;

import android.Manifest;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.benben.bean.RoomTagBean;
import com.benben.adapter.ListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.utils.permission.PermissionInterceptor;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.bean.RoomBgBean;
import com.benben.room.databinding.ActivityCreateRoomNewBinding;
import com.benben.room.fragment.CreateChatRoomFragment;
import com.benben.room.fragment.CreateVideoRoomFragment;
import com.benben.room.widget.RoomBackdropController;
import com.benben.frame.base.manager.AccountManger;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.material.tabs.TabLayout;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.XXPermissions;
import com.tencent.liteav.device.TXDeviceManager;
import com.tencent.trtc.TRTCCloud;
import com.tencent.trtc.TRTCCloudDef;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NewCreateRoomActivity extends BaseMVPActivity<ActivityCreateRoomNewBinding> {
    private MainViewPagerAdapter mainViewPagerAdapter;
    private final String[] mPermissionList = new String[]{Manifest.permission.CAMERA, Manifest.permission.RECORD_AUDIO};
    private TRTCCloud mCloud;
    private boolean isFrontCamera = true;
    private String directBackdrop;
    private String backdropEffects;
    private RoomBackdropController backdropController;
    /** 默认房间背景（后台 sort 最大的第一条，目前是「流星」） */
    private String defaultBackdropImg;
    private String defaultBackdropEffects;
    /** 默认背景的 id，创建房间时要带给后台，否则直播间没背景 */
    private String defaultBackdropId;
    /** 是否已拉取过默认背景 */
    private boolean defaultBackdropLoaded = false;
    /** 当前是否在音频创房 Tab（可播动态背景） */
    private boolean audioTabSelected = false;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_create_room_new;
    }

    @Override
    protected void onInitView() {
        // 必须加入公会才能开播（成为平台主播）：在入口直接拦住，
        // 不要等用户填完标题/封面点「开始直播」才提示，体验太差。
        com.benben.frame.base.bean.UserInfo selfInfo = AccountManger.getInstance().getUserInfo();
        if (selfInfo == null || ObjectUtils.isEmpty(selfInfo.getUnionId())) {
            ToastUtils.showShort("请先加入公会，才能开播");
            finish();
            return;
        }
        backdropController = new RoomBackdropController(mBinding.ivBackground, mBinding.flBackdropAnim);
        initViewPager();
        // 进页面立刻拉一次默认背景：
        // 一是让音频 Tab 的预览显示流星，二是拿到 backdropId 供创建房间提交
        prefetchDefaultBackdrop();
        mBinding.viewPager.post(() -> {
            if (mBinding.viewPager.getCurrentItem() != 0) {
                audioTabSelected = true;
                applyDefaultBackdropToPreview();
            }
        });
    }

    @Override
    protected void onPause() {
        if (backdropController != null) {
            backdropController.setPlaybackEnabled(false);
        }
        super.onPause();
        if (mCloud != null && mBinding.viewPager.getCurrentItem() == 0) {
            mCloud.stopLocalPreview();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (backdropController != null) {
            backdropController.setPlaybackEnabled(audioTabSelected);
        }
        if (mCloud != null && mBinding.viewPager.getCurrentItem() == 0) {
            mCloud.startLocalPreview(isFrontCamera, mBinding.txCloudVideoView);
        }
    }

    @Override
    protected void onEvent() {
        mBinding.ivBack.setOnClickListener(view -> finish());
    }

    private void initViewPager() {
        ArrayList<RoomTagBean> rows = new ArrayList<>();
        RoomTagBean hotTag = new RoomTagBean();
        hotTag.setId("1");
        hotTag.setName("视频直播");
        hotTag.setType("1");
        rows.add(0, hotTag);
        RoomTagBean roomTagBean = new RoomTagBean();
        roomTagBean.setId("2");
        roomTagBean.setName("音频直播");
        roomTagBean.setType("2");
        rows.add(1, roomTagBean);

        mBinding.tabLayout.removeAllTabs();
        for (int a = 0; a < rows.size(); a++) {
            mBinding.tabLayout.addTab(mBinding.tabLayout.newTab().setCustomView(getTabView(rows.get(a), a)));
        }
        mainViewPagerAdapter = new MainViewPagerAdapter(getSupportFragmentManager(), getLifecycle(), rows);
        mBinding.viewPager.setAdapter(mainViewPagerAdapter);
        mBinding.viewPager.setOffscreenPageLimit(mBinding.tabLayout.getTabCount());
        mBinding.viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                setSelectTab(position);
                RoomTagBean roomTagBean1 = rows.get(position);
                if (roomTagBean1.getType().equals("1")) {
                    audioTabSelected = false;
                    if (backdropController != null) {
                        backdropController.setPlaybackEnabled(false);
                        backdropController.clearToDefault();
                    } else {
                        mBinding.ivBackground.setImageResource(R.mipmap.ic_default_room_bg);
                    }
                    getPermissions();
                } else {
                    audioTabSelected = true;
                    if (ObjectUtils.isNotEmpty(directBackdrop) || ObjectUtils.isNotEmpty(backdropEffects)) {
                        loadBackImage(directBackdrop, backdropEffects);
                    } else {
                        // 用户还没选过背景：自动加载后台第一条（「流星」），避免进来是模糊渐变
                        applyDefaultBackdrop();
                    }
                    if (backdropController != null) {
                        backdropController.setPlaybackEnabled(true);
                    }
                    stopLocalVideo();
                }
            }
        });
    }

    /**
     * 获取自定义Tab
     *
     * @param roomTagBean
     * @param position
     * @return
     */
    private View getTabView(RoomTagBean roomTagBean, int position) {
        View inflate = LayoutInflater.from(this).inflate(R.layout.item_home_amuse_tab, null);
        inflate.setSelected(position == 1);
        roomTagBean.setSelected(position == 1);
        TextView tvTabName = inflate.findViewById(R.id.tv_title);
        ImageView ivIndicate = inflate.findViewById(R.id.iv_indicate);
        tvTabName.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
        tvTabName.setTypeface(Typeface.DEFAULT_BOLD);
        ivIndicate.setVisibility(position == 1 ? View.VISIBLE : View.GONE);
        tvTabName.setText(roomTagBean.getName());
        inflate.setTag(roomTagBean);
        inflate.setOnClickListener(view -> mBinding.viewPager.setCurrentItem(position));
        return inflate;
    }

    /**
     * 设置选中频道
     *
     * @param position
     */
    private void setSelectTab(int position) {
        for (int i = 0; i < mBinding.tabLayout.getTabCount(); i++) {
            TabLayout.Tab tab = mBinding.tabLayout.getTabAt(i);
            if (tab != null && tab.getCustomView() != null) {
                TextView tvTabName = getTabName(position, tab, i);
                if (tvTabName != null) {
                    tvTabName.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
                }
                if (position == i) {
                    tab.select();
                }
            }
        }
        mBinding.viewPager.setCurrentItem(position);
    }

    @Nullable
    private static TextView getTabName(int position, TabLayout.Tab tab, int i) {
        View inflate = tab.getCustomView();
        if (inflate != null) {
            inflate.setSelected(position == i);
            TextView tvTabName = inflate.findViewById(R.id.tv_title);
            ImageView ivIndicate = inflate.findViewById(R.id.iv_indicate);
            ivIndicate.setVisibility(position == i ? View.VISIBLE : View.GONE);
            tvTabName.setTypeface(Typeface.DEFAULT_BOLD);
            return tvTabName;
        }
        return null;
    }

    /**
     * 翻转摄像头
     */
    public boolean flip() {
        if (mCloud != null) {
            isFrontCamera = !isFrontCamera;
            TXDeviceManager manager = mCloud.getDeviceManager();
            manager.switchCamera(isFrontCamera);
        }
        return isFrontCamera;
    }

    /**
     * 美颜
     */
    public void beauty() {

    }

    private static class MainViewPagerAdapter extends FragmentStateAdapter {
        private List<RoomTagBean> rows;

        public MainViewPagerAdapter(FragmentManager childFragmentManager, Lifecycle lifecycle, List<RoomTagBean> rows) {
            super(childFragmentManager, lifecycle);
            this.rows = rows;
        }

        @NonNull
        @Override
        public Fragment createFragment(int position) {
            String type = rows.get(position).getType();
            return "1".equals(type) ? CreateVideoRoomFragment.newInstance() : CreateChatRoomFragment.newInstance();
        }

        @Override
        public int getItemCount() {
            return rows.size();
        }

        @Override
        public long getItemId(int position) {
            return super.getItemId(position);
        }

        @Override
        public boolean containsItem(long itemId) {
            return super.containsItem(itemId);
        }

        /**
         * 根据position获取Fragment
         *
         * @param position
         * @return
         */
        public Fragment getItem(int position) {
            return createFragment(position);
        }
    }

    private void getPermissions() {
        XXPermissions.with(this)
                .interceptor(new PermissionInterceptor())
                .permission(mPermissionList)
                .request(new OnPermissionCallback() {
                    @Override
                    public void onGranted(List<String> permissions, boolean all) {
                        if (all) {
                            startLocalVideo();
                        }
                    }

                    @Override
                    public void onDenied(List<String> permissions, boolean never) {
                        ToastUtils.showShort("权限已被禁止，请到设置中打开相关权限");
                    }
                });
    }

    private void startLocalVideo() {
        mCloud = TRTCCloud.sharedInstance(getApplicationContext());
        TRTCCloudDef.TRTCRenderParams trtcRenderParams = new TRTCCloudDef.TRTCRenderParams();
        trtcRenderParams.rotation = TRTCCloudDef.TRTC_VIDEO_ROTATION_0;          // 旋转角度为不旋转
        trtcRenderParams.fillMode = TRTCCloudDef.TRTC_VIDEO_RENDER_MODE_FILL;    // 渲染模式为填充
        trtcRenderParams.mirrorType = TRTCCloudDef.TRTC_VIDEO_MIRROR_TYPE_AUTO;  // 镜像类型为自动
        mCloud.setLocalRenderParams(trtcRenderParams);
        mCloud.startLocalPreview(isFrontCamera, mBinding.txCloudVideoView);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {
            if (requestCode == 1001) {
                Fragment item = mainViewPagerAdapter.getItem(0);
                item.onActivityResult(requestCode, resultCode, data);
            }
        }
    }

    /**
     * 停止本地视频预览并释放摄像头资源
     */
    private void stopLocalVideo() {
        if (mCloud != null) {
            mCloud.stopLocalPreview();
        }
    }

    /**
     * 开播进房前释放预览，避免与房内 TRTC 抢摄像头
     */
    public void releasePreview() {
        stopLocalVideo();
    }
    /**
     * 应用默认房间背景。
     * 已缓存则直接用，否则先拉取列表再应用（列表按 sort 降序，第一条即默认）。
     */
    private void applyDefaultBackdropToPreview() {
        if (ObjectUtils.isNotEmpty(defaultBackdropImg)) {
            loadBackImage(defaultBackdropImg, defaultBackdropEffects);
        } else {
            applyDefaultBackdrop();
        }
    }

    private void applyDefaultBackdrop() {
        if (ObjectUtils.isNotEmpty(defaultBackdropImg)) {
            loadBackImage(defaultBackdropImg, defaultBackdropEffects);
            return;
        }
        if (defaultBackdropLoaded) {
            return;
        }
        prefetchDefaultBackdrop();
    }

    /**
     * 拉取默认房间背景（后台 sort 降序第一条）。
     * 先只缓存 img / effects / id，需要显示时由调用方决定。
     */
    private void prefetchDefaultBackdrop() {
        if (defaultBackdropLoaded) {
            return;
        }
        defaultBackdropLoaded = true;
        ProRequest.get(this)
                .setUrl(BaseRequestApi.URL_ROOM_BACKGROUND_PAGE)
                .build().getAsync(new ICallback<ListBean<RoomBgBean>>(false) {
                    @Override
                    public void onSuccess(ListBean<RoomBgBean> response) {
                        if (response == null || ObjectUtils.isEmpty(response.getRows())) {
                            android.util.Log.d("BackdropId", "背景列表为空");
                            return;
                        }
                        RoomBgBean first = response.getRows().get(0);
                        if (first == null || ObjectUtils.isEmpty(first.getBackdropImg())) {
                            android.util.Log.d("BackdropId", "第一条无图");
                            return;
                        }
                        defaultBackdropImg = first.getBackdropImg();
                        defaultBackdropEffects = first.getBackdropEffects();
                        defaultBackdropId = first.getId();
                        android.util.Log.d("BackdropId", "默认背景已就绪: id=" + defaultBackdropId
                                + " name=" + first.getBackdropName());
                        // 仍在音频 Tab 上才把预览换成默认背景
                        if (audioTabSelected) {
                            loadBackImage(defaultBackdropImg, defaultBackdropEffects);
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        android.util.Log.d("BackdropId", "拉取失败: " + errorCode + " " + errorMsg);
                    }
                });
    }


    public void loadBackImage(String directBackdrop) {
        loadBackImage(directBackdrop, null);
    }

    /**
     * 供创建房间使用：返回应该提交的背景 id。
     * 注意：directBackdrop 会被默认背景预览赋值，不能用它判断用户是否选过，
     * 这里直接返回后台默认背景 id，用户主动选过的场景由 Fragment 自己的 directBackdropId 优先。
     */
    public String getEffectiveBackdropId() {
        return defaultBackdropId;
    }

    public void loadBackImage(String directBackdrop, String backdropEffects) {
        this.directBackdrop = directBackdrop;
        this.backdropEffects = backdropEffects;
        audioTabSelected = true;
        if (backdropController != null) {
            backdropController.setPlaybackEnabled(true);
            backdropController.load(directBackdrop, backdropEffects);
        }
    }

    @Override
    protected void onDestroy() {
        if (backdropController != null) {
            backdropController.release();
            backdropController = null;
        }
        super.onDestroy();
    }
}
