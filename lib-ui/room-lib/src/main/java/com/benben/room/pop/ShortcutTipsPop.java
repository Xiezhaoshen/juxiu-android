package com.benben.room.pop;

import android.content.Context;

import androidx.annotation.NonNull;

import com.benben.room.R;
import com.benben.room.bean.RoomStockListBean;
import com.lxj.xpopup.core.AttachPopupView;

/**
 * 快捷消息长按弹窗
 */
public class ShortcutTipsPop extends AttachPopupView {
    private final RoomStockListBean data;
    private OnTipsClickListener listener;

    public ShortcutTipsPop(@NonNull Context context, RoomStockListBean data, OnTipsClickListener listener) {
        super(context);
        this.data = data;
        this.listener = listener;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_shortcut_tips;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        findViewById(R.id.tv_edit_shortcut).setOnClickListener(v -> {
            if (listener != null) {
                listener.onTipsClick(0);
            }
            dismiss();
        });
        findViewById(R.id.tv_delete_shortcut).setOnClickListener(v -> {
            if (listener != null) {
                listener.onTipsClick(1);
            }
            dismiss();
        });
    }

    public interface OnTipsClickListener {
        /**
         * @param type 0：编辑，1：删除
         */
        void onTipsClick(int type);
    }
}
