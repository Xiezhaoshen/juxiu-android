package com.phyl.app.frame.pop;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.blankj.utilcode.util.SizeUtils;
import com.phyl.app.R;
import com.phyl.app.databinding.PopHomeAllChannelBinding;
import com.phyl.app.frame.ui.home.fragment.adapter.HomeAllTabAdapter;
import com.benben.bean.RoomTagBean;
import com.benben.utils.FlowLayoutManager;

import java.util.List;

import razerdp.basepopup.BasePopupWindow;

/**
 * 全部频道弹窗
 */
public class HomeAllChannelPop extends BasePopupWindow {
    private List<RoomTagBean> roomTagBeans;
    private onTagItemClickListener listener;

    public HomeAllChannelPop(Context context, List<RoomTagBean> roomTagBeans, onTagItemClickListener listener) {
        super(context);
        this.roomTagBeans = roomTagBeans;
        this.listener = listener;
        setBackground(Color.TRANSPARENT);
        setPopupGravity(GravityMode.ALIGN_TO_ANCHOR_SIDE, Gravity.TOP);
        setContentView(R.layout.pop_home_all_channel);
    }

    @Override
    public void onViewCreated(@NonNull View contentView) {
        super.onViewCreated(contentView);
        PopHomeAllChannelBinding mBinding = PopHomeAllChannelBinding.bind(contentView);
        mBinding.ivClose.setOnClickListener(v -> dismiss());
        mBinding.recyclerView.setLayoutManager(new FlowLayoutManager());
        mBinding.recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() {
            @Override
            public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
                super.getItemOffsets(outRect, view, parent, state);
                outRect.top= SizeUtils.dp2px(4);
            }
        });
        HomeAllTabAdapter mAdapter = new HomeAllTabAdapter();
        mBinding.recyclerView.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (listener != null) {
                listener.onTagItemClick(mAdapter.getItem(position));
            }
            dismiss();
        });
        mAdapter.setNewInstance(roomTagBeans);
    }

    public interface onTagItemClickListener {
        void onTagItemClick(RoomTagBean roomTagBean);
    }
}
