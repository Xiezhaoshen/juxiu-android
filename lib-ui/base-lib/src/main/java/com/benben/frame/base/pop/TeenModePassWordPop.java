package com.benben.frame.base.pop;

import android.content.Context;
import android.view.Gravity;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;

import com.alibaba.android.arouter.launcher.ARouter;
import com.benben.frame.base.R;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.databinding.PopTeenmodePasswordBinding;
import com.benben.widget.password.TeenModePasswordView;

public class TeenModePassWordPop extends BasePopup {


    private OnClickListener mOnClickListener;

    public void setOnClickListener(OnClickListener onClickListener) {
        this.mOnClickListener = onClickListener;
    }

    public interface OnClickListener {
        void openPass(String password);
        void closePass(String password);
    }
    public PopTeenmodePasswordBinding bind;

    public TeenModePassWordPop(Context context) {
        super(context);


//        setShowAnimation(AnimationUtils.bottomInmAnim());
//        setDismissAnimation(AnimationUtils.bottomOutAnim());



        setPopupGravity(Gravity.CENTER);
        setContentView(createPopupById(R.layout.pop_teenmode_password));


    }

    @Override
    public void onViewCreated(@NonNull View contentView) {
        super.onViewCreated(contentView);
        bind = DataBindingUtil.bind(getContentView());

        bind.ivClose.setOnClickListener(v->{
            dismiss();
        });
        bind.tvService.setOnClickListener(v->{
//            gotoService();

            ARouter.getInstance().build(RoutePathCommon.ACTIVITY_CONTACT_US_NEW)
                    .navigation();
        });
    }

    public void setTeenModel(int youngMode) {
        final String[] password = new String[1];

        if(youngMode == 0){
            bind.tvTitle.setText("设置密码");
            bind.tvForgect.setVisibility(View.GONE);
        }else {
            if(youngMode == 2){
                bind.ivClose.setVisibility(View.GONE);
            }
            bind.tvTitle.setText("青少年模式校验密码");
            bind.tvForgect.setVisibility(View.VISIBLE);
        }

        bind.etText.setOnResultListener(new TeenModePasswordView.OnResultListener() {
            @Override
            public void finish(String result) {
                password[0] = result;
                if(youngMode == 0){
                    bind.tvTitle.setText("再次确认密码");
                    bind.etText.setVisibility(View.GONE);
                    bind.etText1.setVisibility(View.VISIBLE);
                }else {
                    mOnClickListener.closePass(password[0]);
                    //当输入密码错误时，不应该取消输入框，这样可以避免用户直接使用程序
                    //dismiss();
                }

            }

            @Override
            public void typing(String typing) {

            }
        });
        
        bind.etText1.setOnResultListener(new TeenModePasswordView.OnResultListener() {
            @Override
            public void finish(String result) {
                if(password[0]==null){
                    return;
                }
                boolean equals = password[0].equals(result);
                if(!equals){
                    showToast("两次输入密码不一致");
                }else {
                    mOnClickListener.openPass(password[0]);
                }
                dismiss();
            }

            @Override
            public void typing(String typing) {

            }
        });

    }

    public void cleanTextResult(){
        bind.etText.cleanText();
    }
}
