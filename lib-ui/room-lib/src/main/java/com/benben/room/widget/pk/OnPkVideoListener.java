package com.benben.room.widget.pk;

import com.benben.room.bean.PkInfoBean;
import com.benben.room.bean.VideoPkRoomBean;

import java.util.List;

public interface OnPkVideoListener {
    void onMicClick(PkInfoBean.DirectPkUserListDTO roomPkSeatBean);

    default void showEndPkPop(VideoPkRoomBean videoPkRoomBean) {
    }
    default void toOtherRoom(PkInfoBean.DirectPkUserListDTO videoPkRoomBean) {
    }
    default void onPkUserCardClick(PkInfoBean.DirectPkUserListDTO pkUserBean) {
    }
    default void onRefreshUserList(List<PkInfoBean.DirectPkUserListDTO> list){

    }
}
