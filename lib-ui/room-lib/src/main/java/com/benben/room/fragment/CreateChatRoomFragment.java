package com.benben.room.fragment;

import static android.app.Activity.RESULT_OK;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.RoomSeatBean;
import com.benben.dialog.CommonDialog;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.commonRequest.AgreementUtils;
import com.benben.frame.base.upload.IUploadView;
import com.benben.frame.base.upload.UpLoadPresenter;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.picture.selectgvimage.picture.PictureSelectorTools;
import com.benben.room.R;
import com.benben.room.activity.ChangeRoomBgActivity;
import com.benben.room.activity.ChatRoomActivity;
import com.benben.room.activity.NewCreateRoomActivity;
import com.benben.room.adapter.Wheat9DefaultAdapter;
import com.benben.room.adapter.Wheat9KtvDefaultAdapter;
import com.benben.room.bean.RoomDetailsBean;
import com.benben.room.databinding.FragmentCreateRoomChatBinding;
import com.benben.room.pop.RoomOpenTypePop;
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
 * 创建语聊房
 */
public class CreateChatRoomFragment extends BaseMVPFragment<FragmentCreateRoomChatBinding> implements IUploadView {

    private Wheat9DefaultAdapter wheat9Adapter;
    private Wheat9KtvDefaultAdapter wheat9KtvDefaultAdapter;
    private String cover = "";
    private String directTagsId = "";
    private String directBackdropId = "";
    private String password = "";
    private UpLoadPresenter upLoadPresenter;

    public static CreateChatRoomFragment newInstance() {
        Bundle args = new Bundle();
        CreateChatRoomFragment fragment = new CreateChatRoomFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_create_room_chat;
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
        select(mBinding.llRoomVoice);
    }

    @Override
    protected void onEvent() {
        mBinding.ivCheck.setOnClickListener(view -> view.setSelected(!view.isSelected()));
        mBinding.llRoomVoice.setOnClickListener(this::select);
        mBinding.llRoomFovea.setOnClickListener(this::select);
        mBinding.llRoomKtv.setOnClickListener(this::select);
        mBinding.tvSubmit.setOnClickListener(view -> AppDialogUtils.showTwoBTDialog("提示", "加入或者创建公会之后才可以开音频直播", "取消", "去申请", new CommonDialog.OnClickListener() {
            @Override
            public void rightOnClick() {

            }
        }));
        mBinding.llRoomOpenStatus.setOnClickListener(view -> {
            RoomOpenTypePop roomOpenTypePop = new RoomOpenTypePop(view.getContext(), password, (type, password) -> {
                mBinding.llRoomOpenStatus.setSelected(type == 1);
                mBinding.tvRoomOpenStatus.setText(type == 0 ? "公开" : "私密");
                CreateChatRoomFragment.this.password = password;
            });
            new XPopup.Builder(view.getContext()).enableDrag(false).asCustom(roomOpenTypePop).show();
        });
        mBinding.llChangeBg.setOnClickListener(view -> {
            Bundle bundle1 = new Bundle();
            if (ObjectUtils.isNotEmpty(directBackdropId)) {
                bundle1.putString("directBackdropId", directBackdropId);
            }
            openActivityForResult(ChangeRoomBgActivity.class, bundle1, 1001);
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
                                upLoadPresenter.setBaseView(CreateChatRoomFragment.this);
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
        mBinding.tvSubmit.setOnClickListener(view -> releaseRoom());
    }

    private void select(View view) {
        //（2.音频 3.小窝 4.KTV）
        mBinding.llRoomVoice.setSelected(view == mBinding.llRoomVoice);
        mBinding.llRoomVoice.setBackgroundResource(view == mBinding.llRoomVoice ? R.drawable.shape_b7feba_20 : 0);
        mBinding.llRoomFovea.setSelected(view == mBinding.llRoomFovea);
        mBinding.llRoomFovea.setBackgroundResource(view == mBinding.llRoomFovea ? R.drawable.shape_b7feba_20 : 0);
        mBinding.llRoomKtv.setSelected(view == mBinding.llRoomKtv);
        mBinding.llRoomKtv.setBackgroundResource(view == mBinding.llRoomKtv ? R.drawable.shape_b7feba_20 : 0);
        ArrayList<RoomSeatBean> objects = new ArrayList<>();
        if (view == mBinding.llRoomFovea) {
            directTagsId = "3";
            for (int i = 0; i < 9; i++) {
                RoomSeatBean roomSeatBean = new RoomSeatBean();
                roomSeatBean.setId(i + "");
                if (i == 0) {
                    roomSeatBean.setUserIdentity(0);
                } else {
                    roomSeatBean.setUserIdentity(2);
                }
                roomSeatBean.setBarleyNum(i);
                objects.add(roomSeatBean);
            }
        } else if (view == mBinding.llRoomKtv) {
            directTagsId = "4";
            for (int i = 1; i <= 7; i++) {
                RoomSeatBean roomSeatBean = new RoomSeatBean();
                roomSeatBean.setId(i + "");
                roomSeatBean.setBarleyNum(i);
                objects.add(roomSeatBean);
            }
            objects = sortKtvObjects(objects);
        } else {
            directTagsId = "2";
            RoomSeatBean roomSeatBean = new RoomSeatBean();
            roomSeatBean.setId("0");
            roomSeatBean.setUserIdentity(0);
            roomSeatBean.setBarleyNum(0);
            objects.add(roomSeatBean);
        }
        if (view == mBinding.llRoomKtv) {
            setKtvWheatAdapter(objects);
        } else {
            setWheat9Adapter(objects);
        }
        getLastDirectData("1", directTagsId);
    }

    private void setWheat9Adapter(List<RoomSeatBean> data) {
        wheat9Adapter = new Wheat9DefaultAdapter(false);
        mBinding.recyclerView.setAdapter(wheat9Adapter);
        GridLayoutManager layoutManager = new GridLayoutManager(getContext(), 4);
        layoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() {
            @Override
            public int getSpanSize(int position) {
                if (position == 0) {
                    return layoutManager.getSpanCount();
                }
                return 1;
            }
        });
        mBinding.recyclerView.setLayoutManager(layoutManager);
        wheat9Adapter.setList(data);
    }

    private void setKtvWheatAdapter(List<RoomSeatBean> data) {
        wheat9KtvDefaultAdapter = new Wheat9KtvDefaultAdapter(false, false);
        mBinding.recyclerView.setAdapter(wheat9KtvDefaultAdapter);
        GridLayoutManager layoutManager = new GridLayoutManager(getContext(), 3, GridLayoutManager.HORIZONTAL, false);
        layoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() {
            @Override
            public int getSpanSize(int position) {
                if (position == 0) {
                    return layoutManager.getSpanCount();
                }
                return 1;
            }
        });
        mBinding.recyclerView.setLayoutManager(layoutManager);
        wheat9KtvDefaultAdapter.setList(data);
    }

    /**
     * KTV 模式特殊排序：按照 1,2,4,6,3,5,7 的顺序排列
     */
    private ArrayList<RoomSeatBean> sortKtvObjects(ArrayList<RoomSeatBean> objects) {
        int[] targetOrder = {1, 2, 4, 6, 3, 5, 7};
        ArrayList<RoomSeatBean> sortedObjects = new ArrayList<>();

        for (int targetBarleyNum : targetOrder) {
            for (RoomSeatBean bean : objects) {
                if (bean.getBarleyNum() == targetBarleyNum) {
                    sortedObjects.add(bean);
                    break;
                }
            }
        }
        return sortedObjects;
    }

    private void releaseRoom() {
        boolean isCheck = mBinding.ivCheck.isSelected();
        if (!isCheck) {
            ToastUtils.showShort("请先查看《开播协议》，同意后才能开播");
            return;
        }
        String title = mBinding.tvTitle.getText().toString();
        if (ObjectUtils.isEmpty(title)) {
            ToastUtils.showShort("请输入房间标题");
            return;
        }
        if (ObjectUtils.isEmpty(cover)) {
            ToastUtils.showShort("请选择房间封面");
            return;
        }
        if (ObjectUtils.isEmpty(directTagsId)) {
            ToastUtils.showShort("请选择分区");
            return;
        }
        ProRequest.get(getActivity())
                .addParam("directTypeId", directTagsId)
                .addParam("image", cover)
                .addParam("title", title)
                .addParam("directPassword", password)
                .addParam("directTagsId", directTagsId)
                .addParam("directBackdropId", resolveBackdropId())
                .setUrl(BaseRequestApi.URL_CREATE_ROOM)
                .build()
                .postAsync(new ICallback<RoomDetailsBean>() {
                    @Override
                    public void onSuccess(RoomDetailsBean response) {
                        ChatRoomActivity.start(mActivity, response);
                        getActivity().finish();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    /**
     * 取实际要提交的背景 id：
     * 用户主动选过就用选中的，没选过则用后台默认（「流星」）。
     */
    private String resolveBackdropId() {
        if (ObjectUtils.isNotEmpty(directBackdropId)) {
            android.util.Log.d("BackdropId", "用户已选: " + directBackdropId);
            return directBackdropId;
        }
        FragmentActivity activity = getActivity();
        if (activity instanceof NewCreateRoomActivity) {
            String id = ((NewCreateRoomActivity) activity).getEffectiveBackdropId();
            android.util.Log.d("BackdropId", "默认背景 id = " + id
                    + "  (activity=" + activity.getClass().getSimpleName() + ")");
            return id == null ? "" : id;
        }
        android.util.Log.d("BackdropId", "activity 类型不匹配: "
                + (activity == null ? "null" : activity.getClass().getName()));
        return "";
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {
            if (requestCode == 1001) {
                if (data == null) {
                    directBackdropId = "";
                    return;
                }
                directBackdropId = data.getStringExtra("directBackdropId");
                String directBackdrop = data.getStringExtra("directBackdrop");
                String backdropEffects = data.getStringExtra("backdropEffects");
                FragmentActivity activity = getActivity();
                if (activity instanceof NewCreateRoomActivity) {
                    ((NewCreateRoomActivity) activity).loadBackImage(directBackdrop, backdropEffects);
                }
            }
        }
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
                            mBinding.tvTitle.setText(title);
                            ImageLoader.loadNetImage(getContext(), cover, mBinding.ivSelectCover);
                            mBinding.tvCoverTips.setVisibility(View.VISIBLE);
                        } else {
                            mBinding.tvCoverTips.setVisibility(View.GONE);
                            mBinding.ivSelectCover.setImageResource(R.mipmap.ic_room_select_image);
                            cover = "";
                            mBinding.tvTitle.setText("");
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
            CreateChatRoomFragment.this.cover = s;
            ImageLoader.loadNetImage(getContext(), s, mBinding.ivSelectCover);
            mBinding.tvCoverTips.setVisibility(View.VISIBLE);
        }
    }
}
