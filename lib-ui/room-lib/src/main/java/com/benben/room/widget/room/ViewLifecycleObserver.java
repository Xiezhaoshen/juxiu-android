package com.benben.room.widget.room;

import androidx.annotation.NonNull;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;

public class ViewLifecycleObserver implements DefaultLifecycleObserver {
    private final BaseRoomView baseRoomView;

    public ViewLifecycleObserver(BaseRoomView baseRoomView) {
        this.baseRoomView = baseRoomView;
    }

    @Override
    public void onResume(@NonNull LifecycleOwner owner) {
        DefaultLifecycleObserver.super.onResume(owner);
        if (baseRoomView != null) {
            baseRoomView.onResume();
        }
    }

    @Override
    public void onPause(@NonNull LifecycleOwner owner) {
        DefaultLifecycleObserver.super.onPause(owner);
        if (baseRoomView != null) {
            baseRoomView.onPause();
        }
    }
}
