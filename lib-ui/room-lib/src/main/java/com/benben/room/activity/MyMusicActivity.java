package com.benben.room.activity;

import static com.benben.frame.base.app.BaseRequestApi.URL_GET_COS_INIT_PARMS;

import android.content.ClipData;
import android.content.Intent;
import android.graphics.Rect;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.MimeTypeMap;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.adapter.ListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.upload.IUploadView;
import com.benben.frame.base.utils.StringUtils;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.ProgressUtils;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.MyMusicAdapter;
import com.benben.room.bean.LocationMusicBean;
import com.benben.room.bean.RoomMusicListBean;
import com.benben.room.databinding.ActivityMyMusicBinding;
import com.benben.room.widget.room.RoomDataManager;
import com.benben.utils.AppDialogUtils;
import com.benben.utils.PermissionToolUtils;
import com.benben.widget.CheckView;
import com.benben.widget.edittext.SearchEditText;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.luck.picture.lib.config.SelectMimeType;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;
import com.tencent.cos.COSBean;
import com.tencent.cos.COSTools;
import com.tencent.cos.COSUpLoadListener;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 我的音乐
 */
public class MyMusicActivity extends BaseMVPActivity<ActivityMyMusicBinding> implements IUploadView {
    private boolean isEdit;//是否是编辑状态
    private MyMusicAdapter myMusicAdapter;
    private int pageNum = 1;
    private String musicName = "";

    @Override
    protected int onLayoutId() {
        return R.layout.activity_my_music;
    }

    @Override
    protected void onInitView() {
        initAdapter();
        getMyPlayMusicList(true);
    }

    private void initAdapter() {
        myMusicAdapter = new MyMusicAdapter();
        mBinding.recyclerView.setAdapter(myMusicAdapter);
        mBinding.tvUpload.measure(0, 0);
        mBinding.recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() {
            @Override
            public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
                if (parent.getChildAdapterPosition(view) == myMusicAdapter.getData().size() - 1) {
                    outRect.bottom = mBinding.tvUpload.getMeasuredHeight() + SizeUtils.dp2px(34);
                }
            }
        });
        myMusicAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            RoomMusicListBean item = myMusicAdapter.getItem(position);
            String id = item.getId();
            int isPlay = item.getIsPlay();

            if (view.getId() == R.id.tv_add_music) {
                //添加到播放列表
                if (isPlay == 1) {
                    return;
                }
                addMusic(id);
            } else if (view.getId() == R.id.iv_delete_music) {
                //删除本地列表
                deleteMyMusic(id);
            } else if (view.getId() == R.id.checkbox) {
                CheckView checkbox = (CheckView) myMusicAdapter.getViewByPosition(position, R.id.checkbox);
                if (checkbox != null) {
                    checkbox.switchover(!checkbox.isCheck());
                    List<RoomMusicListBean> selectItem = myMusicAdapter.getSelectItem();
                    mBinding.tvSelectNum.setText(String.format("已选择%s音乐", selectItem.size()));
                    mBinding.tvDelete.setText(String.format("删除（%s）", selectItem.size()));
                }
            }
        });
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                getMyPlayMusicList(false);
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                getMyPlayMusicList(false);
            }
        });
    }

    @Override
    protected void onEvent() {
        mBinding.search.setTextChangedListener(new SearchEditText.TextChangedListener() {
            @Override
            public void afterTextChanged(String message) {
                musicName = message;
                getMyPlayMusicList(false);
            }
        });
        mBinding.toolbar.setOnRightClick(this::setEditStatus);
        mBinding.toolbar.setOnBackClick(() -> {
            if (isEdit) {
                setEditStatus();
            } else {
                finish();
            }
        });
        mBinding.tvMusicAll.setOnClickListener(v -> {
            List<RoomMusicListBean> strings = myMusicAdapter.setAllSelect();
            mBinding.tvSelectNum.setText(String.format("已选择%s音乐", strings.size()));
            mBinding.tvDelete.setText(String.format("删除（%s）", strings.size()));
        });
        mBinding.tvDelete.setOnClickListener(v -> {
            List<RoomMusicListBean> selectItem = myMusicAdapter.getSelectItem();
            if (ObjectUtils.isEmpty(selectItem)) {
                return;
            }
            AppDialogUtils.showTwoBTDialog("提醒", "本地音乐删除后不可恢复，需重新上传\n" +
                    "确定要删除选中的" + selectItem.size() + "首音乐吗？", "再想想", "确定", () -> {
                ArrayList<String> objects = new ArrayList<>();
                for (RoomMusicListBean roomMusicListBean : selectItem) {
                    objects.add(roomMusicListBean.getId());
                }
                deleteMyMusic(StringUtils.listToString(objects));
            });
        });
        mBinding.tvUpload.setOnClickListener(v -> {
            if (isEdit) {
                //添加到播放列表
                List<RoomMusicListBean> selectItem = myMusicAdapter.getSelectItem();
                if (selectItem.isEmpty()) {
                    ToastUtils.showShort("请选择要添加的歌曲");
                    return;
                }
                ArrayList<String> objects = new ArrayList<>();
                for (RoomMusicListBean roomMusicListBean : selectItem) {
                    String id = roomMusicListBean.getId();
                    objects.add(id);
                }
                String ids = StringUtils.listToString(objects);
                addMusic(ids);
            } else {
                //本地上传
                PermissionToolUtils.getInstance().requestPicture(MyMusicActivity.this, SelectMimeType.ofAudio(), (permissions, allGranted) -> {
                    if (allGranted) {
                        openFilePicker();
                    }
                });
            }
        });
    }

    private void setEditStatus() {
        this.isEdit = !this.isEdit;
        if (myMusicAdapter != null) {
            myMusicAdapter.setShowSelect(this.isEdit);
        }
        mBinding.tvMusicAll.setVisibility(this.isEdit ? View.VISIBLE : View.GONE);
        mBinding.tvSelectNum.setVisibility(this.isEdit ? View.VISIBLE : View.GONE);
        mBinding.tvSelectNum.setText("已选择0音乐");
        mBinding.tvDelete.setVisibility(this.isEdit ? View.VISIBLE : View.GONE);
        mBinding.tvDelete.setText("删除（0）");
        mBinding.tvUpload.setText(this.isEdit ? "添加至播放列表" : "本地上传");
        KeyboardUtils.hideSoftInput(this);
    }

    private void getMyPlayMusicList(boolean isShowLoading) {
        ProRequest.get(this)
                .addParam("pageNum", pageNum)
                .addParam("pageSize", 99)
                .addParam("musicName", musicName)
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .setUrl(BaseRequestApi.URL_MUSIC_MY_LIST)
                .build().getAsync(new ICallback<ListBean<RoomMusicListBean>>(isShowLoading) {
                    @Override
                    public void onSuccess(ListBean<RoomMusicListBean> response) {
                        List<RoomMusicListBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        if (pageNum == 1) {
                            mBinding.noData.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                            myMusicAdapter.setList(rows);
                        } else {
                            myMusicAdapter.addData(rows);
                        }
                        if (rows.size() >= 99) {
                            mBinding.refreshLayout.setEnableLoadMore(true);
                        } else {
                            mBinding.refreshLayout.finishLoadMoreWithNoMoreData();
                        }
                        mBinding.refreshLayout.finishRefresh();
                        mBinding.refreshLayout.finishLoadMore();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    /**
     * 添加播放列表
     */
    private void addMusic(String ids) {
        ProRequest.get(this)
                .addParam("musicIds", ids)
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .setUrl(BaseRequestApi.URL_ADD_MUSIC_PLAY)
                .build().postAsync(new ICallback<ListBean<RoomMusicListBean>>() {
                    @Override
                    public void onSuccess(ListBean<RoomMusicListBean> response) {
                        ToastUtils.showShort("添加成功");
                        pageNum = 1;
                        getMyPlayMusicList(false);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (event.getKeyCode() == KeyEvent.KEYCODE_BACK) {
            if (isEdit) {
                setEditStatus();
                return true;
            }
        }
        return super.onKeyDown(keyCode, event);
    }

    private void openFilePicker() {
        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.setType("audio/mpeg");
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, false);
        startActivityForResult(intent, 1001);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1001 && resultCode == RESULT_OK && data != null) {
            ClipData clipData = data.getClipData();
            if (clipData != null) {
                // 多选处理
                for (int i = 0; i < clipData.getItemCount(); i++) {
                    Uri uri = clipData.getItemAt(i).getUri();
                    handleSelectedFile(uri);
                }
            } else if (data.getData() != null) {
                // 单选处理
                Uri uri = data.getData();
                handleSelectedFile(uri);
            }
        }
    }

    private void handleSelectedFile(Uri uri) {
        try {
            // 获取文件名和类型
            MediaMetadataRetriever retriever = new MediaMetadataRetriever();
            retriever.setDataSource(this, uri);

            LocationMusicBean locationMusicBean = new LocationMusicBean();

            String displayName = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_TITLE);
            String mimeType = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_MIMETYPE);
            String fileExtension = MimeTypeMap.getSingleton().getExtensionFromMimeType(mimeType);
            File musicFile = cacheMusicFile(locationMusicBean, uri, fileExtension);
            if (musicFile == null) {
                ToastUtils.showShort("文件读取失败");
                return;
            }
            String artist = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_ARTIST);
            long duration = Long.parseLong(retriever.extractMetadata(
                    MediaMetadataRetriever.METADATA_KEY_DURATION));
            byte[] coverBytes = retriever.getEmbeddedPicture();
            String coverPath = null;
            if (ObjectUtils.isNotEmpty(coverBytes)) {
                coverPath = saveCoverToFile(coverBytes);
            }

            locationMusicBean.setLocalCoverPath(coverPath);
            locationMusicBean.setDuration(duration);
            locationMusicBean.setFileName(displayName);
            locationMusicBean.setId(System.currentTimeMillis());
            locationMusicBean.setSinger(artist);
            locationMusicBean.setLocalPath(musicFile.getAbsolutePath());
            LogUtils.e("文件名: " + musicFile.getName(), "歌手: " + artist, "文件时长" + duration, "封面路径" + coverPath);
            upload(locationMusicBean, 1);
        } catch (Exception e) {
            LogUtils.e("文件处理失败: " + e.getMessage());
        }
    }

    private File cacheMusicFile(LocationMusicBean musicBean, Uri uri, String fileExtension) {
        File cacheDir = new File(getCacheDir(), "music_temp");
        if (!cacheDir.exists() && !cacheDir.mkdirs()) return null;

        try (InputStream is = getContentResolver().openInputStream(uri)) {

            File outputFile = new File(cacheDir, String.format("music_%s.%s", System.currentTimeMillis(), fileExtension));
            musicBean.setLocalName(outputFile.getName());
            try (FileOutputStream fos = new FileOutputStream(outputFile)) {
                byte[] buffer = new byte[1024];
                int len;
                while ((len = is.read(buffer)) != -1) {
                    fos.write(buffer, 0, len);
                }
                return outputFile;
            }
        } catch (IOException e) {
            LogUtils.e("音乐缓存失败: " + e.getMessage());
            return null;
        }
    }

    private String saveCoverToFile(byte[] data) {
        try {
            File cacheDir = new File(getCacheDir(), "music_covers");
            if (!cacheDir.exists()) cacheDir.mkdirs();


            String coverName = "cover_" + System.currentTimeMillis() + ".jpg";

            File coverFile = new File(cacheDir, coverName);
            try (FileOutputStream fos = new FileOutputStream(coverFile)) {
                fos.write(data);
            }
            return coverFile.getAbsolutePath();
        } catch (IOException e) {
            LogUtils.e("封面保存失败: " + e.getMessage());
            return null;
        }
    }

    /**
     * 上传音乐文件
     *
     * @param musicBean
     */
    public void upload(LocationMusicBean musicBean, int type) {
        List<String> paths;
        if (type == 1) {
            paths = Collections.singletonList(musicBean.getLocalPath());
        } else {
            paths = Collections.singletonList(musicBean.getLocalCoverPath());
        }
        ProgressUtils.showDialog(mActivity, "上传中...");
        ProRequest.get(this).setUrl(URL_GET_COS_INIT_PARMS).build().postAsync(new ICallback<COSBean>(false) {
            @Override
            public void onSuccess(COSBean response) {
                COSTools.getInstance().initTXCos(mActivity, response)
                        .moreFileUploadCos(paths, new COSUpLoadListener() {
                            @Override
                            public void uploadSuccess(List<String> netPath) {
                                ActivityUtils.getTopActivity().runOnUiThread(() -> {
                                    ProgressUtils.dissDialog();
                                    new Thread(() -> {
                                        if (type == 1) {
                                            new File(musicBean.getLocalPath()).delete();
                                        } else {
                                            if (ObjectUtils.isNotEmpty(musicBean.getLocalCoverPath())) {
                                                new File(musicBean.getLocalCoverPath()).delete();
                                            }
                                        }
                                    }).start();
                                    if (type == 1) {
                                        musicBean.setFilePath(netPath.get(0));
                                    } else if (type == 2) {
                                        musicBean.setCoverPath(netPath.get(0));
                                        addMyMusic(musicBean);
                                        return;
                                    }
                                    if (ObjectUtils.isNotEmpty(musicBean.getLocalCoverPath()) && type == 1) {
                                        upload(musicBean, 2);
                                    } else {
                                        addMyMusic(musicBean);
                                    }
                                });
                            }

                            @Override
                            public void uploadFail(String failMessage) {
                                ToastUtils.showShort(failMessage);
                            }

                            @Override
                            public void uploadLoading(int currentIndex) {

                            }
                        });

            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    /**
     * 添加音乐库
     */
    private void addMyMusic(LocationMusicBean musicBean) {
        ProRequest.get(this)
                .addParam("musicCover", musicBean.getCoverPath())
                .addParam("musicName", musicBean.getFileName())
                .addParam("musicNum", musicBean.getFormattedRemainingTime())
                .addParam("musicUrl", musicBean.getFilePath())
                .addParam("singer", musicBean.getSinger())
                .setUrl(BaseRequestApi.URL_ADD_MUSIC)
                .build().postAsync(new ICallback<ListBean<RoomMusicListBean>>() {
                    @Override
                    public void onSuccess(ListBean<RoomMusicListBean> response) {
                        ToastUtils.showShort("添加成功");
                        pageNum = 1;
                        getMyPlayMusicList(false);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    /**
     * 删除音乐库
     */
    private void deleteMyMusic(String ids) {
        ProRequest.get(this)
                .addParam("musicIds", ids)
                .setUrl(BaseRequestApi.URL_ADD_MUSIC_DELETE)
                .build().postAsync(new ICallback<ListBean<RoomMusicListBean>>() {
                    @Override
                    public void onSuccess(ListBean<RoomMusicListBean> response) {
                        ToastUtils.showShort("删除成功");
                        mBinding.tvSelectNum.setText("已选择0音乐");
                        mBinding.tvDelete.setText("删除（0）");
                        pageNum = 1;
                        getMyPlayMusicList(false);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

}
