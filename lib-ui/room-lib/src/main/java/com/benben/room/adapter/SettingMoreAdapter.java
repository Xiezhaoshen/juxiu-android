package com.benben.room.adapter;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.bean.RoomSeatBean;
import com.benben.room.R;
import com.benben.room.bean.SettingItemBean;
import com.benben.room.widget.room.RoomDataManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import java.util.ArrayList;
import java.util.List;

/**
 * 更多设置
 */
public class SettingMoreAdapter extends BaseQuickAdapter<SettingItemBean, BaseViewHolder> {
    public SettingMoreAdapter(int isManager, int type) {
        super(R.layout.item_common_tools);
        setList(getItemData(isManager, type));
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, SettingItemBean settingItemBean) {
        viewHolder.setImageResource(R.id.iv_image, settingItemBean.getIcon());
        viewHolder.setText(R.id.tv_title, settingItemBean.getTitle());
        viewHolder.itemView.setSelected(settingItemBean.isSelected());

        if (settingItemBean.isShowTips()) {
            TextView tvDisable = viewHolder.getView(R.id.tv_disable);
            tvDisable.setVisibility(settingItemBean.isSelected() ? View.GONE : View.VISIBLE);
        }
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, SettingItemBean item, @NonNull List<?> payloads) {
        super.convert(holder, item, payloads);
        if (!payloads.isEmpty()) {
            holder.itemView.setSelected(item.isSelected());
            if (item.isShowTips()) {
                TextView tvDisable = holder.getView(R.id.tv_disable);
                tvDisable.setVisibility(item.isSelected() ? View.GONE : View.VISIBLE);
            }
        }
    }

    private List<SettingItemBean> getItemData(int isManager, int type) {
        List<SettingItemBean> settingItemBeans = new ArrayList<>();
        boolean showTurntable = RoomDataManager.getInstance().isShowTurntable();
        int roomType = RoomDataManager.getInstance().getRoomDetails().getRoomType();
        //主播个人房
        if (type == 0) {
            if (isManager == 0) {
                settingItemBeans.add(new SettingItemBean("房间管理", R.mipmap.img_room_manage, 1, false));
                settingItemBeans.add(new SettingItemBean("心愿单", R.mipmap.img_room_wish, 2, false));
                settingItemBeans.add(new SettingItemBean("发红包", R.mipmap.img_room_red_pecket, 3, false));
                if (showTurntable) {
                    settingItemBeans.add(new SettingItemBean("转盘", R.mipmap.img_room_turn, 4, false));
                }
                settingItemBeans.add(new SettingItemBean("管理员", R.mipmap.img_room_admin, 5, false));
                settingItemBeans.add(new SettingItemBean("礼物特效", R.drawable.selection_gift_effect, 16, RoomDataManager.getInstance().isOpenGiftEffect(), true));
                settingItemBeans.add(new SettingItemBean("房间弹幕", R.drawable.selector_room_danmu, 6, RoomDataManager.getInstance().isShowDanMu(), true));
                settingItemBeans.add(new SettingItemBean("一键清屏", R.mipmap.img_room_clear, 11, false));
                settingItemBeans.add(new SettingItemBean("相机翻转", R.mipmap.img_room_swtich_carme, 20, false));
                settingItemBeans.add(new SettingItemBean("摄像头", R.mipmap.img_room_carme, 23, false));
                settingItemBeans.add(new SettingItemBean("分享房间", R.mipmap.img_share_room, 12, false));
            } else if (isManager == 1) {
                //管理员
                settingItemBeans.add(new SettingItemBean("房间管理", R.mipmap.img_room_manage, 1, false));
                settingItemBeans.add(new SettingItemBean("发红包", R.mipmap.img_room_red_pecket, 3, false));
                if (showTurntable) {
                    settingItemBeans.add(new SettingItemBean("转盘", R.mipmap.img_room_turn, 4, false));
                }
                settingItemBeans.add(new SettingItemBean("礼物特效", R.drawable.selection_gift_effect, 16, RoomDataManager.getInstance().isOpenGiftEffect(), true));
                settingItemBeans.add(new SettingItemBean("房间弹幕", R.drawable.selector_room_danmu, 6, RoomDataManager.getInstance().isShowDanMu(), true));
                settingItemBeans.add(new SettingItemBean("一键清屏", R.mipmap.img_room_clear, 11, false));
                settingItemBeans.add(new SettingItemBean("分享房间", R.mipmap.img_share_room, 12, false));
            } else {
                //普通用户
                settingItemBeans.add(new SettingItemBean("发红包", R.mipmap.img_room_red_pecket, 3, false));
                if (showTurntable) {
                    settingItemBeans.add(new SettingItemBean("转盘", R.mipmap.img_room_turn, 4, false));
                }
                settingItemBeans.add(new SettingItemBean("礼物特效", R.drawable.selection_gift_effect, 16, RoomDataManager.getInstance().isOpenGiftEffect(), true));
                settingItemBeans.add(new SettingItemBean("房间弹幕", R.drawable.selector_room_danmu, 6, RoomDataManager.getInstance().isShowDanMu(), true));
                settingItemBeans.add(new SettingItemBean("分享房间", R.mipmap.img_share_room, 12, false));
                settingItemBeans.add(new SettingItemBean("举报", R.mipmap.img_room_report, 13, false));
            }
        } else {
            if (isManager == 0) {
                settingItemBeans.add(new SettingItemBean("房间管理", R.mipmap.img_room_manage, 1, false));
                settingItemBeans.add(new SettingItemBean("心愿单", R.mipmap.img_room_wish, 2, false));
                settingItemBeans.add(new SettingItemBean("发红包", R.mipmap.img_room_red_pecket, 3, false));
                settingItemBeans.add(new SettingItemBean("管理员", R.mipmap.img_room_admin, 5, false));
//                if (roomType < 90 || roomType == 100) {
//                    settingItemBeans.add(new SettingItemBean(roomType == 100 ? "转原房间" : "转拍卖房", R.mipmap.ic_room_change_sale, 14, false));
//                }
                if (roomType == 7) {
                    settingItemBeans.add(new SettingItemBean("转结婚房", R.mipmap.ic_switch_marry, 18, false));
                } else if (roomType == 99) {
                    settingItemBeans.add(new SettingItemBean("转相亲厅", R.mipmap.ic_switch_marry, 18, false));
                }
                settingItemBeans.add(new SettingItemBean("礼物特效", R.drawable.selection_gift_effect, 16, RoomDataManager.getInstance().isOpenGiftEffect(), true));
                settingItemBeans.add(new SettingItemBean("礼物记录", R.mipmap.ic_room_setting_gift_records, 21, false));
                settingItemBeans.add(new SettingItemBean("房间弹幕", R.drawable.selector_room_danmu, 6, RoomDataManager.getInstance().isShowDanMu(), true));
                if (roomType == 8) {
                    settingItemBeans.add(new SettingItemBean("牵手关系", R.mipmap.ic_telagin_relation, 19, false));
                }
                settingItemBeans.add(new SettingItemBean("节目单", R.mipmap.img_room_program_list, 9, false));

                if (roomType == 4) {
                    //KTV
                    List<RoomSeatBean> roomSeatBeans = RoomDataManager.getInstance().getRoomSeatBeans();
                    if (roomSeatBeans.size() == 2) {
                        settingItemBeans.add(new SettingItemBean("转多人房", R.mipmap.img_room_clear, 24, false));
                    } else {
                        settingItemBeans.add(new SettingItemBean("转双人房", R.mipmap.img_room_clear, 24, false));
                    }
                } else if (roomType == 2) {
                    settingItemBeans.add(new SettingItemBean("1对1 PK", R.mipmap.img_room_start_pk, 7, false));
                } else if (roomType == 3) {
                    settingItemBeans.add(new SettingItemBean("发起PK", R.mipmap.img_room_start_pk, 7, false));
                }
                settingItemBeans.add(new SettingItemBean("一键清屏", R.mipmap.img_room_clear, 11, false));
                settingItemBeans.add(new SettingItemBean("一键静音", R.drawable.selector_room_mute, 22, RoomDataManager.getInstance().isOpenMute(), false));
                settingItemBeans.add(new SettingItemBean("分享房间", R.mipmap.img_share_room, 12, false));
            } else if (isManager == 1) {
                settingItemBeans.add(new SettingItemBean("房间管理", R.mipmap.img_room_manage, 1, false));
                settingItemBeans.add(new SettingItemBean("发红包", R.mipmap.img_room_red_pecket, 3, false));
                if (showTurntable) {
                    settingItemBeans.add(new SettingItemBean("转盘", R.mipmap.img_room_turn, 4, false));
                }
                if (roomType == 8) {
                    settingItemBeans.add(new SettingItemBean("牵手关系", R.mipmap.ic_telagin_relation, 19, false));
                }
                settingItemBeans.add(new SettingItemBean("礼物记录", R.mipmap.ic_room_setting_gift_records, 21, false));
                settingItemBeans.add(new SettingItemBean("房间弹幕", R.drawable.selector_room_danmu, 6, RoomDataManager.getInstance().isShowDanMu(), true));
                settingItemBeans.add(new SettingItemBean("礼物特效", R.drawable.selection_gift_effect, 16, RoomDataManager.getInstance().isOpenGiftEffect(), true));
                settingItemBeans.add(new SettingItemBean("一键清屏", R.mipmap.img_room_clear, 11, false));
                settingItemBeans.add(new SettingItemBean("一键静音", R.drawable.selector_room_mute, 22, RoomDataManager.getInstance().isOpenMute(), false));
                settingItemBeans.add(new SettingItemBean("分享房间", R.mipmap.img_share_room, 12, false));
            } else {
                settingItemBeans.add(new SettingItemBean("发红包", R.mipmap.img_room_red_pecket, 3, false));
                if (showTurntable) {
                    settingItemBeans.add(new SettingItemBean("转盘", R.mipmap.img_room_turn, 4, false));
                }
                settingItemBeans.add(new SettingItemBean("礼物记录", R.mipmap.ic_room_setting_gift_records, 21, false));
                settingItemBeans.add(new SettingItemBean("礼物特效", R.drawable.selection_gift_effect, 16, RoomDataManager.getInstance().isOpenGiftEffect(), true));
                settingItemBeans.add(new SettingItemBean("房间弹幕", R.drawable.selector_room_danmu, 6, RoomDataManager.getInstance().isShowDanMu(), true));
                settingItemBeans.add(new SettingItemBean("一键静音", R.drawable.selector_room_mute, 22, RoomDataManager.getInstance().isOpenMute(), false));
                settingItemBeans.add(new SettingItemBean("举报", R.mipmap.img_room_report, 13, false));
                settingItemBeans.add(new SettingItemBean("分享房间", R.mipmap.img_share_room, 12, false));

            }
        }
        settingItemBeans.removeIf(item -> item.getId() == 9);
        return settingItemBeans;
    }

    public void setItemStatus(int id, boolean status) {
        for (SettingItemBean datum : getData()) {
            int id1 = datum.getId();
            if (id1 == id) {
                datum.setSelected(status);
                notifyItemChanged(getData().indexOf(datum), "updateStatus");
                break;
            }
        }
    }
}
