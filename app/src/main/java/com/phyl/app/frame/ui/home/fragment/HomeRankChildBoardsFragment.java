package com.phyl.app.frame.ui.home.fragment;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.phyl.app.R;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.manager.AccountManger;
import com.phyl.app.databinding.FragmentHomeRankChildBoardsBinding;
import com.phyl.app.frame.ui.home.fragment.adapter.HomeRankChildAdapter;
import com.phyl.app.frame.ui.home.fragment.adapter.HomeRankChildTradeAdapter;
import com.benben.frame.user.activity.UserDetailsActivity;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.bean.RankingTradeBean;
import com.benben.room.bean.RoomRankingBean;
import com.benben.widget.UserDetailsLabelView;
import com.blankj.utilcode.util.ObjectUtils;
import com.example.family_lib.activity.FamilyMineActivity;
import com.example.family_lib.activity.FamilyMineRoomActivity;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 创建日期   2024/12/27 19:07
 *
 * @author bcai
 * @类说明
 */
public class HomeRankChildBoardsFragment extends BaseMVPFragment<FragmentHomeRankChildBoardsBinding> implements OnRefreshLoadMoreListener {
    private HomeRankChildAdapter homeRankChildAdapter;
    private HomeRankChildTradeAdapter homeRankChildTradeAdapter;
    private int type = 0;
    private int kind = 0;
    private final Handler handler = new Handler(Looper.getMainLooper());

    public static HomeRankChildBoardsFragment newInstances(int po, int type) {
        Bundle args = new Bundle();
        HomeRankChildBoardsFragment fragment = new HomeRankChildBoardsFragment();
        args.putInt("type", type);
        args.putInt("kind", po);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_home_rank_child_boards;
    }

    @Override
    protected void onInitView() {
        type = getArguments().getInt("type", 0);
        kind = getArguments().getInt("kind", 0);
        initView();
        initAdapter();
        mBinding.refreshLayout.setEnableRefresh(false);
        mBinding.refreshLayout.setEnableLoadMore(false);
        if (type == 4) {
            mBinding.userDetailsLabelFirst.setVisibility(View.GONE);
            mBinding.userDetailsLabelSecond.setVisibility(View.GONE);
            mBinding.userDetailsLabelThird.setVisibility(View.GONE);
        } else {
            mBinding.userDetailsLabelFirst.setVisibility(View.VISIBLE);
            mBinding.userDetailsLabelSecond.setVisibility(View.VISIBLE);
            mBinding.userDetailsLabelThird.setVisibility(View.VISIBLE);
        }
        if (type == 3) {
            startDownTime();
        }
        request();
    }

    private void startDownTime() {
        handler.removeCallbacksAndMessages(null);
        if (mBinding == null || getView() == null) {
            return;
        }
        mBinding.llDownTime.setVisibility(View.VISIBLE);
        // 获取当前时间
        Calendar now = Calendar.getInstance();

        // 获取本周最后一天（周日）
        long lastDayOfWeek = getWeekEndTime(now);

        // 计算时间差（毫秒）
        long differenceMillis = Math.max(0L, lastDayOfWeek - now.getTimeInMillis());

        // 转换为天数、小时数、分钟数、秒数
        long days = differenceMillis / (24 * 60 * 60 * 1000);
        long hours = (differenceMillis % (24 * 60 * 60 * 1000)) / (60 * 60 * 1000);
        long minutes = (differenceMillis % (60 * 60 * 1000)) / (60 * 1000);
        long seconds = (differenceMillis % (60 * 1000)) / 1000;

        // 更新 UI
        String timeDifference = getString(R.string.rank_week_countdown, days, hours, minutes, seconds);
        mBinding.tvDownTime.setText(timeDifference);
        // 每秒更新一次
        // 递归调用以更新时间
        handler.postDelayed(this::startDownTime, 1000);
    }

    static long getWeekEndTime(Calendar now) {
        Calendar lastDayOfWeek = (Calendar) now.clone();
        // 直接定位接下来的周日，避免以周日为每周首日时多算一周。
        int daysUntilSunday = (Calendar.SUNDAY - now.get(Calendar.DAY_OF_WEEK) + 7) % 7;
        lastDayOfWeek.add(Calendar.DAY_OF_MONTH, daysUntilSunday);
        // 设置时间为当天的 23:59:59
        lastDayOfWeek.set(Calendar.HOUR_OF_DAY, 23);
        lastDayOfWeek.set(Calendar.MINUTE, 59);
        lastDayOfWeek.set(Calendar.SECOND, 59);
        lastDayOfWeek.set(Calendar.MILLISECOND, 0);
        return lastDayOfWeek.getTime().getTime();
    }

    private void request() {
        if (type == 4) {
            rankingFamily();
        } else {
            rankingList();
        }
    }

    private void initView() {
        mBinding.llDownTime.setVisibility(type == 3 ? View.VISIBLE : View.GONE);
        boolean isCharm = type == 2 || (type == 3 && kind == 1);
        mBinding.tvUserRankTitle.setText(type == 4 ? R.string.rank_wealth_value
                : isCharm ? R.string.rank_charm_value : R.string.rank_contribution_value);
    }

    private void clearTopRanks() {
        TextView[] texts = {mBinding.tvUserNameFirst, mBinding.tvUserNameSecond,
                mBinding.tvUserNameThird, mBinding.tvWealthValue1, mBinding.tvWealthValue2,
                mBinding.tvWealthValue3, mBinding.tvTitle1, mBinding.tvTitle2, mBinding.tvTitle3};
        for (TextView text : texts) {
            text.setText(null);
        }
        ImageView[] avatars = {mBinding.imgTop1, mBinding.imgTop2, mBinding.imgTop3};
        for (ImageView avatar : avatars) {
            ImageLoader.loadLocalImage(avatar.getContext(), avatar, R.mipmap.ava_default, R.mipmap.ava_default);
        }
        mBinding.ivSexFirst.setVisibility(View.GONE);
        mBinding.ivSexSecond.setVisibility(View.GONE);
        mBinding.ivSexThird.setVisibility(View.GONE);
        mBinding.userDetailsLabelFirst.refreshItems(new ArrayList<>());
        mBinding.userDetailsLabelSecond.refreshItems(new ArrayList<>());
        mBinding.userDetailsLabelThird.refreshItems(new ArrayList<>());
        mBinding.ivAvatarFrameOne.setOnClickListener(null);
        mBinding.ivAvatarFrame2.setOnClickListener(null);
        mBinding.ivAvatarFrame3.setOnClickListener(null);
        mBinding.llWeekStart.setVisibility(View.GONE);
    }

    static <T> List<T> getRanksAfterPodium(List<T> ranks) {
        if (ranks == null) {
            return new ArrayList<>();
        }
        return new ArrayList<>(ranks.subList(Math.min(3, ranks.size()), ranks.size()));
    }

    private void initAdapter() {
        if (type != 4) {
            homeRankChildAdapter = new HomeRankChildAdapter(type, kind);
            homeRankChildAdapter.setOnItemClickListener((adapter, view, position) -> {
                RoomRankingBean.RankListDTO item = homeRankChildAdapter.getItem(position);
                Bundle bundle = new Bundle();
                bundle.putString("userId", item.getId());
                routeActivity(RoutePathCommon.ACTIVITY_USER_DETAILS, bundle);
            });
            mBinding.rvList.setAdapter(homeRankChildAdapter);
        } else {
            homeRankChildTradeAdapter = new HomeRankChildTradeAdapter();
            homeRankChildTradeAdapter.setOnItemClickListener((adapter, view, position) -> {
                RankingTradeBean.RankListDTO item = homeRankChildTradeAdapter.getItem(position);
                String id = item.getId();
                Bundle bundle1 = new Bundle();
                bundle1.putString("mFamilyId", id);
                if (id.equals(AccountManger.getInstance().getUserInfo().getUnionId())) {
                    if (AccountManger.getInstance().getUserInfo().getUnionType() == 3) {
                        //会员
                        openActivity(FamilyMineRoomActivity.class, bundle1);
                    } else {
                        //主播  管理员
                        openActivity(FamilyMineActivity.class, bundle1);
                    }
                } else {
                    openActivity(FamilyMineRoomActivity.class, bundle1);
                }
            });
            mBinding.rvList.setAdapter(homeRankChildTradeAdapter);
        }
    }

    @Override
    protected void onEvent() {

    }

    @Override
    public void onLoadMore(@NonNull RefreshLayout refreshLayout) {

    }

    @Override
    public void onRefresh(@NonNull RefreshLayout refreshLayout) {
        request();
    }

    @Override
    public void onResume() {
        super.onResume();
        if (isDataInitiated && type == 3) {
            startDownTime();
        }
    }

    @Override
    public void onPause() {
        handler.removeCallbacksAndMessages(null);
        super.onPause();
    }

    @Override
    public void onDestroyView() {
        handler.removeCallbacksAndMessages(null);
        super.onDestroyView();
    }

    /**
     * 财富魅力值周星排行榜
     */
    private void rankingList() {
        Map<String, Object> params = new HashMap<>();
        params.put("type", type);
        if (type == 3) {
            params.put("weekKind", kind);
        } else {
            params.put("kind", kind);
        }
        ProRequest.get(mActivity).setUrl(BaseRequestApi.URL_RANKING_LIST)
                .addParams(params)
                .build()
                .getAsync(new ICallback<RoomRankingBean>() {
                    @Override
                    public void onSuccess(RoomRankingBean response) {
                        if (response != null && mBinding != null && getView() != null) {
                            clearTopRanks();
                            List<RoomRankingBean.RankListDTO> rankList = response.getRankList();
                            if (rankList == null) {
                                rankList = new ArrayList<>();
                            }
                            String userId = response.getUserId();
                            mBinding.clContent.setVisibility(ObjectUtils.isNotEmpty(userId) ? View.VISIBLE : View.GONE);
                            if (ObjectUtils.isNotEmpty(userId)) {
                                String userAvatar = response.getUserAvatar();
                                ImageLoader.loadNetImage(mBinding.ivAvatar.getContext(), userAvatar, com.benben.room.R.mipmap.ava_default, mBinding.ivAvatar);
                                mBinding.tvNickName.setText(response.getUserName());
                                int rank = response.getRank();
                                mBinding.tvNoRanking.setVisibility(rank <= 0 ? View.VISIBLE : View.INVISIBLE);
                                mBinding.tvRanking.setVisibility(rank > 3 ? View.VISIBLE : View.INVISIBLE);
                                mBinding.tvRanking.setText(String.format("%02d", rank));
                                mBinding.tvRankingNum.setText(response.getIntegralNum());
                                if (rank >= 1 && rank <= 3) {
                                    mBinding.ivRanking.setVisibility(View.VISIBLE);
                                    switch (rank) {
                                        case 1:
                                            mBinding.ivRanking.setImageResource(com.benben.room.R.mipmap.img_ranking_top1);
                                            break;
                                        case 2:
                                            mBinding.ivRanking.setImageResource(com.benben.room.R.mipmap.img_ranking_top2);
                                            break;
                                        case 3:
                                            mBinding.ivRanking.setImageResource(com.benben.room.R.mipmap.img_ranking_top3);
                                            break;
                                    }
                                } else {
                                    mBinding.ivRanking.setVisibility(View.INVISIBLE);
                                }
                            }
                            String title = "";
                            if (type == 1) {
                                title = getString(R.string.rank_contribution);
                            } else if (type == 2) {
                                title = getString(R.string.rank_charm);
                            } else if (type == 3) {
                                if (kind == 1) {
                                    title = getString(R.string.rank_charm);
                                } else {
                                    title = getString(R.string.rank_contribution);
                                }
                            }
                            List<RoomRankingBean.RankListDTO> rankListDTOS;
                            if (type == 3) {
                                rankListDTOS = ObjectUtils.isEmpty(response.getLastRankList()) ? new ArrayList<>() : response.getLastRankList();
                            } else {
                                rankListDTOS = ObjectUtils.isEmpty(rankList) ? new ArrayList<>() : rankList.subList(0, Math.min(rankList.size(), 3));
                            }
                            for (int i = 0; i < Math.min(3, rankListDTOS.size()); i++) {
                                RoomRankingBean.RankListDTO rankListDTO = rankListDTOS.get(i);
                                String name = rankListDTO.getNickname();
                                String integralNum = rankListDTO.getRankIntegralNum();
                                int sex = rankListDTO.getSex();
                                String peerageImage = rankListDTO.getPeerageImage();
                                String charmImage = rankListDTO.getCharmImage();
                                String wealthImage = rankListDTO.getWealthImage();
                                ArrayList<UserDetailsLabelView.LabelItem> objects = new ArrayList<>();
                                if (ObjectUtils.isNotEmpty(peerageImage)) {
                                    objects.add(new UserDetailsLabelView.LabelItem(false, true, peerageImage));
                                }
                                if (ObjectUtils.isNotEmpty(charmImage)) {
                                    objects.add(new UserDetailsLabelView.LabelItem(false, true, charmImage));
                                }
                                if (ObjectUtils.isNotEmpty(wealthImage)) {
                                    objects.add(new UserDetailsLabelView.LabelItem(false, true, wealthImage));
                                }
                                switch (i) {
                                    case 0:
                                        mBinding.tvUserNameFirst.setText(name);
                                        mBinding.tvWealthValue1.setText(integralNum);
                                        mBinding.ivSexFirst.setVisibility(sex > 0 ? View.VISIBLE : View.GONE);
                                        mBinding.ivSexFirst.setImageResource(sex == 2 ? R.mipmap.ic_sex_woman : R.mipmap.ic_sex_man);
                                        ImageLoader.loadNetImage(mBinding.imgTop1.getContext(), rankListDTO.getAvatar(), R.mipmap.ava_default, mBinding.imgTop1);
                                        mBinding.userDetailsLabelFirst.refreshItems(objects);
                                        mBinding.ivAvatarFrameOne.setOnClickListener(v -> UserDetailsActivity.start(v.getContext(), rankListDTO.getId(), -1));
                                        mBinding.llWeekStart.setVisibility(type == 3 ? View.VISIBLE : View.GONE);
                                        mBinding.tvTitle1.setText(title);
                                        break;
                                    case 1:
                                        mBinding.tvUserNameSecond.setText(name);
                                        mBinding.tvWealthValue2.setText(integralNum);
                                        mBinding.ivSexSecond.setVisibility(sex > 0 ? View.VISIBLE : View.GONE);
                                        mBinding.ivSexSecond.setImageResource(sex == 2 ? R.mipmap.ic_sex_woman : R.mipmap.ic_sex_man);
                                        ImageLoader.loadNetImage(mBinding.imgTop2.getContext(), rankListDTO.getAvatar(), R.mipmap.ava_default, mBinding.imgTop2);
                                        mBinding.userDetailsLabelSecond.refreshItems(objects);
                                        mBinding.ivAvatarFrame2.setOnClickListener(v -> UserDetailsActivity.start(v.getContext(), rankListDTO.getId(), -1));
                                        mBinding.tvTitle2.setText(title);
                                        break;
                                    case 2:
                                        mBinding.tvUserNameThird.setText(name);
                                        mBinding.tvWealthValue3.setText(integralNum);
                                        mBinding.ivSexThird.setVisibility(sex > 0 ? View.VISIBLE : View.GONE);
                                        mBinding.ivSexThird.setImageResource(sex == 2 ? R.mipmap.ic_sex_woman : R.mipmap.ic_sex_man);
                                        ImageLoader.loadNetImage(mBinding.imgTop3.getContext(), rankListDTO.getAvatar(), R.mipmap.ava_default, mBinding.imgTop3);
                                        mBinding.userDetailsLabelThird.refreshItems(objects);
                                        mBinding.ivAvatarFrame3.setOnClickListener(v -> UserDetailsActivity.start(v.getContext(), rankListDTO.getId(), -1));
                                        mBinding.tvTitle3.setText(title);
                                        break;
                                }
                            }
                            homeRankChildAdapter.setList(type == 3
                                    ? new ArrayList<>(rankList) : getRanksAfterPodium(rankList));
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });

    }

    /**
     * 公会排行榜
     */
    private void rankingFamily() {
        Map<String, Object> params = new HashMap<>();
        params.put("kind", kind);
        ProRequest.get(mActivity).setUrl(BaseRequestApi.URL_RANKING_LIST_UNION)
                .addParams(params)
                .build()
                .getAsync(new ICallback<RankingTradeBean>() {
                    @Override
                    public void onSuccess(RankingTradeBean response) {
                        if (response != null && mBinding != null && getView() != null) {
                            clearTopRanks();
                            List<RankingTradeBean.RankListDTO> rankList = response.getRankList();
                            if (rankList == null) {
                                rankList = new ArrayList<>();
                            }
                            String userId = response.getUnionId();
                            mBinding.clContent.setVisibility(ObjectUtils.isNotEmpty(userId) ? View.VISIBLE : View.GONE);
                            if (ObjectUtils.isNotEmpty(userId)) {
                                String userAvatar = response.getUnionAvatar();
                                ImageLoader.loadNetImage(mBinding.ivAvatar.getContext(), userAvatar, com.benben.room.R.mipmap.ava_default, mBinding.ivAvatar);
                                mBinding.tvNickName.setText(response.getUnionName());
                                int rank = response.getRank();
                                mBinding.tvNoRanking.setVisibility(rank <= 0 ? View.VISIBLE : View.INVISIBLE);
                                mBinding.tvRanking.setVisibility(rank > 3 ? View.VISIBLE : View.INVISIBLE);
                                mBinding.tvRanking.setText(String.format("%02d", rank));
                                mBinding.tvRankingNum.setText(response.getRankIntegralNum());
                                if (rank >= 1 && rank <= 3) {
                                    mBinding.ivRanking.setVisibility(View.VISIBLE);
                                    switch (rank) {
                                        case 1:
                                            mBinding.ivRanking.setImageResource(com.benben.room.R.mipmap.img_ranking_top1);
                                            break;
                                        case 2:
                                            mBinding.ivRanking.setImageResource(com.benben.room.R.mipmap.img_ranking_top2);
                                            break;
                                        case 3:
                                            mBinding.ivRanking.setImageResource(com.benben.room.R.mipmap.img_ranking_top3);
                                            break;
                                    }
                                } else {
                                    mBinding.ivRanking.setVisibility(View.INVISIBLE);
                                }
                            }
                            if (ObjectUtils.isNotEmpty(rankList)) {
                                List<RankingTradeBean.RankListDTO> rankListDTOS = rankList.subList(0, Math.min(rankList.size(), 3));

                                for (int i = 0; i < rankListDTOS.size(); i++) {
                                    RankingTradeBean.RankListDTO rankListDTO = rankListDTOS.get(i);
                                    String name = rankListDTO.getName();
                                    String integralNum = rankListDTO.getRankIntegralNum();
                                    switch (i) {
                                        case 0:
                                            mBinding.tvTitle1.setText(R.string.rank_wealth);
                                            ImageLoader.loadNetImage(mBinding.imgTop1.getContext(), rankListDTO.getAvatar(), R.mipmap.ava_default, mBinding.imgTop1);
                                            mBinding.tvUserNameFirst.setText(name);
                                            mBinding.tvWealthValue1.setText(integralNum);
                                            mBinding.ivAvatarFrameOne.setOnClickListener(v -> {
                                                String id = rankListDTO.getId();
                                                Bundle bundle1 = new Bundle();
                                                bundle1.putString("mFamilyId", id);
                                                if (id.equals(AccountManger.getInstance().getUserInfo().getUnionId())) {
                                                    if (AccountManger.getInstance().getUserInfo().getUnionType() == 3) {
                                                        //会员
                                                        openActivity(FamilyMineRoomActivity.class, bundle1);
                                                    } else {
                                                        //主播  管理员
                                                        openActivity(FamilyMineActivity.class, bundle1);
                                                    }
                                                } else {
                                                    openActivity(FamilyMineRoomActivity.class, bundle1);
                                                }
                                            });
                                            break;
                                        case 1:
                                            mBinding.tvTitle2.setText(R.string.rank_wealth);

                                            ImageLoader.loadNetImage(mBinding.imgTop2.getContext(), rankListDTO.getAvatar(), R.mipmap.ava_default, mBinding.imgTop2);
                                            mBinding.tvUserNameSecond.setText(name);
                                            mBinding.tvWealthValue2.setText(integralNum);

                                            mBinding.ivAvatarFrame2.setOnClickListener(v -> {
                                                String id = rankListDTO.getId();
                                                Bundle bundle1 = new Bundle();
                                                bundle1.putString("mFamilyId", id);
                                                if (id.equals(AccountManger.getInstance().getUserInfo().getUnionId())) {
                                                    if (AccountManger.getInstance().getUserInfo().getUnionType() == 3) {
                                                        //会员
                                                        openActivity(FamilyMineRoomActivity.class, bundle1);
                                                    } else {
                                                        //主播  管理员
                                                        openActivity(FamilyMineActivity.class, bundle1);
                                                    }
                                                } else {
                                                    openActivity(FamilyMineRoomActivity.class, bundle1);
                                                }
                                            });
                                            break;
                                        case 2:
                                            mBinding.tvTitle3.setText(R.string.rank_wealth);
                                            ImageLoader.loadNetImage(mBinding.imgTop3.getContext(), rankListDTO.getAvatar(), R.mipmap.ava_default, mBinding.imgTop3);
                                            mBinding.tvUserNameThird.setText(name);
                                            mBinding.tvWealthValue3.setText(integralNum);
                                            mBinding.ivAvatarFrame3.setOnClickListener(v -> {
                                                String id = rankListDTO.getId();
                                                Bundle bundle1 = new Bundle();
                                                bundle1.putString("mFamilyId", id);
                                                if (id.equals(AccountManger.getInstance().getUserInfo().getUnionId())) {
                                                    if (AccountManger.getInstance().getUserInfo().getUnionType() == 3) {
                                                        //会员
                                                        openActivity(FamilyMineRoomActivity.class, bundle1);
                                                    } else {
                                                        //主播  管理员
                                                        openActivity(FamilyMineActivity.class, bundle1);
                                                    }
                                                } else {
                                                    openActivity(FamilyMineRoomActivity.class, bundle1);
                                                }
                                            });
                                            break;
                                    }
                                }
                            }
                            homeRankChildTradeAdapter.setList(getRanksAfterPodium(rankList));
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });

    }
}
