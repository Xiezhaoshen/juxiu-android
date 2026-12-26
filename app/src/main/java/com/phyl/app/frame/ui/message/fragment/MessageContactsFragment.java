package com.phyl.app.frame.ui.message.fragment;

import android.graphics.Typeface;
import android.util.Log;
import android.view.View;

import androidx.viewpager.widget.ViewPager;

import com.benben.adapter.MainViewPagerAdapter;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.dialog.CommonDialog;
import com.phyl.app.R;
import com.benben.frame.base.app.BaseRequestApi;
import com.phyl.app.databinding.FragMessageContactsBinding;
import com.phyl.app.frame.intercept.IMessageView;
import com.phyl.app.frame.ui.message.adapter.MessageAdapter;
import com.phyl.app.frame.ui.message.bean.MessageBean;
import com.benben.frame.user.activity.SearchFriendsMessageActivity;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.tencent.imsdk.v2.V2TIMCallback;
import com.tencent.imsdk.v2.V2TIMManager;
import com.tencent.imsdk.v2.V2TIMValueCallback;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2022/4/25
 * Time: 14:27
 * 项目名称：base-demo
 * 类名称：CustomerServiceFragment
 */
public class MessageContactsFragment extends BaseMVPFragment<FragMessageContactsBinding> implements IMessageView {
    MessageAdapter adapter;
    private List<BaseMVPFragment> fragments = new ArrayList<>();
    private MessageFragment messageFragment;

    @Override
    protected int onLayoutId() {
        return R.layout.frag_message_contacts;
    }

    @Override
    protected void onInitView() {
        messageFragment = MessageFragment.getInstance(0);
        fragments.add(messageFragment);
        fragments.add(new LookMeHistoryFragment());
        mBinding.viewPager.setAdapter(new MainViewPagerAdapter(getChildFragmentManager(), fragments));
        mBinding.viewPager.addOnPageChangeListener(new MyOnPageChangeListener());
        mBinding.viewPager.setOffscreenPageLimit(2);
        mBinding.viewPager.setCurrentItem(0);
    }

    @Override
    protected void onEvent() {
        mBinding.llSearch.setOnClickListener(v -> {
            openActivity(SearchFriendsMessageActivity.class);
        });

        mBinding.tvMessage.setOnClickListener(v -> {
            changeTab(0);
            mBinding.viewPager.setCurrentItem(0);
        });

        mBinding.tvLook.setOnClickListener(v -> {
            changeTab(1);
            mBinding.viewPager.setCurrentItem(1);
        });
        mBinding.ivMessageClean.setOnClickListener(view -> {
            AppDialogUtils.showTwoBTDialog("提示", "一键清除未读消息？", "取消", "确定", new CommonDialog.OnClickListener() {
                @Override
                public void leftOnClick() {

                }

                @Override
                public void rightOnClick() {
                    readAll();
                }
            });
        });
    }

    @Override
    public void setDataList(List<MessageBean> records) {
    }

    @Override
    public void setData(MessageBean response) {

    }

    @Override
    public void onError() {
        super.onError();
    }

    private class MyOnPageChangeListener implements ViewPager.OnPageChangeListener {
        @Override
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

        }

        @Override
        public void onPageSelected(int position) {
            changeTab(position);
        }

        @Override
        public void onPageScrollStateChanged(int state) {

        }
    }

    private void changeTab(int position) {
        switch (position) {
            case 0:
                mBinding.tvMessage.setTextSize(20);
                mBinding.tvMessage.setTypeface(Typeface.DEFAULT_BOLD);
                mBinding.tvMessage.setTextColor(ColorUtils.getColor(R.color.color_1f1f1f));
                mBinding.ivMessageLine.setVisibility(View.VISIBLE);

                mBinding.tvLook.setTextSize(16);
                mBinding.tvLook.setTypeface(Typeface.DEFAULT);
                mBinding.tvLook.setTextColor(ColorUtils.getColor(R.color.future_text_primary));
                mBinding.ivLookLine.setVisibility(View.GONE);
                break;
            case 1:
                mBinding.tvMessage.setTextSize(16);
                mBinding.tvMessage.setTypeface(Typeface.DEFAULT);
                mBinding.tvMessage.setTextColor(ColorUtils.getColor(R.color.future_text_primary));
                mBinding.ivMessageLine.setVisibility(View.GONE);

                mBinding.tvLook.setTextSize(20);
                mBinding.tvLook.setTypeface(Typeface.DEFAULT_BOLD);
                mBinding.tvLook.setTextColor(ColorUtils.getColor(R.color.color_1f1f1f));
                mBinding.ivLookLine.setVisibility(View.VISIBLE);
                break;
        }
    }

    /**
     * 一键清除
     */
    private void readAll() {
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
                                messageFragment.onResume();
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

    @Override
    public void onResume() {
        super.onResume();

        try {
            if (messageFragment != null) {
                Log.e("ywh", "messageFragment-------------");
                messageFragment.onResume();
            }
        } catch (Exception e) {
        }
    }
}
