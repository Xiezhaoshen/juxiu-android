package com.benben.frame.user.pop;

import android.content.Context;
import android.view.Gravity;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;

import com.benben.frame.base.pop.BasePopup;
import com.benben.frame.user.R;
import com.benben.frame.user.databinding.PopSingleColumnLayoutBinding;
import com.blankj.utilcode.util.ObjectUtils;
import com.github.gzuliyujiang.wheelview.contract.OnWheelChangedListener;
import com.github.gzuliyujiang.wheelview.contract.TextProvider;
import com.github.gzuliyujiang.wheelview.widget.WheelView;

import java.util.ArrayList;
import java.util.List;

/**
 * 单列选择
 */
public class SingleColumnPop<T extends TextProvider> extends BasePopup {
    private List<Integer> ageList = new ArrayList<>();

    private int startAge = 18;
    private int endAge = 18;

    private List<T> dataList = new ArrayList<>();
    private Context mContext;
    private T province;
    private PopSingleColumnLayoutBinding mBinding;

    public SingleColumnPop(Context context) {
        super(context);

        setPopupGravity(Gravity.BOTTOM);
        setContentView(R.layout.pop_single_column_layout);
    }


    @Override
    public void onViewCreated(@NonNull View contentView) {
        super.onViewCreated(contentView);

        mBinding = DataBindingUtil.bind(getContentView());

        mBinding.wheel.setData(dataList);
        mBinding.tvSubmit.setOnClickListener(v -> {
            if (singleColumnListener != null) {
                singleColumnListener.chooseData(province);
            }
            dismiss();
        });
        mBinding.tvCancel.setOnClickListener(v -> dismiss());

        mBinding.wheel.setOnWheelChangedListener(new OnWheelChangedListener() {
            @Override
            public void onWheelScrolled(WheelView view, int offset) {

            }

            @Override
            public void onWheelSelected(WheelView view, int position) {
                province = dataList.get(position);
            }

            @Override
            public void onWheelScrollStateChanged(WheelView view, int state) {

            }

            @Override
            public void onWheelLoopFinished(WheelView view) {

            }
        });

    }


    public void setDataList(List<T> dataList) {
        this.dataList = dataList;
        if (ObjectUtils.isNotEmpty(dataList)) {
            province = dataList.get(0);
        }
        mBinding.wheel.setData(dataList);
    }


    public interface SingleColumnListener<T extends TextProvider> {
        void chooseData(T content);
    }

    private SingleColumnListener<T> singleColumnListener;

    public void setChooseProvinceListener(SingleColumnListener<T> singleColumnListener) {
        this.singleColumnListener = singleColumnListener;
    }
}
