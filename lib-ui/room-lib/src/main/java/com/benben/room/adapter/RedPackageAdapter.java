package com.benben.room.adapter;

import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.room.R;
import com.benben.room.bean.RedPacketListBean;
import com.blankj.utilcode.util.ObjectUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/**
 * 红包列表 Adapter：只刷新 UI，禁止 tick（tick 仅 BaseRoomView 拥有，避免弹窗打开双倍加速）
 */
public class RedPackageAdapter extends BaseQuickAdapter<RedPacketListBean, BaseViewHolder> {
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable countdownRunnable = new Runnable() {
        @Override
        public void run() {
            if (ObjectUtils.isNotEmpty(getData())) {
                notifyDataSetChanged();
            }
            handler.postDelayed(this, 1000);
        }
    };

    public RedPackageAdapter() {
        super(R.layout.item_room_red_package);
        startCountdown();
    }

    private void startCountdown() {
        handler.removeCallbacks(countdownRunnable);
        handler.postDelayed(countdownRunnable, 1000);
    }

    /** 弹窗关闭时必须调用，避免 Handler 泄漏 */
    public void release() {
        handler.removeCallbacks(countdownRunnable);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, RedPacketListBean data) {
        // 开抢判断用 isFinished()，勿依赖 format 字符串（未结束时可能是 00分00秒）
        if (data.isFinished()) {
            baseViewHolder.setVisible(R.id.tv_down_time, true);
            baseViewHolder.setText(R.id.tv_down_time, "抢红包");
        } else {
            baseViewHolder.setVisible(R.id.tv_down_time, true);
            baseViewHolder.setText(R.id.tv_down_time, data.getFormattedRemainingTime() + "后可抢");
        }
        TextView tvNickName = baseViewHolder.getView(R.id.tv_nick_name);
        tvNickName.setText(data.getNickname() + "的红包");
    }

}
