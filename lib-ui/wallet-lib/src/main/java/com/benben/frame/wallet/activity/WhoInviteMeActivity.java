package com.benben.frame.wallet.activity;

import android.text.TextUtils;

import com.benben.dialog.CommonDialog;
import com.benben.dialog.CommonInputDialog;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.bean.MyWalletDetailBean;
import com.benben.frame.wallet.databinding.ActivityWhoInviteMeBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.benben.utils.AppDialogUtils;

import java.util.HashMap;
import java.util.Map;

/**
 * 谁邀请了我
 */
public class WhoInviteMeActivity extends BaseMVPActivity<ActivityWhoInviteMeBinding> {


    private MyWalletDetailBean item;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_who_invite_me;
    }

    @Override
    protected void onInitView() {
        setCenterTitle("谁邀请了我");
        item = (MyWalletDetailBean) getIntent().getSerializableExtra("item");
        mBinding.setData(item);
    }

    @Override
    protected void onEvent() {
        click(mBinding.tvChat, o -> {

        });
        click(mBinding.tvUnbind, o -> {
            AppDialogUtils.showTwoBTDialog("", "确认解除绑定？", "取消", "确定", new CommonDialog.OnClickListener() {
                @Override
                public void leftOnClick() {

                }

                @Override
                public void rightOnClick() {
                    getUnderData();
                }
            });


        });

        click(mBinding.tvBindingUser, o -> {
            AppDialogUtils.showInputTwoDialog("请输入对方ID", "请输入", "取消", "确定", new CommonInputDialog.InputContentListener() {
                @Override
                public void inputContent(String content) {
                    if (!TextUtils.isEmpty(content)) {
                        getbindData(content);
                    } else {
                        toast("请输入");
                    }
                }
            });

        });

    }

    //解绑
    public void getUnderData() {
        //
        Map<String, Object> params = new HashMap<>();
        params.put("inviteUserId", item.getInviteUserId());

        mPresenter.addPost2(BaseRequestApi.URL_USERINVITE_UNBIND, params, new ICallback<String>() {

            @Override
            public void onSuccess(String response) {
                toast("解绑成功");
                finish();

            }

            @Override
            public void onFail(String errorCode, String errorMsg) {


            }
        });
    }

    //绑定
    public void getbindData(String userId) {
        //
        Map<String, Object> params = new HashMap<>();
        params.put("showId", userId);

        mPresenter.addPost2(BaseRequestApi.URL_USERINVITE_BIND, params, new ICallback<String>() {

            @Override
            public void onSuccess(String response) {
                toast("绑定成功");
                finish();
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {


            }
        });
    }
}