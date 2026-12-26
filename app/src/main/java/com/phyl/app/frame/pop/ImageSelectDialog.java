package com.phyl.app.frame.pop;

import android.content.Context;

import androidx.annotation.NonNull;

import com.phyl.app.R;
import com.benben.frame.user.databinding.DialogSelectImageBinding;
import com.lxj.xpopup.core.BottomPopupView;

public class ImageSelectDialog extends BottomPopupView {
    private final int position;
    private OnSelectTypeClickListener listener;

    public ImageSelectDialog(@NonNull Context context, int position) {
        super(context);
        this.position = position;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.dialog_select_image;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        DialogSelectImageBinding mBinding = DialogSelectImageBinding.bind(getPopupImplView());
        mBinding.tvPreview.setOnClickListener(v -> {
            if (listener != null) {
                listener.onSelectTypeClick(1, position);
            }
            dismiss();
        });
        mBinding.tvDeleter.setOnClickListener(v -> {
            if (listener != null) {
                listener.onSelectTypeClick(2, position);
            }
            dismiss();
        });
        mBinding.tvCancel.setOnClickListener(v -> dismiss());
    }

    public void setOnSelectTypeClick(OnSelectTypeClickListener listener) {
        this.listener = listener;
    }

    public interface OnSelectTypeClickListener {
        void onSelectTypeClick(int type, int position);
    }
}
