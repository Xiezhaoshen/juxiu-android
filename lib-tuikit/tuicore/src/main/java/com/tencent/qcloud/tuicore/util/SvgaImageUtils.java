package com.tencent.qcloud.tuicore.util;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.net.http.HttpResponseCache;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.opensource.svgaplayer.SVGACallback;
import com.opensource.svgaplayer.SVGADrawable;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAParser;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.benben.bean.SvgaGiftBean;

import org.jetbrains.annotations.NotNull;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class SvgaImageUtils {

    public static MediaPlayer mediaPlayer;
    public static MediaPlayer enterMediaPlayer;
    private static SvgaImageUtils instance;
    private SVGAParser mParser;
    private SVGAParser mEnterParser;
    private List<SvgaGiftBean> mGiftList;
    private boolean mSvgaPlaying;//动画是否正在播放中
    private boolean mEnterSvgaPlaying;//动画是否正在播放中
    private List<SvgaGiftBean> mEnterList;

    private int isOpenDynamicEffect = 1;//0否，1是
    private int isOpenSoundEffect = 1;//0否，1是

    public int getIsOpenSoundEffect() {
        return isOpenSoundEffect;
    }

    public void setIsOpenSoundEffect(int isOpenSoundEffect) {
        this.isOpenSoundEffect = isOpenSoundEffect;
    }

    public int getIsOpenDynamicEffect() {
        return isOpenDynamicEffect;
    }

    public void setIsOpenDynamicEffect(int isOpenDynamicEffect) {
        this.isOpenDynamicEffect = isOpenDynamicEffect;
    }

    //创建一个单例类
    public static SvgaImageUtils getInstance() {
        if (instance == null) {
            synchronized (SvgaImageUtils.class) {
                if (instance == null) {

                    instance = new SvgaImageUtils();
                    File directory_doc = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS);

                    try {
                        HttpResponseCache.install(directory_doc, 1024 * 1024 * 128);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
        return instance;
    }

    public void showHeader(Context context, String url, SVGAImageView imageView) {

        if (mParser == null) {
            mParser = new SVGAParser(context);
        }
        try {

            mParser.decodeFromURL(new URL(url), new SVGAParser.ParseCompletion() {
                @Override
                public void onComplete(@NotNull SVGAVideoEntity videoItem) {

                    SVGADrawable drawable = new SVGADrawable(videoItem);
                    imageView.setImageDrawable(drawable);
                    imageView.startAnimation();
//                    imageView.setVideoItem(videoItem);
//                    imageView.stepToFrame(0, true);

                    Log.e("ywh", "onComplete------------------------");

                    imageView.setCallback(new SVGACallback() {
                        @Override
                        public void onPause() {

                        }

                        @Override
                        public void onFinished() {
//                            imageView.clearAnimation();
//                            imageView.clear();
//                            videoItem.clear();

                        }

                        @Override
                        public void onRepeat() {

                        }

                        @Override
                        public void onStep(int i, double v) {
                        }
                    });

                }

                @Override
                public void onError() {
                    Log.e("ywh", "onError------------------------");

                    mParser = null;
                }
            }, null);
        } catch (MalformedURLException e) {
            e.printStackTrace();
            Log.e("ywh", "e-----------" + e.toString());

            mParser = null;

        }
    }

    public void showImage(Context context, String url, SVGAImageView imageView) {
        if (TextUtils.isEmpty(url)) {
            imageView.setVisibility(View.GONE);
            return;
        } else {
            imageView.setVisibility(View.VISIBLE);
            setOnClickListener(imageView);
        }


        if (mParser == null) {
            mParser = new SVGAParser(context);
        }
        try {

            mParser.decodeFromURL(new URL(url), new SVGAParser.ParseCompletion() {
                @Override
                public void onComplete(@NotNull SVGAVideoEntity videoItem) {

                    SVGADrawable drawable = new SVGADrawable(videoItem);
                    imageView.setImageDrawable(drawable);
                    imageView.startAnimation();

//                    imageView.setVideoItem(videoItem);
//                    imageView.stepToFrame(0, true);

                    Log.e("ywh", "onComplete------------------------");

                    imageView.setCallback(new SVGACallback() {
                        @Override
                        public void onPause() {

                        }

                        @Override
                        public void onFinished() {
//                            imageView.clearAnimation();
//                            imageView.clear();
//                            videoItem.clear();

                        }

                        @Override
                        public void onRepeat() {

                        }

                        @Override
                        public void onStep(int i, double v) {

                        }
                    });

                }

                @Override
                public void onError() {
                    Log.e("ywh", "onError------------------------");

                    mParser = null;
                }
            }, null);
        } catch (MalformedURLException e) {
            e.printStackTrace();
            Log.e("ywh", "e-----------" + e.toString());

            mParser = null;

        }


//        if (mParser == null) {
//            mParser  = new SVGAParser(ActivityUtils.getTopActivity());
//        }
//        try {
//            mParser.decodeFromURL(new URL(url), new SVGAParser.ParseCompletion() {
//                @Override
//                public void onComplete(@NotNull SVGAVideoEntity videoItem) {
//                    SVGADrawable drawable = new SVGADrawable(videoItem);
//                    imageView.setImageDrawable(drawable);
//                    imageView.startAnimation();
//
//                    imageView.setCallback(new SVGACallback() {
//                        @Override
//                        public void onPause() {
//
//                        }
//
//                        @Override
//                        public void onFinished() {
////                            imageView.clearAnimation();
////                            imageView.clear();
////                            videoItem.clear();
//
//                        }
//
//                        @Override
//                        public void onRepeat() {
//
//                        }
//
//                        @Override
//                        public void onStep(int i, double v) {
//
//                        }
//                    });
//
//                }
//
//
//                @Override
//                public void onError() {
//                    Log.e("svga已失败", "================");
//                }
//            }, new SVGAParser.PlayCallback() {
//                @Override
//                public void onPlay(@NonNull List<? extends File> list) {
//
//                }
//            });
//        } catch (MalformedURLException e) {
//            e.printStackTrace();
//        }
    }


    public void showAssetsImage(Context context, String url, SVGAImageView imageView) {
        if (TextUtils.isEmpty(url)) {
            imageView.setVisibility(View.GONE);
            return;
        } else {
            imageView.setVisibility(View.VISIBLE);
        }
        if (mParser == null) {
            mParser = new SVGAParser(context);
        }
        mParser.decodeFromAssets(url, new SVGAParser.ParseCompletion() {
            @Override
            public void onComplete(@NotNull SVGAVideoEntity videoItem) {
                Log.e("svga走了没", "454444444444");
                SVGADrawable drawable = new SVGADrawable(videoItem);
                imageView.setImageDrawable(drawable);
                imageView.startAnimation();

                imageView.setCallback(new SVGACallback() {
                    @Override
                    public void onPause() {

                    }

                    @Override
                    public void onFinished() {
                        imageView.clearAnimation();
                    }

                    @Override
                    public void onRepeat() {

                    }

                    @Override
                    public void onStep(int i, double v) {

                    }
                });
            }

            @Override
            public void onError() {
                Log.e("svga走了没", "4544444441444");
            }
        }, null);
    }

    /**
     * 加冕特效
     *
     * @param context
     * @param url
     * @param imageView
     * @param nickname
     * @param userAvatar
     * @param toUserNickname
     * @param toUserAvatar
     */
    public synchronized void showCrowImage(Context context, String url, SVGAImageView imageView, String nickname, String userAvatar, String toUserNickname, String toUserAvatar, String userId, String toUserId, int isOpenSoundEffect) {
        showGiftImage(context, url, imageView, nickname, userAvatar, toUserNickname, toUserAvatar, userId, toUserId, isOpenSoundEffect, true);
    }

    /**
     * 进场特效
     *
     * @param context
     * @param url
     * @param imageView
     * @param isShowEnter
     */
    public synchronized void showGiftImage(Context context, String url, SVGAImageView imageView, int isOpenSoundEffect, boolean isShowEnter) {
        showGiftImage(context, url, imageView, "", "", "", "", "", "", isOpenSoundEffect, isShowEnter);
    }

    /**
     * 礼物特效
     *
     * @param context
     * @param url
     * @param imageView
     * @param isOpenSoundEffect
     */
    public synchronized void showGiftImage(Context context, String url, SVGAImageView imageView, int isOpenSoundEffect) {
        showGiftImage(context, url, imageView, "", "", "", "", "", "", isOpenSoundEffect, false);
    }

    //播放动画svga
    public synchronized void showGiftImage(Context context, String url, SVGAImageView imageView, String nickname, String userAvatar, String toUserNickname, String toUserAvatar, String userId, String toUserId, int isOpenSound, boolean isShowEnter) {

        if (mGiftList == null) {
            mGiftList = new ArrayList<>();
        }
        if (TextUtils.isEmpty(url)) {
            return;
        }

        SvgaGiftBean svgaGiftBean = new SvgaGiftBean(url, imageView, userAvatar, nickname, toUserNickname, toUserAvatar, userId, toUserId);
        if (isShowEnter) {
            mGiftList.add(ObjectUtils.isEmpty(mGiftList) ? 0 : 1, svgaGiftBean);
        } else {
            mGiftList.add(svgaGiftBean);
        }
        if (!mSvgaPlaying) {
            mSvgaPlaying = true;
            imageClear(svgaGiftBean, isOpenSound);
        }
    }

    private synchronized void imageClear(SvgaGiftBean svgaGiftBean, int isOpenSound) {
        if (svgaGiftBean == null) {
            return;
        }
        String url = svgaGiftBean.getUrl();
        if (TextUtils.isEmpty(url)) {
            return;
        }
        SVGAImageView image = svgaGiftBean.getImage();
        if (ObjectUtils.isEmpty(image)) {
            return;
        }
        image.setVisibility(View.VISIBLE);
//        SVGASoundManager.INSTANCE.init();
        image.setClearsAfterStop(true);
        SVGAParser.PlayCallback call;
        Log.e("svga特效", url);
        try {
            if (mParser == null) {
                mParser = new SVGAParser(ActivityUtils.getTopActivity());
            }

            mParser.decodeFromURL(new URL(url), new SVGAParser.ParseCompletion() {
                @Override
                public void onComplete(@NotNull SVGAVideoEntity videoItem) {
                    SVGADrawable drawable = getSvgaDrawable(videoItem, svgaGiftBean);
                    image.setImageDrawable(drawable);
                    image.startAnimation();
                    Log.e("ywh", "onComplete------------------------");

                    image.setCallback(new SVGACallback() {
                        @Override
                        public void onPause() {

                        }

                        @Override
                        public void onFinished() {
                            Log.e("ywh", "onFinished------------------------");
                            image.clearAnimation();
                            image.setImageDrawable(null);
                            image.setCallback(null);
                            image.clear();
                            videoItem.clear();
                            image.setVisibility(View.GONE);
//                            SVGASoundManager.INSTANCE.release();
                            releaseMediaPlayer();

                            mParser = null;

                            if (mGiftList.size() > 0) {
                                mGiftList.remove(0);
                            }
                            Log.e("ywh", "mGiftList----2----------" + mGiftList.size());
                            if (mGiftList.size() == 0) {
                                mSvgaPlaying = false;
                            } else {
                                imageClear(mGiftList.get(0), isOpenSound);
                            }
                        }

                        @Override
                        public void onRepeat() {

                        }

                        @Override
                        public void onStep(int i, double v) {

                        }
                    });

                }

                @Override
                public void onError() {
                    Log.e("ywh", "onError------------------------");
                    releaseMediaPlayer();
                    if (mGiftList.size() > 0) {
                        mGiftList.remove(0);
                    }
                    image.clearAnimation();
                    image.setImageDrawable(null);
                    image.setCallback(null);
                    image.clear();
                    image.setVisibility(View.GONE);
                    mParser = null;
                    if (mGiftList.size() == 0) {
                        mSvgaPlaying = false;
                    } else {
                        imageClear(mGiftList.get(0), isOpenSound);
                    }
                }
            }, new SVGAParser.PlayCallback() {
                @Override
                public void onPlay(@NonNull List<? extends File> list) {
                    Log.e("ywh", "list------------" + list.size());
                    if (isOpenSoundEffect == 0) {
                        return;
                    }
                    if (list != null && list.size() > 0) {
                        if (isOpenSound == 1) {
                            mediaPlayer = new MediaPlayer();
                        } else {
                            mediaPlayer = null;
                            return;
                        }
                    }

                    if (mediaPlayer == null) {
                        return;
                    }
                    for (int i = 0; i < list.size(); i++) {
                        File file = list.get(i);
                        try {
                            if (mediaPlayer != null) {
                                mediaPlayer.setAudioAttributes(
                                        new AudioAttributes.Builder()
                                                .setUsage(AudioAttributes.USAGE_MEDIA)
                                                .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                                                .build()
                                );
                                mediaPlayer.setDataSource(file.getPath());
                                //1.同步
                                mediaPlayer.prepareAsync();//同步，会阻塞
                                mediaPlayer.setOnPreparedListener(mediaPlayer -> {
                                    mediaPlayer.start();
                                });
                            }
                        } catch (IOException e) {
                            Log.e("ywh", "onPlay-----------" + e.toString());
                        }
                    }
                }

            });


        } catch (Exception e) {
            e.printStackTrace();
            Log.e("ywh", "e-----------" + e.toString());

            if (mGiftList.size() > 0) {
                mGiftList.remove(0);
            }
            image.clearAnimation();
            image.setImageDrawable(null);
            image.setCallback(null);
            image.clear();
            image.setVisibility(View.GONE);
            mParser = null;
            releaseMediaPlayer();
            if (mGiftList.size() == 0) {
                mSvgaPlaying = false;
            } else {
                imageClear(mGiftList.get(0), isOpenSound);
            }
        }
    }

    private static @Nullable SVGADrawable getSvgaDrawable(@NonNull SVGAVideoEntity videoItem, SvgaGiftBean svgaGiftBean) {
        SVGADrawable drawable = null;
        if (ObjectUtils.isNotEmpty(svgaGiftBean.getUserId()) && ObjectUtils.isNotEmpty(svgaGiftBean.getToUserId())) {
            SVGADynamicEntity dynamicEntity = new SVGADynamicEntity();
            dynamicEntity.setDynamicImage(svgaGiftBean.getToUserAvatar(), "left_avatar");
            dynamicEntity.setDynamicImage(svgaGiftBean.getUserAvatar(), "right_avatar");
            drawable = new SVGADrawable(videoItem, dynamicEntity);
            drawable.setBounds(0, 0, 0, 0);
        } else {
            drawable = new SVGADrawable(videoItem);
        }
        return drawable;
    }

    private void releaseMediaPlayer() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }


    public void showImage1(Context context, String url, SVGAImageView imageView) {
        if (TextUtils.isEmpty(url)) {
            imageView.setVisibility(View.GONE);
            return;
        } else {
            imageView.setVisibility(View.VISIBLE);
        }


        if (mParser == null) {
            mParser = new SVGAParser(context);
        }
        try {

            mParser.decodeFromURL(new URL(url), new SVGAParser.ParseCompletion() {
                @Override
                public void onComplete(@NotNull SVGAVideoEntity videoItem) {
                    SVGADrawable drawable = new SVGADrawable(videoItem);
                    imageView.setImageDrawable(drawable);
                    imageView.startAnimation();

                    imageView.setCallback(new SVGACallback() {
                        @Override
                        public void onPause() {

                        }

                        @Override
                        public void onFinished() {
//                            imageView.clearAnimation();
//                            imageView.clear();
//                            videoItem.clear();

                        }

                        @Override
                        public void onRepeat() {

                        }

                        @Override
                        public void onStep(int i, double v) {

                        }
                    });

                }


                @Override
                public void onError() {
                    Log.e("svga已失败", "================");
                }
            }, null);
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
    }

    private void setOnClickListener(SVGAImageView svgaImageView) {
        svgaImageView.setOnClickListener(v -> {
            stopAndHideView(svgaImageView);
        });
    }

    private void stopAndHideView(SVGAImageView svgaImageView) {
        svgaImageView.setVisibility(View.GONE);
        svgaImageView.clearAnimation();
        svgaImageView.setImageDrawable(null);
        svgaImageView.clear();
        svgaImageView.setCallback(null);

        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }

        mParser = null;

        if (mGiftList != null && mGiftList.size() > 0) {
            mGiftList.clear();
        }
        mSvgaPlaying = false;
    }


    public void clear() {

        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }

        mParser = null;

        if (mGiftList != null && mGiftList.size() > 0) {
            mGiftList.clear();
        }
        mSvgaPlaying = false;
    }

    public void onRelease() {
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }

        if (mGiftList != null && mGiftList.size() > 0) {
            mGiftList.clear();
        }

        if (mEnterList != null && mEnterList.size() > 0) {
            mEnterList.clear();
        }
    }


    //播放动画svga
    public synchronized void showEnterImage(Context context, String url, SVGAImageView imageView) {

        if (mEnterList == null) {
            mEnterList = new ArrayList<>();
        }

        if (TextUtils.isEmpty(url)) {
            imageView.setVisibility(View.GONE);
            return;
        } else {
            imageView.setVisibility(View.VISIBLE);
        }
        if (mEnterParser == null) {
            mEnterParser = new SVGAParser(context);
        }

        SvgaGiftBean svgaGiftBean = new SvgaGiftBean(url, imageView);
        mEnterList.add(svgaGiftBean);


        if (!mSvgaPlaying) {
            mSvgaPlaying = true;
            enterImage(context, url, imageView);
        }
    }

    private synchronized void enterImage(Context context, String url, SVGAImageView imageView) {
//        SVGASoundManager.INSTANCE.init();

        try {
            if (mEnterParser == null) {
                mEnterParser = new SVGAParser(ActivityUtils.getTopActivity());
            }

            mEnterParser.decodeFromURL(new URL(url), new SVGAParser.ParseCompletion() {
                @Override
                public void onComplete(@NotNull SVGAVideoEntity videoItem) {
                    Log.e("ywh", "onComplete------------showImage------------");
                    SVGADrawable drawable = new SVGADrawable(videoItem);
                    imageView.setImageDrawable(drawable);
                    imageView.startAnimation();


//                    SVGASoundManager.INSTANCE.setVolume(1.0f, videoItem);
//                    image.setVideoItem(videoItem);
//                    image.stepToFrame(0, true);

                    imageView.setCallback(new SVGACallback() {
                        @Override
                        public void onPause() {

                        }

                        @Override
                        public void onFinished() {
                            Log.e("ywh", "onFinished------------------------");
                            imageView.clearAnimation();
                            imageView.clear();
                            videoItem.clear();
//                            SVGASoundManager.INSTANCE.release();
//                            if (enterMediaPlayer != null && enterMediaPlayer.isPlaying()){
//                                enterMediaPlayer.stop();
//                                enterMediaPlayer.release();
//                                enterMediaPlayer = null;
//                            }

                            Log.e("ywh", "mEnterList----1---------" + mEnterList.size());
                            if (mEnterList.size() > 0) {
                                mEnterList.remove(0);
                            }
                            Log.e("ywh", "mEnterList----2----------" + mEnterList.size());
                            if (mEnterList.size() == 0) {
                                mSvgaPlaying = false;
                            } else {
                                enterImage(context, mEnterList.get(0).getUrl(), mEnterList.get(0).getImage());
                            }
                        }

                        @Override
                        public void onRepeat() {

                        }

                        @Override
                        public void onStep(int i, double v) {

                        }
                    });

                }

                @Override
                public void onError() {
                    Log.e("ywh", "onError------------------------");
                    imageView.clearAnimation();
                    imageView.clear();
                    if (mEnterList.size() > 0) {
                        mEnterList.remove(0);
                    }
                    mEnterParser = null;
                    if (mEnterList.size() == 0) {
                        mEnterSvgaPlaying = false;
                    } else {
                        imageClear(mGiftList.get(0), 1);
                    }
                }
            }, null);


        } catch (MalformedURLException e) {
            e.printStackTrace();
            Log.e("ywh", "e-----------" + e.toString());

            if (mEnterList.size() > 0) {
                mEnterList.remove(0);
            }
            mEnterParser = null;
            if (mEnterList.size() == 0) {
                mEnterSvgaPlaying = false;
            } else {
                enterImage(context, mEnterList.get(0).getUrl(), mEnterList.get(0).getImage());
            }

        }

    }

}
