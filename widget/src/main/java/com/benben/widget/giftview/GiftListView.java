package com.benben.widget.giftview;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;


import com.benben.widget.R;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2024/3/1
 * Time: 18:08
 * 项目名称：Frame Flash
 * 类名称:金刚区，礼物分页左右滑动
 */
public class GiftListView extends LinearLayout {
    private int landNum;
    GiftAdapter adapter;
    List<String> titles;
    ViewPager2 vp;
    private int pageNum;

    public GiftListView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        initView(context, attrs);
    }


    public GiftListView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initView(context, attrs);
    }

    public GiftListView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        initView(context, attrs);
    }

    private void initView(Context context, AttributeSet attrs) {
        TypedArray ta = getContext().obtainStyledAttributes(attrs, R.styleable.GiftListView);
        landNum = ta.getInt(R.styleable.GiftListView_giftLandSpaceNUm, 4);
        pageNum = ta.getInt(R.styleable.GiftListView_giftPageNUm, 50);
        ta.recycle();
        titles = new ArrayList<>();
        View view = LayoutInflater.from(getContext()).inflate(R.layout.view_gift_view, this, true);
        vp = view.findViewById(R.id.vp2);
        adapter = new GiftAdapter(landNum);
        vp.setAdapter(adapter);

    }

    /**
     * 数据设置
     * @param list
     */
    public void setData(List<GiftBaseBean> list) {

        if (list == null)
            return;
        //计算需要多少页
        int size = list.size() / pageNum;
        int sizes = list.size() % pageNum;
        size = sizes > 0 ? (size + 1) : size;
        //保存数据在原数据的位置
        List<GiftBean> list1 = new ArrayList<>();
        for (int n = 0; n < list.size(); n++) {
            list.get(n).setItemPosition(n);
        }
        //将数据分页
        for (int i = 0; i < size; i++) {
            int start = i * pageNum;
            int end = (i + 1) * pageNum;
            if (end > list.size())
                end = list.size();
            list1.add(new GiftBean(list.subList(start, end)));
            titles.add((start + 1) + "-" + end);
        }
        adapter.addNewData(list1);
    }

    /**
     * 自定义布局监听事件
     * @param customViewListener
     */
    public void setCustomViewListener(CustomViewListener customViewListener) {
        adapter.setCustomViewListener(customViewListener);
    }

    public ViewPager2 getViewPager2() {
        return vp;
    }

    /**
     * 剧集的title 例如 1-50
     * @return
     */
    public List<String> getTitles() {
        if (titles == null) {
            return new ArrayList<>();
        }
        return titles;
    }
    /**
     * 滚动到哪一页
     * @param item
     */
    public void setCurrentItem(int item) {
        if(vp==null)
            return;
        vp.setCurrentItem(item);
    }

    /**
     * 滚动到哪一页
     * @param item
     * @param smoothScroll
     */
    public void setCurrentItem(int item, boolean smoothScroll) {
        if(vp==null)
            return;
        vp.setCurrentItem(item, smoothScroll);
    }

    /**
     * 翻页监听
     * @param transformer
     */
    public void setPageTransformer(@Nullable ViewPager2.OnPageChangeCallback transformer) {
        if(vp==null)
            return;
        vp.registerOnPageChangeCallback(transformer);
    }

    /**
     * 刷新数据
     * @param position
     */
    public void notifyItemChanged(int position){
        if (adapter==null||adapter.getData().size()==0)
            return;
        int pos = findPagNum(position);
        RecyclerView rcv = (RecyclerView) adapter.getViewByPosition(pos, R.id.crv);
        if(rcv!=null)rcv.getAdapter().notifyItemChanged(findItemPosition(position));
        else adapter.notifyItemChanged(position);
    }

    private int findItemPosition(int position) {
        int pos = findPagNum(position);
        return  position-(pos*pageNum);
    }

    private int findPagNum(int position) {
        int page = position/pageNum;
        boolean isRemainder = (position%pageNum)>0;
        int pos = isRemainder ? page : (page>0?(page-1):page);
        return pos;
    }

    /**
     * 获取数据
     * @param position
     * @return
     */
    public GiftBaseBean getData(int position){
        int pos = findPagNum(position);
        return adapter.getData().get(pos).getDatas().get(findItemPosition(position));
    }

}
