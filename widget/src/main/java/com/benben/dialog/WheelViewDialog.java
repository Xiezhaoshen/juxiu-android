package com.benben.dialog;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;

import com.benben.bean.WheelBaseBean;
import com.benben.bean.WheelViewConfig;
import com.benben.widget.R;
import com.benben.widget.databinding.DialogWheelViewBinding;
import com.github.gzuliyujiang.wheelview.contract.OnWheelChangedListener;
import com.github.gzuliyujiang.wheelview.contract.WheelFormatter;
import com.github.gzuliyujiang.wheelview.widget.WheelView;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/7/19
 * Time: 17:23
 * 项目名称：base-demo
 * 类名称：WheelViewDialog
 */
public class WheelViewDialog extends BaseBindingDialog<DialogWheelViewBinding>{
    WheelViewConfig config;
    private int position;
    private SelectorListener selectorListener;

    public void setSelectorListener(SelectorListener selectorListener) {
        this.selectorListener = selectorListener;
    }

    public void setConfig(WheelViewConfig config) {
        this.config = config;
    }

    @Override
    public boolean isShowBackground() {
        return true;
    }


    public WheelViewDialog(@NonNull Context context) {
        super(context);
    }

    @Override
    protected void initView() {
        if (config!=null) {
            binding.tvTitle.setText(config.getTitle()  );
            binding.wheel.setData(config.getDatas());
            binding.wheel.setFormatter(new WheelFormatter() {
                @Override
                public String formatItem(@NonNull Object item) {
                    WheelBaseBean bean = (WheelBaseBean) item;
                    return bean.wheelContent();
                }
            });
            if(config.getSelectColor()!=-1)
                binding.wheel.setSelectedTextColor(ContextCompat.getColor(getContext(),config.getSelectColor()));
        }


        binding.wheel.setOnWheelChangedListener(new OnWheelChangedListener() {
            @Override
            public void onWheelScrolled(WheelView view, int offset) {

            }

            @Override
            public void onWheelSelected(WheelView view, int positions) {
                position = positions;
            }

            @Override
            public void onWheelScrollStateChanged(WheelView view, int state) {

            }

            @Override
            public void onWheelLoopFinished(WheelView view) {

            }
        });

        binding.tvCancel.setOnClickListener(v -> dismiss());
        binding.tvSure.setOnClickListener(v -> {
            if(selectorListener!=null&&config!=null){
                selectorListener.selector(config.getDatas().get(position),position);
            }
            dismiss();
        });
    }

    @Override
    protected int getLayoutId() {
        return R.layout.dialog_wheel_view;
    }

    public interface  SelectorListener{

        void selector(WheelBaseBean s, int position);
    }
}
