package com.benben.adapter;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.widget.R;
import com.youth.banner.holder.BannerImageHolder;

import java.util.ArrayList;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2022/5/6
 * Time: 15:01
 * 项目名称：base-demo
 * 类名称：BannerImageAdapter
 */
public class BannerImageAdapter extends com.youth.banner.adapter.BannerImageAdapter<BannerBean> {
    public BannerImageAdapter() {
        super(new ArrayList<>());
    }

    @Override
    public void onBindView(BannerImageHolder holder, BannerBean data, int position, int size) {
        ImageLoader.loadNetImage(holder.imageView.getContext(), data.imageUrl(), R.mipmap.ic_default_wide,holder.imageView);
    }
}
