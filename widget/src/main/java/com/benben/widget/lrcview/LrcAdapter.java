package com.benben.widget.lrcview;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.bean.LrcLine;
import com.benben.widget.R;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.SizeUtils;

import java.util.ArrayList;
import java.util.List;

public class LrcAdapter extends ListAdapter<LrcLine, LrcAdapter.ViewHolder> {
    private int highlightPosition = -1;
    private static final DiffUtil.ItemCallback<LrcLine> DIFF_CALLBACK = new DiffUtil.ItemCallback<LrcLine>() {
        @Override
        public boolean areItemsTheSame(@NonNull LrcLine oldItem, @NonNull LrcLine newItem) {
            return oldItem.getTime() == newItem.getTime();
        }

        @Override
        public boolean areContentsTheSame(@NonNull LrcLine oldItem, @NonNull LrcLine newItem) {
            return oldItem.getContent().equals(newItem.getContent());
        }
    };

    public LrcAdapter() {
        super(DIFF_CALLBACK);
    }

    @NonNull
    @Override
    public LrcAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View inflate =  LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_lrc, parent, false);
        LogUtils.e("创建");
        return new LrcAdapter.ViewHolder(inflate);
    }

    @Override
    public void onBindViewHolder(@NonNull LrcAdapter.ViewHolder holder, int position) {
        LrcLine item = getItem(position);
        LogUtils.e("歌词内容", item.getContent());
        holder.textView.setText(item.getContent());
        holder.textView.setTextColor(
                (position == highlightPosition) ? Color.RED : Color.GRAY
        );
    }

    public void setHighlightPosition(int position) {
        this.highlightPosition = position;
    }

    public void setLines(List<LrcLine> lines) {
        submitList(new ArrayList<>(lines), () -> {
            LogUtils.e("SUBMIT_DEBUG", "提交完成，当前数据量：" + getItemCount());
        });
    }
    @Override
    public int getItemCount() {
        int count = super.getItemCount();
        LogUtils.d("ADAPTER_LIFE", "ItemCount: " + count);
        return count;
    }

    @Override
    public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        LogUtils.d("ADAPTER_LIFE", "已附加到RecyclerView");
    }
  public  static class ViewHolder extends RecyclerView.ViewHolder {
        TextView textView;

        ViewHolder(View inflate) {
            super(inflate);
            this.textView = inflate.findViewById(R.id.tv_content);
            textView.setTextSize(16);
            textView.setPadding(0, SizeUtils.dp2px(16), 0, SizeUtils.dp2px(16));
        }
    }

}
