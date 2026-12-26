package com.benben.room.pop;

import android.content.Context;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.benben.bean.RoomSeatBean;
import com.benben.room.R;
import com.benben.room.adapter.SelectPkUserAdapter;
import com.benben.room.databinding.PopSelectPkUserBinding;
import com.lxj.xpopup.core.BottomPopupView;

import java.util.ArrayList;
import java.util.List;

/**
 * 邀请pk用户弹窗
 */
public class SelectPkUserPop extends BottomPopupView {

    private PopSelectPkUserBinding mBinding;
    private final List<RoomSeatBean> members;
    private final OnMemberSelectedListener selectedListener;

    public SelectPkUserPop(@NonNull Context context) {
        this(context, new ArrayList<>(), null);
    }

    public SelectPkUserPop(@NonNull Context context, List<RoomSeatBean> members,
                           OnMemberSelectedListener selectedListener) {
        super(context);
        this.members = members == null ? new ArrayList<>() : new ArrayList<>(members);
        this.selectedListener = selectedListener;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_select_pk_user;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopSelectPkUserBinding.bind(getPopupImplView());
        mBinding.ivClose.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });
        initAdapter();
    }

    private void initAdapter() {
        mBinding.rvContent.setLayoutManager(new LinearLayoutManager(getContext()));
        SelectPkUserAdapter selectPkUserAdapter = new SelectPkUserAdapter();
        mBinding.rvContent.setAdapter(selectPkUserAdapter);
        selectPkUserAdapter.setList(members);
        mBinding.noData.setVisibility(members.isEmpty() ? View.VISIBLE : View.GONE);
        selectPkUserAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (selectedListener != null) {
                selectedListener.onSelected(selectPkUserAdapter.getItem(position));
            }
            dismiss();
        });
    }

    public interface OnMemberSelectedListener {
        void onSelected(RoomSeatBean member);
    }
}
