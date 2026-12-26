package com.phyl.app.frame.ui.mine;

import android.graphics.Bitmap;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.dialog.ShareDialog2;
import com.phyl.app.R;
import com.benben.frame.base.bean.UserInfo;
import com.benben.frame.base.manager.AccountManger;
import com.phyl.app.databinding.ActivityInvitationBinding;
import com.phyl.app.frame.presenter.InvitationPresenter;
import com.benben.mvp.BaseMVPActivity;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ImageUtils;
import com.blankj.utilcode.util.ToastUtils;

/**
 * 作者：tryedhp
 * 邮箱：try2017yx@163.com
 * 时间：2023/1/5 14:37:50
 * 描述：邀请好友
 */
public class InvitationActivity extends BaseMVPActivity< ActivityInvitationBinding> implements InvitationPresenter.InvitationView {


    @Override
    protected int onLayoutId() {
        return R.layout.activity_invitation;
    }

    @Override
    protected void onInitView() {

        String userName = AccountManger.getInstance().getUserName();
        mBinding.tvUserName.setText(userName);
        UserInfo userInfo = AccountManger.getInstance().getUserInfo();
        if (userInfo != null) {
            ImageLoader.loadNetImage(this, userInfo.getAvatar(), mBinding.ivUserAvatar);
        }
        mBinding.tvShare.setOnClickListener(view -> {

        });
        mBinding.tvSave.setOnClickListener(view -> {
            ImageUtils.save2Album(ImageUtils.view2Bitmap(mBinding.clCode), Bitmap.CompressFormat.JPEG);
            ToastUtils.showShort(getResources().getString(R.string.save_success));
        });

    }

    /**
     * 显示分享游戏弹框
     *
     * @param
     */
    private void showShareGameDialog(String url) {
        AppDialogUtils.share(this, new ShareDialog2.ShareListener() {
            @Override
            public void wx() {
//                UMShareUtils.getInstance().shareUMWebToWx(InvitationActivity.this, url, "", "", "",
//                        R.mipmap-xhdpi.ic_logo, new UMShareUtils.OnShareInfoListener() {
//                            @Override
//                            public void onInfo(String msg) {
//                                    ToastUtils.showShort(msg);
//                            }
//                        });
            }

            @Override
            public void wxCircle() {
//                UMShareUtils.getInstance().shareUMWebToWxCircle(InvitationActivity.this, url, "", "", "",
//                        R.mipmap-xhdpi.ic_logo, new UMShareUtils.OnShareInfoListener() {
//                            @Override
//                            public void onInfo(String msg) {
//                                ToastUtils.showShort(msg);
//                            }
//                        });
            }
        });
    }


    @Override
    protected void onEvent() {

    }


    @Override
    public void setData(String response) {
        ImageLoader.loadNetImage(this, response, mBinding.ivImage);
    }

    @Override
    public void shareURl(String response) {
        showShareGameDialog(response);
    }
}
