package com.benben.frame.base.gift;

import androidx.annotation.Nullable;

import com.blankj.utilcode.util.ObjectUtils;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class SelectionManager {
    private static SelectionManager instance;
    private GiftCategory.GiftItem selectedItem; // 当前选中项
    private String count = "";
    private final List<WeakReference<OnSelectionChangedListener>> listeners = new ArrayList<>();
    private List<String> counts = new ArrayList<>();
    private OnSelectNumListener listener;

    public static synchronized SelectionManager getInstance() {
        if (instance == null) {
            instance = new SelectionManager();
        }
        return instance;
    }

    public void setSelectedItem(GiftCategory.GiftItem item) {
        // 设置新选中项
        if (item != null) {
            item.setSelect(true);
            item.setCount(count);
            if (listener != null) {
                listener.selectNum();
            }
            if (selectedItem != null && !selectedItem.getId().equals(item.getId())) {
                selectedItem.setSelect(false);
            }
        }
        notifyGlobalChange(selectedItem, item);
        // 通知UI更新
        selectedItem = item;
    }

    public GiftCategory.GiftItem getSelectedItem() {
        return selectedItem;
    }


    private void notifyGlobalChange(GiftCategory.GiftItem oldSelectItem, GiftCategory.GiftItem newSelectItem) {
        for (Iterator<WeakReference<OnSelectionChangedListener>> it = listeners.iterator(); it.hasNext(); ) {
            WeakReference<OnSelectionChangedListener> ref = it.next();
            OnSelectionChangedListener listener = ref.get();
            if (listener != null) {
                listener.onGlobalSelectionChanged(oldSelectItem, newSelectItem);
            } else {
                it.remove();
            }
        }
    }

    public String getCount() {
        return count;
    }

    public void setCount(String count) {
        this.count = count;
        if (selectedItem != null) {
            selectedItem.setCount(count);
            notifyGlobalChange(null, selectedItem);
        }
    }

    public void setItemCount(String count) {
        this.count = count;
    }

    public String getCount(String oldCount) {
        if (ObjectUtils.isNotEmpty(counts)) {
            int i = counts.indexOf(oldCount);
            if (i == -1) {
                return oldCount;
            } else {
                if (i >= counts.size() - 1) {
                    return counts.get(0);
                } else {
                    return counts.get(i + 1);
                }
            }
        }
        return oldCount;
    }

    public void setCounts(List<String> counts) {
        Collections.reverse(counts);
        this.counts = counts;
    }

    public interface OnSelectionChangedListener {
        void onGlobalSelectionChanged(@Nullable GiftCategory.GiftItem newSelectedItem, GiftCategory.GiftItem newSelectItem);
    }

    public void registerListener(OnSelectionChangedListener listener) {
        listeners.add(new WeakReference<>(listener));
    }

    public void unregisterListener(OnSelectionChangedListener listener) {
        for (Iterator<WeakReference<OnSelectionChangedListener>> it = listeners.iterator(); it.hasNext(); ) {
            WeakReference<OnSelectionChangedListener> ref = it.next();
            OnSelectionChangedListener l = ref.get();
            if (l == null || l == listener) {
                it.remove();
            }
        }
    }

    public void onDestroy() {
        listeners.clear();
        instance = null;
    }

    public void setListener(OnSelectNumListener listener) {
        this.listener = listener;
    }

    public interface OnSelectNumListener {
        void selectNum();
    }
}
