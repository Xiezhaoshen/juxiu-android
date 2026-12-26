package com.benben.frame.base.adapter;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;

import com.benben.bean.RoomGiftListBean;
import com.benben.frame.base.bean.SelectGiftSaleBean;
import com.benben.frame.base.bean.SendGiftBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;

import java.util.ArrayList;
import java.util.List;


public class HorizontalScrollAdapter extends PagerAdapter {

    private Activity context;
    private int mType;
    private List<List<SelectGiftSaleBean>> maps;

    private List<SendGiftAdapter> listAdapter;
    private String mRoomId;

    public HorizontalScrollAdapter(Activity context, List<List<SelectGiftSaleBean>> maps) {
        this.context = context;
        this.maps = maps;
        listAdapter=new ArrayList<>();
    }

    // 决定了有多少页
    @Override
    public int getCount() {
        return maps.size();
    }

    @Override
    public boolean isViewFromObject(@NonNull View view, @NonNull Object o) {
        return view == o;
    }

    private OnClickListener onClickListener;

    public void setOnClickListener(OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    public interface OnClickListener {
        void onClick();

        void onSelectList(List<SelectGiftSaleBean> bean);
    }

    @NonNull
    @Override
    public Object instantiateItem(@NonNull ViewGroup container, int positionview) {

        RecyclerView recyclerView = new RecyclerView(context);
        GridLayoutManager layoutManager = new GridLayoutManager(context, 4, GridLayoutManager.VERTICAL, false);
        recyclerView.setLayoutManager(layoutManager);

        SendGiftAdapter itemAdapter = new SendGiftAdapter();
        listAdapter.add(itemAdapter);
        List<SelectGiftSaleBean> list = maps.get(positionview);

        itemAdapter.setList(list);
        recyclerView.setAdapter(itemAdapter);
        container.addView(recyclerView);//将recyclerView作为子视图加入 container即为viewpager

        itemAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {

                for (int i = 0; i < listAdapter.size(); i++) {
                    SendGiftAdapter roomGiftListAdapter = listAdapter.get(i);
                    for (int j = 0; j < roomGiftListAdapter.getData().size(); j++) {
                        roomGiftListAdapter.getData().get(j).setSelect(false);
                    }
                    roomGiftListAdapter.setList(roomGiftListAdapter.getData());
                }

                itemAdapter.getData().get(position).setSelect(!itemAdapter.getData().get(position).isSelect());
                itemAdapter.setList( itemAdapter.getData());

                if (onClickListener != null) {
                    onClickListener.onSelectList(list);
                }

            }
        });
        return recyclerView;
    }

    @Override
    public void destroyItem(@NonNull ViewGroup container, int position, @NonNull Object object) {
        container.removeView((View) object);
    }
}
