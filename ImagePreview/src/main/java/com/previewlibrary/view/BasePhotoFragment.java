package com.previewlibrary.view;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;

import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.previewlibrary.GPreviewActivity;
import com.previewlibrary.R;
import com.previewlibrary.ZoomMediaLoader;
import com.previewlibrary.enitity.IThumbViewInfo;
import com.previewlibrary.loader.MySimpleTarget;
import com.previewlibrary.loader.VideoClickListener;
import com.previewlibrary.wight.DownloadPicThread;
import com.previewlibrary.wight.MyJzvdStd;
import com.previewlibrary.wight.SmoothImageView;
import com.previewlibrary.wight.ThreadPoolUtils;

import java.util.List;

import cn.jzvd.Jzvd;
import uk.co.senab2.photoview2.PhotoViewAttacher;


/**
 * author yangc
 * date 2017/4/26
 * E-Mail:yangchaojiang@outlook.com
 * Deprecated: 图片预览单个图片的fragment
 */
public class BasePhotoFragment extends Fragment {
    /**
     * 预览图片 类型
     */
    private static final String KEY_TRANS_PHOTO = "is_trans_photo";
    private static final String KEY_SING_FILING = "isSingleFling";
    private static final String KEY_PATH = "key_item";
    private static final String KEY_DRAG = "isDrag";
    private static final String KEY_SEN = "sensitivity";
    private IThumbViewInfo beanViewInfo;
    private boolean isTransPhoto = false;
    protected SmoothImageView imageView;
    protected View rootView;
    protected View loading;
    protected MySimpleTarget mySimpleTarget;
    protected View btnVideo;
    public static VideoClickListener listener;
    MyJzvdStd videoView;
    private boolean isPlay;
    private boolean isVideo;
    private TextView tvSave;

    public static BasePhotoFragment getInstance(Class<? extends BasePhotoFragment> fragmentClass,
                                                IThumbViewInfo item,
                                                boolean currentIndex,
                                                boolean isSingleFling,
                                                boolean isDrag,
                                                float sensitivity) {
        BasePhotoFragment fragment;
        try {
            fragment = fragmentClass.newInstance();
        } catch (Exception e) {
            fragment = new BasePhotoFragment();
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable(BasePhotoFragment.KEY_PATH, item);
        bundle.putBoolean(BasePhotoFragment.KEY_TRANS_PHOTO, currentIndex);
        bundle.putBoolean(BasePhotoFragment.KEY_SING_FILING, isSingleFling);
        bundle.putBoolean(BasePhotoFragment.KEY_DRAG, isDrag);
        bundle.putFloat(BasePhotoFragment.KEY_SEN, sensitivity);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_image_photo_layout, container, false);
    }

    @CallSuper
    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initView(view);
        initData();
    }

    @CallSuper
    @Override
    public void onStop() {
        ZoomMediaLoader.getInstance().getLoader().onStop(this);
        super.onStop();
    }

    @CallSuper
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        release();

    }

    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);

    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        ZoomMediaLoader.getInstance().getLoader().clearMemory(getActivity());
        if (getActivity() != null && getActivity().isFinishing()) {
            listener = null;
        }

    }

    public void release() {
        isTransPhoto = false;

    }

    /**
     * 初始化控件
     */
    private void initView(View view) {
//        loading = view.findViewById(R.id.loading);
        imageView = view.findViewById(R.id.photoView);
        btnVideo = view.findViewById(R.id.btnVideo);
        rootView = view.findViewById(R.id.rootView);
        videoView = view.findViewById(R.id.gpVideo);
        tvSave = view.findViewById(R.id.tv_save);
        rootView.setDrawingCacheEnabled(false);
        imageView.setDrawingCacheEnabled(false);

        mySimpleTarget = new MySimpleTarget() {

            @Override
            public void onResourceReady() {
//                loading.setVisibility(View.GONE);
                String video = beanViewInfo.getVideoUrl();
                if (video != null && !video.isEmpty()) {
//                    btnVideo.setVisibility(View.VISIBLE);
                    ViewCompat.animate(btnVideo).alpha(1).setDuration(1000).start();
                } else {
                    btnVideo.setVisibility(View.GONE);
                }
            }

            @Override
            public void onLoadFailed(Drawable errorDrawable) {
//                loading.setVisibility(View.GONE);
                btnVideo.setVisibility(View.GONE);
                if (errorDrawable != null) {
                    imageView.setImageDrawable(errorDrawable);
                }
            }
        };
    }

    /**
     * 初始化数据
     */
    private void initData() {
        Bundle bundle = getArguments();
        boolean isSingleFling = true;
        // 非动画进入的Fragment，默认背景为黑色
        if (bundle != null) {
            isSingleFling = bundle.getBoolean(KEY_SING_FILING);
            //地址
            beanViewInfo = bundle.getParcelable(KEY_PATH);
            //位置
            assert beanViewInfo != null;
            imageView.setDrag(bundle.getBoolean(KEY_DRAG), bundle.getFloat(KEY_SEN));
            imageView.setThumbRect(beanViewInfo.getBounds());
            rootView.setTag(beanViewInfo.getUrl());
            //是否展示动画
            isTransPhoto = bundle.getBoolean(KEY_TRANS_PHOTO, false);
            if (beanViewInfo.getUrl().toLowerCase().contains(".gif")) {
                imageView.setZoomable(false);
                //加载图
                ZoomMediaLoader.getInstance().getLoader().displayGifImage(this, beanViewInfo.getUrl(), imageView, mySimpleTarget);
                tvSave.setVisibility(View.GONE);
            } else {
                if (!TextUtils.isEmpty(beanViewInfo.getVideoUrl())) {
                    imageView.setVisibility(View.GONE);
//                    loading.setVisibility(View.GONE);
                    videoView.setVisibility(View.VISIBLE);
                    isVideo = true;
                    Log.e("Video", beanViewInfo.getVideoUrl());
                    videoView.setUp(beanViewInfo.getVideoUrl(), "");

                    if (isTransPhoto) {
                        videoView.startVideoAfterPreloading();
                    }
                    tvSave.setVisibility(View.GONE);
                } else {
                    Log.e("ywh", "beanViewInfo.getUrl()---" + beanViewInfo.getUrl());
                    //加载图
                    ZoomMediaLoader.getInstance().getLoader().displayImage(this, beanViewInfo.getUrl(), imageView, mySimpleTarget);
                    tvSave.setVisibility(View.VISIBLE);

                    tvSave.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {

                            XXPermissions.with(getContext())
                                    .permission(new String[]{Permission.READ_EXTERNAL_STORAGE, Permission.WRITE_EXTERNAL_STORAGE})
                                    .request(new OnPermissionCallback() {
                                        @Override
                                        public void onGranted(@NonNull List<String> permissions, boolean allGranted) {
                                            if (allGranted) {
                                                toRealDownPic(beanViewInfo.getUrl());
                                            } else {
                                                Toast.makeText(getContext(), "保存图片需要您同意权限奥", Toast.LENGTH_SHORT).show();
                                            }
                                        }
                                    });
                        }
                    });
                }

            }

        }
        if (!isTransPhoto) {
            rootView.setBackgroundColor(Color.BLACK);
        } else {
            imageView.setMinimumScale(0.7f);
        }
        if (isSingleFling) {

            imageView.setOnViewTapListener(new PhotoViewAttacher.OnViewTapListener() {
                @Override
                public void onViewTap(View view, float x, float y) {
                    if (imageView.checkMinScale()) {
                        ((GPreviewActivity) getActivity()).exit();
                    }
                }
            });
        } else {
            imageView.setOnPhotoTapListener(new PhotoViewAttacher.OnPhotoTapListener() {
                @Override
                public void onPhotoTap(View view, float x, float y) {
                    if (imageView.checkMinScale()) {
                        ((GPreviewActivity) getActivity()).exit();
                    }
                }

                @Override
                public void onOutsidePhotoTap() {

                }

            });
        }
        imageView.setAlphaChangeListener(new SmoothImageView.OnAlphaChangeListener() {
            @Override
            public void onAlphaChange(int alpha) {
                if (alpha == 255) {
                    String video = beanViewInfo.getVideoUrl();
                    if (video != null && !video.isEmpty()) {
//                        btnVideo.setVisibility(View.VISIBLE);
                    } else {
                        btnVideo.setVisibility(View.GONE);
                    }
                } else {
                    btnVideo.setVisibility(View.GONE);
                }
                rootView.setBackgroundColor(getColorWithAlpha(alpha / 255f, Color.BLACK));

            }
        });
        imageView.setTransformOutListener(new SmoothImageView.OnTransformOutListener() {
            @Override
            public void onTransformOut() {
                ((GPreviewActivity) getActivity()).exit();
            }
        });
    }

    /**
     * 真正下载
     *
     * @param img
     */
    private void toRealDownPic(String img) {
        ThreadPoolUtils.newInstance().execute(new DownloadPicThread(getActivity(), img,
                new DownloadPicThread.OnDownloadListener() {
                    @Override
                    public void onDownloadSuccess() {
                        getActivity().runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                Toast.makeText(getActivity(), "已下载成功", Toast.LENGTH_SHORT).show();
                            }
                        });
                    }

                    @Override
                    public void onDownloadFailed() {
                        if (getActivity() != null) {
                            getActivity().runOnUiThread(() -> Toast.makeText(getActivity(), "下载失败", Toast.LENGTH_SHORT).show());
                        }
                    }
                }));

    }


    private static String getAppName(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return String.valueOf(context.getPackageManager().getApplicationLabel(applicationInfo));
    }

    @Override
    public void onResume() {
        super.onResume();


    }

    public static String getFileName(String path) {
        int filenamePos = path.lastIndexOf('/');
        return 0 <= filenamePos ? path.substring(filenamePos + 1) : path;
    }

    public void onStartVideo() {
        if (beanViewInfo != null && !TextUtils.isEmpty(beanViewInfo.getVideoUrl())) {
            videoView.startVideoAfterPreloading();
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        Jzvd.releaseAllVideos();
        if (beanViewInfo != null && !TextUtils.isEmpty(beanViewInfo.getVideoUrl())) {
            btnVideo.setVisibility(View.VISIBLE);
        }
    }

    public static int getColorWithAlpha(float alpha, int baseColor) {
        int a = Math.min(255, Math.max(0, (int) (alpha * 255))) << 24;
        int rgb = 0x00ffffff & baseColor;
        return a + rgb;
    }

    public void transformIn() {
        assert imageView != null;
        imageView.transformIn(new SmoothImageView.onTransformListener() {
            @Override
            public void onTransformCompleted(SmoothImageView.Status status) {
                rootView.setBackgroundColor(Color.BLACK);
            }
        });
    }

    public void transformOut(SmoothImageView.onTransformListener listener) {
        assert imageView != null;
        imageView.transformOut(listener);
    }


    public void changeBg(int color) {
        ViewCompat.animate(btnVideo).alpha(0).setDuration(SmoothImageView.getDuration()).start();
        rootView.setBackgroundColor(color);
    }

    public IThumbViewInfo getBeanViewInfo() {
        return beanViewInfo;
    }

    public void onBackPressed() {
        if (Jzvd.backPress()) {
            return;
        }

    }

    public boolean isVideo() {
        return isVideo;
    }
}
