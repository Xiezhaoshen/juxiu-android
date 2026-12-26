package com.benben.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.RoomGiftListBean;
import com.benben.widget.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

//游戏列表
public class RoomGiftListAdapter extends BaseQuickAdapter<RoomGiftListBean.RecordsBean, BaseViewHolder> {
    private Context mContext;
    private int mType;//1鲜花 2背包

    public RoomGiftListAdapter(Context context, int type) {
        super(R.layout.item_room_gift);
        this.mContext = context;
        this.mType = type;
    }

    @Override
    protected void convert(BaseViewHolder holder, RoomGiftListBean.RecordsBean bean) {
        ImageLoader.loadNetImage(mContext, bean.getGoodsImage(), R.mipmap.ic_order_gift, holder.findView(R.id.iv_gift));
        holder.setText(R.id.tv_gift, bean.getGoodsName());
        holder.setText(R.id.tv_price, bean.getPrice() + "");

        if (mType == 2) {//背包
            holder.setText(R.id.tv_number, bean.getGoodsNum());
            holder.setGone(R.id.tv_number, false);
        }


        if (bean.isSelect()) {
            if (mType == 1) {
                if (TextUtils.isEmpty(bean.getGoodsNum()) || bean.getGoodsNum().equals("1")) {
                    holder.setGone(R.id.tv_number, true);
                } else {
                    holder.setText(R.id.tv_number, bean.getGoodsNum() + "");
                    holder.setVisible(R.id.tv_number, true);
                }

            }
            holder.setBackgroundResource(R.id.rl_gift, R.drawable.bg_room_gift);
        } else {
            if (mType == 1) {
                holder.setGone(R.id.tv_number, true);
            }
            holder.setBackgroundResource(R.id.rl_gift, R.color.transparent);
        }

        if (bean.getIsUnlocked() == 1) {
            holder.setGone(R.id.ll_level, true);
        } else {
            holder.setVisible(R.id.ll_level, true);
//            holder.setText(R.id.tv_level, bean.getGrade()+"");
        }
        View tvExclusive = holder.getView(R.id.tv_exclusive);
        tvExclusive.setVisibility(bean.getGenreType() == 3 ? View.VISIBLE : View.GONE);
    }
}
