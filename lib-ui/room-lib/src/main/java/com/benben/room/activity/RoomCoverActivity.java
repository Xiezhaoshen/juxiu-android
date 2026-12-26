package com.benben.room.activity;

import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.upload.IUploadView;
import com.benben.frame.base.upload.UpLoadPresenter;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.picture.selectgvimage.picture.ImageLoaderUtils;
import com.benben.picture.selectgvimage.picture.PictureSelectorTools;
import com.benben.room.R;
import com.benben.room.databinding.ActivityRoomCoverBinding;
import com.benben.room.widget.room.RoomDataManager;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnResultCallbackListener;

import java.util.ArrayList;
import java.util.List;

/**
 * 房间封面
 */
public class RoomCoverActivity extends BaseMVPActivity<ActivityRoomCoverBinding> implements IUploadView {


    private String headImg = "";
    private UpLoadPresenter upLoadPresenter;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_room_cover;
    }

    @Override
    protected void onInitView() {
        headImg = RoomDataManager.getInstance().getRoomDetails().getImage();
        ImageLoaderUtils.display(getBaseContext(), mBinding.rivCover,headImg );
        upLoadPresenter = new UpLoadPresenter();
        upLoadPresenter.setBaseView(this);
        upLoadPresenter.setContext(this);
    }

    @Override
    protected void onEvent() {
        mBinding.rivCover.setOnClickListener(v -> {
            getCover();
        });

        mBinding.tvConfirm.setOnClickListener(v -> {
            if (headImg.equals(RoomDataManager.getInstance().getRoomDetails().getImage())) {
                return;
            }
            List<String> list = new ArrayList<>();
            list.add(headImg);
            upLoadPresenter.upload(list);
        });
    }

    @Override
    public void setUploadPaths(List<String> path) {
        headImg = path.get(0);
        changeCover();
    }

    private void changeCover() {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_CHAT_ROOM_SETTING))
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .addParam("image", headImg)
                .build().postAsync(new ICallback<String>(true) {
                    @Override
                    public void onSuccess(String response) {
                        ToastUtils.showShort("设置成功");
                        finish();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });

    }


    private void getCover() {
        AppDialogUtils.selectorHeadPicture(RoomCoverActivity.this, new OnResultCallbackListener<LocalMedia>() {
            @Override
            public void onResult(ArrayList<LocalMedia> pathList) {
                List<String> pictureStrList = PictureSelectorTools.getPictureStrList(pathList);
                //封装的图片请求
                if (pictureStrList != null && pictureStrList.size() > 0) {
                    headImg = pictureStrList.get(0);
                    ImageLoaderUtils.display(getBaseContext(), mBinding.rivCover, headImg);
                }
            }

            @Override
            public void onCancel() {

            }
        });
    }
}