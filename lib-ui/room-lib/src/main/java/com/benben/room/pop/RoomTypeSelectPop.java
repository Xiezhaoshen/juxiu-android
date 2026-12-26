package com.benben.room.pop;

import android.content.Context;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;

import com.benben.bean.RoomTagBean;
import com.benben.room.R;
import com.benben.room.databinding.PopRoomVideoTypeBinding;
import com.blankj.utilcode.util.ObjectUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.lxj.xpopup.core.BottomPopupView;

import java.util.ArrayList;
import java.util.List;

/**
 * 选择房间类型
 */
public class RoomTypeSelectPop extends BottomPopupView {

    private final List<RoomTagBean> response;
    private PopRoomVideoTypeBinding mBinding;
    private RoomTypeSelectAdapter mAdapter;
    private OnSelectListener mListener;

    public RoomTypeSelectPop(@NonNull Context context, List<RoomTagBean> response, OnSelectListener listener) {
        super(context);
        mListener = listener;
        this.response = response;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_room_video_type;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopRoomVideoTypeBinding.bind(getPopupImplView());
        initAdapter();
        mBinding.tvCancel.setOnClickListener(view -> dismiss());
        mBinding.tvSubmit.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View view) {
                RoomTagBean select = mAdapter.getSelect();
                if (ObjectUtils.isEmpty(select)) {
                    return;
                }
                if (mListener != null) {
                    mListener.onSelect(select);
                }
                dismiss();
            }
        });

    }

    private void initAdapter() {
        mAdapter = new RoomTypeSelectAdapter();
        mBinding.recyclerView.setAdapter(mAdapter);
        mAdapter.setList(response);
        mAdapter.setOnItemClickListener((adapter, view, position) -> mAdapter.setSelect(position));
    }

    private class RoomTypeSelectAdapter extends BaseQuickAdapter<RoomTagBean, BaseViewHolder> {

        public RoomTypeSelectAdapter() {
            super(R.layout.item_video_type_select);
        }

        @Override
        protected void convert(@NonNull BaseViewHolder baseViewHolder, RoomTagBean item) {
            TextView tvType = baseViewHolder.getView(R.id.tv_type);
            tvType.setText(item.getTagsTitle());
            if (item.isSelected()) {
                baseViewHolder.itemView.setSelected(true);
                baseViewHolder.itemView.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.shape_main_25radius));
            } else {
                baseViewHolder.itemView.setSelected(false);
                baseViewHolder.itemView.setBackground(null);
            }
        }

        @Override
        protected void convert(@NonNull BaseViewHolder holder, RoomTagBean item, @NonNull List<?> payloads) {
            if (!payloads.isEmpty()) {
                if (payloads.contains("update")) {
                    if (item.isSelected()) {
                        holder.itemView.setSelected(true);
                        holder.itemView.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.shape_main_25radius));
                    } else {
                        holder.itemView.setSelected(false);
                        holder.itemView.setBackground(null);
                    }
                }
            }
        }

        public void setSelect(int position) {
            for (RoomTagBean datum : getData()) {
                if (datum.isSelected()) {
                    datum.setSelected(false);
                    notifyItemChanged(getData().indexOf(datum), "update");
                    break;
                }
            }
            getData().get(position).setSelected(true);
            notifyItemChanged(position, "update");
        }

        /**
         * 获取选中item
         */
        public RoomTagBean getSelect() {
            for (RoomTagBean datum : getData()) {
                if (datum.isSelected()) {
                    return datum;
                }
            }
            return null;
        }
    }

    public interface OnSelectListener {
        void onSelect(RoomTagBean select);
    }
}
