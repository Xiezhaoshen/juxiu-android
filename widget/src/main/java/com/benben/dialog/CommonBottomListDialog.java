package com.benben.dialog;

import android.content.Context;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;


import com.benben.widget.R;
import com.benben.widget.databinding.DialogBottomListBinding;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2022/1/6
 * Time: 8:20
 * 项目名称：LoveStreet
 * 类名称：CommonBottomListDialog
 */
public class CommonBottomListDialog extends BaseCommonBottomDialog<DialogBottomListBinding> {
   BottomListAdapter adapter;
   List<BottomListBean> list;
    int cancelColor;
    String cancelText;
    OnClickListener onClickListener;
    String title;
    int titleColor;

    public void setTitle(String title) {
        this.title = title == null ? "" : title;
    }

    public void setTitleColor(int titleColor) {
        this.titleColor = titleColor;
    }

    @Override
    public boolean isShowBackground() {
        return true;
    }

    public void setOnClickListener(OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    public void setCancelColor(int cancelColor) {
        this.cancelColor = cancelColor;
    }

    public void setCancelText(String cancelText) {
        this.cancelText = cancelText == null ? "" : cancelText;
    }

    public CommonBottomListDialog(Context context, List<BottomListBean> list) {
        super(context);
        this.list = list;
    }


    @Override
    protected void initView() {
        if(list==null){
            list = new ArrayList<>();
        }
        binding.rcv.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new BottomListAdapter();
        binding.rcv.setAdapter(adapter);
        adapter.addNewData(list);
        binding.tvCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });
        adapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                dismiss();
                if(onClickListener!=null){
                    onClickListener.onItemClick(position);
                }
            }
        });
    }

    @Override
    protected int getLayoutId() {
        return R.layout.dialog_bottom_list;
    }

    public interface  OnClickListener{
        void onItemClick(int position);
    }
}
