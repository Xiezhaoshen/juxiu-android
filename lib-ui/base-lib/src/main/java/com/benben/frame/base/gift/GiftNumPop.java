package com.benben.frame.base.gift;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.frame.base.R;
import com.blankj.utilcode.util.ObjectUtils;
import com.lxj.xpopup.core.AttachPopupView;

import java.util.ArrayList;
import java.util.List;

public class GiftNumPop extends AttachPopupView {
    private final OnSelectGiftNumListener listener;
    private final List<GiftSendNumBean> data = new ArrayList<>();

    public GiftNumPop(@NonNull Context context, List<GiftSendNumBean> data, OnSelectGiftNumListener listener) {
        super(context);
        this.listener = listener;
        this.data.clear();
        if (ObjectUtils.isNotEmpty(data)) {
            this.data.addAll(data);
        }
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_gift_num;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        GiftSendNumBean giftSendNumBean = new GiftSendNumBean();
        giftSendNumBean.setNum("自定义");
        giftSendNumBean.setId("-1");
        data.add(giftSendNumBean);
        RoomGiftNumberAdapter mAdapter = new RoomGiftNumberAdapter();
        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (listener != null) {
                listener.onSelectGiftNum(mAdapter.getItem(position));
                dismiss();
            }
        });
        recyclerView.setAdapter(mAdapter);
        mAdapter.setList(data);
    }

    public interface OnSelectGiftNumListener {
        void onSelectGiftNum(GiftSendNumBean bean);
    }
}
