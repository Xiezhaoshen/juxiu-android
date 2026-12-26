package com.benben.room.adapter;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.room.R;
import com.benben.room.bean.RoomGiftRecordsBean;
import com.blankj.utilcode.util.ColorUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

public class RoomGiftRecodsAdapter extends BaseQuickAdapter<RoomGiftRecordsBean, BaseViewHolder> {
    public RoomGiftRecodsAdapter() {
        super(R.layout.item_room_gift_recods);
        addChildClickViewIds(R.id.iv_avatar);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, RoomGiftRecordsBean recordsBean) {
        RoundedImageView ivAvatar = baseViewHolder.getView(R.id.iv_avatar);
        ImageView ivGift = baseViewHolder.getView(R.id.iv_gift);
        TextView tvUserName = baseViewHolder.getView(R.id.tv_user_name);
        TextView tvSendGift = baseViewHolder.getView(R.id.tv_send_gift);
        TextView tvTime = baseViewHolder.getView(R.id.tv_time);
        TextView tvGiftName = baseViewHolder.getView(R.id.tv_gift_name);
        TextView tvGiftValue = baseViewHolder.getView(R.id.tv_gift_value);
        ImageLoader.loadNetImage(getContext(), recordsBean.getSendUserAvatar(), R.mipmap.banner_default, ivAvatar);
        SpannableStringBuilder spannableStringBuilder = SpannableStringBuilder.valueOf("送给 ");
        spannableStringBuilder.setSpan(new ForegroundColorSpan(ColorUtils.getColor(R.color.future_text_secondary)), 0, spannableStringBuilder.length(), SpannableStringBuilder.SPAN_EXCLUSIVE_EXCLUSIVE);
        spannableStringBuilder.append(recordsBean.getUserName());
        tvSendGift.setText(spannableStringBuilder);
        tvGiftName.setText(String.format("%s x%s", recordsBean.getGiftName(), recordsBean.getGiftNum()));
        tvTime.setText(recordsBean.getShowTime());
        tvUserName.setText(recordsBean.getSendUserName());
        ImageLoader.loadNetImage(getContext(), recordsBean.getGiftImage(), R.mipmap.banner_default, ivGift);
        tvGiftValue.setText(String.format("%s星币", recordsBean.getOriginalIntegralNum()));
    }
}
