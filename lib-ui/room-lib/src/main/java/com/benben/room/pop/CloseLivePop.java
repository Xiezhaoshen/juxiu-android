package com.benben.room.pop;

import android.content.Context;
import android.view.Gravity;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.benben.frame.base.pop.BasePopup;
import com.benben.picture.selectgvimage.picture.ImageLoaderUtils;
import com.benben.room.R;
import com.benben.room.adapter.RankingGiftAdapter;
import com.benben.room.bean.RoomResultDetails;
import com.benben.room.databinding.PopCloseLiveBinding;

/**
 * 结束汇总
 */
public class CloseLivePop extends BasePopup {
    private PopCloseLiveBinding mBinding;

    private Context mContext;
    private RoomResultDetails closeLiveBean;

    public CloseLivePop(Context context, RoomResultDetails response) {
        super(context);
        this.mContext = context;
        this.closeLiveBean = response;
        setPopupGravity(Gravity.CENTER);
        setContentView(R.layout.pop_close_live);
    }

    @Override
    public void onViewCreated(@NonNull View contentView) {
        super.onViewCreated(contentView);

        mBinding = DataBindingUtil.bind(getContentView());

        mBinding.tvTime.setText(closeLiveBean.getFormattedDuration());
        mBinding.tvMoney.setText(closeLiveBean.getGold());
        mBinding.tvNum.setText(closeLiveBean.getOnlineNumber());
        mBinding.tvFans.setText(closeLiveBean.getNewFans());
        mBinding.tvName.setText(closeLiveBean.getNickname());
        ImageLoaderUtils.display(getContext(), mBinding.rivHeader, closeLiveBean.getAvatar());
        mBinding.rvContent.setLayoutManager(new LinearLayoutManager(mContext));
        RankingGiftAdapter adapter = new RankingGiftAdapter();
        mBinding.rvContent.setAdapter(adapter);
        mBinding.tvGoHome.setOnClickListener(v -> {
            rankingGiftListener.onClick();
        });
        adapter.setList(closeLiveBean.getGiftContributionVOList());
    }


    private RankingGiftListener rankingGiftListener;

    public void setRankingGiftListener(RankingGiftListener rankingGiftListener) {
        this.rankingGiftListener = rankingGiftListener;
    }

    public interface RankingGiftListener {
        void onClick();
    }

    @Override
    public boolean onBackPressed() {
        if (rankingGiftListener != null) {
            rankingGiftListener.onClick();
        }
        return true;
    }
}
