package com.phyl.app.frame.dialog;

import static android.view.View.GONE;
import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;

import android.content.Context;
import android.text.TextUtils;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.SvgaGiftBean;
import com.benben.room.bean.FriendListBean;
import com.benben.room.utils.DressBubblePreviewHelper;
import com.benben.widget.EqualSpacingItemDecoration;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.lxj.xpopup.core.BottomPopupView;
import com.phyl.app.R;
import com.phyl.app.databinding.DialogDressDetailBinding;
import com.phyl.app.frame.ui.mine.adapter.DressPayAdapter;
import com.phyl.app.frame.ui.mine.bean.DressListBean;
import com.tencent.qgame.animplayer.util.ScaleType;

import java.util.List;

/**
 * 装扮详情
 */
public class DressDetailsDialog extends BottomPopupView {

    private final DressListBean response;
    private FriendListBean friendBean;
    private boolean isGive = false;
    private DialogDressDetailBinding mBinding;
    private DressPayAdapter dressPayAdapter;
    private OnGiveFriendClickListener listener;

    public DressDetailsDialog(@NonNull Context context, DressListBean response) {
        super(context);
        this.response = response;
    }

    /**
     * @param context
     * @param response
     * @param isGive   是否是赠送
     */
    public DressDetailsDialog(@NonNull Context context, DressListBean response, boolean isGive, FriendListBean item) {
        super(context);
        this.response = response;
        this.isGive = isGive;
        this.friendBean = item;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.dialog_dress_detail;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = DialogDressDetailBinding.bind(getPopupImplView());
        mBinding.ivClose.setOnClickListener(v -> dismiss());
        mBinding.ivGift.setScaleType(ScaleType.FIT_CENTER);
        initAdapter();
        mBinding.tvShareDress.setOnClickListener(v -> {
            if (listener != null) {
                listener.onGiveFriendClick(response.getId());
            }
        });
        mBinding.tvDressPay.setOnClickListener(v -> {
            DressListBean.PriceList itemSelect = dressPayAdapter.getItemSelect();
            if (ObjectUtils.isNotEmpty(itemSelect)) {
                String priceId = itemSelect.getId();
                listener.onBuyClick(priceId, response.getId(), isGive, ObjectUtils.isNotEmpty(friendBean) ? friendBean.getId() : "");
            }
        });
        initData();
    }

    private void initData() {
        if (response != null) {
            mBinding.tvGiftName.setText(response.getName());
            List<DressListBean.PriceList> priceOptions = response.getPriceList();
            if (ObjectUtils.isNotEmpty(priceOptions)) {
                priceOptions.get(0).setSelect(true);
                dressPayAdapter.setList(priceOptions);
            }
            bindPreview(response);
        }
        if (friendBean != null) {
            String nickname = friendBean.getNickname();
            String avatar = friendBean.getAvatar();
            mBinding.tvShareName.setText(nickname);
            ImageLoader.loadNetImage(mBinding.ivShareAvatar.getContext(), avatar, R.mipmap.ava_default, mBinding.ivShareAvatar);
        }
        mBinding.rlShareUser.setVisibility(isGive ? VISIBLE : GONE);
        mBinding.tvShareDress.setVisibility(isGive ? GONE : VISIBLE);
        mBinding.tvPayTips.setVisibility(isGive ? GONE : VISIBLE);
        mBinding.tvShareTitle.setVisibility(isGive ? VISIBLE : INVISIBLE);
        mBinding.tvDressPay.setText(isGive ? "赠送" : "立即购买");
    }

    private void bindPreview(@NonNull DressListBean item) {
        if (DressBubblePreviewHelper.isChatBubbleDress(item.getDressType())) {
            mBinding.ivGift.stopPlayAnim();
            mBinding.ivGift.setVisibility(GONE);
            mBinding.ivGiftCover.setVisibility(GONE);
            mBinding.bubblePreview.setVisibility(VISIBLE);
            mBinding.bubblePreview.bind(item.getImage(), item.getImageEffects());
            return;
        }
        mBinding.bubblePreview.clearPreview();
        if (TextUtils.isEmpty(item.getImageEffects())) {
            mBinding.ivGift.setVisibility(INVISIBLE);
            mBinding.ivGiftCover.setVisibility(VISIBLE);
            ImageLoader.loadNetImage(getContext(), item.getImage(), R.mipmap.banner_default, mBinding.ivGiftCover);
        } else {
            mBinding.ivGift.setVisibility(VISIBLE);
            mBinding.ivGiftCover.setVisibility(INVISIBLE);
            mBinding.ivGift.loadEffect(new SvgaGiftBean(item.getImageEffects(), item.getEffectsMd5()));
        }
    }

    private void initAdapter() {
        mBinding.recyclerView.addItemDecoration(new EqualSpacingItemDecoration(3, SizeUtils.dp2px(10), false));
        dressPayAdapter = new DressPayAdapter();
        mBinding.recyclerView.setAdapter(dressPayAdapter);
        dressPayAdapter.setOnItemClickListener((adapter, view, position) -> dressPayAdapter.setItemSelect(position));
    }

    public void setOnGiveFriendClickListener(OnGiveFriendClickListener listener) {
        this.listener = listener;
    }

    public void setFriendData(FriendListBean item) {
        this.friendBean = item;
        isGive = true;
        if (friendBean != null) {
            String nickname = friendBean.getNickname();
            String avatar = friendBean.getAvatar();
            mBinding.tvShareName.setText(nickname);
            ImageLoader.loadNetImage(mBinding.ivShareAvatar.getContext(), avatar, R.mipmap.ava_default, mBinding.ivShareAvatar);
        }
        mBinding.rlShareUser.setVisibility(isGive ? VISIBLE : GONE);
        mBinding.tvShareDress.setVisibility(isGive ? GONE : VISIBLE);
        mBinding.tvPayTips.setVisibility(isGive ? GONE : VISIBLE);
        mBinding.tvShareTitle.setVisibility(isGive ? VISIBLE : INVISIBLE);
        mBinding.tvDressPay.setText(isGive ? "赠送" : "立即购买");
    }

    public interface OnGiveFriendClickListener {
        void onGiveFriendClick(String goodsId);

        void onBuyClick(String num, String goodsId, boolean isGive, String othUserIds);
    }
}
