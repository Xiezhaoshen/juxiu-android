package com.benben.widget.effect;

import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.FrameLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.benben.bean.SvgaGiftBean;
import com.blankj.utilcode.util.FileUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.PathUtils;
import com.blankj.utilcode.util.ThreadUtils;
import com.tencent.qgame.animplayer.AnimConfig;
import com.tencent.qgame.animplayer.AnimView;
import com.tencent.qgame.animplayer.inter.IAnimListener;
import com.tencent.qgame.animplayer.util.ScaleType;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.LinkedList;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

public class EffectEnterView extends FrameLayout implements IAnimListener {

    private static final String TAG = "EffectEnterView";
    private AnimView animView;
    private final LinkedList<SvgaGiftBean> mQueue = new LinkedList<>();
    private String path;

    public EffectEnterView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    public EffectEnterView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public EffectEnterView(@NonNull Context context) {
        super(context);
        init();
    }

    private void init() {
        path = PathUtils.getInternalAppFilesPath() + "/temp_mp4";
        animView = new AnimView(getContext());
        animView.setScaleType(ScaleType.FIT_CENTER);
        animView.setAnimListener(this);
        addView(animView, MATCH_PARENT, MATCH_PARENT);
    }

    @Override
    public void onFailed(int i, @Nullable String s) {
        LogUtils.e(TAG, i, s);
    }

    @Override
    public boolean onVideoConfigReady(@NonNull AnimConfig animConfig) {
        return true;
    }

    @Override
    public void onVideoStart() {
        LogUtils.e(TAG, "onVideoStart");
    }

    @Override
    public void onVideoRender(int i, @Nullable AnimConfig animConfig) {
        LogUtils.e(TAG, "onVideoRender");
    }

    @Override
    public void onVideoComplete() {
        removeEffect();
        playEffect();
    }

    @Override
    public void onVideoDestroy() {

    }

    // 将效果添加到队列中
    public void addEffect(SvgaGiftBean bean) {
        mQueue.offer(bean);
        if (mQueue.size() == 1) {
            playEffect();
        }
    }

    public void playEffect() {
        SvgaGiftBean poll = mQueue.peek();
        if (poll != null) {
            loadEffect(poll);
        }
    }

    public void removeEffect() {
        mQueue.poll();
    }

    private void loadEffect(SvgaGiftBean bean) {
        if (bean.isSvg()) {

        } else {
            ThreadUtils.executeByIo(new ThreadUtils.SimpleTask<File>() {
                @Override
                public File doInBackground() throws Throwable {
                    String fileName = getFileName(bean.getUrl());
                    FileUtils.createOrExistsDir(path);
                    if (ObjectUtils.isNotEmpty(fileName)) {
                        File file = FileUtils.getFileByPath(path + "/" + fileName);
                        if (ObjectUtils.isNotEmpty(file) && file.exists()) {
                            return file;
//                            String fileMD5 = FileUtils.getFileMD5ToString(file);
//                            LogUtils.e(TAG, "fileMD5:" + fileMD5);
//                            if (fileMD5.equalsIgnoreCase(bean.getMd5())) {
//                                return file;
//                            } else {
//                                return downloadFile(bean);
//                            }
                        } else {
                            return downloadFile(bean);
                        }
                    }
                    return null;
                }

                @Override
                public void onSuccess(File result) {
                    if (result != null) {
                        setVisibility(VISIBLE);
                        animView.startPlay(result);
                    }
                }
            });

        }
    }

    private File downloadFile(SvgaGiftBean bean) {
        OkHttpClient client = new OkHttpClient();
        Request request = new Request.Builder().url(bean.getUrl()).build();
        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                Log.e(TAG, "Download failed");
                return null;
            }
            return getFile(response, bean.getUrl());
        } catch (IOException e) {
            Log.e(TAG, "Download failed", e);
        }
        return null;
    }

    private @NonNull File getFile(Response response, String url) throws IOException {
        ResponseBody body = response.body();
        if (body == null) {
            throw new IOException("Response body is null");
        }
        // 创建目标文件
        String fileName = url.substring(url.lastIndexOf('/') + 1);
        File file = new File(path, fileName);

        // 将文件写入本地存储
        try (InputStream inputStream = body.byteStream();
             FileOutputStream outputStream = new FileOutputStream(file)) {
            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }
        }
        return file;
    }

    private String getFileName(String urlStr) {
        try {
            URL url = new URL(urlStr);
            String path = url.getPath();
            return path.substring(path.lastIndexOf('/') + 1);
        } catch (Exception e) {
            LogUtils.e(TAG, e);
            return null;
        }
    }

    @Override
    protected void onDetachedFromWindow() {
        animView.stopPlay();
        mQueue.clear();
        animView = null;
        super.onDetachedFromWindow();
    }
}
