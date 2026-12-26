package com.benben.frame.dynamic;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.benben.basecommon.bean.MessageEvent;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.dynamic.adapter.RecommendDynamicAdapter;
import com.benben.frame.dynamic.bean.DynamicBean;
import com.benben.frame.dynamic.databinding.FragmentDynamicRecommendBinding;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.noHttp.core.ICallback;
import com.benben.utils.AppDialogUtils;
import com.benben.widget.pictureshow.BigImageUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SPUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.google.gson.Gson;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;
import com.tencent.qcloud.tuikit.tuicontact.bean.ContactItemBean;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RecommendDynamicFragment extends BaseMVPFragment<FragmentDynamicRecommendBinding> implements OnRefreshLoadMoreListener {

    private RecommendDynamicAdapter adapter;

    private int type;  //	类型 (1：推荐 2：同城 3：关注)

    private String latitude = "";  //获取纬度
    private String longitude = ""; //获取经度
    private String userId = ""; //

    private int page = 1;

    private List<DynamicBean.Records> dataList = new ArrayList<>();


    public RecommendDynamicFragment() {
    }

    public RecommendDynamicFragment(int type, String longitude, String latitude, String userId) {
        this.type = type;
        this.longitude = longitude;
        this.latitude = latitude;
        this.userId = userId;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_dynamic_recommend;
    }

    @Override
    protected void onInitView() {
        initAdapter();
        getDynamicList();
    }

    private void initAdapter() {
        mBinding.srlRefresh.setOnRefreshLoadMoreListener(this);
        mBinding.rvDynamic.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new RecommendDynamicAdapter(AccountManger.getInstance().getUserInfo().getUserId());
        mBinding.rvDynamic.setAdapter(adapter);
        adapter.setOnItemChildClickListener((quickAdapter, view, position) -> {
            List<DynamicBean.Records> list = adapter.getData();
            DynamicBean.Records bean = list.get(position);
            if (view.getId() == R.id.tv_thumb_num) {
                List<DynamicBean.Records> dataList = adapter.getData();
                DynamicBean.Records rows = dataList.get(position);
                if (rows.getExistLike() == 0) {
                    addLike(bean.getId(), position);
                } else {
                    addLikeCancle(bean.getId(), position);
                }

            } else if (view.getId() == R.id.riv_header) {
                // 头像统一进资料页：是否在播由资料页头像上的「直播中」标识体现
                openUserDetails(bean.getUserId());
            } else if (view.getId() == R.id.riv_video_cover) {
                List<String> videos = new ArrayList<>();
                videos.add(bean.getVideoUrl());
                BigImageUtils.showBigImage(getActivity(), 0, videos);
            } else if (view.getId() == R.id.tv_attention) {
                int whetherFollow = bean.getWhetherFollow();
                if (whetherFollow == 0) {
                    addAttention(bean.getUserId(), position);
                } else {
                    cancelAttention(bean.getUserId(), position);
                }
            } else if (view.getId() == R.id.rl_avatar) {
                // 头像区域同样进资料页，不再直接跳直播间
                openUserDetails(bean.getUserId());
            } else if (view.getId() == R.id.tv_delete) {
                AppDialogUtils.showTwoBTDialog("温馨提示", "是否删除该条动态？", "取消", "确定", () -> deleteDynamic(bean.getId(), position));
            }

//            else if (view.getId() == R.id.iv_more) {
//                ImageView ivMore = (ImageView) adapter.getViewByPosition(position, R.id.iv_more);
//                DeleteDynamicPop deleteDynamicPop = new DeleteDynamicPop(mContext);
//                deleteDynamicPop.showPopupWindow(ivMore);
//                deleteDynamicPop.setDeleteDynamicListener(new DeleteDynamicPop.DeleteDynamicListener() {
//                    @Override
//                    public void onDelete() {
//                        deleteDynamic(bean.getId(), position);
//                    }
//                });
//            }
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

    public void deleteDynamic(String id, int position) {
        Map<String, Object> params = new HashMap<>();
        params.put("id", id);
        mPresenter.addPost2(BaseRequestApi.URL_DELETE_DYNAMIC, params, new ICallback<DynamicBean>() {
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

    private void cancelAttention(String userId, int position) {
        Map<String, Object> params = new HashMap<>();
        params.put("followUserId", userId);
        mPresenter.addPost2(BaseRequestApi.URL_CANCEL_ATTENTION, params, new ICallback<DynamicBean>() {
            @Override
            public void onSuccess(DynamicBean bean) {
                List<DynamicBean.Records> dataList = adapter.getData();
                DynamicBean.Records rows = dataList.get(position);
                rows.setWhetherFollow(0);
                adapter.notifyItemChanged(position);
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
                rows.setWhetherFollow(1);
                adapter.notifyItemChanged(position);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });

    }

    private void addLike(String id, int position) {
        Map<String, Object> params = new HashMap<>();
        params.put("dynamicId", id);
        mPresenter.addGet2(BaseRequestApi.URL_ADD_LIKE_DYNAMIC, params, new ICallback<String>() {
            @Override
            public void onSuccess(String bean) {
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

    private void addLikeCancle(String id, int position) {
        Map<String, Object> params = new HashMap<>();
        params.put("dynamicId", id);
        mPresenter.addGet2(BaseRequestApi.URL_DELETE_LIKE_DYNAMIC, params, new ICallback<String>() {
            @Override
            public void onSuccess(String bean) {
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
        page = page + 1;
        getDynamicList();
    }

    @Override
    public void onRefresh(@NonNull RefreshLayout refreshLayout) {
        page = 1;

        String selectCity = SPUtils.getInstance().getString("selectcity");
        if (!TextUtils.isEmpty(selectCity)) {
            Gson gson = new Gson();
            ContactItemBean contactItemBean = gson.fromJson(selectCity, ContactItemBean.class);
            latitude = contactItemBean.getLat() + "";
            longitude = contactItemBean.getLng() + "";
        } else {
            latitude = SPUtils.getInstance().getString("latitude", "");
            longitude = SPUtils.getInstance().getString("longitude", "");
        }
        updateLocation(latitude, longitude);
        //        getDynamicList();
    }


    public void getDynamicList() {
        if (mPresenter == null) {
            return;
        }

        Map<String, Object> params = new HashMap<>();

        params.put("type", type); //	  类型（1.推荐 2.关注 3.最新 4.热门）
        params.put("pageNum", page);
        params.put("pageSize", BaseRequestApi.PAGE_SIZE);
        if (ObjectUtils.isNotEmpty(userId)) {
            params.put("toUserId", userId);
        }
        mPresenter.addGet2(BaseRequestApi.URL_DYNAMIC_LIST, params, new ICallback<DynamicBean>() {
            @Override
            public void onSuccess(DynamicBean bean) {
                mBinding.srlRefresh.finishRefresh();
                mBinding.srlRefresh.finishLoadMore();
                if (page == 1) {
                    dataList.clear();
                }
                List<DynamicBean.Records> list = bean.getRecords();
                if (list != null && list.size() > 0) {
                    dataList.addAll(list);
                }

                adapter.setList(dataList);

                if (dataList.size() > 0) {
                    mBinding.emptyView.setVisibility(View.GONE);
                } else {
                    mBinding.emptyView.setVisibility(View.VISIBLE);
                }

            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }


    @Subscribe(threadMode = ThreadMode.MAIN)
    public void message(MessageEvent event) {
        if (event.getType() == MessageEvent.REFRESH_DYNAMIC) {
            String dynamicId = (String) event.getData();
            String whetherFollow = event.getContent();
            setAttentionType(dynamicId, whetherFollow);
        } else if (event.getType() == MessageEvent.REFRESH_DYNAMIC_THUMB) {
            String dynamicId = (String) event.getData();
            String existLike = event.getContent();

            Log.e("ywh", "dynamicId----" + dynamicId + "   " + existLike);
            setThumbType(dynamicId, existLike);
        } else if (event.getType() == MessageEvent.REFRESH_DYNAMIC_DELETE) {
            String dynamicId = (String) event.getData();
            refreshDeleteDynamic(dynamicId);
        } else if (event.getType() == MessageEvent.REFRESH_DYNAMIC_COMMENT_NUM) {
            String dynamicId = (String) event.getData();
            String commentNum = event.getContent();
            setCommentNum(dynamicId, commentNum);
        } else if (event.getType() == MessageEvent.REFRESH_DYNAMIC_PUBLISH) {
            page = 1;
            getDynamicList();
        }
    }

    private void setCommentNum(String dynamicId, String commentNum) {
        if (TextUtils.isEmpty(commentNum)) {
            return;
        }
        if (adapter == null) {
            return;
        }
        List<DynamicBean.Records> list = adapter.getData();
        for (int i = 0; i < list.size(); i++) {
            DynamicBean.Records records = list.get(i);
            if (records.getId().equals(dynamicId)) {
                records.setCommentNum(Integer.parseInt(commentNum));
                TextView tvCommentNum = (TextView) adapter.getViewByPosition(i, R.id.tv_comment_num);
                if (tvCommentNum != null) {
                    tvCommentNum.setText(records.getCommentNum() + "");
                }
                return;
            }
        }

    }

    private void refreshDeleteDynamic(String dynamicId) {
        List<DynamicBean.Records> list = adapter.getData();
        for (int i = 0; i < list.size(); i++) {
            DynamicBean.Records records = list.get(i);
            if (records.getId().equals(dynamicId)) {
                dataList.remove(i);
                list.remove(i);
                adapter.notifyItemRemoved(i);
                if (dataList.size() > 0) {
                    mBinding.emptyView.setVisibility(View.GONE);
                } else {
                    mBinding.emptyView.setVisibility(View.VISIBLE);
                }
                return;
            }
        }
    }

    private void setAttentionType(String dynamicId, String whetherFollow) {
        List<DynamicBean.Records> list = adapter.getData();
        for (int i = 0; i < list.size(); i++) {
            DynamicBean.Records records = list.get(i);
            if (records.getId().equals(dynamicId)) {
                records.setWhetherFollow(whetherFollow.equals("0") ? 0 : 1);

                if (records.getWhetherFollow() == 0) {
                    records.setWhetherFollow(1);
                } else {
                    records.setWhetherFollow(0);
                }

                TextView tvAttention = (TextView) adapter.getViewByPosition(i, R.id.tv_attention);
                if (tvAttention != null) {
                    if (records.getWhetherFollow() == 1) {
                        tvAttention.setVisibility(View.GONE);
                    } else {
                        tvAttention.setVisibility(View.VISIBLE);
                    }
                }

                return;
            }
        }
    }

    private void setThumbType(String dynamicId, String existLike) {
        List<DynamicBean.Records> list = adapter.getData();
        for (int i = 0; i < list.size(); i++) {
            DynamicBean.Records records = list.get(i);
            if (records.getId().equals(dynamicId)) {
                records.setExistLike(existLike.equals("0") ? 0 : 1);
                records.setLikeNum(records.getLikeNum() + (existLike.equals("0") ? -1 : 1));
                TextView tvThumb = (TextView) adapter.getViewByPosition(i, R.id.tv_thumb_num);
                if (tvThumb != null) {
                    if (records.getExistLike() == 1) {
                        tvThumb.setCompoundDrawablesRelativeWithIntrinsicBounds(R.mipmap.img_thumb_checked, 0, 0, 0);
                    } else {
                        tvThumb.setCompoundDrawablesRelativeWithIntrinsicBounds(R.mipmap.img_thumb_unchecked, 0, 0, 0);
                    }
                    tvThumb.setText(records.getLikeNum() + "");
                }
                return;
            }
        }
    }

    @Override
    public boolean isEventBus() {
        return true;
    }

    public void updateLocation(String latitude, String longitude) {
        this.longitude = longitude + "";
        this.latitude = latitude + "";
        page = 1;
        getDynamicList();
    }

    /**
     * 打开用户资料页。
     */
    private void openUserDetails(String userId) {
        if (TextUtils.isEmpty(userId)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("userId", userId);
        routeActivity(RoutePathCommon.ACTIVITY_USER_DETAILS, bundle);
    }
}
