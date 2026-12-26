package com.benben.frame.dynamic.pop;

import android.content.Context;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;

import com.benben.frame.dynamic.R;
import com.benben.frame.dynamic.databinding.PopSelectShowLocationBinding;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.lxj.xpopup.core.BottomPopupView;

import java.util.ArrayList;
import java.util.List;

/**
 * 单列选择
 */
public class SelectShowLocationPop<T> extends BottomPopupView {

    private List<T> dataList = new ArrayList<>();
    private Context mContext;
    private T province;
    private PopSelectShowLocationBinding mBinding;
    private SelectShowLocationAdapter mAdapter;

    public SelectShowLocationPop(Context context) {
        super(context);
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_select_show_location;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        PopSelectShowLocationBinding mBinding = PopSelectShowLocationBinding.bind(getPopupImplView());
        mBinding.tvCancel.setOnClickListener(v -> dismiss());
        List<String> dataList = new ArrayList<>();
        dataList.add("展示位置信息");
        dataList.add("不展示");
        mAdapter = new SelectShowLocationAdapter();
        mBinding.recyclerView.setAdapter(mAdapter);
        mAdapter.setList(dataList);
        mAdapter.setOnItemClickListener((adapter, view, position) -> mAdapter.setSelect(position));
        mBinding.tvSubmit.setOnClickListener(view -> {
            if (singleColumnListener != null) {
                singleColumnListener.onSubmit(mAdapter.getSelect());
                dismiss();
            }
        });
    }

    public interface SingleColumnListener<T> {
        default void chooseData(T content) {

        }

        void onSubmit(String data);
    }

    private SingleColumnListener<T> singleColumnListener;

    public void setChooseProvinceListener(SingleColumnListener<T> singleColumnListener) {
        this.singleColumnListener = singleColumnListener;
    }

    private class SelectShowLocationAdapter extends BaseQuickAdapter<String, BaseViewHolder> {
        private int mSelectPosition = -1;

        public SelectShowLocationAdapter() {
            super(R.layout.item_video_type_select);
        }

        @Override
        protected void convert(@NonNull BaseViewHolder baseViewHolder, String item) {
            TextView tvType = baseViewHolder.getView(R.id.tv_type);
            tvType.setText(item);
            int layoutPosition = baseViewHolder.getLayoutPosition();
            if (layoutPosition == mSelectPosition) {
                baseViewHolder.itemView.setSelected(true);
                baseViewHolder.itemView.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.shape_main_25radius));
            } else {
                baseViewHolder.itemView.setSelected(false);
                baseViewHolder.itemView.setBackground(null);
            }
        }

        public void setSelect(int position) {
            this.mSelectPosition = position;
            notifyDataSetChanged();
        }

        public String getSelect() {
            if (mSelectPosition == -1) {
                return "";
            }
            return mAdapter.getData().get(mSelectPosition);
        }
    }

    public interface OnSelectListener {
        void onSelect(String select);
    }
}
