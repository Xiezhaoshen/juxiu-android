package com.benben.room.pop;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.adapter.FaceItemAdapter;
import com.benben.adapter.RoomCollectImageAdapter;
import com.benben.bean.RoomMenuListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.ConfigValueBean;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.picture.selectgvimage.picture.PictureSelectorTools;
import com.benben.room.R;
import com.benben.room.activity.ChatImageEditActivity;
import com.benben.room.databinding.PopSendTalkBinding;
import com.benben.utils.PerMissionMannger;
import com.benben.utils.PermissionToolUtils;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.hjq.permissions.OnPermissionCallback;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnResultCallbackListener;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.interfaces.SimpleCallback;
import com.shuyu.textutillib.RichEditBuilder;
import com.shuyu.textutillib.listener.OnEditTextUtilJumpListener;
import com.shuyu.textutillib.model.TopicModel;
import com.shuyu.textutillib.model.UserModel;
import com.tencent.qcloud.tuikit.tuichat.component.face.JuxiuEmojiPack;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 发送聊天
 */
public class SendTalkPop extends DialogFragment implements RoomBulletMessagePop.OnSendBulletListener {
    private int type;
    private PopSendTalkBinding mBinding;

    private UserModel userATModel;
    private RichEditBuilder richEditBuilder;
    List<TopicModel> list = new ArrayList<>();
    List<UserModel> nameList = new ArrayList<>();
    private RoomCollectImageAdapter collectAdapter;
    private FaceItemAdapter faceItemAdapter;

    @Override
    public void onResume() {
        super.onResume();
        if (mBinding.rvEmoji.getVisibility() == View.VISIBLE && collectAdapter != null) {
            RoomMenuListBean selectItem = faceItemAdapter.getSelectItem();
            String id = selectItem.getId();
            getMenuListBean(id, false);
        }
    }

    public SendTalkPop() {
    }

    public SendTalkPop(Context context, int type) {
        this.type = type;
    }


    public SendTalkPop(Context context, UserModel userModel) {
        userATModel = userModel;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.pop_send_talk, container);
    }


    @Override
    public void onStart() {
        super.onStart();
        Window win = getDialog().getWindow();
        win.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

        DisplayMetrics dm = new DisplayMetrics();
        getActivity().getWindowManager().getDefaultDisplay().getMetrics(dm);
        WindowManager.LayoutParams params = win.getAttributes();
        params.gravity = Gravity.BOTTOM;
        params.width = ViewGroup.LayoutParams.MATCH_PARENT;
        params.height = ViewGroup.LayoutParams.WRAP_CONTENT;
        win.setAttributes(params);
    }

    @Override
    public void show(@NonNull FragmentManager manager, @Nullable String tag) {
        super.show(manager, tag);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        mBinding = DataBindingUtil.bind(view);

        getDialog().getWindow().getDecorView().setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View view, MotionEvent event) {
                InputMethodManager manager = (InputMethodManager) getActivity()
                        .getSystemService(Context.INPUT_METHOD_SERVICE);
                if (event.getAction() == MotionEvent.ACTION_DOWN) {
                    if (getDialog().getCurrentFocus() != null
                            && getDialog().getCurrentFocus().getWindowToken() != null) {
                        KeyboardUtils.hideSoftInput(mBinding.etContent);
                    }
                }
                return false;
            }
        });
        initItemAdapter();
        initEdt();
        if (userATModel != null) {
            mBinding.etContent.resolveAtResult(userATModel);
        }
        //表情切换
        mBinding.ivSendType.setOnClickListener(v -> {
            type = type == 0 ? 1 : 0;
            setInputType();
        });
        //喇叭消息
        mBinding.llSendBullet.setOnClickListener(v -> {
            getConfig("direct", "trumpetIncome");
        });
        //发送图片消息
        mBinding.ivSendPhoto.setOnClickListener(v -> selectorImageLogic());
        mBinding.tvSendMessage.setOnClickListener(v -> sendTalk());
    }

    private void selectorImageLogic() {
        KeyboardUtils.hideSoftInput(mBinding.etContent);
        PermissionToolUtils.getInstance().requestPicture(getActivity(), SelectMimeType.ofImage(), new OnPermissionCallback() {
            @Override
            public void onGranted(@NonNull List<String> permissions, boolean allGranted) {
                if (!allGranted) {
                    return;
                }
                PermissionToolUtils.getInstance().putOpenPicture(true);
                PictureSelectorTools.goAlbumActivity(getActivity(), 1, SelectMimeType.ofImage(), true, true, new OnResultCallbackListener<LocalMedia>() {
                    @Override
                    public void onResult(ArrayList<LocalMedia> result) {
                        if (ObjectUtils.isNotEmpty(result)) {
                            List<String> pictureStrList = PictureSelectorTools.getPictureStrList(result);
                            onSendListener.onSendImageMessage(true, false, pictureStrList);
                        }
                    }

                    @Override
                    public void onCancel() {

                    }
                });
            }

            @Override
            public void onDenied(@NonNull List<String> permissions, boolean doNotAskAgain) {
                if (doNotAskAgain) PerMissionMannger.goToSetting(getActivity());
            }
        });
    }

    private void initEdt() {
        setInputType();
        richEditBuilder = new RichEditBuilder();
        richEditBuilder.setEditText(mBinding.etContent)
                .setUserModels(nameList)
                .setColorAtUser(ColorUtils.int2RgbString(ColorUtils.getColor(R.color.main_color)))
                .setTopicModels(list)
                .setColorTopic(ColorUtils.int2RgbString(ColorUtils.getColor(R.color.main_color)))
                .setEditTextAtUtilJumpListener(new OnEditTextUtilJumpListener() {
                    @Override
                    public void notifyAt() {

                    }

                    @Override
                    public void notifyTopic() {

                    }
                })
                .builder();

        mBinding.etContent.setOnEditorActionListener((v, actionId, event) -> {
            boolean isOK = false;
            if (actionId == EditorInfo.IME_ACTION_SEND
                    || (event != null && KeyEvent.KEYCODE_ENTER == event.getKeyCode() && KeyEvent.ACTION_DOWN == event.getAction())) {
                sendTalk();
                isOK = true;
            }
            return isOK;
        });
    }

    private void sendTalk() {
        if (TextUtils.isEmpty(mBinding.etContent.getText())) {
            ToastUtils.showShort("请输入内容");
            return;
        }

        String content = mBinding.etContent.getText().toString();
        if (userATModel == null) {
            if (onSendListener != null) {
                onSendListener.onSend(2, content);
            }
        } else {
            if (onSendListener != null) {
                onSendListener.onSendUser(userATModel, content);
            }
        }
        KeyboardUtils.hideSoftInput(mBinding.etContent);
        dismissAllowingStateLoss();
    }

    private void setInputType() {
        if (type == 0) {
            mBinding.ivSendType.setSelected(false);
            mBinding.rvItem.setVisibility(View.GONE);
            mBinding.rvEmoji.setVisibility(View.GONE);
            mBinding.getRoot().postDelayed(() -> KeyboardUtils.showSoftInput(mBinding.etContent), 200);
        } else {
            mBinding.ivSendType.setSelected(true);
            mBinding.rlContent.setVisibility(View.GONE);
            mBinding.llContent.setVisibility(View.GONE);
            mBinding.rvItem.setVisibility(View.VISIBLE);
            mBinding.rvEmoji.setVisibility(View.VISIBLE);
            KeyboardUtils.hideSoftInput(mBinding.etContent);
            faceItemAdapter.setSelect(0);
            RoomMenuListBean selectItem = faceItemAdapter.getSelectItem();
            String id = selectItem.getId();
            getMenuListBean(id, true);
        }
    }

    @Override
    public void onSendBullet(String content) {
        //发送弹幕消息
        if (onSendListener != null) {
            onSendListener.onSend(1, content);
        }
    }

    public void getConfig(String configGroup, String configName) {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_CONFIG_VALUE))
                .addParam("configGroup", configGroup)
                .addParam("configName", configName)
                .build().getAsync(new ICallback<ConfigValueBean>() {
                    @Override
                    public void onSuccess(ConfigValueBean response) {
                        if (ObjectUtils.isNotEmpty(response)) {
                            String configValue = response.getConfigValue();
                            RoomBulletMessagePop roomBulletMessagePop = new RoomBulletMessagePop(ActivityUtils.getTopActivity(), configValue);
                            roomBulletMessagePop.setOnSendBulletListener(SendTalkPop.this);
                            new XPopup.Builder(ActivityUtils.getTopActivity()).enableDrag(false).setPopupCallback(new SimpleCallback() {
                                @Override
                                public void beforeDismiss(BasePopupView popupView) {
                                    super.beforeDismiss(popupView);
                                    KeyboardUtils.hideSoftInput(roomBulletMessagePop);
                                }
                            }).asCustom(roomBulletMessagePop).show();
                            KeyboardUtils.hideSoftInput(mBinding.etContent);
                            dismiss();
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });
    }

    public interface OnSendListener {
        /**
         * 发送文本消息
         *
         * @param type    1:弹幕，2：普通文本
         * @param content
         */
        void onSend(int type, String content);

        void onSendUser(UserModel userModel, String content);

        void onSendImageMessage(boolean isPhoto, boolean isSystem, List<String> urls);
    }

    private OnSendListener onSendListener;

    public void setOnSendListener(OnSendListener onSendListener) {
        this.onSendListener = onSendListener;
    }

    private void initItemAdapter() {
        initCollectAdapter();
        List<RoomMenuListBean> faceItemBeans = new ArrayList<>();
        RoomMenuListBean faceItemBean = new RoomMenuListBean();
        faceItemBean.setImageRes(R.drawable.selector_message_face);
        faceItemBean.setId("1");
        faceItemBeans.add(faceItemBean);
        faceItemBean.setSelect(true);
//        RoomMenuListBean collectFace = new RoomMenuListBean();
//        collectFace.setImageRes(R.drawable.selector_message_face_collect);
//        collectFace.setId("2");
//        faceItemBeans.add(collectFace);
        mBinding.rvItem.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        faceItemAdapter = new FaceItemAdapter();
        mBinding.rvItem.setAdapter(faceItemAdapter);
        faceItemAdapter.setList(faceItemBeans);
//        mBinding.rvItem.addItemDecoration(new RecyclerView.ItemDecoration() {
//            @Override
//            public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
//                super.getItemOffsets(outRect, view, parent, state);
//                outRect.bottom = SizeUtils.dp2px(10);
//                outRect.left = SizeUtils.dp2px(12);
//                if (parent.getChildAdapterPosition(view) == 0) {
//                    outRect.right = SizeUtils.dp2px(12);
//                }
//            }
//        });
        faceItemAdapter.setOnItemClickListener((adapter, view, position) -> {
            RoomMenuListBean item = faceItemAdapter.getItem(position);
            faceItemAdapter.setSelect(position);
            String id = item.getId();
            getMenuListBean(id, true);
        });
    }

    private void initCollectAdapter() {
        collectAdapter = new RoomCollectImageAdapter();
        mBinding.rvEmoji.setAdapter(collectAdapter);
        collectAdapter.setOnItemClickListener((adapter, view, position) -> {
            RoomMenuListBean chatFace = collectAdapter.getItem(position);
            String faceKey = chatFace.getId();
            if ("-1".equals(faceKey)) {//编辑
                ChatImageEditActivity.start(view.getContext());
            } else {
                //发送图片消息
                String faceUrl = chatFace.getImage();
                if (onSendListener != null) {
                    onSendListener.onSendImageMessage(false, chatFace.isSystem(), Collections.singletonList(faceUrl));
                }
            }
        });
    }

    private void getMenuListBean(String id, boolean b) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("type", id)
                .setUrl(BaseRequestApi.URL_MEME_LIST)
                .build()
                .getAsync(new ICallback<List<RoomMenuListBean>>(b) {
                    @Override
                    public void onSuccess(List<RoomMenuListBean> response) {
                        if (response == null) {
                            response = new ArrayList<>();
                        }
                        if ("2".equals(id)) {
                            RoomMenuListBean addCollectItem = new RoomMenuListBean();
                            addCollectItem.setId("-1");
                            addCollectItem.setImageRes(com.benben.widget.R.mipmap.ic_edit_collect);
                            response.add(0, addCollectItem);
                        } else {
                            for (RoomMenuListBean roomMenuListBean : response) {
                                roomMenuListBean.setSystem(true);
                            }
                        }
                        collectAdapter.setList("1".equals(id)
                                ? appendBuiltInEmojis(response) : response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    private List<RoomMenuListBean> appendBuiltInEmojis(List<RoomMenuListBean> response) {
        JuxiuEmojiPack.append(response);
        return response;
    }

    @Override
    public void onDismiss(@NonNull DialogInterface dialog) {
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
        super.onDismiss(dialog);
    }

    public void setOnDismissListener(OnDismissListener onDismissListener) {
        this.onDismissListener = onDismissListener;
    }

    private OnDismissListener onDismissListener;

    public interface OnDismissListener {
        void onDismiss();
    }
}
