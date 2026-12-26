package com.tencent.qcloud.tuikit.tuichat.component.face;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.alibaba.android.arouter.launcher.ARouter;
import com.benben.adapter.FaceItemAdapter;
import com.benben.adapter.RoomCollectImageAdapter;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.bean.RoomMenuListBean;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.tencent.qcloud.tuikit.tuichat.R;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class NewFaceView extends FrameLayout {

    private RecyclerView rvTable;
    private RecyclerView rvItem;
    private RoomCollectImageAdapter collectAdapter;
    private FaceItemAdapter faceItemAdapter;

    public NewFaceView(@NonNull Context context) {
        super(context);
        init(context);
    }

    public NewFaceView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    private void init(Context context) {
        View inflate = LayoutInflater.from(context).inflate(R.layout.new_chat_face_view_layout, this);
        rvTable = inflate.findViewById(R.id.rv_item);
        rvItem = inflate.findViewById(R.id.rv_emoji);
        EventBus.getDefault().register(this);
        initItemAdapter();
    }

    @Override
    protected void onDetachedFromWindow() {
        EventBus.getDefault().unregister(this);
        super.onDetachedFromWindow();
    }

    private void initItemAdapter() {
        initCollectAdapter();
        List<RoomMenuListBean> faceItemBeans = new ArrayList<>();
        RoomMenuListBean faceItemBean = new RoomMenuListBean();
        faceItemBean.setImageRes(R.mipmap.icon_send_message_face);
        faceItemBean.setId("1");
        faceItemBeans.add(faceItemBean);
        faceItemBean.setSelect(true);
        RoomMenuListBean collectFace = new RoomMenuListBean();
        collectFace.setImageRes(R.mipmap.ic_send_collect);
        collectFace.setId("2");
        faceItemBeans.add(collectFace);
        rvTable.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        faceItemAdapter = new FaceItemAdapter();
        rvTable.setAdapter(faceItemAdapter);
        faceItemAdapter.setList(faceItemBeans);
        rvTable.addItemDecoration(new RecyclerView.ItemDecoration() {
            @Override
            public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
                super.getItemOffsets(outRect, view, parent, state);
                outRect.bottom = SizeUtils.dp2px(10);
                outRect.top = SizeUtils.dp2px(10);
                outRect.left = SizeUtils.dp2px(12);
                if (parent.getChildAdapterPosition(view) == 0) {
                    outRect.right = SizeUtils.dp2px(12);
                }
            }
        });
        faceItemAdapter.setOnItemClickListener((adapter, view, position) -> {
            RoomMenuListBean item = faceItemAdapter.getItem(position);
            faceItemAdapter.setSelect(position);
            String id = item.getId();
            getMenuListBean(id, true);
        });
        RoomMenuListBean selectItem = faceItemAdapter.getSelectItem();
        String id = selectItem.getId();
        getMenuListBean(id, true);
    }

    private void initCollectAdapter() {
        collectAdapter = new RoomCollectImageAdapter();
        rvItem.setAdapter(collectAdapter);
        collectAdapter.setOnItemClickListener((adapter, view, position) -> {
            RoomMenuListBean chatFace = collectAdapter.getItem(position);
            String faceKey = chatFace.getId();
            if ("-1".equals(faceKey)) {//编辑
                ARouter.getInstance().build(RoutePathCommon.ACTIVITY_IMAGE_EDIT_CHAT)
                        .navigation();
            } else {
                //发送图片消息
                String faceUrl = chatFace.getImage();
                if (onSendListener != null) {
                    onSendListener.onSendImageMessage(false, chatFace.isSystem(), Collections.singletonList(faceUrl));
                }
            }
        });
    }

    private OnSendListener onSendListener;

    public void setOnSendListener(OnSendListener onSendListener) {
        this.onSendListener = onSendListener;
    }

    public interface OnSendListener {
        void onSendImageMessage(boolean isPhoto, boolean isSystem, List<String> urls);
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
                            addCollectItem.setImageRes(R.mipmap.ic_edit_collect);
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

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void message(MessageEvent event) {
        if (event.getType() == MessageEvent.REFRESH_CHAT_EMOJI) {
            if (collectAdapter != null) {
                RoomMenuListBean selectItem = faceItemAdapter.getSelectItem();
                String id = selectItem.getId();
                getMenuListBean(id, false);
            }
        }
    }
}
