package com.benben.utils;

import android.os.Handler;
import android.os.Looper;

import com.benben.bean.RoomSeatBean;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * 语聊房数据管理
 * 功能：统一管理房间数据、处理业务逻辑、协调UI更新
 */
public class RoomSeatDataManager {
    private static volatile RoomSeatDataManager instance;

    //麦位数据

    private final List<WeakReference<RoomSeatDataListener>> listeners = new ArrayList<>();

    private RoomSeatDataManager() {

    }

    public static RoomSeatDataManager getInstance() {
        if (instance == null) {
            instance = new RoomSeatDataManager();
        }
        return instance;
    }


    //================ 接口配置 ================//
    public void registerRoomSeatDataListener(RoomSeatDataListener roomSeatDataListener) {
        listeners.add(new WeakReference<>(roomSeatDataListener));
    }

    private void notifyRoomSeatChange(List<RoomSeatBean> data) {
        for (Iterator<WeakReference<RoomSeatDataListener>> it = listeners.iterator(); it.hasNext(); ) {
            WeakReference<RoomSeatDataListener> ref = it.next();
            RoomSeatDataListener listener = ref.get();
            if (listener != null) {
                listener.updateRoomSeatData(data);
            } else {
                it.remove();
            }
        }
    }

    public void unregisterListener(RoomSeatDataListener listener) {
        for (Iterator<WeakReference<RoomSeatDataListener>> it = listeners.iterator(); it.hasNext(); ) {
            WeakReference<RoomSeatDataListener> ref = it.next();
            RoomSeatDataListener l = ref.get();
            if (l == null || l == listener) {
                it.remove();
            }
        }
    }

    private void notifyDataChange(Runnable action) {
        // 确保在主线程执行
        if (Looper.myLooper() == Looper.getMainLooper()) {
            action.run();
        } else {
            new Handler(Looper.getMainLooper()).post(action);
        }
    }

    //-------麦位数据变化监听----------//
    public interface RoomSeatDataListener {
        void updateRoomSeatData(List<RoomSeatBean> data);
    }
}
