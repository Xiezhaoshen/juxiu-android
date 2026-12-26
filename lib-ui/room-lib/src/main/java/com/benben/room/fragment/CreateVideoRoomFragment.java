package com.benben.room.fragment;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.RoomTagBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.commonRequest.AgreementUtils;
import com.benben.frame.base.upload.IUploadView;
import com.benben.frame.base.upload.UpLoadPresenter;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.picture.selectgvimage.picture.PictureSelectorTools;
import com.benben.room.R;
import com.benben.room.activity.ChatRoomActivity;
import com.benben.room.activity.NewCreateRoomActivity;
import com.benben.room.bean.RoomDetailsBean;
import com.benben.room.databinding.FragmentCreateRoomVideoBinding;
import com.benben.room.pop.RoomTypeSelectPop;
import com.benben.room.widget.room.RoomDataManager;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnResultCallbackListener;
import com.lxj.xpopup.XPopup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 创建单人直播
 */
public class CreateVideoRoomFragment extends BaseMVPFragment<FragmentCreateRoomVideoBinding> implements IUploadView {

    private String cover = "";
    private RoomTagBean selectTag;
    private boolean isFrontCamera = true;
    private UpLoadPresenter upLoadPresenter;

    public static CreateVideoRoomFragment newInstance() {
        Bundle args = new Bundle();
        CreateVideoRoomFragment fragment = new CreateVideoRoomFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_create_room_video;
    }

    @Override
    protected void onInitView() {
        SpannableStringBuilder spannableStringBuilder = SpannableStringBuilder.valueOf("勾选表示您已仔细阅读并同意");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append("《开播协议》").setSpan(new ForegroundColorSpan(ColorUtils.getColor(R.color.color_30A9FF)), length, spannableStringBuilder.length(), SpannableStringBuilder.SPAN_INCLUSIVE_EXCLUSIVE);
        spannableStringBuilder.setSpan(new ClickableSpan() {
            @Override
            public void onClick(@NonNull View view) {
                AgreementUtils.getConfigByGroup(mActivity, "开播协议", "playRule", "protocol");
            }

            @Override
            public void updateDrawState(@NonNull TextPaint ds) {
                super.updateDrawState(ds);
                ds.setUnderlineText(false);
            }
        }, length, spannableStringBuilder.length(), SpannableStringBuilder.SPAN_INCLUSIVE_EXCLUSIVE);
        mBinding.tvRule.setMovementMethod(LinkMovementMethod.getInstance());
        mBinding.tvRule.setText(spannableStringBuilder);
        getLastDirectData("0", "");
    }

    @Override
    protected void onEvent() {
        mBinding.ivCheck.setOnClickListener(view -> view.setSelected(!view.isSelected()));
        mBinding.clPartition.setOnClickListener(view -> {
            getLiveDirectTags();
        });
        mBinding.llFlip.setOnClickListener(view -> {
            FragmentActivity activity = getActivity();
            if (activity instanceof NewCreateRoomActivity) {
                isFrontCamera = ((NewCreateRoomActivity) activity).flip();
            }
        });
        mBinding.llBeauty.setOnClickListener(view -> {
            FragmentActivity activity = getActivity();
            if (activity instanceof NewCreateRoomActivity) {
                ((NewCreateRoomActivity) activity).beauty();
            }
        });
        mBinding.ivSelectCover.setOnClickListener(view -> AppDialogUtils.selectorPicture(view.getContext(), 1, true, SelectMimeType.ofImage(), new OnResultCallbackListener<LocalMedia>() {
            @Override
            public void onResult(ArrayList<LocalMedia> result) {
                List<String> pictureStrList = PictureSelectorTools.getPictureStrList(result);
                if (ObjectUtils.isNotEmpty(pictureStrList)) {
                    if (ObjectUtils.isNotEmpty(result)) {
                        List<String> selectImageList = PictureSelectorTools.getPictureStrList(result);
                        if (!selectImageList.isEmpty()) {
                            if (upLoadPresenter == null) {
                                upLoadPresenter = new UpLoadPresenter();
                                upLoadPresenter.setContext((AppCompatActivity) getActivity());
                                upLoadPresenter.setBaseView(CreateVideoRoomFragment.this);
                            }
                            upLoadPresenter.upload(selectImageList);
                        }
                    }
                }
            }

            @Override
            public void onCancel() {

            }
        }));
        mBinding.tvSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                releaseRoom();
            }
        });
    }

    private void releaseRoom() {
        boolean isCheck = mBinding.ivCheck.isSelected();
        if (!isCheck) {
            ToastUtils.showShort("请先查看《开播协议》，同意后才能开播");
            return;
        }
        String title = mBinding.edRoomTitle.getText().toString();
        if (ObjectUtils.isEmpty(title)) {
            ToastUtils.showShort("请输入房间标题");
            return;
        }
        if (ObjectUtils.isEmpty(cover)) {
            ToastUtils.showShort("请选择房间封面");
            return;
        }
        if (selectTag == null) {
            ToastUtils.showShort("请选择分区");
            return;
        }
        ProRequest.get(getActivity())
                .addParam("directTypeId", "1")
                .addParam("image", cover)
                .addParam("title", title)
                .addParam("directTagsId", selectTag.getId())
                .addParam("directBackdropId", "")
                .addParam("previewType", 0)
                .setUrl(BaseRequestApi.URL_CREATE_ROOM)
                .build()
                .postAsync(new ICallback<RoomDetailsBean>() {
                    @Override
                    public void onSuccess(RoomDetailsBean response) {
                        if (response == null) {
                            ToastUtils.showShort("开播失败");
                            return;
                        }
                        // 创建单人直播：强制主播身份与房型，再统一兜底 userId
                        response.setRoomType(1);
                        response.setUserIdentity(0);
                        RoomDataManager.getInstance().normalizeLiveHostDetails(response);
                        response.setFrontCamera(isFrontCamera);
                        FragmentActivity activity = getActivity();
                        if (activity instanceof NewCreateRoomActivity) {
                            ((NewCreateRoomActivity) activity).releasePreview();
                        }
                        ChatRoomActivity.start(mActivity, response);
                        if (activity != null) {
                            activity.finish();
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        ToastUtils.showShort(ObjectUtils.isEmpty(errorMsg) ? "开播失败" : errorMsg);
                    }
                });
    }

    private void getLiveDirectTags() {
        ProRequest.get(getActivity())
                .setUrl(BaseRequestApi.URL_ROOM_TAG_LIST)
                .build()
                .getAsync(new ICallback<List<RoomTagBean>>() {
                    @Override
                    public void onSuccess(List<RoomTagBean> response) {
                        if (response == null) {
                            response = new ArrayList<>();
                        }
                        if (selectTag != null) {
                            String id = selectTag.getId();
                            for (RoomTagBean roomTagBean : response) {
                                if (roomTagBean.getId().equals(id)) {
                                    roomTagBean.setSelected(true);
                                    break;
                                }
                            }
                        }
                        RoomTypeSelectPop roomTypeSelectPop = new RoomTypeSelectPop(mBinding.getRoot().getContext(), response, select -> {
                            if (select != null) {
                                String tagsTitle = select.getTagsTitle();
                                mBinding.tvSelectPartition.setText(tagsTitle);
                                selectTag = select;
                            }
                        });
                        new XPopup.Builder(mBinding.getRoot().getContext()).enableDrag(false).asCustom(roomTypeSelectPop).show();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    private void getLastDirectData(String directType, String directTypeId) {
        Map<String, Object> params = new HashMap<>();
        params.put("directType", directType);
        if (ObjectUtils.isNotEmpty(directTypeId)) {
            params.put("directTypeId", directTypeId);
        }
        ProRequest.get(getActivity())
                .addParams(params)
                .setUrl(BaseRequestApi.URL_GET_LAST_DIRECT)
                .build()
                .postAsync(new ICallback<RoomDetailsBean>(false, false) {
                    @Override
                    public void onSuccess(RoomDetailsBean response) {
                        if (response != null && ObjectUtils.isNotEmpty(response.getId())) {
                            String title = response.getTitle();
                            cover = response.getImage();
                            mBinding.edRoomTitle.setText(title);
                            ImageLoader.loadNetImage(getContext(), cover, mBinding.ivSelectCover);
                            mBinding.tvCoverTips.setVisibility(View.VISIBLE);
                        } else {
                            mBinding.tvCoverTips.setVisibility(View.GONE);
                            mBinding.ivSelectCover.setImageResource(R.mipmap.ic_room_select_image);
                            cover = "";
                            mBinding.edRoomTitle.setText("");
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });
    }

    @Override
    public void setUploadPaths(List<String> path) {
        if (ObjectUtils.isNotEmpty(path)) {
            String s = path.get(0);
            CreateVideoRoomFragment.this.cover = s;
            ImageLoader.loadNetImage(getContext(), s, mBinding.ivSelectCover);
            mBinding.tvCoverTips.setVisibility(View.VISIBLE);
        }
    }
}
