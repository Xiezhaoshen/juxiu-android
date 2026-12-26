package com.benben.widget.customrecyclerview;


import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.basecommon.adapter.DBCommonQuickAdapter;
import com.benben.utils.LoadDataLayout;
import com.benben.widget.R;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2021/7/1
 * Time: 10:27
 * 项目名称：BaseFramework
 * 类名称：基础初始化
 */
public abstract class BaseCustomRecyclerView extends LinearLayout {
    public static int RECYCLER_TYPE_LINEAR = 1;
    public static int RECYCLER_TYPE_GRID = 2;
    private LoadDataLayout mEmptyView;
    private SmartRefreshLayout mRefreshView;
    private RecyclerView mRecyclerView;
    private boolean isShowEmptyView;
    private int type = 0;//0,刷新加载全有  1 关闭刷新  2 关闭加载  3 关闭刷新关闭加载
    private int recyclerType = 1;//1 默认线性，2 网格
    private int background;
    protected int page;
    private boolean canScrollVertical = true;
    private int gridCount;//网格布局的列数
    protected RefreshListener refreshListener;
    private CommonQuickAdapter adapter;
    private DBCommonQuickAdapter adapterBinding;
    private BaseMultiItemQuickAdapter adapterMulti;
    public boolean isRefresh = true;
    public boolean isEmptyClick = false;
    private boolean isScrollView = false;

    public void setScrollView(boolean scrollView) {
        isScrollView = scrollView;
        showView(getContext());
    }

    /**
     * 设置类型
     *
     * @param recyclerType RECYCLER_TYPE_LINEAR RECYCLER_TYPE_GRID
     */
    public void setRecyclerType(int recyclerType) {
        this.recyclerType = recyclerType;
        initAdapter(getContext());

    }

    public void setGridCount(int gridCount) {
        this.gridCount = gridCount;
        initAdapter(getContext());

    }

    public void setRefreshView(SmartRefreshLayout mRefreshView) {
        this.mRefreshView = mRefreshView;
        shoRefresh();
    }

    public int getPage() {
        return page;
    }

    public void setRecyclerLine() {
        mRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
    }

    public void setRecyclerGrid(int num) {
        mRecyclerView.setLayoutManager(new GridLayoutManager(getContext(), num));
    }

    public void setRecyclerHor() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(LinearLayoutManager.HORIZONTAL);
        mRecyclerView.setLayoutManager(linearLayoutManager);
    }

    public void iniRefresh(int num) {
        isRefresh = true;
        page = num;
    }

    public void initPage() {
        page = 1;
    }


    public <T> void setAdapter(CommonQuickAdapter<T> adapter) {
        this.adapter = adapter;
        if (mRecyclerView != null) {
            mRecyclerView.setAdapter(adapter);
        }
    }

    public void setAdapter(BaseMultiItemQuickAdapter adapter) {
        this.adapterMulti = adapter;
        if (mRecyclerView != null) {
            mRecyclerView.setAdapter(adapter);
        }
    }

    public void setAdapter(DBCommonQuickAdapter adapter) {
        this.adapterBinding = adapter;
        if (mRecyclerView != null) {
            mRecyclerView.setAdapter(adapter);
        }
    }


    public void setRefreshListener(RefreshListener refreshListener) {
        this.refreshListener = refreshListener;
        mRefreshView.autoRefresh();
    }

    public void autoRefresh() {
        iniRefresh(1);
        mRefreshView.autoRefresh();
    }

    public void closeRefresh() {
        mRefreshView.setEnableRefresh(false);
    }


    public void openRefresh() {
        mRefreshView.setEnableRefresh(true);
    }

    public void setRefreshListener(RefreshListener refreshListener, boolean isRefresh) {
        this.refreshListener = refreshListener;
        if (isRefresh) mRefreshView.autoRefresh();
    }

    public LoadDataLayout getEmptyView() {
        return mEmptyView;
    }

    public SmartRefreshLayout getRefreshView() {
        return mRefreshView;
    }

    public RecyclerView getRecyclerView() {
        return mRecyclerView;
    }

    public BaseCustomRecyclerView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        initView(context, attrs);
    }

    public BaseCustomRecyclerView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initView(context, attrs);
    }

    public BaseCustomRecyclerView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        initView(context, attrs);
    }

    protected void initView(Context context, AttributeSet attrs) {
        TypedArray ta = getContext().obtainStyledAttributes(attrs, R.styleable.BaseCustomRecyclerView);
        type = ta.getInt(R.styleable.BaseCustomRecyclerView_rcv_refresh_type, 0);
        isShowEmptyView = ta.getBoolean(R.styleable.BaseCustomRecyclerView_rcv_empty_show, true);
        background = ta.getColor(R.styleable.BaseCustomRecyclerView_rcv_background, ContextCompat.getColor(context, R.color.transparent));
        recyclerType = ta.getInt(R.styleable.BaseCustomRecyclerView_rcv_type, 1);
        gridCount = ta.getInt(R.styleable.BaseCustomRecyclerView_grid_column, 2);
        isEmptyClick = ta.getBoolean(R.styleable.BaseCustomRecyclerView_rcv_empty_click, false);
        isScrollView = ta.getBoolean(R.styleable.BaseCustomRecyclerView_rcv_scrollView, false);
        canScrollVertical = ta.getBoolean(R.styleable.BaseCustomRecyclerView_can_scroll_vertical, true);
        ta.recycle();

        showView(context);
    }

    private void showView(Context context) {
        removeAllViews();
        View view = LayoutInflater.from(getContext()).inflate(isScrollView ? R.layout.view_custom_no_refreh_recyclview : R.layout.view_custom_recycler, this, true);
        mEmptyView = view.findViewById(R.id.ll_empty);
        if (!isScrollView) mRefreshView = view.findViewById(R.id.srl_refresh);
        mRecyclerView = view.findViewById(R.id.custom_rcv);
        initEmptyView();
        mEmptyView.setBackgroundColor(background);
        showContent();


        initAdapter(context);

        if (!isScrollView) shoRefresh();
    }

    private void initAdapter(Context context) {
        if (recyclerType == 1) {
            mRecyclerView.setLayoutManager(new LinearLayoutManager(context) {
                @Override
                public boolean canScrollVertically() {
                    return canScrollVertical;
                }
            });
        }
        if (recyclerType == 2) {
            mRecyclerView.setLayoutManager(new GridLayoutManager(context, gridCount));
        }

        if (recyclerType == 3) {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
            linearLayoutManager.setOrientation(linearLayoutManager.HORIZONTAL);
            mRecyclerView.setLayoutManager(linearLayoutManager);
        }
    }

    private void shoRefresh() {

        switch (type) {
            case 1:
                mRefreshView.setEnableRefresh(false);
                break;
            case 2:
                mRefreshView.setEnableLoadMore(false);
                break;
            case 3:
                mRefreshView.setEnableRefresh(false);
                mRefreshView.setEnableLoadMore(false);
                break;
        }
        mRefreshView.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                isRefresh = false;
                page++;
                if (refreshListener != null) {
                    refreshListener.load(page);
                }
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                showContent();
                isRefresh = true;
                page = 1;
                if (refreshListener != null) {
                    refreshListener.refresh(page);
                }
            }
        });


    }

    /**
     * 添加数据
     *
     * @param datas
     * @param <T>
     */
    public <T> void finishMultiRefresh(List<T> datas) {
        mRefreshView.finishRefresh();
        mRefreshView.finishLoadMore();
        if (isRefresh) {
            adapterMulti.setList(datas);
            if (isShowEmptyView) {
                if (adapterMulti != null && adapterMulti.getData().size() > 0) {
                    if (type != 2 && type != 3) mRefreshView.setEnableLoadMore(true);
                    showContent();
                } else {
                    showEmpty();
                    mRefreshView.setEnableLoadMore(false);
                }
            }
        } else {
            adapterMulti.addData(datas);
        }

    }

    /**
     * 添加数据
     *
     * @param datas
     * @param <T>
     */
    public <T> void finishRefresh(List<T> datas) {
        mRefreshView.finishRefresh();
        mRefreshView.finishLoadMore();

        if (datas == null) {
            datas = new ArrayList<>();
        }

        if (adapter == null) {
            if (adapterBinding != null) {
                finishRefreshDataBing(datas);
                return;
            }
        }

        if (isRefresh) {
            adapter.addNewData(datas);
            if (isShowEmptyView) {
                if (adapter != null && adapter.getData().size() > 0) {
                    if (type == 1) {
                        mRefreshView.setEnableLoadMore(true);
                    }
                    showContent();
                } else {
                    showEmpty();
                    mRefreshView.setEnableLoadMore(false);
                }
            }
        } else {
            adapter.addData(datas);
        }
    }


    /**
     * 添加数据
     *
     * @param
     */
    public void finishRefreshNodata() {

        mRefreshView.finishRefresh();
        mRefreshView.finishLoadMore();


    }


    /**
     * 添加数据
     *
     * @param datas
     * @param <T>
     */
    public <T> void finishRefreshDataBing(List<T> datas) {
        if (adapterBinding == null) {
            if (adapterMulti != null) {
                finishMultiRefresh(datas);
            }
            return;
        }
        mRefreshView.finishRefresh();
        mRefreshView.finishLoadMore();
        if (isRefresh) {
            adapterBinding.addNewData(datas);
            if (isShowEmptyView) {
                if (adapterBinding != null && adapterBinding.getData().size() > 0) {
                    if (type != 2 && type != 3) mRefreshView.setEnableLoadMore(true);
                    showContent();
                } else {
                    showEmpty();//
                    //                    adapterBinding.setEmptyView(R.layout.widget_empty_view);
                    mRefreshView.setEnableLoadMore(false);
                }
            }
        } else {
            adapterBinding.addData(datas);
        }

    }


    /**
     * 添加数据
     *
     * @param datas
     * @param <T>
     */
    public <T> void finishEasyAdapter(int page, List<T> datas, DBCommonQuickAdapter adapters) {


        if (page == 1 && datas.size() == 0) {
            adapters.setEmptyView(R.layout.widget_empty_view);
        }

    }

    public void finishEasyAdapter() {

        mRefreshView.finishRefresh();
        mRefreshView.finishLoadMore();


    }

    public <T> void finishRefresh(List<T> datas, int res) {
        mRefreshView.finishRefresh();
        mRefreshView.finishLoadMore();
        if (isRefresh) {
            adapter.addNewData(datas);
            if (isShowEmptyView) {
                if (adapter != null && adapter.getData().size() > 0) {
                    mRefreshView.setEnableLoadMore(true);
                    showContent();
                } else {
                    //  showEmpty(res);
                    adapter.setEmptyView(R.layout.widget_empty_view);
                    mRefreshView.setEnableLoadMore(false);
                }
            }
        } else {
            adapter.addData(datas);
        }

    }

    protected abstract void initEmptyView();

    protected abstract void showContent();

    protected abstract void showEmpty();

    protected abstract void showEmpty(int res);

    public interface RefreshListener {
        void refresh(int page);

        void load(int page);
    }

    //数据报错回调
    public void addDataError() {
        page--;
        mRefreshView.finishRefresh();
        mRefreshView.finishLoadMore();
    }

    public void finishRefresh() {
        mRefreshView.finishRefresh();
        mRefreshView.finishLoadMore();
    }

    public void setSmoothPosition(int position) {
        mRecyclerView.scrollToPosition(position);
    }

}