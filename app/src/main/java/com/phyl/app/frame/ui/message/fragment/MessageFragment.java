package com.phyl.app.frame.ui.message.fragment;

import static android.view.View.GONE;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.PopupWindow;

import com.benben.basecommon.bean.MessageEvent;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.ConfigByGroupBean;
import com.benben.frame.base.manager.AccountManger;
import com.phyl.app.frame.bean.UnReadMessageBean;
import com.phyl.app.frame.ui.message.ImMessageDetailPopActivity;
import com.phyl.app.frame.ui.message.ImMessageGroupDetailPopActivity;
import com.phyl.app.frame.ui.message.InteractionMessageActivity;
import com.phyl.app.frame.ui.message.SearchActivity;
import com.phyl.app.frame.ui.message.SystemMessageActivity;
import com.phyl.app.R;
import com.phyl.app.databinding.FragmentMessageBinding;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.tencent.imsdk.v2.V2TIMCallback;
import com.tencent.imsdk.v2.V2TIMConversation;
import com.tencent.imsdk.v2.V2TIMManager;
import com.tencent.imsdk.v2.V2TIMValueCallback;
import com.tencent.qcloud.tuicore.TUIConstants;
import com.tencent.qcloud.tuicore.util.ScreenUtil;
import com.tencent.qcloud.tuikit.timcommon.component.action.PopActionClickListener;
import com.tencent.qcloud.tuikit.timcommon.component.action.PopDialogAdapter;
import com.tencent.qcloud.tuikit.timcommon.component.action.PopMenuAction;
import com.tencent.qcloud.tuikit.timcommon.component.interfaces.IUIKitCallback;
import com.tencent.qcloud.tuikit.tuichat.bean.ChatInfo;
import com.tencent.qcloud.tuikit.tuichat.classicui.page.TUIC2CChatActivity;
import com.tencent.qcloud.tuikit.tuiconversation.bean.ConversationInfo;
import com.tencent.qcloud.tuikit.tuiconversation.classicui.interfaces.OnConversationAdapterListener;
import com.tencent.qcloud.tuikit.tuiconversation.classicui.page.TUIFoldedConversationActivity;
import com.tencent.qcloud.tuikit.tuiconversation.classicui.util.TUIConversationUtils;
import com.tencent.qcloud.tuikit.tuiconversation.commonutil.ConversationUtils;
import com.tencent.qcloud.tuikit.tuiconversation.presenter.ConversationPresenter;

import org.greenrobot.eventbus.EventBus;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MessageFragment extends BaseMVPFragment<FragmentMessageBinding> {

    private ConversationPresenter presenter;
    private List<PopMenuAction> mConversationPopActions = new ArrayList<>();
    private String popWindowConversationId;
    private PopupWindow mConversationPopWindow;
    private ListView mConversationPopList;

    private PopDialogAdapter mConversationPopAdapter;
    private int type = 0;// 1弹框

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_message;
    }

    public static MessageFragment getInstance(int type) {
        MessageFragment fragment = new MessageFragment();
        Bundle args = new Bundle();
        args.putInt("type", type);
        fragment.setArguments(args);
        return fragment;
    }

    public MessageFragment() {
    }

    @Override
    protected void onInitView() {
        mBinding.toolbar.setBarBackgroundColor(android.graphics.Color.TRANSPARENT);
        type = getArguments().getInt("type");//
        if (type == 1) {
            mBinding.clSystem.setVisibility(View.GONE);
            mBinding.clInteraction.setVisibility(View.GONE);
            mBinding.clService.setVisibility(GONE);
        }

        initChatView();
        //       getUnRead();
    }

    private void getUnRead() {
        if (mPresenter == null) return;
        android.util.Log.d("MSG_UNREAD", "getUnRead called");
        Map<String, Object> params = new HashMap<>();
        mPresenter.addPost2(BaseRequestApi.URL_UNREAD_MESSAGE, params, new ICallback<UnReadMessageBean>(false) {

            @Override
            public void onSuccess(UnReadMessageBean response) {
                if (response.getSystemMsgNum() == 0) {
                    mBinding.tvUnreadSystem.setVisibility(View.GONE);
                } else {
                    mBinding.tvUnreadSystem.setVisibility(View.VISIBLE);
                    mBinding.tvUnreadSystem.setText(response.getSystemMsgNum() + "");
                }

                if (response.getGuildMsgNum() == 0) {
                    mBinding.tvGuildNum.setVisibility(View.GONE);
                } else {
                    mBinding.tvGuildNum.setVisibility(View.VISIBLE);
                    mBinding.tvGuildNum.setText(response.getGuildMsgNum() + "");
                }

                if (response.getInteractiveMsgNum() == 0) {
                    mBinding.tvInteractionNum.setVisibility(View.GONE);
                } else {
                    mBinding.tvInteractionNum.setVisibility(View.VISIBLE);
                    mBinding.tvInteractionNum.setText(response.getInteractiveMsgNum() + "");
                }

//                mBinding.tvContent.setText(response.getSystemMsg());
//                if (!StringUtils.isEmpty(response.getSystemCreateTime()))
//                    mBinding.tvSystemTime.setText(response.getSystemCreateTime() + "");
//                mBinding.tvContentInteraction.setText(response.getInteractiveMsg());
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    private void initChatView() {
        presenter = new ConversationPresenter();
        presenter.setConversationListener();
        presenter.setShowType(ConversationPresenter.SHOW_TYPE_CONVERSATION_LIST_WITH_FOLD);
        mBinding.conversationLayout.setPresenter(presenter);

        // 会话列表面板的默认UI和交互初始化
        mBinding.conversationLayout.initDefault();
        // 通过API设置ConversataonLayout各种属性的样例，开发者可以打开注释，体验效果
        //        ConversationLayoutSetting.customizeConversation(mConversationLayout);

        mBinding.conversationLayout.getConversationList().setOnConversationAdapterListener(new OnConversationAdapterListener() {
            @Override
            public void onItemClick(View view, int viewType, ConversationInfo conversationInfo) {
                //此处为demo的实现逻辑，更根据会话类型跳转到相关界面，开发者可根据自己的应用场景灵活实现
                switch (view.getId()) {
                    case R.id.tv_delete:
                        mBinding.conversationLayout.deleteConversation(conversationInfo);
                        break;
                    case R.id.tv_top:
                        mBinding.conversationLayout.setConversationTop(conversationInfo, new IUIKitCallback() {
                            @Override
                            public void onSuccess(Object data) {

                            }
                        });
                        break;
                    default:
                        if (AccountManger.getInstance().getUserInfo() == null) {
                            ToastUtils.showShort("未登录，请先登录");
                            return;
                        }

                        if (AccountManger.getInstance().getUserInfo().getAdolescentModel() == 1) {
                            ToastUtils.showShort("青少年模式已开启，暂不能使用该功能");
                            return;
                        }

                        if (conversationInfo.isMarkFold()) {
                            mBinding.conversationLayout.clearUnreadStatusOfFoldItem();
                            startFoldedConversationActivity();
                        } else {
                            if (type == 1) {
                                Bundle param = new Bundle();
                                param.putInt(TUIConstants.TUIChat.CHAT_TYPE, conversationInfo.isGroup() ? V2TIMConversation.V2TIM_GROUP : V2TIMConversation.V2TIM_C2C);
                                param.putString(TUIConstants.TUIChat.CHAT_ID, conversationInfo.getId());
                                param.putString(TUIConstants.TUIChat.CHAT_NAME, conversationInfo.getTitle());
                                if (conversationInfo.getDraft() != null) {
                                    param.putString(TUIConstants.TUIChat.DRAFT_TEXT, conversationInfo.getDraft().getDraftText());
                                    param.putLong(TUIConstants.TUIChat.DRAFT_TIME, conversationInfo.getDraft().getDraftTime());
                                }
                                param.putBoolean(TUIConstants.TUIChat.IS_TOP_CHAT, conversationInfo.isTop());
                                param.putString(TUIConstants.TUIChat.FACE_URL, conversationInfo.getIconPath());
                                if (conversationInfo.isGroup()) {
                                    param.putString(TUIConstants.TUIChat.GROUP_TYPE, conversationInfo.getGroupType());
                                    param.putSerializable(TUIConstants.TUIChat.AT_INFO_LIST, (Serializable) conversationInfo.getGroupAtInfoList());
                                }

                                if (conversationInfo.isGroup()) {
                                    Intent intent = new Intent(getActivity(), ImMessageGroupDetailPopActivity.class);
                                    intent.putExtras(param);
                                    startActivity(intent);
                                } else {
                                    Intent intent = new Intent(getActivity(), ImMessageDetailPopActivity.class);
                                    intent.putExtras(param);
                                    startActivity(intent);
                                }
                            } else {
                                TUIConversationUtils.startChatActivity(conversationInfo);
                            }
                        }
                        break;
                }
            }

            @Override
            public void onItemLongClick(View view, ConversationInfo conversationInfo) {
                showItemPopMenu(view, conversationInfo);
            }


            @Override
            public void onConversationChanged(List<ConversationInfo> dataSource) {
                if (dataSource == null) return;
                ConversationInfo conversationInfo = dataSource.get(0);
                if (conversationInfo == null) return;

                if (!TextUtils.isEmpty(popWindowConversationId) && popWindowConversationId.equals(conversationInfo.getConversationId())) {
                    if (mConversationPopWindow != null) {
                        mConversationPopWindow.dismiss();
                    }
                }
            }
        });

        restoreConversationItemBackground();
    }

    /**
     * 长按会话item弹框
     *
     * @param view             长按 view
     * @param conversationInfo 会话数据对象
     */
    private void showItemPopMenu(View view, final ConversationInfo conversationInfo) {
        initPopMenuAction();

        if (!conversationInfo.isMarkFold()) {
            if (conversationInfo.getUnRead() > 0) {
                addMarkUnreadPopMenuAction(false);
            } else {
                if (conversationInfo.isMarkUnread()) {
                    addMarkUnreadPopMenuAction(false);
                } else {
                    //                    addMarkUnreadPopMenuAction(true);
                }
            }

            addDeletePopMenuAction();
        }

        View itemPop = LayoutInflater.from(getActivity()).inflate(com.tencent.qcloud.tuikit.tuiconversation.R.layout.conversation_pop_menu_layout, null);
        mConversationPopList = itemPop.findViewById(com.tencent.qcloud.tuikit.tuiconversation.R.id.pop_menu_list);
        mConversationPopList.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                PopMenuAction action = mConversationPopActions.get(position);
                if (action.getActionClickListener() != null) {
                    action.getActionClickListener().onActionClick(position, conversationInfo);
                }
                mConversationPopWindow.dismiss();
                restoreConversationItemBackground();
            }
        });

        for (int i = 0; i < mConversationPopActions.size(); i++) {
            PopMenuAction action = mConversationPopActions.get(i);
            if (conversationInfo.isTop()) {
                if (action.getActionName().equals(getResources().getString(com.tencent.qcloud.tuikit.tuiconversation.R.string.chat_top))) {
                    action.setActionName(getResources().getString(com.tencent.qcloud.tuikit.tuiconversation.R.string.quit_chat_top));
                }
            } else {
                if (action.getActionName().equals(getResources().getString(com.tencent.qcloud.tuikit.tuiconversation.R.string.quit_chat_top))) {
                    action.setActionName(getResources().getString(com.tencent.qcloud.tuikit.tuiconversation.R.string.chat_top));
                }

            }
        }
        mConversationPopAdapter = new PopDialogAdapter();
        mConversationPopList.setAdapter(mConversationPopAdapter);
        mConversationPopAdapter.setDataSource(mConversationPopActions);
        mConversationPopWindow = new PopupWindow(itemPop, WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT);
        mConversationPopWindow.setBackgroundDrawable(new ColorDrawable());
        mConversationPopWindow.setOutsideTouchable(true);
        int width = ConversationUtils.getListUnspecifiedWidth(mConversationPopAdapter, mConversationPopList);
        mConversationPopWindow.setWidth(width);
        popWindowConversationId = conversationInfo.getConversationId();
        mConversationPopWindow.setOnDismissListener(new PopupWindow.OnDismissListener() {
            @Override
            public void onDismiss() {
                restoreConversationItemBackground();
                popWindowConversationId = "";
            }
        });
        int x = view.getWidth() / 2;
        int y = -view.getHeight() / 3;
        int popHeight = ScreenUtil.dip2px(45) * 3;
        if (y + popHeight + view.getY() + view.getHeight() > mBinding.conversationLayout.getBottom()) {
            y = y - popHeight;
        }
        mConversationPopWindow.showAsDropDown(view, x, y, Gravity.TOP | Gravity.START);
    }

    private void addDeletePopMenuAction() {
        PopMenuAction action = new PopMenuAction();
        action.setActionClickListener(new PopActionClickListener() {
            @Override
            public void onActionClick(int index, Object data) {
                mBinding.conversationLayout.deleteConversation((ConversationInfo) data);
            }
        });
        action.setActionName(getResources().getString(com.tencent.qcloud.tuikit.tuiconversation.R.string.chat_delete));
        mConversationPopActions.add(action);
    }

    private void addMarkUnreadPopMenuAction(boolean markUnread) {
        PopMenuAction action = new PopMenuAction();
        action.setActionClickListener(new PopActionClickListener() {
            @Override
            public void onActionClick(int index, Object data) {
                mBinding.conversationLayout.markConversationUnread((ConversationInfo) data, markUnread);
            }
        });
        if (markUnread) {
            action.setActionName(getResources().getString(com.tencent.qcloud.tuikit.tuiconversation.R.string.mark_unread));
        } else {
            action.setActionName(getResources().getString(com.tencent.qcloud.tuikit.tuiconversation.R.string.mark_read));
        }
        mConversationPopActions.add(0, action);
    }

    private void initPopMenuAction() {
        // 设置长按conversation显示PopAction
        List<PopMenuAction> conversationPopActions = new ArrayList<PopMenuAction>();

        mConversationPopActions.clear();
        mConversationPopActions.addAll(conversationPopActions);
    }

    public void restoreConversationItemBackground() {
        if (mBinding.conversationLayout.getConversationList().getAdapter() != null && mBinding.conversationLayout.getConversationList().getAdapter().isClick()) {
            mBinding.conversationLayout.getConversationList().getAdapter().setClick(false);
            mBinding.conversationLayout.getConversationList().getAdapter().notifyItemChanged(mBinding.conversationLayout.getConversationList().getAdapter().getCurrentPosition());
        }
    }

    private void startFoldedConversationActivity() {
        Intent intent = new Intent(getActivity(), TUIFoldedConversationActivity.class);
        startActivity(intent);
    }

    @Override
    protected void onEvent() {
//        mBinding.ivSearch.setOnClickListener(v -> {
//            openActivity(SearchFriendsMessageActivity.class);
//        });
        mBinding.clSystem.setOnClickListener(v -> {
            openActivity(SystemMessageActivity.class);
        });
        mBinding.clInteraction.setOnClickListener(v -> {
            openActivity(InteractionMessageActivity.class);
        });
        mBinding.clGuild.setOnClickListener(v -> {
            SystemMessageActivity.start(requireContext(), 6);
        });
        mBinding.clService.setOnClickListener(v -> {
            getConfig(requireActivity(), "在线客服");
        });
        mBinding.ivSearch.setOnClickListener(view -> openActivity(SearchActivity.class));
        mBinding.ivClearMessage.setOnClickListener(view -> AppDialogUtils.showTwoBTDialog("提示", "一键清除未读消息？", "取消", "确定", this::readAll));
    }

    /**
     * 一键清除
     */
    public void readAll() {
        ProRequest.get(getActivity())
                .setUrl(BaseRequestApi.URL_MESSAGE_READ_ALL)
                .build()
                .postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        V2TIMManager.getConversationManager().getTotalUnreadMessageCount(new V2TIMValueCallback<Long>() {
                            @Override
                            public void onSuccess(Long aLong) {
                                V2TIMManager.getConversationManager().cleanConversationUnreadMessageCount("", 0, 0, new V2TIMCallback() {
                                    @Override
                                    public void onSuccess() {
                                        ToastUtils.showShort("清除成功");
                                    }

                                    @Override
                                    public void onError(int i, String s) {

                                    }
                                });
                                onResume();
                                EventBus.getDefault().post(new MessageEvent(MessageEvent.REFRESH_MESSAGE_COUNT));
                            }

                            @Override
                            public void onError(int i, String s) {

                            }
                        });
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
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

    @Override
    public void onResume() {
        super.onResume();
        getUnRead();
    }

    /**
     * 供外部（底部 Tab 切换）主动刷新未读数。
     * <p>
     * ViewPager 内切换 Fragment 不会触发 onResume，导致切到消息页时
     * 未读数还是上次的旧值；公会申请/审核这类消息要等下一次真正的
     * onResume 才显示，表现为"半天才发过来"。
     */
    public void refreshUnread() {
        getUnRead();
    }
}
