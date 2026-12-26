package com.benben.room.widget.room;

import android.os.Handler;
import android.os.Looper;

import com.benben.room.bean.GhostBloodBean;

import java.util.ArrayList;

public class RoomGameDataManager {
    public static RoomGameDataManager instance;
    private GameNetListener gameNetListener;
    private GameMessageListener gameMessageListener;
    private String gameId = "";
    private String startUserId = "";
    /** 弹窗 listener 未就绪时暂存海洋开奖 IM，setGameMessageListener 后补发 */
    private String pendingSeabedSyncData = "";

    private RoomGameDataManager() {

    }

    public static RoomGameDataManager getInstance() {
        if (instance == null) {
            instance = new RoomGameDataManager();
        }
        return instance;
    }

    /**
     * 开始加载游戏
     */
    public void setGameStart(String userId, String gameId) {
        this.gameId = gameId;
        this.startUserId = userId;
        notifyDataChange(() -> {
            if (gameNetListener != null) {
                gameNetListener.onGameStart(userId, gameId);
            }
        });
    }

    public void loadGame(String userId, String gameId) {
        this.gameId = gameId;
        this.startUserId = userId;
        notifyDataChange(() -> {
            if (gameNetListener != null) {
                gameNetListener.onGameLoad(userId, gameId);
            }
        });
    }

    /**
     * 结束游戏
     */
    public void stopGame() {
        this.gameId = "";
        this.startUserId = "";
        RoomDataManager.getInstance().setGameWheatData(new ArrayList<>(), true);
        notifyDataChange(() -> {
            if (gameNetListener != null) {
                gameNetListener.onGameStop();
            }
        });
    }

    /**
     * 中奖小猫
     *
     * @param winType
     */
    public synchronized void syncCatWatch(String winType) {
        notifyDataChange(() -> {
            if (gameMessageListener != null) {
                gameMessageListener.syncCatWatch(winType);
            }
        });
    }

    /**
     * 中奖数量
     *
     * @param num
     */
    public synchronized void winFishNum(String userId, String num) {
        notifyDataChange(() -> {
            if (gameMessageListener != null) {
                gameMessageListener.winFishNum(userId, num);
            }
        });
    }

    public synchronized void syncGuiziNum(GhostBloodBean ghostBloodBean) {
        notifyDataChange(() -> {
            if (gameMessageListener != null) {
                gameMessageListener.syncGhostNum(ghostBloodBean);
            }
        });
    }
    public synchronized void syncSeabedRewards(String winType) {
        if (winType == null || winType.isEmpty()) {
            return;
        }
        notifyDataChange(() -> {
            if (gameMessageListener != null) {
                gameMessageListener.syncSeabedRewards(winType);
            } else {
                pendingSeabedSyncData = winType;
            }
        });
    }
    public String getGameId() {
        return gameId;
    }

    public void setGameId(String gameId) {
        this.gameId = gameId;
    }

    public String getStartUserId() {
        return startUserId;
    }

    public void setStartUserId(String startUserId) {
        this.startUserId = startUserId;
    }

    private void notifyDataChange(Runnable action) {
        // 确保在主线程执行
        if (Looper.myLooper() == Looper.getMainLooper()) {
            action.run();
        } else {
            new Handler(Looper.getMainLooper()).post(action);
        }
    }

    public void setGameNetListener(GameNetListener listener) {
        this.gameNetListener = listener;
    }

    public void setGameMessageListener(GameMessageListener listener) {
        this.gameMessageListener = listener;
        if (listener != null && pendingSeabedSyncData != null && !pendingSeabedSyncData.isEmpty()) {
            String cached = pendingSeabedSyncData;
            pendingSeabedSyncData = "";
            notifyDataChange(() -> listener.syncSeabedRewards(cached));
        }
    }

    public synchronized void clearPendingSeabedSync() {
        pendingSeabedSyncData = "";
    }

    public interface GameNetListener {
        default void onGameStart(String userId, String gameId) {
        }

        default void onGameStop() {
        }

        default void onGameLoad(String userId, String gameId) {
        }
    }

    public interface GameMessageListener {
        /**
         * 哪只小猫中奖
         *
         * @param winType
         */
        default void syncCatWatch(String winType) {

        }

        /**
         * @param num
         */
        default void winFishNum(String userId, String num) {

        }

        /**
         * 同步鬼子血量
         */
        default void syncGhostNum(GhostBloodBean ghostBloodBean) {

        }
        /***
         * 海洋游戏结果
         */
        default void syncSeabedRewards(String data) {

        }
    }
}
