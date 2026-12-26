package com.benben.frame.base.utils.ossutils;

import android.app.Activity;

import com.benben.network.MyBaseResponse;
import com.benben.frame.base.interfaces.CommonBack;
import com.benben.frame.base.utils.ossutils.bean.ImageBean;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.frame.base.app.BaseRequestApi;

import java.util.HashMap;
import java.util.List;

/**
 * 创建日期：2021/9/2 0002 18:18
 *
 * @author Mi Chun Lai
 * @version 1.0
 * @since JDK 1.8.0
 * 类说明： $
 */
public class ImageUploadUtils {
    private static ImageUploadUtils instance;

    public ImageUploadUtils() {

    }

    /**
     * 创建一个单例类
     */
    public static ImageUploadUtils getInstance() {
        if (instance == null) {
            synchronized (ImageUploadUtils.class) {
                if (instance == null) {
                    instance = new ImageUploadUtils();
                }
            }
        }
        return instance;
    }


    /**
     * 统一图片上传
     *
     * @param mActivity
     */
    public void imageUplad(Activity mActivity, List<String> paths, CommonBack<List<ImageBean>> commonBack) {
        HashMap imageMap = new HashMap();
        imageMap.put("file[]", paths);
        ProRequest.get(mActivity).setUrl(BaseRequestApi.getUrl("/api/v1/5d5fa8984f0c2"))
                .upLoadImages(imageMap)
                .build().uploadFiles(new ICallback<MyBaseResponse<List<ImageBean>>>() {
            @Override
            public void onSuccess(MyBaseResponse<List<ImageBean>> response) {
                if (response != null) {
                    commonBack.getSucc(response.data);
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
                commonBack.getError(errorCode, errorMsg);
            }
        });

    }
}
