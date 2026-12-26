package com.benben.room.pop;

import android.content.Context;

import androidx.annotation.NonNull;

import com.benben.frame.base.app.BaseRequestApi;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.bean.HotCardBean;
import com.benben.room.databinding.PopHotCardBinding;
import com.benben.room.widget.room.RoomDataManager;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.core.CenterPopupView;

/**
 * 使用热度卡
 */
public class RoomHotCardPop extends CenterPopupView {

    private final HotCardBean item;
    private com.benben.room.databinding.PopHotCardBinding mBinding;
    private int num = 0;
    private OnCardListener listener;

    public RoomHotCardPop(@NonNull Context context, HotCardBean item, OnCardListener listener) {
        super(context);
        this.item = item;
        this.listener = listener;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_hot_card;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopHotCardBinding.bind(getPopupImplView());
        if (ObjectUtils.isNotEmpty(item)) {
            String heat = item.getHeat();
            String cardNum = item.getCardNum();
            mBinding.tvTips.setText(String.format("每使用一张增加%s热度值", heat));
            mBinding.tvCardNum.setText(String.format("当前热度卡张数：%s张", cardNum));
        }
        mBinding.tvSub.setOnClickListener(v -> {
            if (num > 0) {
                num--;
            }
            mBinding.tvCardNumUse.setText(String.valueOf(num));
        });
        mBinding.tvAdd.setOnClickListener(v -> {
            if (ObjectUtils.isNotEmpty(item) && ObjectUtils.isNotEmpty(item.getCardNum())) {
                if (num < Integer.parseInt(item.getCardNum())) {
                    num++;
                }
                mBinding.tvCardNumUse.setText(String.valueOf(num));
            }
        });
        mBinding.sure.setOnClickListener(v -> {
            if (num == 0) {
                ToastUtils.showShort("请选择使用数量");
                return;
            }
            userHotCard();
        });
        mBinding.cancel.setOnClickListener(v -> dismiss());
    }

    private void userHotCard() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("cardId", item.getId())
                .addParam("cardNum", num)
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .setUrl(BaseRequestApi.URL_HEAT_CARD)
                .build()
                .postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("使用成功");
                        if (listener != null) {
                            listener.onCard();
                        }
                        dismiss();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    public interface OnCardListener {
        void onCard();
    }
}
