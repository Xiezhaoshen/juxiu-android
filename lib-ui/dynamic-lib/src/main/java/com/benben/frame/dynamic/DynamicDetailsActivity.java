package com.benben.frame.dynamic;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.util.Log;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.alibaba.android.arouter.launcher.ARouter;
import com.benben.adapter.ListBean;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.dialog.CommonDialog;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.base.pop.ChooseDynamicCommentPop;
import com.benben.frame.base.pop.ChooseDynamicPop;
import com.benben.frame.base.pop.SendCommentPop;
import com.benben.frame.dynamic.adapter.CommentAdapter;
import com.benben.frame.dynamic.adapter.DynamicImageAdapter;
import com.benben.frame.dynamic.bean.DynamicBean;
import com.benben.frame.dynamic.bean.DynamicCommentBean;
import com.benben.frame.dynamic.bean.DynamicDetailsBean;
import com.benben.frame.dynamic.util.DynamicTimeUtils;
import com.benben.frame.dynamic.bean.EnchargeImageInfo;
import com.benben.frame.dynamic.databinding.ActivityDynamicDetailsBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.benben.picture.selectgvimage.picture.ImageLoaderUtils;
import com.benben.utils.AppDialogUtils;
import com.benben.widget.pictureshow.BigImageUtils;
import com.blankj.utilcode.util.GsonUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SPUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnItemLongClickListener;
import com.lxj.xpopup.XPopup;
import com.previewlibrary.GPreviewBuilder;
import com.previewlibrary.loader.VideoClickListener;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DynamicDetailsActivity extends BaseMVPActivity<ActivityDynamicDetailsBinding> implements OnRefreshLoadMoreListener {


    private String dynamicId;
    private DynamicDetailsBean dynamicDetailsBean;
    private CommentAdapter commentAdapter;
    private int page = 1;
    private List<DynamicCommentBean.Records> dataList = new ArrayList<>();
    private String latitude;
    private String longitude;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_dynamic_details;
    }

    @Override
    protected void onInitView() {
        initRight(R.mipmap.img_dynamic_more);
        dynamicId = getIntent().getStringExtra("id");
        initCommentAdapter();

        latitude = SPUtils.getInstance().getString("latitude");
        longitude = SPUtils.getInstance().getString("longitude");
        getDynamicDetails();
        getCommentList();
        mBinding.rlAvatar.setOnClickListener(v -> {
            if (dynamicDetailsBean != null) {
                String directId = dynamicDetailsBean.getDirectId();
                String userId = dynamicDetailsBean.getUserId();
                if (ObjectUtils.isNotEmpty(directId)) {
                    Map<String, String> params = new HashMap<>();
                    params.put("directId", directId);
                    if (!userId.equals(AccountManger.getInstance().getUserInfo().getUserId())) {
                        params.put("userId", userId);
                    }
                    EventBus.getDefault().post(new MessageEvent<>(MessageEvent.GO_ROOM, params));
                }
            }
        });

    }

    private void initCommentAdapter() {
        mBinding.srf.setOnRefreshLoadMoreListener(this);
        commentAdapter = new CommentAdapter(dynamicId);
        mBinding.rvComment.setLayoutManager(new LinearLayoutManager(this));
        mBinding.rvComment.setAdapter(commentAdapter);

        commentAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                List<DynamicCommentBean.Records> recordsList = commentAdapter.getData();
                onCommentItemClick(2, recordsList.get(position), position);
            }
        });

        commentAdapter.setSendCommentListener(new CommentAdapter.SendCommentListener() {
            @Override
            public void onSend(int position, int index) {
                List<DynamicCommentBean.Records> recordsList = commentAdapter.getData();
                //showSendSecondCommentPop(3, recordsList.get(position), index);
                Log.e("ywh", "position----" + position + "  " + index);
                onCommentItemClick(3, recordsList.get(position), index);
            }

            @Override
            public void onDelete(int position, int index) {
                List<DynamicCommentBean.Records> recordsList = commentAdapter.getData();
                showDeletePop(3, recordsList.get(position), position);
            }

        });

        commentAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (view.getId() == R.id.riv_header) {
                    List<DynamicCommentBean.Records> recordsList = commentAdapter.getData();
                    DynamicCommentBean.Records records = recordsList.get(position);

                    Bundle bundle1 = new Bundle();
                    bundle1.putString("userId", records.getUserId());
                    ARouter.getInstance().build(RoutePathCommon.ACTIVITY_USER_DETAILS)
                            .with(bundle1)
                            .navigation();
                }

            }
        });

        commentAdapter.setOnItemLongClickListener(new OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                List<DynamicCommentBean.Records> recordsList = commentAdapter.getData();
                showDeletePop(2, recordsList.get(position), position);
                return false;
            }
        });
    }

    private void showDeletePop(int type, DynamicCommentBean.Records records, int position) {
        if (!records.getUserId().equals(AccountManger.getInstance().getUserId())) {
            return;
        }
        if (dynamicDetailsBean == null) {
            return;
        }

        AppDialogUtils.showTwoBTDialog(getResources().getString(R.string.alarm), "是否删除该条评论",
                "", "", new CommonDialog.OnClickListener() {
                    @Override
                    public void leftOnClick() {

                    }

                    @Override
                    public void rightOnClick() {
                        if (type == 2) {
                            deleteDynamicComment("1", records.getCommentId());
                        } else {
                            deleteDynamicComment("1", records.getDataList().get(position).getCommentId());
                        }
                    }
                });
    }

    private void onCommentItemClick(int type, DynamicCommentBean.Records records, int position) {
        if (dynamicDetailsBean == null) {
            return;
        }
        String useId;
        if (type == 2) {
            useId = records.getUserId();
        } else {
            useId = records.getDataList().get(position).getUserId();
        }
        Log.e("records", GsonUtils.toJson(records));
        ChooseDynamicCommentPop chooseDynamicCommentPop = new ChooseDynamicCommentPop(getBaseContext(), useId, records.getUserId());
        chooseDynamicCommentPop.showPopupWindow();
        chooseDynamicCommentPop.setChooseDynamicCommentListener(new ChooseDynamicCommentPop.SelectDynamicCommentListener() {
            @Override
            public void onReply() {
                showSendSecondCommentPop(type, records, position);
            }

            @Override
            public void onReport() {
                if (useId.equals(AccountManger.getInstance().getUserInfo().getUserId())) {
                    String replyId = "";
                    if (type == 2) {
                        deleteDynamicComment("1", records.getCommentId());
                    } else {
                        deleteDynamicComment("1", records.getDataList().get(position).getCommentId());
                    }

                } else {
                    Bundle bundle1 = new Bundle();
                    bundle1.putString("ID", records.getCommentId());
                    bundle1.putString("userID", records.getUserId());
                    bundle1.putInt("type", 3);
                    routeActivity(RoutePathCommon.ACTIVITY_REPORT, bundle1);
                }
            }

            @Override
            public void onDelete() {
                if (type == 2) {
                    deleteDynamicComment("1", records.getCommentId());
                } else {
                    deleteDynamicComment("1", records.getDataList().get(position).getCommentId());
                }
            }
        });
    }

    private void getCommentList() {
        Map<String, Object> params = new HashMap<>();
        params.put("resourceId", dynamicId);
        params.put("pageNum", page);
        params.put("pageSize", BaseRequestApi.PAGE_SIZE);
        mPresenter.addGet2(BaseRequestApi.URL_COMMENT_LIST, params, new ICallback<ListBean<DynamicCommentBean.Records>>() {

            @Override
            public void onSuccess(ListBean<DynamicCommentBean.Records> response) {
                mBinding.srf.finishLoadMore();
                mBinding.srf.finishRefresh();
                if (page == 1) {
                    dataList.clear();
                }
                List<DynamicCommentBean.Records> list = response.getRows();
                if (list != null) {
                    dataList.addAll(list);
                }
                commentAdapter.setList(dataList);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
                mBinding.srf.finishLoadMore();
                mBinding.srf.finishRefresh();
            }
        });

    }

    private void getDynamicDetails() {

        Map<String, Object> params = new HashMap<>();
        params.put("id", dynamicId);

//        if (!TextUtils.isEmpty(latitude)) {
//            params.put("latitude", latitude);
//        }
//
//        if (!TextUtils.isEmpty(longitude)) {
//            params.put("longitude", longitude);
//        }

        mPresenter.addGet2(BaseRequestApi.URL_DETAILS_DYNAMIC, params, new ICallback<DynamicDetailsBean>() {

            @Override
            public void onSuccess(DynamicDetailsBean response) {
                dynamicDetailsBean = response;

                if (dynamicDetailsBean == null) {
                    ToastUtils.showShort("该动态已不存在");
                    return;
                }
                setData(dynamicDetailsBean);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    private void setData(DynamicDetailsBean bean) {
        if (bean.getUserId().equals(AccountManger.getInstance().getUserId())) {
            mBinding.toolbar.setRightImage(R.mipmap.ic_delete_dynamic);
            mBinding.tvAttention.setVisibility(GONE);
        } else {
            mBinding.toolbar.setRightImage(R.mipmap.img_dynamic_more_white);
            mBinding.tvAttention.setVisibility(VISIBLE);
            mBinding.tvAttention.setSelected(bean.getWhetherFollow() == 1);
            mBinding.tvAttention.setText(bean.getWhetherFollow() == 1 ? "已关注" : "+关注");
        }
        ImageLoaderUtils.display(getBaseContext(), mBinding.rivHeader, bean.getAvatar());
        mBinding.tvName.setText(bean.getNickName());
        String createTime = DynamicTimeUtils.format(bean.getCreateTime(), bean.getCreateDate());
        mBinding.tvTime.setText(createTime);
        mBinding.ivSex.setVisibility(bean.getSex() == 0 ? GONE : VISIBLE);
        if (bean.getSex() == 1) {
            mBinding.ivSex.setImageResource(R.mipmap.ic_sex_man);
        } else if (bean.getSex() == 2) {
            mBinding.ivSex.setImageResource(R.mipmap.ic_sex_woman);
        }
        mBinding.tvContent.setText(bean.getContent());
        if (bean.getExistLike() == 1) {
            mBinding.tvThumbNum.setCompoundDrawablesRelativeWithIntrinsicBounds(R.mipmap.img_thumb_checked, 0, 0, 0);
        } else {
            mBinding.tvThumbNum.setCompoundDrawablesRelativeWithIntrinsicBounds(R.mipmap.img_thumb_unchecked, 0, 0, 0);
        }
        mBinding.tvThumbNum.setText(bean.getLikeNum() + "");

        mBinding.tvCommentNum.setText(bean.getCommentNum() + "");
        SpannableStringBuilder spannableStringBuilder = SpannableStringBuilder.valueOf("评论");
        spannableStringBuilder.append(String.valueOf(bean.getCommentNum())).setSpan(new AbsoluteSizeSpan(12, true), spannableStringBuilder.length() - String.valueOf(bean.getCommentNum()).length(), spannableStringBuilder.length(), SpannableStringBuilder.SPAN_INCLUSIVE_EXCLUSIVE);
        mBinding.tvAllCommentNum.setText(spannableStringBuilder);
        mBinding.tvCommentNum.setText(bean.getCommentNum() + "");


        if (TextUtils.isEmpty(bean.getDirectId())) {
            mBinding.ringView.setVisibility(GONE);
        } else {
            mBinding.ringView.setVisibility(VISIBLE);
        }

        EventBus.getDefault().post(new MessageEvent<>(MessageEvent.REFRESH_DYNAMIC_COMMENT_NUM, dynamicId, dynamicDetailsBean.getCommentNum() + ""));
        Log.e("ywh", "bean.getHomeCity()----" + bean.getHomeCity());
        if (bean.getIsPosition() == 1) {
            mBinding.tvCity.setVisibility(VISIBLE);
            if (TextUtils.isEmpty(bean.getCityName())) {
                mBinding.tvCity.setText("未知");
            } else {
                mBinding.tvCity.setText(bean.getCityName());
            }
        } else {
            mBinding.tvCity.setVisibility(GONE);
        }

        ArrayList<String> imageStr = new ArrayList<>();

        if (bean.getType() == 1) {
            if (!TextUtils.isEmpty(bean.getImgs())) {
                mBinding.rivVideoCover.setVisibility(GONE);
                mBinding.ivPlay.setVisibility(GONE);

                String imagesUrl = bean.getImgs();
                String[] split = null;
                split = imagesUrl.split(",");

                if (split != null) {
                    for (int i = 0; i < split.length; i++) {
                        imageStr.add(split[i]);
                    }
                } else {
                    if (!TextUtils.isEmpty(imagesUrl)) {
                        imageStr.add(imagesUrl);
                    }
                }


                RecyclerView recyclerView = mBinding.rvImg;
                DynamicImageAdapter dynamicImageAdapter = new DynamicImageAdapter();
                dynamicImageAdapter.setOnItemClickListener((adapter, view1, position) -> {

                    List<EnchargeImageInfo> list = new ArrayList<>();
                    for (String image : imageStr) {
                        EnchargeImageInfo imageInfo = new EnchargeImageInfo();
                        imageInfo.url = image;
                        list.add(imageInfo);
                    }

                    GPreviewBuilder.from(DynamicDetailsActivity.this)
                            .setData(list)
                            .setCurrentIndex(position)
                            .setSingleFling(true)//是否在黑屏区域点击返回
                            .setFullscreen(true)
                            .setType(GPreviewBuilder.IndicatorType.Number)
                            .setOnVideoPlayerListener(new VideoClickListener() {
                                @Override
                                public void onPlayerVideo(String url) {

                                }
                            })
                            .start();

                });

                if (imageStr.size() == 1) {
                    recyclerView.setVisibility(GONE);
                    mBinding.ivImage.setVisibility(VISIBLE);

                    ImageLoaderUtils.display(getBaseContext(), mBinding.ivImage, imageStr.get(0));
                    mBinding.ivImage.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            List<EnchargeImageInfo> list = new ArrayList<>();
                            for (String image : imageStr) {
                                EnchargeImageInfo imageInfo = new EnchargeImageInfo();
                                imageInfo.url = image;
                                list.add(imageInfo);
                            }

                            GPreviewBuilder.from(DynamicDetailsActivity.this)
                                    .setData(list)
                                    .setCurrentIndex(0)
                                    .setSingleFling(true)//是否在黑屏区域点击返回
                                    .setFullscreen(true)
                                    .setType(GPreviewBuilder.IndicatorType.Number)
                                    .setIsScale(true)
                                    .setOnVideoPlayerListener(new VideoClickListener() {
                                        @Override
                                        public void onPlayerVideo(String url) {

                                        }
                                    })
                                    .start();
                        }
                    });

                } else if (imageStr.size() == 2 || imageStr.size() == 4) {
                    mBinding.ivImage.setVisibility(GONE);
                    recyclerView.setVisibility(VISIBLE);
                    recyclerView.setLayoutManager(new GridLayoutManager(DynamicDetailsActivity.this, 2));
                    recyclerView.setAdapter(dynamicImageAdapter);

                    dynamicImageAdapter.setList(imageStr);
                } else {
                    recyclerView.setVisibility(VISIBLE);
                    mBinding.ivImage.setVisibility(GONE);
                    recyclerView.setLayoutManager(new GridLayoutManager(DynamicDetailsActivity.this, 3));
                    recyclerView.setAdapter(dynamicImageAdapter);
                    dynamicImageAdapter.setList(imageStr);
                }
            }
        } else if (!TextUtils.isEmpty(bean.getVideoUrl())) {

            mBinding.rivVideoCover.setVisibility(VISIBLE);
            mBinding.ivPlay.setVisibility(VISIBLE);
            mBinding.rvImg.setVisibility(GONE);
            mBinding.ivImage.setVisibility(GONE);

            ImageLoaderUtils.display(DynamicDetailsActivity.this, mBinding.rivVideoCover, bean.getVideoUrl());
        } else {
            mBinding.rivVideoCover.setVisibility(GONE);
            mBinding.ivPlay.setVisibility(GONE);
            mBinding.rvImg.setVisibility(GONE);
            mBinding.ivImage.setVisibility(GONE);
        }


        if (AccountManger.getInstance().getUserInfo().getUserId().equals(bean.getUserId())) {
            mBinding.tvTipsDelete.setVisibility(VISIBLE);
        }

    }

    @Override
    protected void onEvent() {
        mBinding.llComment.setOnClickListener(v -> {
            showSendCommentPop(1);
        });

        mBinding.tvThumbNum.setOnClickListener(v -> {


            if (dynamicDetailsBean.getExistLike() == 0) {
                addLike(dynamicId);
            } else {
                addLikeDelete(dynamicId);
            }
        });


        mBinding.toolbar.setOnRightClick(() -> {

            if (dynamicDetailsBean == null) {
                ToastUtils.showShort("该动态已不存在");
                return;
            }
            String userId = dynamicDetailsBean.getUserId();
            if (userId.equals(AccountManger.getInstance().getUserInfo().getUserId())) {
                AppDialogUtils.showTwoBTDialog("提示", "确认删除该动态？", "取消", "确认", () -> deleteDynamic(dynamicDetailsBean.getId()));
            } else {
                ChooseDynamicPop chooseDynamicPop = new ChooseDynamicPop(getBaseContext(), dynamicDetailsBean.getUserId());
                chooseDynamicPop.showPopupWindow();
                chooseDynamicPop.setChooseDynamicListener(() -> {
                    if (dynamicDetailsBean.getUserId().equals(AccountManger.getInstance().getUserInfo().getUserId())) {
                        deleteDynamic(dynamicDetailsBean.getId());
                    } else {
                        Bundle bundle1 = new Bundle();
                        bundle1.putString("ID", dynamicId);
                        bundle1.putString("userID", dynamicDetailsBean.getUserId());
                        bundle1.putInt("type", 3);
                        routeActivity(RoutePathCommon.ACTIVITY_REPORT, bundle1);
                    }
                });
            }
        });


        mBinding.rivVideoCover.setOnClickListener(v -> {
            if (dynamicDetailsBean == null) {
                return;
            }
            List<String> list = new ArrayList<>();
            list.add(dynamicDetailsBean.getVideoUrl());
            BigImageUtils.showBigImage(DynamicDetailsActivity.this, 0, list);
        });


        mBinding.rivHeader.setOnClickListener(v -> {
            if (dynamicDetailsBean == null) {
                return;
            }
            String userId = dynamicDetailsBean.getUserId();
            String directId = dynamicDetailsBean.getDirectId();
            if (ObjectUtils.isNotEmpty(directId)) {
                Map<String, String> params = new HashMap<>();
                if (!AccountManger.getInstance().getUserInfo().getUserId().equals(userId)) {
                    params.put("userId", userId);
                }
                params.put("directId", directId);
                EventBus.getDefault().post(new MessageEvent<>(MessageEvent.GO_ROOM, params));
            } else {
                Bundle bundle = new Bundle();
                bundle.putString("userId", userId);
                routeActivity(RoutePathCommon.ACTIVITY_USER_DETAILS, bundle);
            }
        });
        mBinding.tvAttention.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (dynamicDetailsBean == null) {
                    return;
                }
                int whetherFollow = dynamicDetailsBean.getWhetherFollow();
                if (whetherFollow == 0) {
                    addAttention(dynamicDetailsBean.getUserId(), 0);
                } else {
                    cancelAttention(dynamicDetailsBean.getUserId(), 0);
                }
            }
        });
    }


    //审核状态：1审核中 2通过 3拒绝
    private void showAuthentication(int auditStatus) {
        switch (auditStatus) {
            case -1:
            case 0:
                AppDialogUtils.showTwoBTDialog("提示",
                        "您当前没有进行实名认证，暂不能发起匹配，是否去认证", "取消",
                        "确定",
                        new CommonDialog.OnClickListener() {
                            @Override
                            public void leftOnClick() {

                            }

                            @Override
                            public void rightOnClick() {
                                ARouter.getInstance().build(RoutePathCommon.ACTIVITY_AUTH_REAL)
                                        .navigation();
                            }
                        });
                break;
            case 1:
                AppDialogUtils.showTwoBTDialog("提示",
                        "您当前实名认证正在审核中，暂不能发起匹配", "取消",
                        "确定",
                        new CommonDialog.OnClickListener() {
                            @Override
                            public void leftOnClick() {

                            }

                            @Override
                            public void rightOnClick() {
                                routeActivity(RoutePathCommon.ACTIVITY_CERTIFICATION_RESULT);
                            }
                        });
                break;
            case 3:
                AppDialogUtils.showTwoBTDialog("提示",
                        "您当前的实名认证审核失败，暂不能发起匹配，是否去查看", "取消",
                        "确定",
                        new CommonDialog.OnClickListener() {
                            @Override
                            public void leftOnClick() {

                            }

                            @Override
                            public void rightOnClick() {
                                Bundle bundle = new Bundle();
                                bundle.putString("reason", "");
                                routeActivity(RoutePathCommon.ACTIVITY_CERTIFICATION_RESULT, bundle);
                            }
                        });
                break;
        }
    }


    public void deleteDynamic(String id) {
        Map<String, Object> params = new HashMap<>();
        params.put("id", id);
        mPresenter.addPost2(BaseRequestApi.URL_DELETE_DYNAMIC, params, new ICallback<DynamicBean>() {
            @Override
            public void onSuccess(DynamicBean bean) {
                ToastUtils.showShort("删除成功");
                EventBus.getDefault().post(new MessageEvent<>(MessageEvent.REFRESH_DYNAMIC_DELETE, dynamicId));
                finish();
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    public void deleteDynamicComment(String type, String commentId) {
        Map<String, Object> params = new HashMap<>();
//        params.put("id", commentId);
//        params.put("postId", postId);
        params.put("commentId", commentId);
        params.put("type", type); //：1-评论 2-回复
        mPresenter.addPost2(BaseRequestApi.URL_DELETE_DYNAMIC_COMMENT, params, new ICallback<DynamicBean>() {
            @Override
            public void onSuccess(DynamicBean bean) {
                ToastUtils.showShort("删除成功");
                page = 1;
                getDynamicDetails();
                dataList.clear();
                getCommentList();
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }


    private void addLike(String id) {
        Map<String, Object> params = new HashMap<>();
        params.put("dynamicId", id);
        mPresenter.addGet2(BaseRequestApi.URL_ADD_LIKE_DYNAMIC, params, new ICallback<String>() {
            @Override
            public void onSuccess(String bean) {

                if (dynamicDetailsBean.getExistLike() == 0) {
                    dynamicDetailsBean.setExistLike(1);
                    dynamicDetailsBean.setLikeNum(dynamicDetailsBean.getLikeNum() + 1);
                } else {
                    dynamicDetailsBean.setExistLike(0);
                    dynamicDetailsBean.setLikeNum(dynamicDetailsBean.getLikeNum() - 1);
                }

                if (dynamicDetailsBean.getExistLike() == 1) {
                    mBinding.tvThumbNum.setCompoundDrawablesRelativeWithIntrinsicBounds(R.mipmap.img_thumb_checked, 0, 0, 0);
                } else {
                    mBinding.tvThumbNum.setCompoundDrawablesRelativeWithIntrinsicBounds(R.mipmap.img_thumb_unchecked, 0, 0, 0);
                }
                mBinding.tvThumbNum.setText(dynamicDetailsBean.getLikeNum() + "");

                EventBus.getDefault().post(new MessageEvent<>(MessageEvent.REFRESH_DYNAMIC_THUMB, dynamicId, dynamicDetailsBean.getExistLike() + ""));
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }


    private void addLikeDelete(String id) {
        Map<String, Object> params = new HashMap<>();
        params.put("dynamicId", id);
        mPresenter.addGet2(BaseRequestApi.URL_DELETE_LIKE_DYNAMIC, params, new ICallback<String>() {
            @Override
            public void onSuccess(String bean) {

                if (dynamicDetailsBean.getExistLike() == 0) {
                    dynamicDetailsBean.setExistLike(1);
                    dynamicDetailsBean.setLikeNum(dynamicDetailsBean.getLikeNum() + 1);
                } else {
                    dynamicDetailsBean.setExistLike(0);
                    dynamicDetailsBean.setLikeNum(dynamicDetailsBean.getLikeNum() - 1);
                }

                if (dynamicDetailsBean.getExistLike() == 1) {
                    mBinding.tvThumbNum.setCompoundDrawablesRelativeWithIntrinsicBounds(R.mipmap.img_thumb_checked, 0, 0, 0);
                } else {
                    mBinding.tvThumbNum.setCompoundDrawablesRelativeWithIntrinsicBounds(R.mipmap.img_thumb_unchecked, 0, 0, 0);
                }
                mBinding.tvThumbNum.setText(dynamicDetailsBean.getLikeNum() + "");

                EventBus.getDefault().post(new MessageEvent<>(MessageEvent.REFRESH_DYNAMIC_THUMB, dynamicId, dynamicDetailsBean.getExistLike() + ""));
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }


    private void showSendSecondCommentPop(int type, DynamicCommentBean.Records records, int position) {
        String name = "";
        if (type == 2) {
            name = records.getNickName();
        } else {
            name = records.getDataList().get(position).getNickName();
        }
        SendCommentPop sendCommentPop = new SendCommentPop(DynamicDetailsActivity.this, name);

        sendCommentPop.setOnSendListener(new SendCommentPop.OnSendListener() {
            @Override
            public void onSend(String content) {
                String replyId = "";
                if (type == 2) {
                    replyId = records.getCommentId();
                } else {
                    replyId = records.getDataList().get(position).getCommentId();
                }
                sendComment(dynamicId, content, type, records.getCommentId(), replyId, -1);
                sendCommentPop.dismiss();
            }
        });
        new XPopup.Builder(DynamicDetailsActivity.this).autoFocusEditText(true).autoOpenSoftInput(true).asCustom(sendCommentPop).show();


    }

    private void showSendCommentPop(int type) {
        SendCommentPop sendCommentPop = new SendCommentPop(DynamicDetailsActivity.this);
        new XPopup.Builder(DynamicDetailsActivity.this).autoFocusEditText(true).autoOpenSoftInput(true).asCustom(sendCommentPop).show();
        sendCommentPop.setOnSendListener(new SendCommentPop.OnSendListener() {
            @Override
            public void onSend(String content) {
                sendCommentPop.dismiss();
                sendComment(dynamicId, content, type, "", "", -1);
            }
        });
    }

    private void sendComment(String dynamicId, String content, int type, String commentId, String replyId, int position) {
        Map<String, Object> params = new HashMap<>();
        params.put("resourceId", dynamicId);

//        params.put("replyId", replyId);
        params.put("content", content);
        String url = "";
        if (type == 1) {
            url = BaseRequestApi.URL_SEND_COMMENT;
            params.put("commentId", commentId);
            params.put("type", 1);
        } else {
            url = BaseRequestApi.URL_SEND_COMMENT_WRITEREPLYT;
            params.put("commentId", replyId);
        }


        mPresenter.addPost2(url, params, new ICallback<String>() {

            @Override
            public void onSuccess(String response) {
                page = 1;
                dataList.clear();
                getCommentList();

                dynamicDetailsBean.setCommentNum(dynamicDetailsBean.getCommentNum() + 1);
                mBinding.tvAllCommentNum.setText(String.format("最新评论·%s", dynamicDetailsBean.getCommentNum()));
                mBinding.tvCommentNum.setText(dynamicDetailsBean.getCommentNum() + "");

                EventBus.getDefault().post(new MessageEvent<>(MessageEvent.REFRESH_DYNAMIC_COMMENT_NUM, dynamicId, dynamicDetailsBean.getCommentNum() + ""));
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });

    }

    @Override
    public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
        page = page + 1;
        getCommentList();
    }

    @Override
    public void onRefresh(@NonNull RefreshLayout refreshLayout) {
        getDynamicDetails();

        page = 1;
        dataList.clear();
        getCommentList();
    }

    private void cancelAttention(String userId, int position) {
        Map<String, Object> params = new HashMap<>();
        params.put("followUserId", userId);
        mPresenter.addPost2(BaseRequestApi.URL_CANCEL_ATTENTION, params, new ICallback<DynamicBean>() {
            @Override
            public void onSuccess(DynamicBean bean) {
                dynamicDetailsBean.setWhetherFollow(0);
                mBinding.tvAttention.setText("+关注");
                mBinding.tvAttention.setSelected(false);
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
                dynamicDetailsBean.setWhetherFollow(1);
                mBinding.tvAttention.setText("已关注");
                mBinding.tvAttention.setSelected(true);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });

    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
    }
}
