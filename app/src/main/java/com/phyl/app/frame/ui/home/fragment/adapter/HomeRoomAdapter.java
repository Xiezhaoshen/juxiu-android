package com.phyl.app.frame.ui.home.fragment.adapter;

import static android.view.View.VISIBLE;

import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.ChatRoomListBean;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;
import com.phyl.app.R;
import com.tencent.rtmp.ITXLivePlayListener;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.rtmp.TXLivePlayConfig;
import com.tencent.rtmp.TXLivePlayer;
import com.tencent.rtmp.ui.TXCloudVideoView;

import java.util.List;

public class HomeRoomAdapter extends BaseQuickAdapter<ChatRoomListBean, BaseViewHolder> {
    private final TXLivePlayConfig playConfig = new TXLivePlayConfig();

    public HomeRoomAdapter() {
        super(R.layout.item_room);
        playConfig.setAutoAdjustCacheTime(true);
        playConfig.setMinAutoAdjustCacheTime(0.2f);
        playConfig.setCacheTime(0.2f);
        playConfig.setMaxAutoAdjustCacheTime(1f);
        playConfig.setConnectRetryCount(2);
        playConfig.setConnectRetryInterval(2);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, ChatRoomListBean data) {
        RoundedImageView ivCover = viewHolder.getView(R.id.iv_cover);
        LinearLayout llRoomTips = viewHolder.getView(R.id.ll_room_tips);
        LinearLayout llRoomRank = viewHolder.getView(R.id.ll_room_rank);
        TextView tvRoomType = viewHolder.getView(R.id.tv_room_type);
        ImageView ivRank = viewHolder.getView(R.id.iv_rank);
        String coverUrl = data.getImage();
        if (ObjectUtils.isEmpty(coverUrl)) {
            coverUrl = data.getAvatar();
        }
        if (ObjectUtils.isEmpty(coverUrl)) {
            coverUrl = data.getUserAvatar();
        }
        ImageLoader.display(ivCover.getContext(), ivCover,
                ImageLoader.getOSSURL(coverUrl), R.mipmap.banner_default);
        bindLivePreview(viewHolder, data);
        viewHolder.setText(R.id.tv_room_introduce, data.getNickName());
        viewHolder.setText(R.id.tv_room_title, data.getTitle());
        viewHolder.setText(R.id.tv_room_hot, data.getPopularityNumStr());
        List<String> userAvatars = data.getUserAvatars();
        RecyclerView view = viewHolder.getView(R.id.rv_online_user);
        TextView tvOnlineUserCount = viewHolder.getView(R.id.tv_online_user_count);
        tvOnlineUserCount.setText(data.getUserNum() + "人");
        view.setVisibility(ObjectUtils.isEmpty(userAvatars) ? View.GONE : VISIBLE);
        llRoomTips.setVisibility(VISIBLE);
        tvRoomType.setText(data.getDirectTypeTitle());

        int hourRank = data.getHourRank();
        if (hourRank == -1) {
            llRoomRank.setVisibility(View.GONE);
        } else {
            llRoomRank.setVisibility(VISIBLE);
            if (hourRank == 1) {
                ivRank.setImageResource(R.mipmap.ic_room_rank_latter_1);
            } else if (hourRank == 2) {
                ivRank.setImageResource(R.mipmap.ic_room_rank_latter_2);
            } else if (hourRank == 3) {
                ivRank.setImageResource(R.mipmap.ic_room_rank_latter_3);
            } else {
                llRoomRank.setVisibility(View.GONE);
            }
        }
        if (view.getItemDecorationCount() == 0) {
            view.addItemDecoration(new RecyclerView.ItemDecoration() {
                @Override
                public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
                    super.getItemOffsets(outRect, view, parent, state);
                    int position = parent.getChildAdapterPosition(view);
                    if (position > 0) {
                        outRect.left = SizeUtils.dp2px(-6);
                    }
                }
            });
        }
        RoomUserAvatarAdapter adapter = (RoomUserAvatarAdapter) view.getAdapter();
        if (adapter == null) {
            adapter = new RoomUserAvatarAdapter();
            view.setAdapter(adapter);
        }
        adapter.setList(userAvatars);
    }

    private void bindLivePreview(BaseViewHolder viewHolder, ChatRoomListBean data) {
        TXCloudVideoView playerView = viewHolder.getView(R.id.live_preview);
        TXLivePlayer player = playerView.getTag() instanceof TXLivePlayer
                ? (TXLivePlayer) playerView.getTag() : null;
        if (player == null) {
            player = new TXLivePlayer(playerView.getContext());
            player.setConfig(playConfig);
            player.setPlayerView(playerView);
            player.setRenderMode(TXLiveConstants.RENDER_MODE_FULL_FILL_SCREEN);
            player.setMute(true);
            playerView.setTag(player);
            TXLivePlayer finalPlayer = player;
            TXCloudVideoView finalPlayerView = playerView;
            player.setPlayListener(new ITXLivePlayListener() {
                @Override
                public void onPlayEvent(int event, Bundle param) {
                    if (event < 0) {
                        finalPlayerView.post(() -> {
                            finalPlayer.stopPlay(true);
                            finalPlayerView.setTag(R.id.live_preview, null);
                            finalPlayerView.setVisibility(View.GONE);
                        });
                    }
                }

                @Override
                public void onNetStatus(Bundle status) {
                }
            });
        }
        boolean canPreview = data.getDirectType() == 0
                && data.getPreviewType() == 1
                && isValidLiveUrl(data.getLivePullUrl());
        if (!canPreview) {
            playerView.setTag(R.id.live_preview, null);
            player.stopPlay(true);
            playerView.setVisibility(View.GONE);
            return;
        }
        String url = data.getLivePullUrl();
        if (url.equals(playerView.getTag(R.id.live_preview)) && player.isPlaying()) {
            return;
        }

        player.stopPlay(true);
        playerView.setTag(R.id.live_preview, url);
        playerView.setVisibility(VISIBLE);
        int playType = url.contains(".flv")
                ? TXLivePlayer.PLAY_TYPE_LIVE_FLV
                : url.contains(".m3u8")
                ? TXLivePlayer.PLAY_TYPE_LIVE_HLS
                : TXLivePlayer.PLAY_TYPE_LIVE_RTMP;
        player.startLivePlay(url, playType);
    }

    private boolean isValidLiveUrl(String url) {
        if (ObjectUtils.isEmpty(url)) {
            return false;
        }
        try {
            Uri uri = Uri.parse(url);
            String scheme = uri.getScheme();
            String host = uri.getHost();
            return ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)
                    || "rtmp".equalsIgnoreCase(scheme))
                    && !ObjectUtils.isEmpty(host)
                    && !"null".equalsIgnoreCase(host)
                    && !"localhost".equalsIgnoreCase(host)
                    && !"127.0.0.1".equals(host);
        } catch (Exception ignored) {
            return false;
        }
    }

    @Override
    public void onViewRecycled(@NonNull BaseViewHolder holder) {
        View view = holder.itemView.findViewById(R.id.live_preview);
        if (view instanceof TXCloudVideoView) {
            TXCloudVideoView playerView = (TXCloudVideoView) view;
            if (playerView.getTag() instanceof TXLivePlayer) {
                ((TXLivePlayer) playerView.getTag()).stopPlay(true);
            }
            playerView.setTag(R.id.live_preview, null);
            playerView.setVisibility(View.GONE);
        }
        super.onViewRecycled(holder);
    }
}
