package com.benben.frame.dynamic;

import android.content.Context;
import android.content.Intent;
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
import com.benben.frame.dynamic.databinding.ActivityDynamicMineBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.benben.utils.AppDialogUtils;
import com.benben.widget.pictureshow.BigImageUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 我的动态
 * 创建日期   2025/3/25 13:43
 *
 * @author bcai
 * @类说明
 */
public class DynamicMineActivity extends BaseMVPActivity<ActivityDynamicMineBinding> {
    private RecommendDynamicAdapter adapter;
    private String userId = ""; //
    private int page = 1;

    public static void start(Context context, String userId) {
        Intent starter = new Intent(context, DynamicMineActivity.class);
        starter.putExtra("userId", userId);
        context.startActivity(starter);
    }

    private List<DynamicBean.Records> dataList = new ArrayList<>();

    @Override
    protected void onResume() {
        super.onResume();
        page = 1;
        getDynamicList();
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_dynamic_mine;
    }

    @Override
    protected void onInitView() {
        userId = getIntent().getStringExtra("userId");
        // 原逻辑写反了：只要传了 userId 就覆盖成自己的，
        // 导致从别人资料页点「查看详情」看到的却是自己的动态。
        // 正确逻辑：没传 userId 时才回退成自己（"我的动态"）。
        if (ObjectUtils.isEmpty(userId)) {
            userId = AccountManger.getInstance().getUserId();
        }
        // 只有看自己的动态才允许发布；看别人的隐藏右上角发布按钮
        boolean isSelf = userId.equals(AccountManger.getInstance().getUserId());
        if (isSelf) {
            mBinding.toolbar.setOnRightClick(() -> openActivity(PublishDynamicActivity.class));
            mBinding.toolbar.setTitleText("我的动态");
        } else {
            // 注意：setRightIconHide 的命名与行为相反（传 true 反而显示），
            // 这里用语义正确的 setRightImageShow(false) 隐藏发布按钮
            mBinding.toolbar.setRightImageShow(false);
            mBinding.toolbar.setTitleText("TA的动态");
        }
        initAdapter();

    }

    @Override
    protected void onEvent() {

    }

    private void initAdapter() {
        mBinding.srlRefresh.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                page = page + 1;
                getDynamicList();
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                page = 1;
                getDynamicList();
            }
        });
        mBinding.rvDynamic.setLayoutManager(new LinearLayoutManager(mActivity));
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
            } else if (view.getId() == R.id.rl_avatar) {
                String directId = bean.getDirectId();
                if (ObjectUtils.isNotEmpty(directId)) {
                    Map<String, String> params = new HashMap<>();
                    params.put("directId", bean.getDirectId());
                    if (!bean.getUserId().equals(AccountManger.getInstance().getUserInfo().getUserId())) {
                        params.put("userId", bean.getUserId());
                    }
                    EventBus.getDefault().post(new MessageEvent<>(MessageEvent.GO_ROOM, params));
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putString("userId", bean.getUserId());
                    routeActivity(RoutePathCommon.ACTIVITY_USER_DETAILS, bundle);
                }
            } else if (view.getId() == R.id.riv_video_cover) {
                List<String> videos = new ArrayList<>();
                videos.add(bean.getVideoUrl());
                BigImageUtils.showBigImage(mActivity, 0, videos);
            } else if (view.getId() == R.id.tv_delete) {
                AppDialogUtils.showTwoBTDialog("温馨提示", "是否删除该条动态？", "取消", "确定", () -> deleteDynamic(bean.getId(), position));
            } else if (view.getId() == R.id.tv_attention) {
                int whetherFollow = bean
                        .getWhetherFollow();
                if (whetherFollow == 0) {
                    addAttention(bean.getUserId(), position);
                }
            }
//            else if (view.getId() == R.id.iv_more) {
//                ImageView ivMore = (ImageView) adapter.getViewByPosition(position, R.id.iv_more);
//                DeleteDynamicPop deleteDynamicPop = new DeleteDynamicPop(mActivity);
//                deleteDynamicPop.showPopupWindow(ivMore);
//                deleteDynamicPop.setDeleteDynamicListener(() -> deleteDynamic(bean.getId(), position));
//            }
        });

        adapter.setOnItemClickListener((baseQuickAdapter, view, position) -> {
            List<DynamicBean.Records> list = adapter.getData();
            DynamicBean.Records bean = list.get(position);

            Bundle bundle = new Bundle();
            bundle.putString("id", bean.getId());
            openActivity(DynamicDetailsActivity.class, bundle);
        });
    }

    public void getDynamicList() {
        Map<String, Object> params = new HashMap<>();
        params.put("toUserId", userId);
        params.put("pageNum", page);
        params.put("pageSize", BaseRequestApi.PAGE_SIZE);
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

    public void deleteDynamic(String id, int position) {
        Map<String, Object> params = new HashMap<>();
        params.put("id", id);
        mPresenter.addPost2(BaseRequestApi.URL_DELETE_DYNAMIC, params, new ICallback<DynamicBean>() {
            @Override
            public void onSuccess(DynamicBean bean) {
                dataList.remove(position);
                adapter.getData().remove(position);
                adapter.notifyItemRemoved(position);
                EventBus.getDefault().post(new MessageEvent<>(MessageEvent.REFRESH_DYNAMIC_DELETE, id));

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

    private void addAttention(String userId, int position) {
        Map<String, Object> params = new HashMap<>();
        params.put("followUserId", userId);
        mPresenter.addPost2(BaseRequestApi.URL_ADD_ATTENTION, params, new ICallback<DynamicBean>() {
            @Override
            public void onSuccess(DynamicBean bean) {
                List<DynamicBean.Records> dataList = adapter.getData();
                DynamicBean.Records rows = dataList.get(position);
                if (rows.getWhetherFollow() == 0) {
                    rows.setWhetherFollow(1);
                } else {
                    rows.setWhetherFollow(0);
                }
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
        }
    }

    private void setCommentNum(String dynamicId, String commentNum) {
        if (TextUtils.isEmpty(commentNum)) {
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
    protected boolean isUseEventBus() {
        return true;
    }
}
