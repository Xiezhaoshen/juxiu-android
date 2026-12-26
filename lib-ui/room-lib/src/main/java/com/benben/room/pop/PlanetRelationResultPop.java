package com.benben.room.pop;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.room.R;
import com.benben.room.bean.PlanetSetBean;
import com.benben.room.databinding.PopPlanetRelationResultBinding;
import com.lxj.xpopup.core.CenterPopupView;

public class PlanetRelationResultPop extends CenterPopupView {

    private final PlanetSetBean planetSetBean;
    private com.benben.room.databinding.PopPlanetRelationResultBinding mBinging;

    public PlanetRelationResultPop(@NonNull Context context, PlanetSetBean planetSetBean) {
        super(context);
        this.planetSetBean = planetSetBean;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_planet_relation_result;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinging = PopPlanetRelationResultBinding.bind(getPopupImplView());
        initData();
    }

    @Override
    protected void beforeShow() {
        super.beforeShow();
        mBinging.getRoot().postDelayed(this::dismiss, 4000);
    }

    private void initData() {
        if (planetSetBean != null) {
            String avatar = planetSetBean.getAvatar();
            ImageLoader.loadNetImage(getContext(), avatar, R.mipmap.ava_default, mBinging.ivLeftAvatar);
            String toAvatar = planetSetBean.getToAvatar();
            ImageLoader.loadNetImage(getContext(), toAvatar, R.mipmap.ava_default, mBinging.ivRightAvatar);
            String nickname = planetSetBean.getNickname();
            mBinging.tvLeftName.setText(nickname);
            String toNickname = planetSetBean.getToNickname();
            mBinging.tvRightName.setText(toNickname);
            String goodFateTitle = planetSetBean.getGoodFateTitle();
            String dayCount = planetSetBean.getDayCount();
            SpannableStringBuilder spannableStringBuilder = SpannableStringBuilder.valueOf("已成为")
                    .append(goodFateTitle);
            spannableStringBuilder.append(dayCount);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(ContextCompat.getColor(getContext(), R.color.main_color)), spannableStringBuilder.length() - dayCount.length(), spannableStringBuilder.length(), SpannableStringBuilder.SPAN_INCLUSIVE_EXCLUSIVE);
            spannableStringBuilder.append("天");
            mBinging.tvPlanetTips.setText(spannableStringBuilder);
        }
    }
}
