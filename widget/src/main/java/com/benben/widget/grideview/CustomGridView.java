package com.benben.widget.grideview;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.widget.R;
import com.chad.library.adapter.base.listener.OnItemClickListener;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2024/3/18
 * Time: 10:54
 * 项目名称：PackMyHome
 * 类名称：CustomGridView
 */
public class CustomGridView extends RecyclerView {
    private int imageWidth;
    private int imageHeight;
    private float itemTextSize;
    private int itemTextColor;
    private int imgMarginBottom;
    private int paddingBottom;
    private int paddingTop;
    private int paddingVertical;
    private int gridNum;
    GridAdapter gridAdapter;
    RecyclerView recyclerView;

    public CustomGridView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        initView(context,attrs);
    }

    public CustomGridView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initView(context,attrs);
    }


    private void initView(Context context, AttributeSet attrs) {
        TypedArray ta = getContext().obtainStyledAttributes(attrs, R.styleable.CustomGridView);
        imageWidth = ta.getDimensionPixelSize(R.styleable.CustomGridView_cgv_img_width, -1);
        imageHeight = ta.getDimensionPixelSize(R.styleable.CustomGridView_cgv_img_height, -1);
        itemTextSize = ta.getDimension(R.styleable.CustomGridView_cgv_textSize, -1);
        itemTextColor= ta.getColor(R.styleable.CustomGridView_cgv_textColor, -1);
        imgMarginBottom= ta.getDimensionPixelSize(R.styleable.CustomGridView_cgv_img_marginBottom, -1);
        paddingBottom= ta.getDimensionPixelSize(R.styleable.CustomGridView_cgv_paddingBottom, -1);
        paddingTop= ta.getDimensionPixelSize(R.styleable.CustomGridView_cgv_paddingTop, -1);
        paddingVertical= ta.getDimensionPixelSize(R.styleable.CustomGridView_cgv_paddingVertical, -1);
        gridNum = ta.getInt(R.styleable.CustomGridView_cgv_num, 3);

        ta.recycle();

        GridConfigBean configBean = new GridConfigBean();
        configBean.setImageHeight(imageHeight);
        configBean.setImageWidth(imageWidth);
        configBean.setItemTextSize(itemTextSize);
        configBean.setItemTextColor(itemTextColor);
        configBean.setImgMarginBottom(imgMarginBottom);
        configBean.setPaddingBottom(paddingBottom);
        configBean.setPaddingTop(paddingTop);
        configBean.setPaddingVertical(paddingVertical);
//        View view = LayoutInflater.from(getContext()).inflate(R.layout.view_custom_grid, this, true);
//         recyclerView = view.findViewById(R.id.rcv);
//        recyclerView.setLayoutManager(new GridLayoutManager(getContext(),gridNum));
        setLayoutManager(new GridLayoutManager(getContext(),gridNum));
        gridAdapter = new GridAdapter(configBean);
        setAdapter(gridAdapter);

    }
    public void  init(){

    }
    public void setOnItemClickListener(OnItemClickListener listener){
        if (gridAdapter==null|| listener==null) return;
        gridAdapter.setOnItemClickListener(listener);
    }
    public void setData(int[] res,String[] name){
        if(res == null|| name == null){
            return;
        }
        List<GridBaseBean> list = new ArrayList<>();
        for (int i = 0; i < res.length; i++) {
            list.add(new GridBaseBean(res[i],name[i]));
        }
        gridAdapter.addNewData(list);
    }
}
