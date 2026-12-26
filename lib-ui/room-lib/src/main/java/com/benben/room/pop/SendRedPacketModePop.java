package com.benben.room.pop;

import android.content.Context;
import android.view.Gravity;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;

import com.benben.frame.base.pop.BasePopup;
import com.benben.room.R;
import com.benben.room.databinding.PopSendRedPacketModeBinding;
import com.blankj.utilcode.util.ResourceUtils;

/**
 * 参与方式
 */
public class SendRedPacketModePop extends BasePopup {

    private PopSendRedPacketModeBinding mBinding;

    private int type ;  // //	红包类型 0-拼手气红包 1-专属红包

    public SendRedPacketModePop(Context context, int type) {
        super(context);
        this.type = type;

        setPopupGravity(Gravity.BOTTOM);
        setContentView(R.layout.pop_send_red_packet_mode);
    }

    @Override
    public void onViewCreated(@NonNull View contentView) {
        super.onViewCreated(contentView);

        mBinding = DataBindingUtil.bind(getContentView());

        setType(type);

        mBinding.tvPassword.setOnClickListener(v -> {
            type = 1;
            setType(type);
            if (SendRedPacketModeListener != null) {
                SendRedPacketModeListener.setSendRedPacketMode(type);
            }
            dismiss();
        });

        mBinding.tvNoLimit.setOnClickListener(v -> {
            type = 0;
            setType(type);
            if (SendRedPacketModeListener != null) {
                SendRedPacketModeListener.setSendRedPacketMode(type);
            }
            dismiss();
        });
    }

    private void setType(int type) {
        if (type == 0) {
            mBinding.tvPassword.setTextColor(getContext().getResources().getColor(R.color.white));
            mBinding.tvPassword.setBackground(ResourceUtils.getDrawable(R.drawable.shape_white_12radius));
            mBinding.tvNoLimit.setTextColor(getContext().getResources().getColor(R.color.main_color));
            mBinding.tvNoLimit.setBackground(ResourceUtils.getDrawable(R.drawable.shape_12_main_8radius));
        } else {
            mBinding.tvPassword.setTextColor(getContext().getResources().getColor(R.color.main_color));
            mBinding.tvPassword.setBackground(ResourceUtils.getDrawable(R.drawable.shape_12_main_8radius));
            mBinding.tvNoLimit.setTextColor(getContext().getResources().getColor(R.color.white));
            mBinding.tvNoLimit.setBackground(ResourceUtils.getDrawable(R.drawable.shape_white_12radius));
        }
    }

    SendRedPacketModeListener SendRedPacketModeListener;

    public void setSendRedPacketModeListener(SendRedPacketModeListener SendRedPacketModeListener) {
        this.SendRedPacketModeListener = SendRedPacketModeListener;
    }

    public interface SendRedPacketModeListener {
        void setSendRedPacketMode(int type);
    }
}
