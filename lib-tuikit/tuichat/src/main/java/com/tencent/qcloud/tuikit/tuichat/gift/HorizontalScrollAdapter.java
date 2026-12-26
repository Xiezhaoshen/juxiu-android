package com.tencent.qcloud.tuikit.tuichat.gift;

import android.app.Activity;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;

import com.benben.adapter.RoomGiftListAdapter;
import com.benben.bean.RoomGiftListBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;

import java.util.ArrayList;
import java.util.List;


public class HorizontalScrollAdapter extends PagerAdapter {

    private Activity                                 context;
    private int                                      mType;//1鲜花 2背包
    private List<List<RoomGiftListBean.RecordsBean>> maps;
    private String                                   mRoomId;

    private List<RoomGiftListAdapter> listAdapter;
    private String[] numbers = new String[]{ "1", "25", "50", "99","520","1314"};

    private String id = "";
    private String number; // 新增的 number 字段

    private int position = 0;




    public HorizontalScrollAdapter(Activity context, List<List<RoomGiftListBean.RecordsBean>> maps, int type, String roomId) {
        this.context = context;
        this.maps = maps;
        this.mType = type;
        this.mRoomId = roomId;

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

    public void setGiftNumber(String number) {
        this.number = number;
        RoomGiftListAdapter itemAdapter = listAdapter.get(position);
        List<RoomGiftListBean.RecordsBean> list =  itemAdapter.getData();
        for (int i = 0;i<list.size();i++){
            if (list.get(i).isSelect()){
                id ="";
                list.get(position).setGoodsNum(""+number);
            }
        }
        itemAdapter.notifyDataSetChanged();
    }


    public void setCurrentPosition(int position) {
        this.position = position;
        Log.e("ywh","pos ----- "+position);
    }

    public interface OnClickListener {
        void onClick();

        void onSelectList(List<RoomGiftListBean.RecordsBean> bean);
    }

    @NonNull
    @Override
    public Object instantiateItem(@NonNull ViewGroup container, int position) {
        RecyclerView recyclerView = new RecyclerView(context);
        GridLayoutManager layoutManager = new GridLayoutManager(context, 4, GridLayoutManager.VERTICAL, false);
        recyclerView.setLayoutManager(layoutManager);
        RoomGiftListAdapter itemAdapter = new RoomGiftListAdapter(context, mType);
        List<RoomGiftListBean.RecordsBean> list = maps.get(position);

        itemAdapter.setList(list);
        recyclerView.setAdapter(itemAdapter);
        listAdapter.add(itemAdapter);

        container.addView(recyclerView);//将recyclerView作为子视图加入 container即为viewpager

        itemAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                for (int i = 0; i < listAdapter.size(); i++) {
                    RoomGiftListAdapter roomGiftListAdapter = listAdapter.get(i);
                    for (int j = 0; j < roomGiftListAdapter.getData().size(); j++) {
                        roomGiftListAdapter.getData().get(j).setSelect(false);
                    }
                    roomGiftListAdapter.setList(roomGiftListAdapter.getData());
                }
                itemAdapter.getData().get(position).setSelect(!itemAdapter.getData().get(position).isSelect());
                itemAdapter.setList(itemAdapter.getData());

                for (int i = 0; i < list.size(); i++) {
                    list.get(i).setSelect(false);
                }

                list.get(position).setSelect(true);
                if (id.equals(list.get(position).getId())){
                    if (list.get(position).getNumber() == numbers.length -1){
                        list.get(position).setNumber(0);
                    }else{
                        list.get(position).setNumber(list.get(position).getNumber()+1);
                    }
                    list.get(position).setGoodsNum(numbers[list.get(position).getNumber()]);
                }else{
                    id = list.get(position).getId();
                    list.get(position).setNumber(0);
                    list.get(position).setGoodsNum("1");
                }

                itemAdapter.setList(list);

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
