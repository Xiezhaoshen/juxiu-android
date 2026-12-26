package com.benben.room.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.benben.frame.base.bean.HeartBeatBean;
import com.benben.picture.selectgvimage.picture.ImageLoaderUtils;
import com.benben.room.R;
import com.blankj.utilcode.util.ObjectUtils;
import com.zhouwei.mzbanner.holder.MZViewHolder;

public class HeartBeatViewHolder implements MZViewHolder<HeartBeatBean> {

    private ImageView imageView;
    private ImageView ivPlaySound;
    private TextView tvName;
    private TextView tvSign;
    private OnPlaySoundListener onPlaySoundListener;

    @Override
    public View createView(Context context) {
        // 返回页面布局
        View view = LayoutInflater.from(context).inflate(R.layout.item_heart_beat, null);
        imageView = view.findViewById(R.id.iv_image);
        tvName = view.findViewById(R.id.tv_name);
        tvSign = view.findViewById(R.id.tv_sign);
        ivPlaySound = view.findViewById(R.id.iv_play_sound);
        return view;
    }

    @Override
    public void onBind(Context context, int position, HeartBeatBean data) {
        ImageLoaderUtils.display(context, imageView, data.getAvatar());
        tvName.setText(data.getNickname());
        String signature = data.getSignature();
        tvSign.setText(signature);
        if (ObjectUtils.isNotEmpty(data.getVoiceUrl())) {
            ivPlaySound.setVisibility(View.VISIBLE);
            ivPlaySound.setOnClickListener(v -> {
                if (onPlaySoundListener != null) {
                    onPlaySoundListener.onPlaySound(data);
                }
            });
        } else {
            ivPlaySound.setVisibility(View.GONE);
        }

    }

    public void setOnPlaySoundListener(OnPlaySoundListener onPlaySoundListener) {
        this.onPlaySoundListener = onPlaySoundListener;
    }

    public interface OnPlaySoundListener {
        void onPlaySound(HeartBeatBean heartBeatBean);
    }
}
