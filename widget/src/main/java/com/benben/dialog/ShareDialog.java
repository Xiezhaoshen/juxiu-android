package com.benben.dialog;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.adapter.ShareAdapter;
import com.benben.widget.R;
import com.benben.widget.databinding.DialogShareBinding;
import com.chad.library.adapter.base.listener.OnItemClickListener;

import java.util.List;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2022/10/6
 * Time: 15:28
 * 项目名称：loverv
 * 类名称：ShareDialog
 */
public class ShareDialog extends BaseBindingDialog<DialogShareBinding>{
    RecyclerView.LayoutManager layoutManager;
    ShareAdapter adapter;
    List<ShareBean> list ;
    OnItemClickListener listener;
    int type;
    String id;
    @Override
    public boolean isShowBackground() {
        return true;
    }

    public ShareDialog(@NonNull Context context, List<ShareBean> list) {
        super(context);
        this.list = list;
    }

    public void setListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        this.layoutManager = layoutManager;
    }

    @Override
    protected void initView() {
        if(layoutManager==null)
            binding.rcv.setLayoutManager(new GridLayoutManager(getContext(),list.size()));
        else  binding.rcv.setLayoutManager(layoutManager);
        adapter = new ShareAdapter();
        if(listener!=null)adapter.setOnItemClickListener(listener);
        binding.rcv.setAdapter(adapter);
       if(list!=null) adapter.addNewData(list);
        binding.llClose.setOnClickListener(v -> dismiss());

    }

    @Override
    protected int getLayoutId() {
        return R.layout.dialog_share;
    }
}
