package com.phyl.app.frame.dialog;

import static android.view.View.GONE;
import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;

import android.content.Context;
import android.text.TextUtils;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.SvgaGiftBean;
import com.benben.dialog.CommonDialog;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.UserInfo;
import com.benben.frame.base.manager.AccountManger;
import com.benben.room.utils.DressBubblePreviewHelper;
import com.benben.room.utils.DynamicBubbleEffectsHelper;
import com.phyl.app.frame.ui.mine.bean.MyDressListBean;
import com.phyl.app.R;
import com.phyl.app.databinding.DialogMyDressDetailsBinding;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.BottomPopupView;
import com.tencent.qgame.animplayer.util.ScaleType;

import java.util.HashMap;
import java.util.Map;

/**
 * 我的装扮详情
 */
public class DressMyDetailsDialog extends BottomPopupView {

    private final MyDressListBean item;
    private final int type;
    private int dressType;
    private com.phyl.app.databinding.DialogMyDressDetailsBinding mBinding;
    private OnDressStatusListener listener;

    public DressMyDetailsDialog(@NonNull Context context, MyDressListBean item, int type, int dressType) {
        super(context);
        this.item = item;
        this.type = type;
        this.dressType = dressType;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.dialog_my_dress_details;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = DialogMyDressDetailsBinding.bind(getPopupImplView());
        mBinding.ivClose.setOnClickListener(v -> dismiss());
        mBinding.ivGift.setScaleType(ScaleType.FIT_CENTER);
        mBinding.tvImplDress.setOnClickListener(v -> {
            if (item != null) {
                int isAttired = item.getIsWear();
                String knapsackId = item.getKnapsackId();
                if (isAttired == 1) {
                    cancelDressPop(knapsackId);
                } else {
                    if (type != 5) {
                        addDressPop(knapsackId);
                        return;
                    }
//                    if (item.getIsWorn() == 1){
//                        addDressPop(knapsackId);
//                    }else{
//                        showInputNameplateDialog(knapsackId);
//                    }
                    showInputNameplateDialog(knapsackId);
                }
            }
        });
        initData();
    }

    private void showInputNameplateDialog(String knapsackId) {
        InputNameplateDialog inputNameplateDialog = new InputNameplateDialog(getContext());
        new XPopup.Builder(getContext()).asCustom(inputNameplateDialog).show();
        inputNameplateDialog.setOnInputNameplateListener(nameplate -> {
            bindDress(knapsackId, nameplate);
        });
    }

    private void cancelDressPop(String knapsackId) {
        AppDialogUtils.showTwoBTDialog("", "确认取消当前装扮吗", "取消", "确认", new CommonDialog.OnClickListener() {
            @Override
            public void leftOnClick() {

            }

            @Override
            public void rightOnClick() {
                cancelDress(knapsackId);
            }
        });
    }

    private void addDressPop(String knapsackId) {
        AppDialogUtils.showTwoBTDialog("", "确认佩戴当前装扮吗？", "取消", "确认", new CommonDialog.OnClickListener() {
            @Override
            public void leftOnClick() {

            }

            @Override
            public void rightOnClick() {
                bindDress(knapsackId, "");
            }
        });
    }

    private void initData() {
        if (item != null) {
            int isAttired = item.getIsWear();
            String endTime = item.getEndTime();
            String goodsName = item.getName();
            String goodsImage = item.getImage();
            int remainingDays = item.getDuration();

            int previewDressType = dressType != -1 ? dressType : item.getDressType();
            if (DressBubblePreviewHelper.isChatBubbleDress(previewDressType)) {
                mBinding.ivGift.stopPlayAnim();
                mBinding.ivGift.setVisibility(GONE);
                mBinding.ivGiftCover.setVisibility(GONE);
                mBinding.bubblePreview.setVisibility(VISIBLE);
                mBinding.bubblePreview.bind(goodsImage, item.getImageEffects());
            } else if (TextUtils.isEmpty(item.getImageEffects())) {
                mBinding.bubblePreview.clearPreview();
                mBinding.ivGift.setVisibility(INVISIBLE);
                mBinding.ivGiftCover.setVisibility(VISIBLE);
                ImageLoader.loadNetImage(getContext(), goodsImage, R.mipmap.banner_default, mBinding.ivGiftCover);
            } else {
                mBinding.bubblePreview.clearPreview();
                mBinding.ivGiftCover.setVisibility(INVISIBLE);
                mBinding.ivGift.setVisibility(VISIBLE);
                mBinding.ivGift.loadEffect(new SvgaGiftBean(item.getImageEffects(), item.getEffectsMd5()));
            }
            mBinding.tvDressName.setText(goodsName);
            mBinding.tvEndTime.setText(remainingDays == -1 ? "永久" : ObjectUtils.isNotEmpty(endTime) ? String.format("%s 到期", endTime) : "");

            if (isAttired == 1) {
                mBinding.tvImplDress.setText("取消装扮");
                mBinding.tvImplDress.setTextColor(ColorUtils.getColor(R.color.white));
                mBinding.tvImplDress.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.shape_363636_22radius));
            } else {
                mBinding.tvImplDress.setText("装扮");
                mBinding.tvImplDress.setTextColor(ColorUtils.getColor(R.color.color_063A52));
                mBinding.tvImplDress.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.shape_main_22radius));
            }
        }
    }

    private void cancelDress(String id) {
        Map<String, Object> params = new HashMap<>();
        int cancelType = -1;
        //类型（1.礼物，2.座驾，3.个性装扮，4.靓号，5.铭牌，6.个人主页）
        //类型（1.座驾，2.头像框，3.聊天气泡，4.发言光圈，5.靓号，6.铭牌，7.个人主页）
        switch (type) {
            case 2:
                cancelType = 1;
                break;
            case 3:
                switch (dressType) {
                    case 1:
                        cancelType = 2;
                        break;
                    case 2:
                        cancelType = 3;
                        break;
                    case 3:
                        cancelType = 4;
                        break;
                }
                break;
            case 4:
                cancelType = 5;
                break;
            case 5:
                cancelType = 6;
                break;
            case 6:
                cancelType = 7;
                break;
        }
        params.put("type", cancelType);
        ProRequest.get(ActivityUtils.getTopActivity()).setLoading(true)
                .setUrl(BaseRequestApi.URL_USER_KNAPSACK_CANCEL_OUTFIT_CARD)
                .addParams(params).build().getAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        syncLocalChatBubble(false);
                        if (listener != null) {
                            listener.onDressStatus(0);
                        }
                        dismiss();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    private void bindDress(String knapsackId, String nameplate) {
        Map<String, Object> params = new HashMap<>();
        params.put("knapsackId", knapsackId);
        if (type == 5) {
            params.put("nameplateName", nameplate);
        }
        ProRequest.get(ActivityUtils.getTopActivity()).setLoading(true)
                .setUrl(BaseRequestApi.URL_USER_KNAPSACK_BINDING_OUTFIT_CARD)
                .addParams(params).build().getAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        syncLocalChatBubble(true);
                        if (listener != null) {
                            listener.onDressStatus(1);
                        }
                        dismiss();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    /**
     * 佩戴/取消后立刻写入本地资料，否则公屏仍读旧的 chatBubbleImage/Effects，
     * 且 CDN 随机文件名无法从 image 推导 zip。
     */
    private void syncLocalChatBubble(boolean wearing) {
        if (item == null) {
            return;
        }
        int previewDressType = dressType != -1 ? dressType : item.getDressType();
        if (!DressBubblePreviewHelper.isChatBubbleDress(previewDressType)) {
            return;
        }
        UserInfo info = AccountManger.getInstance().getUserInfo();
        if (wearing) {
            info.setChatBubbleImage(item.getImage());
            // 普通气泡无动效时必须写成空，清掉「当前佩戴」旧 zip，避免新消息错挂
            String effects = item.getImageEffects();
            info.setChatBubbleEffects(ObjectUtils.isNotEmpty(effects) ? effects : "");
            // 写入 bubble→effects 缓存；有特效的旧底图映射保留，历史公屏消息仍能显示四角
            DynamicBubbleEffectsHelper.rememberBubbleEffects(
                    item.getImage(),
                    ObjectUtils.isNotEmpty(effects) ? effects : ""
            );
        } else {
            info.setChatBubbleImage("");
            info.setChatBubbleEffects("");
        }
        AccountManger.getInstance().setUserInfo(info);
    }

    public void setOnDressStatusListener(OnDressStatusListener listener) {
        this.listener = listener;
    }

    public interface OnDressStatusListener {
        void onDressStatus(int status);

    }
}
