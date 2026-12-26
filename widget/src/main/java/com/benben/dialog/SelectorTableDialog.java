package com.benben.dialog;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.benben.bean.BaseSelectorStringBean;
import com.benben.bean.SelectorStringConfig;
import com.benben.dialog.BaseCommonBottomDialog;
import com.benben.widget.R;
import com.benben.widget.databinding.DialogSelectorTabelBinding;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/3/24
 * Time: 11:27
 * 项目名称：base-demo
 * 类名称：SelectorTableDialog
 */
public class SelectorTableDialog extends BaseCommonBottomDialog<DialogSelectorTabelBinding> {
    List<BaseSelectorStringBean> list;
    SelectorListener selectorListener;
    BottomListAdapter2 bottomListAdapter2;
    SelectorStringConfig config;
    private int currentPosition = -1;

    public void setSelectorListener(SelectorListener selectorListener) {
        this.selectorListener = selectorListener;
    }

    public SelectorTableDialog(Context context) {
        super(context);
    }

    public void setConfig(SelectorStringConfig config) {
        this.config = config;
    }

    public void setList(List<BaseSelectorStringBean> list) {
        this.list = list;
    }

    @Override
    protected void initView() {
        bottomListAdapter2 = new BottomListAdapter2();
        if(config==null) config = new SelectorStringConfig();
        bottomListAdapter2.setConfig(config);
        binding.rcv.setAdapter(bottomListAdapter2);
        binding.rcv.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.tvCancel.setOnClickListener(v -> {
            dismiss();
            if(selectorListener!=null)selectorListener.cancel();
        });
        binding.tvSure.setOnClickListener(v -> {
            dismiss();
            List< BaseSelectorStringBean > list = new ArrayList<>();
            for (int i = 0; i < bottomListAdapter2.getData().size() ; i++) {
                    if(bottomListAdapter2.getData().get(i).isSelector()){
                        list.add(bottomListAdapter2.getData().get(i));
                    }
            }
            if(selectorListener!=null)selectorListener.sure(list);
        });

        bottomListAdapter2.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {

                bottomListAdapter2.getData().get(position).setIsSelector(true);
                bottomListAdapter2.notifyItemChanged(position);
                if(config.isSingleSelector){
                    if(currentPosition!=-1){
                        bottomListAdapter2.getData().get(currentPosition).setIsSelector(false);
                        bottomListAdapter2.notifyItemChanged(currentPosition);
                    }
                }
                currentPosition = position;
            }
        });

        if ( !TextUtils.isEmpty(config.titleLeft)) binding.tvCancel.setText(config.titleLeft);
        if (!TextUtils.isEmpty(config.titleRight)) binding.tvSure.setText(config.titleRight);
    }

    @Override
    protected int getLayoutId() {
        return R.layout.dialog_selector_tabel;
    }

    public interface  SelectorListener{

        void cancel();

        void sure(List<BaseSelectorStringBean> list);
    }
}
