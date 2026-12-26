package com.tencent.qcloud.tuikit.timcommon.component;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import com.benben.basecommon.bean.MessageEvent;
import com.blankj.utilcode.util.ObjectUtils;
import com.tencent.imsdk.v2.V2TIMUserStatus;
import com.tencent.qcloud.tuikit.timcommon.R;
import com.tencent.qcloud.tuikit.timcommon.component.interfaces.ITitleBarLayout;
import com.tencent.qcloud.tuikit.timcommon.util.ScreenUtil;

import org.greenrobot.eventbus.EventBus;

import java.util.HashMap;
import java.util.Map;

public class TitleBarLayout extends LinearLayout implements ITitleBarLayout {
    private LinearLayout mLeftGroup;
    private LinearLayout mRightGroup;
    private TextView mLeftTitle;
    private TextView mCenterTitle;
    private TextView mTvHouse;
    private TextView mRightTitle;
    private ImageView mLeftIcon;
    private ImageView mRightIcon;
    private RelativeLayout mTitleLayout;
    private UnreadCountTextView unreadCountTextView;
    private TextView mTvOnline;
    private View onlineView;

    public TitleBarLayout(Context context) {
        super(context);
        init(context, null);
    }

    public TitleBarLayout(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init(context, attrs);
    }

    public TitleBarLayout(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context, attrs);
    }

    private void init(Context context, @Nullable AttributeSet attrs) {
        String middleTitle = null;
        boolean canReturn = false;
        if (attrs != null) {
            TypedArray array = context.obtainStyledAttributes(attrs, R.styleable.TitleBarLayout);
            middleTitle = array.getString(R.styleable.TitleBarLayout_title_bar_middle_title);
            canReturn = array.getBoolean(R.styleable.TitleBarLayout_title_bar_can_return, false);
            array.recycle();
        }
        inflate(context, R.layout.timcommon_title_bar_layout, this);
        mTitleLayout = findViewById(R.id.page_title_layout);
        mLeftGroup = findViewById(R.id.page_title_left_group);
        mRightGroup = findViewById(R.id.page_title_right_group);
        mLeftTitle = findViewById(R.id.page_title_left_text);
        mRightTitle = findViewById(R.id.page_title_right_text);
        mCenterTitle = findViewById(R.id.page_title);
        mLeftIcon = findViewById(R.id.page_title_left_icon);
        mTvOnline = findViewById(R.id.tv_online);
        onlineView = findViewById(R.id.view_online);
        mTvHouse = findViewById(R.id.tv_house);


        Drawable leftIconDrawable = mLeftIcon.getBackground();
        if (leftIconDrawable != null) {
            leftIconDrawable.setAutoMirrored(true);
        }
        mRightIcon = findViewById(R.id.page_title_right_icon);
        unreadCountTextView = findViewById(R.id.new_message_total_unread);

        LayoutParams params = (LayoutParams) mTitleLayout.getLayoutParams();
        params.height = ScreenUtil.getPxByDp(50);
        mTitleLayout.setLayoutParams(params);
//        setBackgroundResource(TUIThemeManager.getAttrResId(getContext(), R.attr.core_title_bar_bg));
        mLeftIcon.setBackgroundResource(R.mipmap.ic_back_black);
        int iconSize = ScreenUtil.dip2px(20);
        ViewGroup.LayoutParams iconParams = mLeftIcon.getLayoutParams();
        iconParams.width = iconSize;
        iconParams.height = iconSize;
        mLeftIcon.setLayoutParams(iconParams);
//        iconParams = mRightIcon.getLayoutParams();
//        iconParams.width = iconSize;
//        iconParams.height = iconSize;
//
//        mRightIcon.setLayoutParams(iconParams);

        if (canReturn) {
            setLeftReturnListener(context);
        }
        if (!TextUtils.isEmpty(middleTitle)) {
            mCenterTitle.setText(middleTitle);
        }
        mCenterTitle.setTextColor(ContextCompat.getColor(getContext(), R.color.color_DBDBDB));

    }

    public void setLeftReturnListener(Context context) {
        mLeftGroup.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                if (context instanceof Activity) {
                    InputMethodManager imm = (InputMethodManager) getContext().getSystemService(Context.INPUT_METHOD_SERVICE);
                    imm.hideSoftInputFromWindow(TitleBarLayout.this.getWindowToken(), 0);
                    ((Activity) context).finish();
                }
            }
        });
    }

    @Override
    public void setOnLeftClickListener(OnClickListener listener) {
        mLeftGroup.setOnClickListener(listener);
    }

    @Override
    public void setOnRightClickListener(OnClickListener listener) {
        mRightGroup.setOnClickListener(listener);
    }

    @Override
    public void setTitle(String title, Position position) {
        switch (position) {
            case LEFT:
                mLeftTitle.setText(title);
                break;
            case RIGHT:
                mRightTitle.setText(title);
                break;
            case MIDDLE:
                mCenterTitle.setText(title);
                break;
            default:
                break;
        }
    }

    @Override
    public LinearLayout getLeftGroup() {
        return mLeftGroup;
    }

    @Override
    public LinearLayout getRightGroup() {
        return mRightGroup;
    }

    @Override
    public ImageView getLeftIcon() {
        return mLeftIcon;
    }

    @Override
    public void setLeftIcon(int resId) {
        mLeftIcon.setBackgroundResource(resId);
    }

    @Override
    public ImageView getRightIcon() {
        return mRightIcon;
    }

    @Override
    public void setRightIcon(int resId) {
        mRightIcon.setBackgroundResource(resId);
    }

    @Override
    public TextView getLeftTitle() {
        return mLeftTitle;
    }

    @Override
    public TextView getMiddleTitle() {
        return mCenterTitle;
    }

    @Override
    public TextView getRightTitle() {
        return mRightTitle;
    }

    public TextView getTvHouse() {
        return mTvHouse;
    }

    public UnreadCountTextView getUnreadCountTextView() {
        return unreadCountTextView;
    }


    //	用户在线状态（0-不在线 1-在线）
    public void setOnlineStatus(int statusType) {
        if (statusType == V2TIMUserStatus.V2TIM_USER_STATUS_ONLINE) {
            mTvOnline.setText("在线");
            mTvOnline.setTextColor(getContext().getResources().getColor(R.color.color_ff3dc25b));
            onlineView.setBackground(getContext().getResources().getDrawable(R.drawable.shape_3d_circle));
            onlineView.setVisibility(VISIBLE);
            mTvOnline.setVisibility(VISIBLE);
        } else {
            mTvOnline.setText("离线");
            mTvOnline.setTextColor(getContext().getResources().getColor(R.color.color_666666));
            onlineView.setBackground(getContext().getResources().getDrawable(R.drawable.shape_3d_circle_f8));
            onlineView.setVisibility(GONE);
            mTvOnline.setVisibility(GONE);
        }
    }

    public void setOnRoomStatus(String roomId, String userId) {
        if (ObjectUtils.isNotEmpty(roomId)) {
            mTvHouse.setVisibility(VISIBLE);
            mTvHouse.setOnClickListener(v -> {
                Map<String, String> params = new HashMap<>();
                params.put("userId", userId);
                params.put("directId", roomId);
                EventBus.getDefault().post(new MessageEvent<>(MessageEvent.GO_ROOM, params));
            });
        } else {
            mTvHouse.setVisibility(GONE);
        }
    }

    public void setOnlineStatusGone() {
        mTvOnline.setVisibility(GONE);
        onlineView.setVisibility(GONE);
    }
}
