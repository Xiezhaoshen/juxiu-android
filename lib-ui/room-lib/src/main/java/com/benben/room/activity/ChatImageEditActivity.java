package com.benben.room.activity;

import static com.benben.basecommon.bean.MessageEvent.REFRESH_CHAT_EMOJI;
import static com.benben.frame.base.RoutePathCommon.ACTIVITY_IMAGE_EDIT_CHAT;

import android.content.Context;
import android.content.Intent;
import android.view.View;

import androidx.annotation.NonNull;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.bean.RoomMenuListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.upload.IUploadView;
import com.benben.frame.base.upload.UpLoadPresenter;
import com.benben.frame.base.utils.StringUtils;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.picture.selectgvimage.picture.PictureSelectorTools;
import com.benben.room.R;
import com.benben.room.adapter.CollectImageAdapter;
import com.benben.room.databinding.ActivityChatEditImageBinding;
import com.benben.utils.PerMissionMannger;
import com.benben.utils.PermissionToolUtils;
import com.benben.widget.pictureshow.BigImageUtils;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.hjq.permissions.OnPermissionCallback;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnResultCallbackListener;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.List;

/**
 * 收藏表情编辑
 */
@Route(path = ACTIVITY_IMAGE_EDIT_CHAT)
public class ChatImageEditActivity extends BaseMVPActivity<ActivityChatEditImageBinding> implements IUploadView {
    private int pageNum = 1;
    private CollectImageAdapter collectAdapter;
    private boolean isEdit;
    private UpLoadPresenter uploadFilePresenter;

    public static void start(Context context) {
        Intent starter = new Intent(context, ChatImageEditActivity.class);
        context.startActivity(starter);
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_chat_edit_image;
    }

    @Override
    protected void onInitView() {
        uploadFilePresenter = new UpLoadPresenter();
        uploadFilePresenter.setBaseView(this);
        uploadFilePresenter.setContext(this);
        initAdapter();
        getMenuListBean();
    }

    @Override
    protected void onEvent() {
        mBinding.toolbar.setOnRightClick(() -> {
            int visibility = mBinding.llManager.getVisibility();
            mBinding.llManager.setVisibility(visibility == View.VISIBLE ? View.GONE : View.VISIBLE);
            collectAdapter.setEditStatus(visibility != View.VISIBLE);
            if (visibility != View.GONE) {
                collectAdapter.setAllItem(false);
                mBinding.llManager.setSelected(false);
            }
        });
        mBinding.tvDelete.setOnClickListener(v -> deleteImage());
        mBinding.llSelectAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mBinding.llSelectAll.setSelected(!mBinding.llSelectAll.isSelected());
                collectAdapter.setAllItem(mBinding.llSelectAll.isSelected());
                mBinding.tvDelete.setEnabled(!collectAdapter.getSelectItem().isEmpty());
            }
        });
    }

    private void initAdapter() {
        collectAdapter = new CollectImageAdapter();
        mBinding.recyclerView.setAdapter(collectAdapter);
        collectAdapter.setOnItemClickListener((adapter, view, position) -> {
            RoomMenuListBean item = collectAdapter.getItem(position);
            String faceKey = item.getId();
            if ("-1".equals(faceKey)) {
                PermissionToolUtils.getInstance().requestPicture(view.getContext(), SelectMimeType.ofImage(), new OnPermissionCallback() {
                    @Override
                    public void onGranted(@NonNull List<String> permissions, boolean allGranted) {
                        if (!allGranted) {
                            return;
                        }
                        selectorImageLogic();
                        PermissionToolUtils.getInstance().putOpenPicture(true);
                    }

                    @Override
                    public void onDenied(@NonNull List<String> permissions, boolean doNotAskAgain) {
                        if (doNotAskAgain) PerMissionMannger.goToSetting(mActivity);
                    }
                });
            } else {
                if (mBinding.llManager.getVisibility() == View.VISIBLE) {
                    collectAdapter.setSelectItem(position);
                    List<RoomMenuListBean> selectItem = collectAdapter.getSelectItem();
                    mBinding.tvDelete.setEnabled(!selectItem.isEmpty());
                    mBinding.llSelectAll.setSelected(selectItem.size() == collectAdapter.getItemCount() - 1);
                } else {
                    List<RoomMenuListBean> data = collectAdapter.getData();
                    showPreview(data, position);
                }
            }
        });
    }

    public void showPreview(List<RoomMenuListBean> data, int position) {
        List<String> list = new ArrayList<>();
        for (RoomMenuListBean datum : data) {
            list.add(datum.getImage());
        }
        BigImageUtils.showBigImage(ChatImageEditActivity.this, position, list);
    }

    private void selectorImageLogic() {
        PictureSelectorTools.goAlbumActivity(ChatImageEditActivity.this, 1, SelectMimeType.ofImage(), true, true, new OnResultCallbackListener<LocalMedia>() {
            @Override
            public void onResult(ArrayList<LocalMedia> result) {
                if (ObjectUtils.isNotEmpty(result)) {
                    List<String> pictureStrList = PictureSelectorTools.getPictureStrList(result);
                    uploadFilePresenter.upload(pictureStrList);
                }
            }

            @Override
            public void onCancel() {

            }
        });
    }

    private void getMenuListBean() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("type", "2")
                .setUrl(BaseRequestApi.URL_MEME_LIST)
                .build()
                .getAsync(new ICallback<List<RoomMenuListBean>>() {
                    @Override
                    public void onSuccess(List<RoomMenuListBean> response) {
                        if (response == null) {
                            response = new ArrayList<>();
                        }
                        RoomMenuListBean addCollectItem = new RoomMenuListBean();
                        addCollectItem.setId("-1");
                        addCollectItem.setImageRes(com.benben.widget.R.mipmap.ic_edit_collect);
                        response.add(0, addCollectItem);
                        collectAdapter.setList(response);
                        mBinding.llSelectAll.setSelected(false);
                        mBinding.tvDelete.setEnabled(false);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    @Override
    public void setUploadPaths(List<String> path) {
        if (ObjectUtils.isNotEmpty(path)) {
            for (String image : path) {
                addMeme(image);
            }
        }
    }

    private void addMeme(String url) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("image", url)
                .setUrl(BaseRequestApi.URL_MEME_ADD)
                .build()
                .postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("添加成功");
                        EventBus.getDefault().post(new MessageEvent<>(REFRESH_CHAT_EMOJI));
                        getMenuListBean();

                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    private void deleteImage() {
        List<RoomMenuListBean> selectItem = collectAdapter.getSelectItem();
        List<String> list = new ArrayList<>();
        for (RoomMenuListBean roomMenuListBean : selectItem) {
            list.add(roomMenuListBean.getId());
        }
        String ids = StringUtils.listToString(list);
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("ids", ids)
                .setUrl(BaseRequestApi.URL_MEME_DELETE)
                .build()
                .postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("删除成功");
                        EventBus.getDefault().post(new MessageEvent<>(REFRESH_CHAT_EMOJI));
                        getMenuListBean();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }
}
