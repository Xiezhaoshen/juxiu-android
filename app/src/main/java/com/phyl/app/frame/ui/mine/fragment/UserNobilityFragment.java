package com.phyl.app.frame.ui.mine.fragment;

import android.graphics.Rect;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.dialog.TipsDialog;
import com.phyl.app.R;
import com.benben.frame.base.commonRequest.AgreementUtils;
import com.benben.frame.base.manager.AccountManger;
import com.phyl.app.databinding.FragmentUserNobilityBinding;
import com.phyl.app.frame.ui.mine.activity.ModifyKingNameActivity;
import com.phyl.app.frame.ui.mine.adapter.UserNobilityAdapter;
import com.phyl.app.frame.ui.mine.bean.UserNobilityBean;
import com.benben.frame.wallet.activity.OrderPayActivity;
import com.benben.mvp.BaseMVPFragment;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.lxj.xpopup.XPopup;

/**
 * 创建日期   2025/3/25 20:42
 *
 * @author bcai
 * @类说明
 */
public class UserNobilityFragment extends BaseMVPFragment<FragmentUserNobilityBinding> {
    private UserNobilityAdapter mAdapter;
    private UserNobilityBean mNobilityBean;

    public static UserNobilityFragment newInstance(UserNobilityBean type) {
        Bundle args = new Bundle();
        args.putSerializable("type", type);
        UserNobilityFragment fragment = new UserNobilityFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_user_nobility;
    }

    @Override
    protected void onInitView() {
        mNobilityBean = (UserNobilityBean) getArguments().getSerializable("type");
        int length = "开通前请阅读并同意".length();
        SpannableStringBuilder spannableStringBuilder = SpannableStringBuilder.valueOf("");
        spannableStringBuilder.append("开通前请阅读并同意");
        spannableStringBuilder.append("《爵位服务说明协议》");
        ClickableSpan clickableSpan = new ClickableSpan() {

            @Override
            public void onClick(@NonNull View view) {
                AgreementUtils.getConfig(mActivity, "爵位服务说明协议", 50);
            }

            @Override
            public void updateDrawState(@NonNull TextPaint ds) {
                super.updateDrawState(ds);
                ds.setUnderlineText(false);
            }
        };
        spannableStringBuilder.setSpan(clickableSpan, length, length + "《爵位服务说明协议》".length(), SpannableStringBuilder.SPAN_INCLUSIVE_EXCLUSIVE);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(ColorUtils.getColor(R.color.main_color)), length, length + "《爵位服务说明协议》".length(), SpannableStringBuilder.SPAN_INCLUSIVE_EXCLUSIVE);
        mBinding.tvContent.setText(spannableStringBuilder);
        mBinding.tvContent.setMovementMethod(LinkMovementMethod.getInstance());
        initAdapter();
        setData();
    }

    private void setData() {
        ImageLoader.loadNetImage(mActivity, mNobilityBean.getUserAvatar(), mBinding.ivHeader);
        // 爵位勋章：imageEffects 强制 VAP，失败回落 image
        // ViewPager 多页常驻：先按可见性开关，避免多路 AnimView 同时抢解码器
        mBinding.ivUserLevel.setPlaybackEnabled(getUserVisibleHint());
        mBinding.ivUserLevel.bindEffects(
                mNobilityBean.getImageEffects(), mNobilityBean.getImage(), false);
        mBinding.tvPrice.setText("¥" + mNobilityBean.getPrice() + "/月");


        mBinding.tvUserName.setText(mNobilityBean.getUserName());

        if (mNobilityBean.getIsKing() == 1) {
            mBinding.ivEdit.setVisibility(View.VISIBLE);
        } else {
            mBinding.ivEdit.setVisibility(View.GONE);
        }

        if (mNobilityBean.getIsBuy() == 1) {
            mBinding.tvUserLevel.setText("已开通");
            mBinding.tvSubmit.setText("立即续费");
            mBinding.tvUserLevel.setText("到期时间：" + mNobilityBean.getExpireTime());
            mBinding.tvIsFirst.setText("续费");
            mBinding.tvDesc.setText("开通&续费立返爵位开通价值80%的星币");
        } else {
            mBinding.tvSubmit.setText("开通" + mNobilityBean.getName());
            mBinding.tvIsFirst.setText("开通");
            mBinding.tvUserLevel.setText("当前爵位未开通");
            mBinding.tvDesc.setText("开通&续费立返爵位开通价值80%的星币");
        }
    }

    @Override
    protected void onEvent() {
        mBinding.ivEdit.setOnClickListener(view -> {
            Bundle bundle = new Bundle();
            bundle.putInt("kingDegreeNum", mNobilityBean.getKingDegreeNum());
            bundle.putString("name", mNobilityBean.getName());
            bundle.putString("money", mNobilityBean.getPrice());
            bundle.putString("id", mNobilityBean.getId());
            openActivity(ModifyKingNameActivity.class, bundle);
        });
        mBinding.llAgree.setOnClickListener(view -> mBinding.ivCheck.setSelected(!mBinding.ivCheck.isSelected()));
        mBinding.tvSubmit.setOnClickListener(v -> {
            if (AccountManger.getInstance().getUserInfo().getAdolescentModel() == 1) {
                ToastUtils.showShort("青少年模式已开启，暂不能使用该功能");
                return;
            }
            if (!mBinding.ivCheck.isSelected()) {
                ToastUtils.showShort("请先阅读并同意爵位服务协议");
                return;
            }
            //	类型（1.星币充值，2.RMB修改性别，3.购买爵位）
            OrderPayActivity.toIntent(mActivity, mNobilityBean.getPrice(), mNobilityBean.getId(), 3);
        });

    }

    private void initAdapter() {
        mBinding.recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() {
            @Override
            public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
                int position = parent.getChildLayoutPosition(view);
                int column = position % 3; // 每行3个项目
                outRect.left = column * SizeUtils.dp2px(15) / 3; // 左侧间距
                outRect.right = SizeUtils.dp2px(15) - (column + 1) * SizeUtils.dp2px(15) / 3; // 右侧间距
                if (position >= 3) { // 排除第一行
                    outRect.top = SizeUtils.dp2px(12); // 上侧间距
                }
                outRect.bottom = SizeUtils.dp2px(12); // 下侧间距
            }
        });
        mAdapter = new UserNobilityAdapter();
        mBinding.recyclerView.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                UserNobilityBean.EquitieListBean item = mAdapter.getItem(position);
                String message = item.getDetail();
                TipsDialog tipsDialog = new TipsDialog(view.getContext(), message, item.getTitle());
                new XPopup.Builder(view.getContext()).asCustom(tipsDialog).show();
            }
        });

        mAdapter.setNewInstance(mNobilityBean.getEquitieList());
    }

    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (mBinding != null) {
            mBinding.ivUserLevel.setPlaybackEnabled(isVisibleToUser);
        }
    }

    @Override
    public void onDestroyView() {
        if (mBinding != null) {
            mBinding.ivUserLevel.clear();
        }
        super.onDestroyView();
    }
}
