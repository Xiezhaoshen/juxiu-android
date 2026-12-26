package com.benben.frame.user.pop;

import android.content.Context;
import android.view.Gravity;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;

import com.benben.frame.base.pop.BasePopup;
import com.benben.frame.user.R;
import com.benben.frame.user.databinding.PopUserSexBinding;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.github.gzuliyujiang.wheelview.contract.OnWheelChangedListener;
import com.github.gzuliyujiang.wheelview.widget.WheelView;

import java.util.Arrays;

public class ChooseSexPop extends BasePopup {

    private final boolean isFirst;
    private final String sexMoney;
    private PopUserSexBinding mBinding;
    private Context mContext;
    private String content = "";
    private final String[] sex = {"男", "女"};

    public ChooseSexPop(Context context, String content, boolean isFirst, String sexMoney) {
        super(context);
        this.content = content;
        this.isFirst = isFirst;
        this.sexMoney = sexMoney;
        setPopupGravity(Gravity.BOTTOM);
        setContentView(R.layout.pop_user_sex);
    }


    @Override
    public void onViewCreated(@NonNull View contentView) {
        super.onViewCreated(contentView);

        mBinding = DataBindingUtil.bind(getContentView());

        mBinding.province.setData(Arrays.asList(sex));
        mBinding.province.setDefaultValue(content);
        if (!isFirst) {
            if (ObjectUtils.isNotEmpty(sexMoney) && !"0".equals(sexMoney)) {
                mBinding.tvTips.setText("￥20.00修改一次哦");
                mBinding.tvConfirm.setText("确认支付");
                mBinding.tvTips.setTextColor(ColorUtils.getColor(R.color.color_F45047));
            } else {
                mBinding.tvConfirm.setText("确定");
                mBinding.tvTips.setTextColor(ColorUtils.getColor(R.color.main_color));
            }
        } else {
            mBinding.tvTips.setText("仅可免费修改一次哦");
            mBinding.tvConfirm.setText("确定");
            mBinding.tvTips.setTextColor(ColorUtils.getColor(R.color.main_color));
        }
        mBinding.province.setOnWheelChangedListener(new OnWheelChangedListener() {
            @Override
            public void onWheelScrolled(WheelView view, int offset) {

            }

            @Override
            public void onWheelSelected(WheelView view, int position) {
                content = sex[position];
            }

            @Override
            public void onWheelScrollStateChanged(WheelView view, int state) {

            }

            @Override
            public void onWheelLoopFinished(WheelView view) {

            }
        });
        mBinding.tvCancel.setOnClickListener(v -> {
            dismiss();
        });

        mBinding.tvConfirm.setOnClickListener(v -> {
            if (isFirst) {
                chooseProvinceListener.selectContent(content);
            } else {
                if (ObjectUtils.isNotEmpty(sexMoney) && !"0".equals(sexMoney)) {
                    chooseProvinceListener.pay(sexMoney, content);
                } else {
                    chooseProvinceListener.selectContent(content);
                }
            }

            dismiss();
        });


    }

    public interface ChooseProvinceListener {
        void selectContent(String sex);

        void pay(String money, String sex);
    }

    private ChooseProvinceListener chooseProvinceListener;

    public void setChooseProvinceListener(ChooseProvinceListener chooseProvinceListener) {
        this.chooseProvinceListener = chooseProvinceListener;
    }
}
