package com.benben.room.activity;

import android.app.Activity;
import android.content.Intent;

import androidx.viewpager.widget.ViewPager;

import com.benben.adapter.ListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.RoomBgBannerViewHolder;
import com.benben.room.bean.RoomBgBean;
import com.benben.room.databinding.ActivityChangeRoomBgBinding;
import com.benben.room.widget.RoomBackdropController;
import com.blankj.utilcode.util.ObjectUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 更换房间背景
 * <p>
 * 全屏预览：{@code backdropEffects}（mp4/vap）优先，否则 {@code backdropImg} 静图；
 * Banner 缩略图仍用静图。
 */
public class ChangeRoomBgActivity extends BaseMVPActivity<ActivityChangeRoomBgBinding> {


    private String roomId;
    private String directBackdropId = "";
    private RoomBgBean bean;
    private RoomBackdropController backdropController;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_change_room_bg;
    }

    @Override
    protected void onInitView() {
        roomId = getIntent().getStringExtra("roomId");
        directBackdropId = getIntent().getStringExtra("directBackdropId");
        backdropController = new RoomBackdropController(mBinding.ivBackground, mBinding.flBackdropAnim);
        getData();


        mBinding.tvConfirm.setOnClickListener(v -> {
            if (bean == null) {
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("directBackdropId", bean.getId());
            // 创房预览：静图 + 动效分字段；完整 bean 兼容旧 CreateRoomActivity
            intent.putExtra("directBackdrop", bean.getBackdropImg());
            intent.putExtra("backdropEffects", bean.getBackdropEffects());
            intent.putExtra("data", bean);
            setResult(Activity.RESULT_OK, intent);
            finish();
        });
    }

    private void getData() {
        Map<String, Object> params = new HashMap<>();
        mPresenter.addGet2(BaseRequestApi.URL_ROOM_BACKGROUND_PAGE, params, new ICallback<ListBean<RoomBgBean>>(true) {

            @Override
            public void onSuccess(ListBean<RoomBgBean> list) {
                initBanner(list.getRows());
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
            }
        });
    }

    private void initBanner(List<RoomBgBean> list) {
        if (ObjectUtils.isEmpty(list)) {
            return;
        }

        mBinding.banner.setPages(list, RoomBgBannerViewHolder::new);

        mBinding.banner.addPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
                bean = list.get(position);
                bindSelectedBg(bean);
            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });
        int position = 0;
        if (ObjectUtils.isNotEmpty(directBackdropId)) {
            for (int i = 0; i < list.size(); i++) {
                String id = list.get(i).getId();
                if (directBackdropId.equals(id)) {
                    position = i;
                    break;
                }
            }
        }
        mBinding.banner.getViewPager().setCurrentItem(position);
        bean = list.get(position);
        bindSelectedBg(bean);
    }

    private void bindSelectedBg(RoomBgBean selected) {
        if (selected == null) {
            return;
        }
        String id = selected.getId();
        if (id != null && id.equals(directBackdropId)) {
            mBinding.tvConfirm.setText("已使用");
        } else {
            mBinding.tvConfirm.setText("使用");
        }
        mBinding.tvBackName.setText(selected.getBackdropName());
        if (backdropController != null) {
            backdropController.load(selected.getBackdropImg(), selected.getBackdropEffects());
        }
    }

    private void setRoomBg(String id) {
        Map<String, Object> params = new HashMap<>();
        params.put("directId", roomId);
        params.put("backgroundId", id);
        mPresenter.addPost2(BaseRequestApi.URL_ROOM_BACKGROUND_SET, params, new ICallback<String>(true) {
            @Override
            public void onSuccess(String s) {
                Intent intent = new Intent();
                intent.putExtra("data", bean);
                setResult(Activity.RESULT_OK, intent);
                finish();
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (backdropController != null) {
            backdropController.setPlaybackEnabled(true);
        }
    }

    @Override
    protected void onPause() {
        if (backdropController != null) {
            backdropController.setPlaybackEnabled(false);
        }
        super.onPause();
    }

    @Override
    protected void onDestroy() {
        if (backdropController != null) {
            backdropController.release();
            backdropController = null;
        }
        super.onDestroy();
    }

    @Override
    protected void onEvent() {

    }
}
