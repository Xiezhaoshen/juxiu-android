package com.tencent.qcloud.tuikit.tuicallkit.view.component;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.TextView;

import com.benben.frame.base.app.BaseRequestApi;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.tencent.qcloud.tuikit.tuicallkit.R;
import com.tencent.qcloud.tuikit.tuicallkit.base.CallingUserModel;
import com.tencent.qcloud.tuikit.tuicallkit.utils.ImageLoader;

import java.util.Map;

public class TUICallingUserView extends BaseUserView {
    private Context mContext;
    private ImageView mImageAvatar;
    private TextView mTextUserName;
    private TextView mTvNewUser;
    private ImageView mImageAvatarOther;
    private TextView mTextUserNameOther;
    private int type = 1;  //1.等待接听  2、已经接听
    private ImageView ivWait;


    public TUICallingUserView(Context context) {
        super(context);
        mContext = context.getApplicationContext();
        initView();
    }


    public TUICallingUserView(Context context, int type) {
        super(context);
        this.type = type;
        mContext = context.getApplicationContext();
        initView();
    }

    private void initView() {
        LayoutInflater.from(mContext).inflate(R.layout.tuicalling_user_view, this);
        mImageAvatar = findViewById(R.id.img_avatar_my);
        mTextUserName = findViewById(R.id.tv_name_my);
        mTvNewUser = findViewById(R.id.tv_new_user);

        mImageAvatarOther = findViewById(R.id.img_avatar_other);
        mTextUserNameOther = findViewById(R.id.tv_name_other);

        ivWait = findViewById(R.id.iv_wait);

    }

    @Override
    public void updateUserInfo(CallingUserModel model, CallingUserModel mSelfUserModel) {
        super.updateUserInfo(model, mSelfUserModel);


        ImageLoader.loadImage(mContext, mImageAvatarOther, ObjectUtils.isNotEmpty(model.userAvatar)? model.userAvatar : R.mipmap.ava_default, R.mipmap.ava_default);
        mTextUserNameOther.setText(TextUtils.isEmpty(model.userName) ? model.userId : model.userName);

        ImageLoader.loadImage(mContext, mImageAvatar, ObjectUtils.isNotEmpty(mSelfUserModel.userAvatar)? mSelfUserModel.userAvatar : R.mipmap.ava_default, R.mipmap.ava_default);
        mTextUserName.setText(TextUtils.isEmpty(mSelfUserModel.userName) ? mSelfUserModel.userId : mSelfUserModel.userName);
        isFirstLogin(mSelfUserModel.userId);

    }

    @Override
    public void updateTextColor(int color) {
        super.updateTextColor(color);
//        mTextUserName.setTextColor(color);
    }

    private void isFirstLogin(String userId) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("userId", userId)
                .setUrl(BaseRequestApi.URL_IS_FIRST_LOGIN)
                .build().getAsync(new ICallback<Map<String, String>>(false, false) {
                    @Override
                    public void onSuccess(Map<String, String> response) {
                        String goldNum = "0";
                        String isFirstLogin = "1";
                        String isNew = "0";
                        if (ObjectUtils.isNotEmpty(response)) {
                            String s = response.get("goldNum");
                            goldNum = ObjectUtils.isNotEmpty(s) ? s : "0";
                            String s1 = response.get("isFirstLogin");
                            isFirstLogin = ObjectUtils.isNotEmpty(s1) ? s1 : "0";
                            String s2 = response.get("isNew");
                            isNew = ObjectUtils.isNotEmpty(s2) ? s2 : "0";
                        }
                        mTvNewUser.setVisibility("1".equals(isNew) ? VISIBLE : GONE);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }
}
