package com.benben.room.pop;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;

import androidx.annotation.NonNull;

import com.benben.room.R;
import com.benben.room.bean.RoomStockListBean;
import com.benben.widget.databinding.PopAddShortcutBinding;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.core.CenterPopupView;

/**
 * 添加常用语
 */
public class AddShortcutPop extends CenterPopupView {

    private final RoomStockListBean data;
    private com.benben.widget.databinding.PopAddShortcutBinding mBinding;
    private OnSureClickListener listener;

    public AddShortcutPop(@NonNull Context context, RoomStockListBean data, OnSureClickListener listener) {
        super(context);
        this.data = data;
        this.listener = listener;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_add_shortcut;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopAddShortcutBinding.bind(getPopupImplView());
        mBinding.cancel.setOnClickListener(v -> dismiss());
        mBinding.sure.setOnClickListener(v -> {
            if (ObjectUtils.isEmpty(mBinding.edContent.getText())) {
                ToastUtils.showShort("请输入内容");
                return;
            }
            String content = mBinding.edContent.getText().toString();
            if (listener != null) {
                listener.onSureClick(content);
                dismiss();
            }
        });
        mBinding.edContent.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                if (ObjectUtils.isEmpty(s)) {
                    mBinding.tvCount.setText("0/30");
                    return;
                }
                if (s.length() > 30) {
                    ToastUtils.showShort("最多可输入30个字符");
                    mBinding.edContent.setText(s.subSequence(0, 30));
                    mBinding.edContent.setSelection(30);
                } else {
                    mBinding.tvCount.setText(String.format("%s/30", s.length()));
                }
            }
        });
        initData();
    }

    private void initData() {
        if (ObjectUtils.isNotEmpty(data)) {
            mBinding.tvTitle.setText("编辑常用语");
            mBinding.edContent.setText(data.getWord());
            mBinding.edContent.setSelection(data.getWord().length());
        } else {
            mBinding.tvTitle.setText("添加常用语");
        }
    }

    public interface OnSureClickListener {
        void onSureClick(String content);
    }
}
