package com.benben.room.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.recyclerview.widget.RecyclerView;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.room.bean.GameBannerBean;
import com.makeramen.roundedimageview.RoundedImageView;
import com.youth.banner.adapter.BannerAdapter;

import java.util.List;

public class GameBannerAdapter extends BannerAdapter<GameBannerBean, GameBannerAdapter.ViewHolder> {
    public GameBannerAdapter(List<GameBannerBean> datas) {
        super(datas);
    }

    @Override
    public ViewHolder onCreateHolder(ViewGroup parent, int viewType) {
        View inflate = LayoutInflater.from(parent.getContext()).inflate(com.benben.widget.R.layout.item_banner, parent, false);
        return new ViewHolder(inflate);
    }

    @Override
    public void onBindView(ViewHolder holder, GameBannerBean data, int position, int size) {
        String icon = data.getIcon();
        ImageLoader.loadNetImage(holder.imageView.getContext(), icon, holder.imageView);
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        private final RoundedImageView imageView;

        public ViewHolder(View view) {
            super(view);
            imageView = view.findViewById(com.benben.widget.R.id.iv);
        }
    }
}
