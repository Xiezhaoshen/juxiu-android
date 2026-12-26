package com.benben.frame.user.fragment;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.base.pop.DeleteDynamicPop;
import com.benben.frame.dynamic.DynamicDetailsActivity;
import com.benben.frame.dynamic.VideoPlayDetailsActivity;
import com.benben.frame.user.R;
import com.benben.frame.user.adapter.UserDynamicAdapter;
import com.benben.frame.user.bean.DynamicBean;
import com.benben.frame.user.databinding.FragmentUserDynamicBinding;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ObjectUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserDynamicFragment extends BaseMVPFragment<FragmentUserDynamicBinding> implements OnRefreshLoadMoreListener {

    private UserDynamicAdapter adapter;
    private String userId;
    private int page =1;
    private List<DynamicBean.Records> dataList = new ArrayList<>();

    public UserDynamicFragment(){}
    public UserDynamicFragment(String userId){
        this.userId = userId;
    }
    @Override
    protected int onLayoutId() {
        return R.layout.fragment_user_dynamic;
    }

    @Override
    protected void onInitView() {
        initAdapter();
        getDynamicList();

    }

    public void getDynamicList(){
        Map<String, Object> params = new HashMap<>();
        params.put("othUserId", userId);
        params.put("pageNo", page);
        params.put("pageSize", BaseRequestApi.PAGE_SIZE);
        mPresenter.addPost2(BaseRequestApi.URL_MY_DYNAMIC_LIST, params,new ICallback<DynamicBean>() {
            @Override
            public void onSuccess(DynamicBean bean) {
                mBinding.srlRefresh.finishRefresh();
                mBinding.srlRefresh.finishLoadMore();
                if (page == 1){
                    dataList.clear();
                }
                List<DynamicBean.Records> list = bean.getRecords();
                if (ObjectUtils.isNotEmpty(list)){
                    dataList.addAll(list);
                }

                adapter.setList(dataList);

                if (ObjectUtils.isNotEmpty(dataList)){
                    mBinding.emptyView.setVisibility(View.GONE);
                }else{
                    mBinding.emptyView.setVisibility(View.VISIBLE);
                }

            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }
    private void initAdapter() {
        mBinding.srlRefresh.setOnRefreshLoadMoreListener(this);
        mBinding.rvDynamic.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new UserDynamicAdapter(AccountManger.getInstance().getUserInfo().getUserId());
        mBinding.rvDynamic.setAdapter(adapter);
        adapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> quickAdapter, @NonNull View view, int position) {
                List<DynamicBean.Records> list = adapter.getData();
                DynamicBean.Records bean = list.get(position);
                if (view.getId() == R.id.tv_thumb_num) {
                    addLike(bean.getId(), position);
                } else if (view.getId() == R.id.riv_header) {
                    Bundle bundle = new Bundle();
                    bundle.putString("userId", bean.getUserId());
                    routeActivity(RoutePathCommon.ACTIVITY_USER_DETAILS,bundle);
                } else if (view.getId() == R.id.riv_video_cover) {
                    Bundle bundle = new Bundle();
                    bundle.putString("videoUrl", bean.getVideoUrl());
                    openActivity(VideoPlayDetailsActivity.class, bundle);
                } else if (view.getId() == R.id.tv_attention) {
                    addAttention(bean.getUserId(), position);
                }  else if (view.getId() == R.id.iv_more) {
                    ImageView ivMore = (ImageView) adapter.getViewByPosition(position,R.id.iv_more);
                    DeleteDynamicPop deleteDynamicPop = new DeleteDynamicPop(mContext);
                    int[] location = new int[2];
                    // 获得位置
                    ivMore.getLocationOnScreen(location);
                    int popupWidth = 50;
                    int popupHeight = 120;
                    deleteDynamicPop.showPopupWindow((location[0] + ivMore.getWidth() / 2) - popupWidth / 2, location[1] - popupHeight );
                    deleteDynamicPop.setDeleteDynamicListener(new DeleteDynamicPop.DeleteDynamicListener() {
                        @Override
                        public void onDelete() {
                            deleteDynamic(bean.getId(),position);
                        }
                    });
                }
            }
        });

        adapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int position) {
                List<DynamicBean.Records> list = adapter.getData();
                DynamicBean.Records bean = list.get(position);

                Bundle bundle = new Bundle();
                bundle.putString("id", bean.getId());
                openActivity(DynamicDetailsActivity.class, bundle);
            }
        });
    }

    public void deleteDynamic(String id, int position){
        Map<String, Object> params = new HashMap<>();
        params.put("id", id);
        mPresenter.addPost2(BaseRequestApi.URL_DELETE_DYNAMIC, params,new ICallback<DynamicBean>() {
            @Override
            public void onSuccess(DynamicBean bean) {
                dataList.remove(position);
                adapter.getData().remove(position);
                adapter.notifyItemRemoved(position);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }


    private void addAttention(String userId, int position) {
        Map<String, Object> params = new HashMap<>();
        params.put("followUserId", userId);
        mPresenter.addPost2(BaseRequestApi.URL_ADD_ATTENTION, params, new ICallback<DynamicBean>() {
            @Override
            public void onSuccess(DynamicBean bean) {
                List<DynamicBean.Records> dataList = adapter.getData();
                DynamicBean.Records rows = dataList.get(position);
                if (rows.getFollowers() == 0) {
                    rows.setFollowers(1);
                } else {
                    rows.setFollowers(0);
                }

                TextView tvAttention = (TextView) adapter.getViewByPosition(position, R.id.tv_attention);
                if (tvAttention != null) {
                    if (rows.getFollowers() == 1) {
                        tvAttention.setVisibility(View.GONE);
                    } else {
                        tvAttention.setVisibility(View.VISIBLE);
                    }
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });

    }
    private void addLike(String id, int position) {
        Map<String, Object> params = new HashMap<>();
        params.put("dynamicId", id);
        mPresenter.addPost2(BaseRequestApi.URL_ADD_LIKE_DYNAMIC, params, new ICallback<DynamicBean>() {
            @Override
            public void onSuccess(DynamicBean bean) {
                List<DynamicBean.Records> dataList = adapter.getData();
                DynamicBean.Records rows = dataList.get(position);
                if (rows.getExistLike() == 0) {
                    rows.setExistLike(1);
                    rows.setLikeNum(rows.getLikeNum() + 1);
                } else {
                    rows.setExistLike(0);
                    rows.setLikeNum(rows.getLikeNum() - 1);
                }

                TextView tvThumb = (TextView) adapter.getViewByPosition(position, R.id.tv_thumb_num);
                if (tvThumb != null) {
                    if (rows.getExistLike() == 1) {
                        tvThumb.setCompoundDrawablesRelativeWithIntrinsicBounds(R.mipmap.img_thumb_checked, 0, 0, 0);
                    } else {
                        tvThumb.setCompoundDrawablesRelativeWithIntrinsicBounds(R.mipmap.img_thumb_unchecked, 0, 0, 0);
                    }
                    tvThumb.setText(rows.getLikeNum() + "");
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });


    }


    @Override
    protected void onEvent() {

    }

    @Override
    public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
        page = page+1;
        getDynamicList();
    }

    @Override
    public void onRefresh(@NonNull RefreshLayout refreshLayout) {
        page = 1;
        dataList.clear();
        getDynamicList();
    }
}
