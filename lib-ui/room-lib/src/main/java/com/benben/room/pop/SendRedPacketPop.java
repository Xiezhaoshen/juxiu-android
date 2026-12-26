package com.benben.room.pop;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.GridLayoutManager;

import com.benben.basecommon.common.BigDecimalUtils;
import com.benben.room.R;
import com.benben.room.adapter.SendRedMoneyAdapter;
import com.benben.room.adapter.SendRedNumAdapter;
import com.benben.room.bean.SendRedNumBean;
import com.benben.room.databinding.PopSendRedPacketBinding;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.lxj.xpopup.XPopup;
import com.tencent.qcloud.tuikit.tuichat.gift.GiftNumberCustomPop;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 发红包
 */
public class SendRedPacketPop extends PopupWindow {

    private Activity mContext;
    private PopSendRedPacketBinding mBinding;

    private String[] redNum = {"1", "5", "10", "自定义"};
    private String[] redMoney = {"1", "5", "10", "自定义"};
    private String[] downTimes = {"1分钟", "3分钟", "5分钟"};
    private List<SendRedNumBean> redMoneyList;
    private SendRedMoneyAdapter sendRedMoneyAdapter;
    private SendRedNumAdapter sendRedNumAdapter;
    private List<SendRedNumBean> redNumList;
    private String downTime = "5";//倒计时时间
    private int redMode;  //	红包类型 0-拼手气红包 1-口令红包
    private OnSendRedPacketListener onSendRedPacketListener;

    public SendRedPacketPop(Activity context) {
        this.mContext = context;
        initView();
        initData();
        initClick();
    }

    private void initClick() {
        mBinding.ivClose.setOnClickListener(v -> dismiss());
        mBinding.llMode.setOnClickListener(v -> {
            SendRedPacketModePop sendRedPacketModePop = new SendRedPacketModePop(mContext, redMode);
            sendRedPacketModePop.showPopupWindow();
            sendRedPacketModePop.setSendRedPacketModeListener(type -> {
                redMode = type;
                if (type == 0) {
                    mBinding.tvMode.setText("拼手气红包");
                    mBinding.llPassword.setVisibility(View.GONE);
                } else {
                    mBinding.tvMode.setText("口令红包");
                    mBinding.llPassword.setVisibility(View.VISIBLE);
                }
            });
        });
        mBinding.llDown.setOnClickListener(v -> {
            SingleColumnPop singleColumnPop = new SingleColumnPop(v.getContext(), "倒计时", Arrays.asList(downTimes));
            singleColumnPop.setChooseProvinceListener(content -> {
                mBinding.tvDownTime.setText(String.format("%s", content));
                content = content.replace("分钟", "");
                downTime = content;
            });
            new XPopup.Builder(v.getContext()).enableDrag(false).asCustom(singleColumnPop).show();
        });
        mBinding.tvSendRedPacket.setOnClickListener(v -> {
            if (onSendRedPacketListener != null) {
                SendRedNumBean sendRedMoneyBean = sendRedMoneyAdapter.getChecked();
                SendRedNumBean sendRedNumBean = sendRedNumAdapter.getChecked();
                String redPassword = "";
                if (redMode == 1) {
                    if (ObjectUtils.isEmpty(mBinding.tvPassword.getText())) {
                        ToastUtils.showShort("请输入红包口令");
                        return;
                    }
                    redPassword = mBinding.tvPassword.getText().toString();
                }
                if (ObjectUtils.isNotEmpty(sendRedMoneyBean) && ObjectUtils.isNotEmpty(sendRedNumBean)) {
                    String num = sendRedNumBean.getContent();
                    String money = sendRedMoneyBean.getContent();
                    if (BigDecimalUtils.compare(money, num) == -1) {
                        ToastUtils.showShort("红包金额必须大于等于红包数量");
                        return;
                    }
                    onSendRedPacketListener.onSendRedPacket(SendRedPacketPop.this, sendRedMoneyBean.getContent(), sendRedNumBean.getContent(), String.valueOf(redMode), redPassword, downTime, "");
                }
            }
        });
    }

    private void initData() {
        setRedNum();
        setRedMoney();
        setSendTotalMoney();
    }

    private void setRedMoney() {
        mBinding.rvRedMoney.setLayoutManager(new GridLayoutManager(mContext, 4));
        sendRedMoneyAdapter = new SendRedMoneyAdapter();
        mBinding.rvRedMoney.setAdapter(sendRedMoneyAdapter);

        redMoneyList = new ArrayList<>();
        for (int i = 0; i < redMoney.length; i++) {
            SendRedNumBean sendRedNumBean = new SendRedNumBean(redMoney[i], false);
            redMoneyList.add(sendRedNumBean);
        }
        redMoneyList.get(0).setChecked(true);
        sendRedMoneyAdapter.setList(redMoneyList);

        sendRedMoneyAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (position == redMoneyList.size() - 1) {
                showCustom(2);
            } else {
                resetNum(redMoneyList);
                redMoneyList.get(position).setChecked(true);
                sendRedMoneyAdapter.setList(redMoneyList);
                setSendTotalMoney();
            }
        });
    }

    private void showCustom(int type) {
        GiftNumberCustomPop customRedPacketPop = new GiftNumberCustomPop(ActivityUtils.getTopActivity());
        customRedPacketPop.showAtLocation(mContext.getWindow().getDecorView(), Gravity.CENTER, 0, 0);
        customRedPacketPop.setGiftNumberCustomListener(number -> {
            SendRedNumBean sendRedNumBean = new SendRedNumBean(number, true);
            if (type == 1) {
                resetNum(redNumList);
                redNumList.set(redNumList.size() - 1, sendRedNumBean);
                sendRedNumAdapter.setList(redNumList);
            } else {
                resetNum(redMoneyList);
                redMoneyList.set(redMoneyList.size() - 1, sendRedNumBean);
                sendRedMoneyAdapter.setList(redMoneyList);
            }
            setSendTotalMoney();
        });
    }

    private void resetNum(List<SendRedNumBean> list) {
        for (int i = 0; i < list.size(); i++) {
            list.get(i).setChecked(false);
        }
    }

    private void setRedNum() {
        mBinding.rvRedNum.setLayoutManager(new GridLayoutManager(mContext, 4));
        sendRedNumAdapter = new SendRedNumAdapter();
        mBinding.rvRedNum.setAdapter(sendRedNumAdapter);

        redNumList = new ArrayList<>();
        for (int i = 0; i < redNum.length; i++) {
            SendRedNumBean sendRedNumBean = new SendRedNumBean(redNum[i], false);
            redNumList.add(sendRedNumBean);
        }
        redNumList.get(0).setChecked(true);

        sendRedNumAdapter.setList(redNumList);

        sendRedNumAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position == redNumList.size() - 1) {
                    showCustom(1);
                } else {
                    resetNum(redNumList);
                    redNumList.get(position).setChecked(true);
                    sendRedNumAdapter.setList(redNumList);
                    setSendTotalMoney();
                }
            }
        });
    }

    public void initView() {
        View view = LayoutInflater.from(mContext).inflate(R.layout.pop_send_red_packet, null);
        mBinding = DataBindingUtil.bind(view);
        // 导入布局
        this.setContentView(view);
        //防止事件穿透，但是会点击外部消失
        setFocusable(true);
        // 设置宽高自适应
        this.setWidth(WindowManager.LayoutParams.MATCH_PARENT);
        this.setHeight(WindowManager.LayoutParams.WRAP_CONTENT);
        //默认不可点击外部
        this.setOutsideTouchable(false);
        final ColorDrawable dw = new ColorDrawable(0x0000000);
        setBackgroundDrawable(dw);

        setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
        setInputMethodMode(PopupWindow.INPUT_METHOD_NEEDED);
    }

    public void show() {
        if (!isShowing()) {
            setBackground(0.7f);
            showAtLocation(mContext.getWindow().getDecorView(), Gravity.BOTTOM, 0, 0);
        }
    }

    @Override
    public void dismiss() {
        super.dismiss();
        setBackground(1);
    }

    private void setBackground(float alpha) {
        WindowManager.LayoutParams lp1 = mContext.getWindow().getAttributes();
        lp1.alpha = alpha;
        mContext.getWindow().setAttributes(lp1);
    }

    /**
     * 计算总玫瑰数量
     */
    private void setSendTotalMoney() {
        SendRedNumBean sendRedMoneyBean = sendRedMoneyAdapter.getChecked();
        SendRedNumBean sendRedNumBean = sendRedNumAdapter.getChecked();
        if (sendRedMoneyBean != null && sendRedNumBean != null) {
            String money = sendRedMoneyBean.getContent();
            mBinding.tvSendRedPacket.setText(String.format("发红包  /  %s星币", money));
        } else {
            mBinding.tvSendRedPacket.setText("发红包  /  0星币");
        }
    }

    public void setOnSendRedPacketListener(OnSendRedPacketListener onSendRedPacketListener) {
        this.onSendRedPacketListener = onSendRedPacketListener;
    }

    public interface OnSendRedPacketListener {
        void onSendRedPacket(PopupWindow popupWindow, String amount, String peopleNum, String type, String command, String countdown, String exclusiveUserId);
    }
}
