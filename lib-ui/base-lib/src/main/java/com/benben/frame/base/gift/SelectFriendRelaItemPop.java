package com.benben.frame.base.gift;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.bean.RelationListBean;
import com.benben.frame.base.R;
import com.lxj.xpopup.core.BottomPopupView;

import java.util.List;

public class SelectFriendRelaItemPop extends BottomPopupView {
    private final int position;
    private final OnSelectRelaListener listener;
    private List<RelationListBean> response;

    public SelectFriendRelaItemPop(@NonNull Context context, List<RelationListBean> response, int position, OnSelectRelaListener listener) {
        super(context);
        this.response = response;
        this.position = position;
        this.listener = listener;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_select_friend_rela;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        FriendRelaAdapter friendRelaAdapter = new FriendRelaAdapter();
        RecyclerView recyclerView = findViewById(R.id.rv_friend_list);
        ImageView ivClose = findViewById(R.id.iv_close);
        recyclerView.setAdapter(friendRelaAdapter);
        friendRelaAdapter.setList(response);
        friendRelaAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (listener != null) {
                RelationListBean relationListBean = friendRelaAdapter.setSelectItem(position);
                listener.onSelect(SelectFriendRelaItemPop.this.position, relationListBean);
                dismiss();
            }
        });
        ivClose.setOnClickListener(view -> dismiss());
    }

    public interface OnSelectRelaListener {
        void onSelect(int position, RelationListBean relationListBean);
    }
}
