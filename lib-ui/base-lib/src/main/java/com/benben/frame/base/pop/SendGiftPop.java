package com.benben.frame.base.pop;

import android.content.Context;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;

import com.alibaba.android.arouter.launcher.ARouter;
import com.benben.dialog.CommonDialog;
import com.benben.frame.base.R;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.bean.CertificationBean;
import com.benben.frame.base.bean.SendGiftBean;
import com.benben.frame.base.databinding.PopSendGiftBinding;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.base.presenter.SendGiftPresenter;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ToastUtils;

import java.util.ArrayList;
import java.util.List;

public class SendGiftPop extends BasePopup implements SendGiftPresenter.SendGiftView {

    private PopSendGiftBinding mBinding;
    private SendGiftPresenter sendGiftPresenter;
    private int pageSize = 8;//每页多少条
    private List<List<SendGiftBean.Records>> mData;
    private SendGiftBean.Records selectGift;

    private String userId;

    public SendGiftPop(Context context, String userId) {
        super(context);
        this.userId = userId;

        setPopupGravity(Gravity.BOTTOM);
        setContentView(createPopupById(R.layout.pop_send_gift));
    }


    @Override
    public void onViewCreated(@NonNull View contentView) {
        super.onViewCreated(contentView);
        mBinding = DataBindingUtil.bind(getContentView());


        sendGiftPresenter = new SendGiftPresenter(ActivityUtils.getTopActivity(), this);


        mBinding.tvSend.setOnClickListener(v -> {


            if (AccountManger.getInstance().getUserInfo().getAdolescentModel() == 1) {
                ToastUtils.showShort("您已开启青少年模式，暂不能送礼物");
                return;
            }

            if (selectGift == null) {
                ToastUtils.showShort("请选择赠送的礼物");
                return;
            }

            String number = mBinding.etNum.getText().toString();
            sendGiftPresenter.sendGift(number, userId, selectGift.getId());


        });


        mBinding.tvRecharge.setOnClickListener(v -> {
            routeActivity(RoutePathCommon.ACTIVITY_RECHARGE);
            dismiss();
        });
    }


    @Override
    public void getGiftList(SendGiftBean sendGiftBean) {
        mData = initData(sendGiftBean);
        initViewpager();
    }

    @Override
    public void sendGift() {
        if (onSendGiftListener != null) {
            String number = mBinding.etNum.getText().toString();
            selectGift.setNumber(number);
            onSendGiftListener.SendGift(selectGift);
            dismiss();
        }
    }

    @Override
    public void geMoneyInfo(String response) {
        mBinding.tvMoney.setText(String.format("%s", response));
    }

    @Override
    public void getCertInfo(CertificationBean response) {
        if (response == null) {
            showAuthentication(-1);
            return;
        }
        showAuthentication(response.getAuditStatus());
    }

    //审核状态：1审核中 2通过 3拒绝
    private void showAuthentication(int auditStatus) {
        switch (auditStatus) {
            case -1:
            case 0:
                AppDialogUtils.showTwoBTDialog("提示", "您当前没有进行实名认证，暂不能发起聊天，是否去认证", "取消", "确定", new CommonDialog.OnClickListener() {
                    @Override
                    public void leftOnClick() {

                    }

                    @Override
                    public void rightOnClick() {
                        ARouter.getInstance().build(RoutePathCommon.ACTIVITY_AUTH_REAL).navigation();
                    }
                });
                break;
            case 1:
                AppDialogUtils.showTwoBTDialog("提示", "您当前实名认证正在审核中，暂不能发起聊天", "取消", "确定", new CommonDialog.OnClickListener() {
                    @Override
                    public void leftOnClick() {

                    }

                    @Override
                    public void rightOnClick() {
                        routeActivity(RoutePathCommon.ACTIVITY_CERTIFICATION_RESULT);
                    }
                });
                break;
            case 2:
                if (selectGift == null) {
                    ToastUtils.showShort("请选择赠送的礼物");
                    return;
                }

                String number = mBinding.etNum.getText().toString();
                sendGiftPresenter.sendGift(number, userId, selectGift.getId());

                break;
            case 3:
                AppDialogUtils.showTwoBTDialog("提示", "您当前的实名认证审核失败，暂不能发起聊天，是否去查看", "取消", "确定", new CommonDialog.OnClickListener() {
                    @Override
                    public void leftOnClick() {

                    }

                    @Override
                    public void rightOnClick() {
                        Bundle bundle = new Bundle();
                        bundle.putString("reason", "");
                        routeActivity(RoutePathCommon.ACTIVITY_CERTIFICATION_RESULT, bundle);
                    }
                });
                break;
        }
    }


    private OnSendGiftListener onSendGiftListener;

    public void setOnSendGiftListener(OnSendGiftListener onSendGiftListener) {
        this.onSendGiftListener = onSendGiftListener;
    }

    public interface OnSendGiftListener {
        void SendGift(SendGiftBean.Records bean);
    }

    private void initViewpager() {
//        HorizontalScrollAdapter scrollAdapter = new HorizontalScrollAdapter(ActivityUtils.getTopActivity(), mData);
//        scrollAdapter.setOnClickListener(new HorizontalScrollAdapter.OnClickListener() {
//            @Override
//            public void onClick() {
//
//            }
//
//            @Override
//            public void onSelectList(List<SendGiftBean.Records> bean) {
//                if (bean.size() == 0) return;
//
//                for (int i = 0; i < bean.size(); i++) {
//                    if (bean.get(i).isChecked()) {
//                        selectGift = bean.get(i);
//                    }
//                }
//            }
//        });
//        mBinding.viewPager.setAdapter(scrollAdapter);
//        mBinding.viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
//            @Override
//            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
//
//            }
//
//            @Override
//            public void onPageSelected(int position) {
//
//            }
//
//            @Override
//            public void onPageScrollStateChanged(int state) {
//
//            }
//        });
//        mBinding.vpGift.setViewPager(mBinding.viewPager, mData.size());
    }

    private List<List<SendGiftBean.Records>> initData(SendGiftBean sendGiftBean) {

        List<SendGiftBean.Records> datas = sendGiftBean.getRecords();

        List<List<SendGiftBean.Records>> maps = new ArrayList<>();

        if (datas.size() > pageSize) {
            int pageNum = datas.size() / pageSize;
            //每页8个，计算viewpage多少页
            for (int i = 0; i < pageNum; i++) {
                int page = (i + 1) * pageSize;
                List<SendGiftBean.Records> PageItems = new ArrayList<>();
                PageItems.clear();
                if (i == 0) {//第一页
                    PageItems = datas.subList(i, page);
                } else {//次页....依次创建分页
                    PageItems = datas.subList(i * pageSize, page);
                }
                maps.add(PageItems);
            }
            int pageYU = datas.size() % pageSize;
            //如果总数整除8有余数，创建最后一页，剩余礼物添加到最后一页
            if (pageYU > 0) {
                List<SendGiftBean.Records> PageItems = new ArrayList<>();
                PageItems.clear();
                PageItems = datas.subList(datas.size() - pageYU, datas.size());
                maps.add(PageItems);
            }
        } else {
            //总数不够8个，默认只创建一页
            List<SendGiftBean.Records> PageItems = new ArrayList<>();
            PageItems.clear();
            PageItems = datas.subList(0, datas.size());
            maps.add(PageItems);
        }
        return maps;
    }
}
