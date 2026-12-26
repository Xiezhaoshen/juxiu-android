package com.benben.room.pop;

import android.content.Context;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.room.R;
import com.benben.room.bean.RoomSongListBean;
import com.benben.room.databinding.PopAddProgramBinding;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.core.BottomPopupView;

/**
 * 添加歌单、节目单
 */
public class AddProgramPop extends BottomPopupView {

    private final int type;//1:节目单,2:歌单
    private RoomSongListBean content;
    private com.benben.room.databinding.PopAddProgramBinding mBinding;
    private OnAddProgramListener listener;
    private boolean isEdit;

    public AddProgramPop(@NonNull Context context, int type, RoomSongListBean content, OnAddProgramListener listener) {
        super(context);
        this.type = type;
        this.listener = listener;
        this.content = content;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_add_program;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopAddProgramBinding.bind(getPopupImplView());
        mBinding.tvTitle.setText("节目名称");
        mBinding.tv.setText(ObjectUtils.isEmpty(content) ? "添加节目" : "编辑节目");
        mBinding.ivClose.setOnClickListener(v -> dismiss());
        mBinding.tvCreate.setOnClickListener(v -> add());
        if (ObjectUtils.isNotEmpty(content)) {
            isEdit = true;
            mBinding.edInputProgram.setText(content.getName());
        }
        mBinding.tvProgramMusic.setOnClickListener(this::setSelect);
        mBinding.tvProgramTalent.setOnClickListener(this::setSelect);
    }

    private void setSelect(View view) {
        mBinding.tvProgramMusic.setSelected(view == mBinding.tvProgramMusic);
        mBinding.tvProgramTalent.setSelected(view == mBinding.tvProgramTalent);
    }

    private void add() {
        String name = mBinding.edInputProgram.getText().toString();
        if (ObjectUtils.isEmpty(name)) {
            ToastUtils.showShort("请输入名称");
            return;
        }
        if (listener != null) {
            listener.onAddProgram(isEdit, name);
            dismiss();
        }
    }

    public interface OnAddProgramListener {
        void onAddProgram(boolean isEdit, String name);
    }
}
