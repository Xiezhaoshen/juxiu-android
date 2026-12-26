package com.phyl.app.frame.ui.mine.activity;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.mvp.BaseMVPActivity;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.user.activity.InviteCenterActivity;
import com.benben.frame.user.activity.MineRoomRecordsActivity;
import com.phyl.app.R;
import com.phyl.app.databinding.ActivityAnchorCenterBinding;

/**
 * 主播中心。
 * <p>
 * 汇总主播相关的三个入口：我的房间、开播记录、我的推广。
 * 只有已认证成为主播（user_extend.union_id 非空，即已加入公会）的用户才能进入本页，
 * 校验在入口处（MineFragment）完成，未认证用户点击「主播中心」时直接提示、
 * 不会打开本页。
 */
public class AnchorCenterActivity extends BaseMVPActivity<ActivityAnchorCenterBinding> {

    public static void start(Context context) {
        if (context == null) {
            return;
        }
        context.startActivity(new Intent(context, AnchorCenterActivity.class));
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_anchor_center;
    }

    @Override
    protected void onInitView() {
        fillUserInfo();

        mBinding.llMyRoom.setOnClickListener(v ->
                startActivity(new Intent(this, MineRoomActivity.class)));
        mBinding.llRoomRecords.setOnClickListener(v ->
                startActivity(new Intent(this, MineRoomRecordsActivity.class)));
        mBinding.llPromote.setOnClickListener(v ->
                InviteCenterActivity.Companion.start(this));
    }

    private void fillUserInfo() {
        if (AccountManger.getInstance().getUserInfo() == null) {
            return;
        }
        String name = AccountManger.getInstance().getUserInfo().getNickname();
        String avatar = AccountManger.getInstance().getUserInfo().getAvatar();
        mBinding.tvName.setText(TextUtils.isEmpty(name) ? "主播" : name);
        if (!TextUtils.isEmpty(avatar)) {
            ImageLoader.loadNetImage(this, avatar, R.mipmap.ava_default, mBinding.ivAvatar);
        }
    }

    @Override
    protected void onEvent() {

    }
}
