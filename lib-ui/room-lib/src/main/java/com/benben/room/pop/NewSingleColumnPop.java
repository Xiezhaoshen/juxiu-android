package com.benben.room.pop;

import android.content.Context;

import com.benben.room.R;
import com.benben.room.databinding.PopSingleColumnBinding;
import com.blankj.utilcode.util.ObjectUtils;
import com.github.gzuliyujiang.wheelview.contract.OnWheelChangedListener;
import com.github.gzuliyujiang.wheelview.contract.TextProvider;
import com.github.gzuliyujiang.wheelview.widget.WheelView;
import com.lxj.xpopup.core.BottomPopupView;

import java.util.ArrayList;
import java.util.List;

/**
 * 单列选择
 */
public class NewSingleColumnPop<T extends TextProvider> extends BottomPopupView {
    private String title = "";

    private List<T> dataList = new ArrayList<>();
    private Context mContext;
    private T province;
    private PopSingleColumnBinding mBinding;

    public NewSingleColumnPop(Context context) {
        super(context);
    }

    public NewSingleColumnPop(Context context, String title, List<T> data) {
        super(context);
        this.title = title;
        this.dataList = data;
        if (ObjectUtils.isNotEmpty(dataList)) {
            province = dataList.get(0);
        }
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_single_column;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopSingleColumnBinding.bind(getPopupImplView());
        mBinding.tvTitle.setText(title);
        mBinding.wheel.setData(dataList);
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


        mBinding.tvCancel.setOnClickListener(v -> {
            dismiss();
        });

        mBinding.tvConfirm.setOnClickListener(v -> {

            singleColumnListener.chooseData(province);
            dismiss();
        });

    }

    public void setDataList(List<T> dataList) {
        this.dataList = dataList;
        province = dataList.get(0);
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
