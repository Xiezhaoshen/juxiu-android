package com.benben.room.pop;

import static com.benben.basecommon.BenBenTools.showToast;

import android.content.Context;
import android.text.TextUtils;

import androidx.databinding.DataBindingUtil;

import com.benben.room.R;
import com.benben.room.databinding.PopSingleColumnBinding;
import com.blankj.utilcode.util.ObjectUtils;
import com.github.gzuliyujiang.wheelview.contract.OnWheelChangedListener;
import com.github.gzuliyujiang.wheelview.widget.WheelView;
import com.lxj.xpopup.core.BottomPopupView;

import java.util.ArrayList;
import java.util.List;

/**
 * 单列选择
 */
public class SingleColumnPop extends BottomPopupView {
    private String title = "";
    private List<Integer> ageList = new ArrayList<>();

    private int startAge = 18;
    private int endAge = 18;

    private List<String> dataList = new ArrayList<>();
    private Context mContext;
    private String province;
    private PopSingleColumnBinding mBinding;

    public SingleColumnPop(Context context) {
        super(context);
    }

    public SingleColumnPop(Context context, String title, List<String> data) {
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
        mBinding = DataBindingUtil.bind(getPopupImplView());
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
            if (TextUtils.isEmpty(province)) {
                showToast("请选择");
                return;
            }
            singleColumnListener.chooseData(province);
            dismiss();
        });

    }

    public void setDataList(List<String> dataList) {
        this.dataList = dataList;
        province = dataList.get(0);
        mBinding.wheel.setData(dataList);
    }


    public interface SingleColumnListener {
        void chooseData(String content);
    }

    private SingleColumnListener singleColumnListener;

    public void setChooseProvinceListener(SingleColumnListener singleColumnListener) {
        this.singleColumnListener = singleColumnListener;
    }
}
