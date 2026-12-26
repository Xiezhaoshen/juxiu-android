package com.benben.frame.base.upload;

import com.benben.Base.BaseView;

import java.util.List;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2022/12/26
 * Time: 5:18 下午
 * 项目名称：blackboard
 * 类名称：IUploadView
 */
public interface IUploadView extends BaseView {
    default void setUploadPaths(List<String> path) {
    }

    //一个页面多个上传图片，增加type区分
    default void setUploadPaths(List<String> path, String type) {
    }
    default void setUploadPathsNew(List<upLoadBean> path ) {
    }
    default void setUploadFailed(String type) {
    }

    default void configSuccess() {
    }
}
