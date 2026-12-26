package com.benben.room.pop;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.PatEndDetailsBean;
import com.benben.room.R;
import com.benben.room.databinding.PopPatSuccessBinding;
import com.blankj.utilcode.util.ColorUtils;
import com.lxj.xpopup.core.CenterPopupView;

public class PatSuccessPop extends CenterPopupView {
    private final PatEndDetailsBean patEndDetailsBean;

    public PatSuccessPop(@NonNull Context context, PatEndDetailsBean patEndDetailsBean) {
        super(context);
        this.patEndDetailsBean = patEndDetailsBean;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_pat_success;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        PopPatSuccessBinding mBinding = PopPatSuccessBinding.bind(getPopupImplView());
        String userName = patEndDetailsBean.getUserName();
        mBinding.tvNameLeft.setText(userName);
        String userAvatar = patEndDetailsBean.getUserAvatar();
        ImageLoader.loadNetImage(mBinding.ivAvatarLeft.getContext(), userAvatar, R.mipmap.ava_default, mBinding.ivAvatarLeft);
        String patUserName = patEndDetailsBean.getPatUserName();
        mBinding.tvNameRight.setText(patUserName);
        ImageLoader.loadNetImage(mBinding.ivAvatarRight.getContext(), patEndDetailsBean.getPatUserAvatar(), R.mipmap.ava_default, mBinding.ivAvatarRight);
        String relationName = patEndDetailsBean.getRelationName();
        mBinding.tvTips.setText(String.format("恭喜“%s”成功拍下“%s”的%s", userName, patUserName, relationName));
        String s = relationName + "关系";
        SpannableStringBuilder spannableStringBuilder = SpannableStringBuilder.valueOf(s);
        String dayNum = patEndDetailsBean.getDayNum();
        spannableStringBuilder.append(dayNum).setSpan(new ForegroundColorSpan(ColorUtils.getColor(R.color.main_color)), s.length(), dayNum.length() + s.length(), SpannableStringBuilder.SPAN_INCLUSIVE_EXCLUSIVE);
        spannableStringBuilder.append("天");
        mBinding.tvContent.setText(spannableStringBuilder);
        mBinding.tvSub.setOnClickListener(view -> dismiss());
    }
}
