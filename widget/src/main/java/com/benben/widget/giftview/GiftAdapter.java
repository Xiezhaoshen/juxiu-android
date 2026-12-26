package com.benben.widget.giftview;

import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.widget.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;


/**
 * Created by Android Studio.
 * User: yj
 * Date: 2024/3/2
 * Time: 15:31
 * 项目名称：Frame Flash
 * 类名称：GiftAdapter
 */
public class GiftAdapter extends CommonQuickAdapter<GiftBean> {
    int landNum;
    CustomViewListener customViewListener;

    public void setCustomViewListener(CustomViewListener customViewListener) {
        this.customViewListener = customViewListener;
    }

    public GiftAdapter( int landNum) {
        super(R.layout.adapter_gift);
        this.landNum = landNum;
    }


    @Override
    protected void convert(@NonNull BaseViewHolder holder, GiftBean giftBean) {
        RecyclerView view = holder.getView(R.id.crv);
        GiftItemAdapter itemAdapter = new GiftItemAdapter(customViewListener!=null?
                customViewListener.layoutView():R.layout.default_gift_item);
        view.setLayoutManager(new GridLayoutManager(getContext(),landNum));

        view.setAdapter(itemAdapter);
        itemAdapter.setCustomViewListener(customViewListener);
        itemAdapter.addNewData(giftBean.getDatas());
        itemAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if(customViewListener!=null) customViewListener.onClickItem(itemAdapter.getData().get(position),itemAdapter.getData().get(position).getItemPosition());
            }
        });
    }
}
