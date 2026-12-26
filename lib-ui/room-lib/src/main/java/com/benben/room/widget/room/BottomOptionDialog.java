package com.benben.room.widget.room;

import android.content.Context;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.room.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.lxj.xpopup.core.BottomPopupView;

/**
 * 底部弹出的按钮弹窗
 */
public class BottomOptionDialog extends BottomPopupView {

    private RecyclerView recyclerView;
    private TextView tvCancel;

    private MyAdapter adapter = new MyAdapter();

    public BottomOptionDialog(@NonNull Context context) {
        super(context);
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.dialog_gome_bottom_option;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        recyclerView = findViewById(R.id.recycler_view);
        tvCancel = findViewById(R.id.tv_cancel);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false));
        recyclerView.setAdapter(adapter);
        tvCancel.setOnClickListener(v -> dismiss());
    }

    /**
     * 添加一个选项
     *
     * @param key
     * @param name
     */
    public void addOption(int key, String name) {
        BottomOptionModel model = new BottomOptionModel();
        model.key = key;
        model.name = name;
        adapter.addData(model);
    }


    /**
     * 设置点击按钮监听
     *
     * @param listener
     */
    public void setOnItemClickListener(OnItemClickListener listener) {
        adapter.setOnItemClickListener((adapter, view, position) -> {
            BottomOptionModel item = BottomOptionDialog.this.adapter.getItem(position);
            listener.onItemClick(item);
        });
    }

    /**
     * 菜单模型
     */
    public static class BottomOptionModel {
        public int key; // 用于标记
        public String name; // 展示的名称
    }

    public interface OnItemClickListener {
        void onItemClick(BottomOptionModel model);
    }

    private static class MyAdapter extends BaseQuickAdapter<BottomOptionModel, BaseViewHolder> {

        public MyAdapter() {
            super(R.layout.item_bottom_option);
        }

        @Override
        protected void convert(@NonNull BaseViewHolder baseViewHolder, BottomOptionModel bottomOptionModel) {
            baseViewHolder.setText(R.id.item_bottom_option_tv_name, bottomOptionModel.name);
        }
    }

}
