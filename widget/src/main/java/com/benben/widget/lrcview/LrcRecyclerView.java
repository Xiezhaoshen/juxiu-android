package com.benben.widget.lrcview;

import android.content.Context;
import android.util.AttributeSet;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.bean.LrcLine;

import java.util.ArrayList;
import java.util.List;

/**
 * lrc歌词列表
 */
public class LrcRecyclerView extends RecyclerView {
    private LrcAdapter adapter;
    private List<LrcLine> lines = new ArrayList<>();
    private int currentPosition = 0;

    public LrcRecyclerView(Context context) {
        super(context);
        init();
    }

    public LrcRecyclerView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public LrcRecyclerView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        LinearLayoutManager layoutManager = new LinearLayoutManager(getContext()) {
            @Override
            public int getExtraLayoutSpace(RecyclerView.State state) {
                return (int) (getResources().getDisplayMetrics().heightPixels * 1.5);
            }
        };
        setLayoutManager(layoutManager); // 关键修正！原代码创建了新的manager
        setItemViewCacheSize(20); // 增加缓存
        adapter = new LrcAdapter();
        setAdapter(adapter);
        setHasFixedSize(true);
    }

    public void updateProgress(long positionMs) {
        int newPos = findCurrentLine(positionMs);
        if (newPos != currentPosition) {
            currentPosition = newPos;
            smoothScrollToPosition(newPos);
            adapter.setHighlightPosition(newPos);
            adapter.notifyDataSetChanged();
        }
    }

    public void setLrcLines(List<LrcLine> lines) {
        this.lines = lines;
        adapter.setLines(lines);

    }

    private int findCurrentLine(long positionMs) {
        int low = 0, high = lines.size() - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (lines.get(mid).getTime() > positionMs) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return Math.max(high, 0);
    }
}
