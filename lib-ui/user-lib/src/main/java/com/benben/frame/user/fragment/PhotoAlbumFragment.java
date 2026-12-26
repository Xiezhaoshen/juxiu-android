package com.benben.frame.user.fragment;

import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;

import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.user.R;
import com.benben.frame.user.adapter.PhotoAlbumAdapter;
import com.benben.frame.user.bean.PhotoDetailsBean;
import com.benben.frame.user.databinding.FragmentPhotoAlbunBinding;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.noHttp.core.ICallback;
import com.benben.widget.EqualSpacingItemDecoration;
import com.benben.widget.pictureshow.BigImageUtils;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PhotoAlbumFragment extends BaseMVPFragment<FragmentPhotoAlbunBinding> {

    private PhotoAlbumAdapter photoAlbumAdapter;
    private String userId = "";
    List<String> imageList = new ArrayList<>();

    public PhotoAlbumFragment(String userId) {
        this.userId = userId;
    }

    public PhotoAlbumFragment() {
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_photo_albun;
    }

    @Override
    protected void onInitView() {
        initAdapter();
        getImageInfo();
    }

    private void getImageInfo() {
        Map<String, Object> params = new HashMap<>();
        params.put("homeUserId", userId);
        mPresenter.addGet2(BaseRequestApi.URL_PHOTO_DETAILS, params, new ICallback<List<PhotoDetailsBean>>() {

            @Override
            public void onSuccess(List<PhotoDetailsBean> response) {
//                if (!TextUtils.isEmpty(response.getVideo())){
//                    imageList.add(response.getVideo());
//                }
//                if (!TextUtils.isEmpty(response.getAlbumUrl())){
//                    String[] split = response.getAlbumUrl().split(",");
//                    for (int i = 0;i <split.length;i++){
//                        imageList.add(split[i]);
//                    }
//                }
                for (PhotoDetailsBean photoDetailsBean : response) {
                    imageList.add(photoDetailsBean.getAlbumUrl());
                }
                if (ObjectUtils.isNotEmpty(imageList)) {
                    mBinding.rvContent.setVisibility(View.VISIBLE);
                    mBinding.emptyView.setVisibility(View.GONE);
                    photoAlbumAdapter.setNewInstance(imageList);
                } else {
                    mBinding.rvContent.setVisibility(View.GONE);
                    mBinding.emptyView.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });

    }

    private void initAdapter() {
        mBinding.rvContent.addItemDecoration(new EqualSpacingItemDecoration(4, 12, true));
        mBinding.rvContent.setLayoutManager(new GridLayoutManager(getActivity(), 4));
        photoAlbumAdapter = new PhotoAlbumAdapter();
        mBinding.rvContent.setAdapter(photoAlbumAdapter);
        photoAlbumAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                List<String> imageList = photoAlbumAdapter.getData();
                BigImageUtils.showBigImage(ActivityUtils.getTopActivity(), position, imageList);
            }
        });

    }

    @Override
    protected void onEvent() {

    }
}
