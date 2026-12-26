package com.benben.widget.pictureshow;

import android.util.Log;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.picture.selectgvimage.picture.ImageLoaderUtils;
import com.benben.widget.R;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/12/5
 * Time: 18:12
 * 项目名称：基础框架
 * 类名称：ShowAdapter
 */
public class ShowAdapter extends CommonQuickAdapter<String> {
    public ShowAdapter() {
        super(R.layout.show_image_item);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, String bean) {
//        ImageLoader.loadNetImage(getContext(),bean,R.mipmap-xhdpi.ic_default_wide,holder.getView(R.id.show_img));
        Log.e("ywh","bean----"+bean);
        ImageLoaderUtils.display(getContext(),holder.getView(R.id.show_img),bean);
    }
}
