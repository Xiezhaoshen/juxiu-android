package com.tencent.qcloud.tuikit.tuichat.gift;

import android.os.Bundle;
import android.util.Log;

import androidx.viewpager.widget.ViewPager;

import com.benben.bean.RoomGiftListBean;

import com.benben.mvp.BaseMVPFragment;

import com.blankj.utilcode.util.ActivityUtils;
import com.tencent.qcloud.tuikit.tuichat.R;
import com.tencent.qcloud.tuikit.tuichat.databinding.FragmentRoomSendGift1Binding;

import java.util.ArrayList;
import java.util.List;

//房间 赠送礼物
public class RoomSendGiftFragment extends BaseMVPFragment<FragmentRoomSendGift1Binding> implements RoomSendGiftPresenter.RoomSendGiftView {

    private static final String KEY_FLAG = "gift_type";
    private String mGiftType = "0";//1鲜花 2背包
    private RoomSendGiftPresenter mPresenter;
    private List<List<RoomGiftListBean.RecordsBean>> mData;
    private List<RoomGiftListBean.RecordsBean> mList;

    private OnClickListener onClickListener;
    private String giftId;
    private HorizontalScrollAdapter scrollAdapter;

    public void setOnClickListener(OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_room_send_gift1;
    }
    private boolean isVisible;
    @Override
    protected void onInitView() {
        mGiftType = getArguments().getString(KEY_FLAG);
        giftId = getArguments().getString("id");
        mPresenter = new RoomSendGiftPresenter(getContext(), this);

        onVisible();
    }

    @Override
    public void onResume() {
        super.onResume();
        isVisible = true;
    }

    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (!isVisibleToUser){
            onHidden();
        }
    }




    private void onHidden() {
        if (mData != null && mData.size() > 0){
            for (int i = 0;i<mData.size();i++){
                for (int z = 0;z < mData.get(i).size();z++){
                    mData.get(i).get(z).setSelect(false);
                    mData.get(i).get(z).setNumber(0);
                }
            }
            setData();
        }
    }


    @Override
    public void onPause() {
        super.onPause();

    }



    private void onVisible() {
        // 在这里处理 Fragment 可见时的逻辑
        mData = new ArrayList<>();
        mList = new ArrayList<>();

        if ("-1".equals(giftId)) {
            mPresenter.roomGiftBoxRequest();
        } else {
            mPresenter.roomGiftListRequest(giftId);
        }
    }

    @Override
    protected void onEvent() {

    }

    public void setGiftNumber(String  number) {

        scrollAdapter.setGiftNumber(number);
    }

    public interface OnClickListener {
        void onClick();

        void onSelectList(String id, String name, String mallImage, String svgaImage, String type, String goodsNum);
    }

    public static RoomSendGiftFragment get(String flag, String room_id, String id) {
        RoomSendGiftFragment fragment = new RoomSendGiftFragment();
        Bundle b = new Bundle();
        b.putString(KEY_FLAG, flag);
        b.putString("room_id", room_id);
        b.putString("id",id);
        fragment.setArguments(b);
        return fragment;
    }


    @Override
    public void roomGiftListRequest(RoomGiftListBean response) {
        if (response.getRows() == null) return;
        if (response.getRows().size() == 0) return;
        initData(response);

    }

    private void initData(RoomGiftListBean response) {
        int pageCount = getPageCount(response.getRows().size());
        mData.clear();
        mList.clear();
        mList.addAll(response.getRows());

        for (int i = 0; i < pageCount; i++) {
            if (mList.size() >= (8 * (i + 1))) {
                List<RoomGiftListBean.RecordsBean> dataBeans = mList.subList(0 + (8 * i), (8 * (i + 1)));
                mData.add(dataBeans);
            } else {
                List<RoomGiftListBean.RecordsBean> dataBeans = mList.subList(0 + (8 * i), mList.size());
                mData.add(dataBeans);
            }
        }
        setData();
    }

    private void setData() {
        scrollAdapter = new HorizontalScrollAdapter(ActivityUtils.getTopActivity(), mData, Integer.parseInt(mGiftType), getArguments().getString("room_id"));
        scrollAdapter.setOnClickListener(new HorizontalScrollAdapter.OnClickListener() {
            @Override
            public void onClick() {
                if (onClickListener != null) {
                    onClickListener.onClick();
                }
            }

            @Override
            public void onSelectList(List<RoomGiftListBean.RecordsBean> bean) {
                if (bean.size() == 0) return;

                for (int i = 0; i < bean.size(); i++) {
                    if (bean.get(i).isSelect()) {
                        if (onClickListener != null) {
                            //道具类型（1-VIP卡 2-静态礼物 3-动态礼物 4-头像框）
                            if ("3".equals(bean.get(i).getType() + "") || "4".equals(bean.get(i).getType() + "")) {
                                // 特效礼物
                                onClickListener.onSelectList(bean.get(i).getId() + "", bean.get(i).getGoodsName(), bean.get(i).getGoodsImage(), bean.get(i).getImageEffects(), mGiftType,bean.get(i).getGoodsNum());
                            } else if ("1".equals(bean.get(i).getType() + "")) {
                                onClickListener.onSelectList(bean.get(i).getId() + "", bean.get(i).getGoodsName(), bean.get(i).getGoodsImage(), bean.get(i).getImageEffects(), mGiftType,bean.get(i).getGoodsNum());
                            } else {
                                // 静态礼物
                                onClickListener.onSelectList(bean.get(i).getId() + "", bean.get(i).getGoodsName(), bean.get(i).getGoodsImage(), bean.get(i).getImageEffects(), mGiftType,bean.get(i).getGoodsNum());
                            }
                        }
                    }
                }
            }
        });
        mBinding.viewPager.setAdapter(scrollAdapter);
        mBinding.vpGift.setViewPager(mBinding.viewPager, mData.size());
        mBinding.viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
                Log.e("ywh","position----"+position);
                scrollAdapter.setCurrentPosition(position);
            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });
    }

    public int getPageCount(int size) {
        if (size % 8 == 0) {
            return size / 8;
        } else {
            return size / 8 + 1;
        }
    }

}