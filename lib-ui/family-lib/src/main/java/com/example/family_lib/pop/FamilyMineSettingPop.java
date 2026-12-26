package com.example.family_lib.pop;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;

import androidx.databinding.DataBindingUtil;

import com.example.family_lib.R;
import com.example.family_lib.databinding.PopFamilyMineSettingBinding;

/**
 * 创建日期   2025/1/2 15:51
 *
 * @author bcai
 * @类说明
 */
public class FamilyMineSettingPop extends PopupWindow implements View.OnClickListener {

    private Activity mContext;
    PopFamilyMineSettingBinding mBinding;

    public FamilyMineSettingPop(Activity context) {
        this.mContext = context;
        initView();
        initClick();
    }

    public void initView() {
        View view = LayoutInflater.from(mContext).inflate(R.layout.pop_family_mine_setting, null);
        mBinding = DataBindingUtil.bind(view);
        // 导入布局
        this.setContentView(view);
        //防止事件穿透，但是会点击外部消失
        setFocusable(true);
        // 设置宽高自适应
        this.setWidth(WindowManager.LayoutParams.MATCH_PARENT);
        this.setHeight(WindowManager.LayoutParams.WRAP_CONTENT);
        //默认不可点击外部
        this.setOutsideTouchable(false);
        final ColorDrawable dw = new ColorDrawable(0x0000000);
        setBackgroundDrawable(dw);
    }

    public void show() {
        if (!isShowing()) {
            setBackground(0.7f);
            showAtLocation(mContext.getWindow().getDecorView(), Gravity.BOTTOM, 0, 0);
        }
    }

    private void initClick() {
        mBinding.tvDelete.setOnClickListener(this);
        mBinding.tvSettings.setOnClickListener(this);
        mBinding.tvManager.setOnClickListener(this);
        mBinding.tvInviteUser.setOnClickListener(this);
        mBinding.ivClose.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.tv_delete) {
            onClickListener.onClick(1);
        } else if (id == R.id.tv_settings) {
            onClickListener.onClick(2);
        } else if (id == R.id.tv_manager) {
            onClickListener.onClick(3);
        } else if (id == R.id.tv_invite_user) {
            onClickListener.onClick(4);
        }  else if (id == R.id.iv_close) {
            dismiss();
        }
    }

    @Override
    public void dismiss() {
        super.dismiss();
        setBackground(1);
    }

    private void setBackground(float alpha) {
        WindowManager.LayoutParams lp1 = mContext.getWindow().getAttributes();
        lp1.alpha = alpha;
        mContext.getWindow().setAttributes(lp1);
    }

    private OnClickListener onClickListener;

    public void setOnClickListener(OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    public interface OnClickListener {
        void onClick(int to);
    }
}
