package com.benben.room.pop;

import android.content.Context;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.room.R;
import com.benben.room.bean.RedPacketListBean;
import com.benben.room.databinding.PopGetRedPacketResultBinding;
import com.lxj.xpopup.core.CenterPopupView;

/**
 * 抢红包结果弹窗
 */
public class GetRedPacketResultPop extends CenterPopupView {

    private final Context mContext;
    private final RedPacketListBean item;
    private PopGetRedPacketResultBinding mBinding;
    private int number;
    private OnGetRedPacketResultListener onGetRedPacketResultListener;

    public GetRedPacketResultPop(@NonNull Context context, RedPacketListBean item, int number) {
        super(context);
        this.mContext = context;
        this.item = item;
        this.number = number;

    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_get_red_packet_result;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopGetRedPacketResultBinding.bind(getPopupImplView());
        initData();
        initClick();
    }

    private void initClick() {
        mBinding.llGetList.setOnClickListener(v -> {
            if (item != null && onGetRedPacketResultListener != null) {
                onGetRedPacketResultListener.onGetRedPacketResult(item);
            }
        });
        mBinding.tvSubmit.setOnClickListener(v -> dismiss());
    }

    private void initData() {
        if (number > 0) {
            mBinding.ivFace.setImageResource(R.mipmap.icon_get_face_success);
            mBinding.tvMoney.setVisibility(View.VISIBLE);
            mBinding.tvMoney.setText("恭喜您，抢到" + number + "星币");
        } else {
            mBinding.tvMoney.setText("很遗憾，没有抢到");
            mBinding.ivFace.setImageResource(R.mipmap.icon_get_face_fail);
            mBinding.tvMoney.setVisibility(View.GONE);
        }
    }


    public void setOnGetRedPacketResultListener(OnGetRedPacketResultListener onGetRedPacketResultListener) {
        this.onGetRedPacketResultListener = onGetRedPacketResultListener;
    }

    public interface OnGetRedPacketResultListener {
        void onGetRedPacketResult(RedPacketListBean item);
    }

}
