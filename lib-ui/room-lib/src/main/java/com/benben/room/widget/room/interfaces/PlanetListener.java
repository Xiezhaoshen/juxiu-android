package com.benben.room.widget.room.interfaces;

public interface PlanetListener {
    /**
     * 下一阶段
     *
     * @param opType
     * @param status
     */
    void onPlanetClicked(String opType, String status);

    /**
     * 关系设置
     */
    void openSetRelation();

    /**
     * 牵手失败
     */
    void handFailed();
}
