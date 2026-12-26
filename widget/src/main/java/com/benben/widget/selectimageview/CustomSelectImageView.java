package com.benben.widget.selectimageview;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.basecommon.BenBenTools;
import com.benben.basecommon.common.file.FileUtil;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.picture.selectgvimage.picture.PictureSelectorTools;
import com.benben.utils.PerMissionMannger;
import com.benben.utils.PermissionToolUtils;
import com.benben.widget.R;
import com.benben.widget.pictureshow.BigImageUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.hjq.permissions.OnPermissionCallback;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnResultCallbackListener;

import java.util.ArrayList;
import java.util.List;


/**
 * 自定义选择布局
 * Created by huangminzheng on 2017/8/26 下午7:44.
 * Email:ahtchmz@gmail.com
 */
public class CustomSelectImageView extends LinearLayout {
    private Context mContext;
    //view 间距
    private float horizontalSpacing;
    private float verticalSpacing;


    private float cornerRadius;
    //添加图片  和   删除图片  图标
    private int srcDelete;
    private int srcAdd;
    //最大可选视频数和图片数
    private int maxPhoto;
    private int maxVideo;
    //网格布局横向几排
    private int numColumns;
    //是否是选择图片模式
    private boolean isSelector = true;
    private boolean isShowDelete = true;
    private List<UpdatePhotoInfo> selectImageList;
    private boolean isCrop;//剪裁
    private boolean isCamera = false;//是否仅拍照
    private AppCompatActivity mActivity;
    // 1图片 2视频  3 所有
    private int type;
    //是否显示弹出
    private int videoLimitTime;
    private int imgLimitSize;
    private boolean isShowDialog;
    SelectorImageAdapter mAdapter;
    RecyclerView recyclerView;

    public CustomSelectImageView(Context context) {
        super(context);
        initAttrs(context, null);
        init();
    }

    public CustomSelectImageView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        initAttrs(context, attrs);
        init();
    }


    public CustomSelectImageView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initAttrs(context, attrs);
        init();
    }

    private void initAttrs(Context context, AttributeSet attrs) {
        mContext = context;
        if (mContext instanceof AppCompatActivity) {
            mActivity = (AppCompatActivity) mContext;
        }
        TypedArray typedArray = context.obtainStyledAttributes(attrs, R.styleable.CustomSelectImageView);
        horizontalSpacing = typedArray.getDimension(R.styleable.CustomSelectImageView_csiv_horizontalSpacing, 0);
        verticalSpacing = typedArray.getDimension(R.styleable.CustomSelectImageView_csiv_verticalSpacing, 0);
        cornerRadius = typedArray.getDimension(R.styleable.CustomSelectImageView_csiv_corner_radius, -1);
        isSelector = typedArray.getBoolean(R.styleable.CustomSelectImageView_csiv_is_selector, true);
        isShowDelete = typedArray.getBoolean(R.styleable.CustomSelectImageView_csiv_is_show_deleter, true);
        srcAdd = typedArray.getResourceId(R.styleable.CustomSelectImageView_csiv_add_src, R.mipmap.ic_selecotr_add);
        srcDelete = typedArray.getResourceId(R.styleable.CustomSelectImageView_csiv_del_src, R.mipmap.ic_video_delete);
        maxPhoto = typedArray.getInt(R.styleable.CustomSelectImageView_csiv_max_num, 9);
        maxVideo = typedArray.getInt(R.styleable.CustomSelectImageView_csiv_max_video, 1);
        numColumns = typedArray.getInt(R.styleable.CustomSelectImageView_csiv_grid_num, 3);
        videoLimitTime = typedArray.getInt(R.styleable.CustomSelectImageView_csiv_video_limit_time, 0);
        imgLimitSize = typedArray.getInt(R.styleable.CustomSelectImageView_csiv_img_limit_size, 0);
        isCrop = typedArray.getBoolean(R.styleable.CustomSelectImageView_csiv_is_crop, false);
        isCamera = typedArray.getBoolean(R.styleable.CustomSelectImageView_csiv_is_crop, true);
        isShowDialog = typedArray.getBoolean(R.styleable.CustomSelectImageView_csiv_isCamera, false);
        type = typedArray.getInt(R.styleable.CustomSelectImageView_csiv_type, 1);

        typedArray.recycle();
    }

    private void init() {
        LayoutInflater.from(getContext()).inflate(R.layout.view_custom_select_image, this, true);
        recyclerView = findViewById(R.id.gv_img);
        selectImageList = new ArrayList<>();
        mAdapter = new SelectorImageAdapter();
        mAdapter.setConfig(new SelectorItemBean(isSelector, srcAdd, srcDelete, cornerRadius, isShowDelete));
        recyclerView.setLayoutManager(new GridLayoutManager(mContext, numColumns));
        recyclerView.setAdapter(mAdapter);
        //recyclerView.addItemDecoration(new GridSpacingItemDecoration());
        addSelectorItem();
        setOnItemClick();
    }

    private void addSelectorItem() {
        selectImageList.add(new UpdatePhotoInfo(true));
        mAdapter.addNewData(selectImageList);
    }

    private void setOnItemClick() {

        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            UpdatePhotoInfo info = mAdapter.getData().get(position);
            if (info.isAdd) {
                if (onAddImageClickListener != null) {
                    onAddImageClickListener.OnAddImageClick();
                } else {
                    showSelectorLogic();
                }
            } else {
                if (onSelectImageClickListener != null) {
                    onSelectImageClickListener.onSelectImageClick(selectImageList, position);
                } else {
                    showPreview(position);
                }
            }
        });
        mAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            showDeleteLogic(position);
        });
    }


    private void showDeleteLogic(int position) {
        if (onDelClick != null) {
            onDelClick.onDelClick(position, selectImageList);
        }
        selectImageList.remove(position);
        showSelectorAddLogic();
    }

    public void showPreview(int position) {
        List<String> list = new ArrayList<>();
        for (UpdatePhotoInfo info : selectImageList) {
            String url = TextUtils.isEmpty(info.localPath) ?
                    ImageLoader.getOSSURL(info.netPath) : info.localPath;
            if (!info.isAdd) list.add(url);
        }
        BigImageUtils.showBigImage((Activity) getContext(), position, list);
    }
    public void showSelectorLogic() {
        int selectorMode = getSelectorMode();
        if (selectImageList != null && selectImageList.size() > 1) {
            selectorMode = SelectMimeType.ofImage();
        }
        PermissionToolUtils.getInstance().requestPicture(mContext, selectorMode, new OnPermissionCallback() {
            @Override
            public void onGranted(@NonNull List<String> permissions, boolean allGranted) {
                if (!allGranted) {

                    return;
                }
                PermissionToolUtils.getInstance().putOpenPicture(true);
                selectorImageLogic();
            }

            @Override
            public void onDenied(@NonNull List<String> permissions, boolean doNotAskAgain) {
                if (doNotAskAgain) PerMissionMannger.goToSetting((Activity) mActivity);
            }

        });
    }


    private void selectorImageLogic() {
        int max = getCanSelctorCount();

        int selectorMode = getSelectorMode();
        if (selectImageList != null && selectImageList.size() > 1) {
            selectorMode = SelectMimeType.ofImage();
        }
        PictureSelectorTools.goAlbumActivity((Activity) mActivity, max, selectorMode, isCrop, new OnResultCallbackListener<LocalMedia>() {
            @Override
            public void onResult(ArrayList<LocalMedia> result) {
                addLocation(result);
            }

            @Override
            public void onCancel() {

            }
        });
    }


    private int getCanSelctorCount() {
        int currentSize = mAdapter.getData().get(mAdapter.getItemCount() - 1).isAdd ? (mAdapter.getItemCount() - 1) :
                mAdapter.getItemCount();
        int max = maxPhoto - currentSize;
        return max;
    }

    public void addLocation(ArrayList<LocalMedia> pathList) {
        for (int i = 0; i < pathList.size(); i++) {
            LocalMedia localMedia = pathList.get(i);

            UpdatePhotoInfo photoInfo = new UpdatePhotoInfo();
            photoInfo.setVideoPath(localMedia.getVideoThumbnailPath(), false);
            photoInfo.setTime(localMedia.getDuration());
            boolean isVideo = localMedia.getDuration() > 0;
            if (videoLimitTime != 0 && isVideo && localMedia.getDuration() > videoLimitTime * 1000) {
                ToastUtils.showShort("视频文件时间最大" + videoLimitTime + "s");
                return;
            }
            if (imgLimitSize != 0 && !isVideo &&
                    localMedia.getSize() > 0 && localMedia.getSize() > imgLimitSize * 1024) {
                ToastUtils.showShort("图片最大" + imgLimitSize + "kb");
                return;
            }
            if (localMedia.isCompressed()) {
                photoInfo.localPath = localMedia.getCompressPath();
            } else {
                int version = android.os.Build.VERSION.SDK_INT;
                if (version >= 29) {
                    if (!BenBenTools.isStringEmpty(localMedia.getSandboxPath()))
                        photoInfo.localPath = localMedia.getSandboxPath();
                    else
                        photoInfo.localPath = localMedia.getRealPath();
                } else {
                    photoInfo.localPath = localMedia.getPath();
                }
            }
            photoInfo.photoSize = (int) (FileUtil.getInstance().getFileSizeL(mActivity, photoInfo.localPath) / 1024);
            if (photoInfo.photoSize == 0) {
                ToastUtils.showShort("所选图片已损坏");
                break;
            }
            selectImageList.add(photoInfo);
        }

        showSelectorAddLogic();


        if (mOnImagesResultListener != null) {
            mOnImagesResultListener.OnImageResult();
        }
    }

    private void showSelectorAddLogic() {
        //先移除添加按钮，在判断是否应该添加上来
        int addPosition = -1;
        boolean isVideo = false;
        for (int i = 0; i < selectImageList.size(); i++) {
            if (selectImageList.get(i).isAdd) {
                addPosition = i;
            }

            if (!TextUtils.isEmpty(selectImageList.get(i).getVideoUrl())) isVideo = true;
        }
        if (addPosition != -1) selectImageList.remove(addPosition);

        int max = isVideo ? maxVideo : maxPhoto;
        if (selectImageList.size() < max) {
            addSelectorItem();
        } else {
            mAdapter.addNewData(selectImageList);
        }
    }

    private int getSelectorMode() {
        int mode = SelectMimeType.ofAll();
        switch (type) {
            case 1:
                mode = SelectMimeType.ofImage();
                break;
            case 2:
                mode = SelectMimeType.ofVideo();
                break;
            case 3:
                mode = SelectMimeType.ofAll();
                break;
        }
        return mode;
    }


    /**
     * /**
     * 设置网络照片
     *
     * @param imgUrl
     */
    public void setSelectList(List<UpdatePhotoInfo> imgUrl) {
        if (imgUrl.size() > 0) {
            selectImageList.addAll(imgUrl);
            showSelectorAddLogic();
        }
    }

    public List<UpdatePhotoInfo> getSelectImageList() {
        return selectImageList;
    }

    public void setNetworkList(List<String> imgUrls) {
        if (imgUrls.size() > 0) {
            for (String imgUrl : imgUrls)
                selectImageList.add(new UpdatePhotoInfo(imgUrl, true));
            showSelectorAddLogic();
        }
    }

    public void setNetworkPhotoList(List<UpdatePhotoInfo> imgUrls) {
        if (!imgUrls.isEmpty()) {
            selectImageList.addAll(imgUrls);
            showSelectorAddLogic();
        }
    }

    public void setNetworkUrl(String imgUrl) {
        selectImageList.add(new UpdatePhotoInfo(imgUrl, true));
        showSelectorAddLogic();
    }

    public void setVideoNetworkUrl(String imgUrl, String videoURl) {
        UpdatePhotoInfo updatePhotoInfo = new UpdatePhotoInfo(imgUrl, true);
        updatePhotoInfo.setVideoPath(videoURl, true);
        selectImageList.add(updatePhotoInfo);
        showSelectorAddLogic();
    }

    public void clearAll() {
        selectImageList.clear();
        addSelectorItem();
    }

    public void remove(String id) {
        List<UpdatePhotoInfo> selectImageList1 = getSelectImageList();
        UpdatePhotoInfo newPhoto = null;
        for (UpdatePhotoInfo updatePhotoInfo : selectImageList1) {
            String netId = updatePhotoInfo.getNetId();
            if (id.equals(netId)) {
                newPhoto = updatePhotoInfo;
                break;
            }
        }
        if (newPhoto != null) {
            mAdapter.remove(newPhoto);
            selectImageList.remove(newPhoto);
        }
    }

    public List<String> getSelectsImageList() {
        List<String> sImages = new ArrayList<>();
        if (selectImageList.size() != 0)
            for (UpdatePhotoInfo info : selectImageList) {
                if (!TextUtils.isEmpty(info.localPath)) sImages.add(info.localPath);
            }
        return sImages;
    }

    public List<UpdatePhotoInfo> getSelectPhotoInfos() {
        List<UpdatePhotoInfo> sImages = new ArrayList<>();
        if (!selectImageList.isEmpty())
            for (UpdatePhotoInfo info : selectImageList) {
                if (!TextUtils.isEmpty(info.localPath) && !info.isNet) sImages.add(info);
            }
        return sImages;
    }

    public List<String> getNetList() {
        List<String> sImages = new ArrayList<>();
        if (selectImageList.size() != 0)
            for (UpdatePhotoInfo info : selectImageList) {
                if (!TextUtils.isEmpty(info.getNetPath())) sImages.add(info.getNetPath());
            }
        return sImages;
    }

    public List<UpdatePhotoInfo> getNetPhotoInfos() {
        List<UpdatePhotoInfo> sImages = new ArrayList<>();
        if (!selectImageList.isEmpty())
            for (UpdatePhotoInfo info : selectImageList) {
                if (ObjectUtils.isNotEmpty(info.netId)) {
                    sImages.add(info);
                }
            }
        return sImages;
    }

    public String getSelectsImage() {
        if (selectImageList.size() != 0)
            return selectImageList.get(0).localPath;
        return "";
    }

    public void updateImagePath(List<String> path) {
        List<UpdatePhotoInfo> data = mAdapter.getData();
        List<UpdatePhotoInfo> selectPhotoInfos = getSelectPhotoInfos();
        if (ObjectUtils.isNotEmpty(selectPhotoInfos)) {
            data.removeAll(selectPhotoInfos);
            for (int i = 0; i < selectPhotoInfos.size(); i++) {
                selectPhotoInfos.get(i).netPath = path.get(i);
                selectPhotoInfos.get(i).isNet = true;
                selectPhotoInfos.get(i).localPath = "";
            }
            data.addAll(0, selectPhotoInfos);
            mAdapter.notifyItemRangeChanged(0, selectPhotoInfos.size());
        }
    }

    private OnImagesResultListener mOnImagesResultListener;

    public void setOnImagesResultListener(OnImagesResultListener onImagesResultListener) {
        this.mOnImagesResultListener = onImagesResultListener;
    }

    public interface OnImagesResultListener {
        void OnImageResult();
    }

    private OnSelectImageClickListener onSelectImageClickListener;

    public void setOnSelectImageClickListener(OnSelectImageClickListener onImagesResultListener) {
        this.onSelectImageClickListener = onImagesResultListener;
    }

    public interface OnSelectImageClickListener {
        void onSelectImageClick(List<UpdatePhotoInfo> selectImageList, int position);
    }

    private OnAddImageClickListener onAddImageClickListener;

    public void setOnAddImageClickListener(OnAddImageClickListener onAddImageClickListener) {
        this.onAddImageClickListener = onAddImageClickListener;
    }

    public interface OnAddImageClickListener {
        void OnAddImageClick();
    }

    private OnDelClick onDelClick;

    public interface OnDelClick {
        void onDelClick(int position, List<UpdatePhotoInfo> size);
    }


    public void setOnDelClick(OnDelClick onDelClick) {
        this.onDelClick = onDelClick;
    }
}