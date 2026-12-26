package com.phyl.app.frame.ui.home.fragment.adapter;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.basecommon.imageload.ImageLoader;
import com.phyl.app.R;
import com.benben.bean.BannerItemBean;
import com.makeramen.roundedimageview.RoundedImageView;
import com.youth.banner.adapter.BannerAdapter;

import java.util.List;

/**
 * USER：Administrator
 * DATE：2020/12/4
 * TIME：10:41
 * DESCRIBE：
 */
public class CompanyImageAdapter extends BannerAdapter<BannerItemBean, CompanyImageAdapter.BannerViewHolder> {

    private Context ctx;

    public CompanyImageAdapter(List<BannerItemBean> mDatas, Context context) {
        //设置数据，也可以调用banner提供的方法,或者自己在adapter中实现
        super(mDatas);
        this.ctx = context;
    }

    //创建ViewHolder，可以用viewType这个字段来区分不同的ViewHolder
    @Override
    public BannerViewHolder onCreateHolder(ViewGroup parent, int viewType) {
        RoundedImageView imageView = new RoundedImageView(parent.getContext());
        //注意，必须设置为match_parent，这个是viewpager2强制要求的
        imageView.setLayoutParams(new ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setCornerRadius(8);

        ImageView imgView1 = new ImageView(parent.getContext());
        imgView1.setImageResource(R.mipmap.img_video_play);
        return new BannerViewHolder(imageView,imgView1);
    }

    @Override
    public void onBindView(BannerViewHolder holder, BannerItemBean data, int position, int size) {
        ImageLoader.display(ctx, holder.imageView, data.getImage(), R.mipmap.banner_default);
    }


    class BannerViewHolder extends RecyclerView.ViewHolder {
        RoundedImageView imageView;
        ImageView imageView1;

        public BannerViewHolder(@NonNull RoundedImageView view, ImageView imgView1) {
            super(view);
            this.imageView = view;
            this.imageView1 = imgView1;
        }
    }
}
