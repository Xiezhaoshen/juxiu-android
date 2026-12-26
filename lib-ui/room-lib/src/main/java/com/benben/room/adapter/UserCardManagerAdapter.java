package com.benben.room.adapter;

import androidx.annotation.NonNull;

import com.benben.bean.RoomSeatBean;
import com.benben.bean.UserDetailsBean;
import com.benben.room.R;
import com.benben.room.bean.SettingItemBean;
import com.benben.room.widget.room.RoomDataManager;
import com.blankj.utilcode.util.ObjectUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import java.util.ArrayList;
import java.util.List;

/**
 * 更多设置
 */
public class UserCardManagerAdapter extends BaseQuickAdapter<SettingItemBean, BaseViewHolder> {
    private final RoomSeatBean roomSeatBean;

    public UserCardManagerAdapter(int isManager, RoomSeatBean roomSeatBean, UserDetailsBean userDetailsBean) {
        super(R.layout.item_user_card_tools);
        this.roomSeatBean = roomSeatBean;
        setList(getItemData(isManager, userDetailsBean));
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, SettingItemBean settingItemBean) {
        viewHolder.setImageResource(R.id.iv_image, settingItemBean.getIcon());
        viewHolder.setText(R.id.tv_title, settingItemBean.getTitle());
        viewHolder.itemView.setSelected(settingItemBean.isSelected());
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, SettingItemBean item, @NonNull List<?> payloads) {
        super.convert(holder, item, payloads);
        holder.itemView.setSelected(item.isSelected());
        holder.setText(R.id.tv_title, item.getTitle());
    }

    /**
     * 用户身份：主播，管理员
     * 是否在麦位上
     *
     * @param isManager
     * @param userDetailsBean
     * @return
     */
    private List<SettingItemBean> getItemData(int isManager, UserDetailsBean userDetailsBean) {
        List<SettingItemBean> settingItemBeans = new ArrayList<>();
        int roomType = RoomDataManager.getInstance().getRoomDetails().getRoomType();
        //主播
        if (isManager == 0) {
            //当前在麦上用户
            if (ObjectUtils.isNotEmpty(roomSeatBean)) {
                int isOpen = roomSeatBean.getIsOpen();
                int isBanned = userDetailsBean.getIsBanned();
                settingItemBeans.add(new SettingItemBean(isOpen == 1 ? "禁麦" : "取消禁麦", R.drawable.selector_user_card_mic, 1, isOpen == 1, isOpen));
                settingItemBeans.add(new SettingItemBean(isBanned == 1 ? "取消禁言" : "禁言", R.drawable.selector_user_card_silence, 2, isBanned == 1, isBanned));
                settingItemBeans.add(new SettingItemBean("清除礼物值", R.mipmap.ic_user_card_clear_gift, 3, false));
                settingItemBeans.add(new SettingItemBean(userDetailsBean.getUserIdentity() == 1 ? "取消管理员" : "设为管理员", R.drawable.selector_user_card_admin, 4,
                        userDetailsBean.getUserIdentity() == 1, userDetailsBean.getUserIdentity()));
                settingItemBeans.add(new SettingItemBean("抱TA下麦", R.drawable.selector_user_card_wheat, 5, true, 1));
                settingItemBeans.add(new SettingItemBean("踢出房间", R.mipmap.ic_user_card_out_room, 6, false));
            } else {
                settingItemBeans.add(new SettingItemBean(userDetailsBean.getIsBanned() == 1 ? "取消禁言" : "禁言", R.drawable.selector_user_card_silence, 2, userDetailsBean.getIsBanned() == 1, userDetailsBean.getIsBanned()));
                settingItemBeans.add(new SettingItemBean("清除礼物值", R.mipmap.ic_user_card_clear_gift, 3, false));
                settingItemBeans.add(new SettingItemBean(userDetailsBean.getUserIdentity() == 1 ? "取消管理员" : "设为管理员", R.drawable.selector_user_card_admin, 4, userDetailsBean.getUserIdentity() == 1));
                if (roomType != 2) {
                    settingItemBeans.add(new SettingItemBean("抱TA上麦", R.drawable.selector_user_card_wheat, 5, false));
                }
                settingItemBeans.add(new SettingItemBean("踢出房间", R.mipmap.ic_user_card_out_room, 6, false));
            }
        } else if (isManager == 1) {
            //管理员
            //当前在麦上用户
            if (ObjectUtils.isNotEmpty(roomSeatBean)) {
                if (roomType == 4) {
                    settingItemBeans.add(new SettingItemBean("清除礼物值", R.mipmap.ic_user_card_clear_gift, 3, false));
                    settingItemBeans.add(new SettingItemBean("踢出房间", R.mipmap.ic_user_card_out_room, 6, false));
                } else {
                    int isOpen = roomSeatBean.getIsOpen();
                    settingItemBeans.add(new SettingItemBean(isOpen == 1 ? "禁麦" : "取消禁麦", R.drawable.selector_user_card_mic, 1, isOpen == 1, isOpen));
                    settingItemBeans.add(new SettingItemBean(userDetailsBean.getIsBanned() == 1 ? "取消禁言" : "禁言", R.drawable.selector_user_card_silence, 2, userDetailsBean.getIsBanned() == 1, userDetailsBean.getIsBanned()));
                    settingItemBeans.add(new SettingItemBean("清除礼物值", R.mipmap.ic_user_card_clear_gift, 3, false));
                    settingItemBeans.add(new SettingItemBean("抱TA下麦", R.drawable.selector_user_card_wheat, 5, true, 1));
                    settingItemBeans.add(new SettingItemBean("踢出房间", R.mipmap.ic_user_card_out_room, 6, false));
                }
            } else {
                settingItemBeans.add(new SettingItemBean(userDetailsBean.getIsBanned() == 1 ? "取消禁言" : "禁言", R.drawable.selector_user_card_silence, 2, userDetailsBean.getIsBanned() == 1, userDetailsBean.getIsBanned()));
                settingItemBeans.add(new SettingItemBean("清除礼物值", R.mipmap.ic_user_card_clear_gift, 3, false));
                if (roomType != 2) {
                    settingItemBeans.add(new SettingItemBean("抱TA上麦", R.drawable.selector_user_card_wheat, 5, false));
                }
                settingItemBeans.add(new SettingItemBean("踢出房间", R.mipmap.ic_user_card_out_room, 6, false));
            }
        }
        return settingItemBeans;
    }
}
