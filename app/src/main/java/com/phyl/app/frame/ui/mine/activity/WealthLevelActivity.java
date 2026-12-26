package com.phyl.app.frame.ui.mine.activity;

import android.graphics.Color;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.ArrayMap;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.basecommon.common.BigDecimalUtils;
import com.benben.basecommon.imageload.ImageLoader;
import com.phyl.app.R;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.manager.AccountManger;
import com.phyl.app.databinding.ActivityWealthLevelBinding;
import com.benben.dialog.TipsDialog;
import com.phyl.app.frame.ui.mine.adapter.WealthLevelAdapter;
import com.phyl.app.frame.ui.mine.bean.WealthDetailsBean;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.lxj.xpopup.XPopup;

import java.util.Map;

/**
 * 财富等级
 */
@Route(path = RoutePathCommon.ACTIVITY_WEALTH_LEVEL)
public class WealthLevelActivity extends BaseMVPActivity<ActivityWealthLevelBinding> {

    private WealthLevelAdapter mAdapter;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_wealth_level;
    }

    @Override
    protected void onInitView() {
        initAdapter();
        userConsumeLevel();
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
        mAdapter = new WealthLevelAdapter();
        mBinding.recyclerView.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                WealthDetailsBean.EquitiesListDTO item = mAdapter.getItem(position);
                String message = item.getMessage();
                TipsDialog tipsDialog = new TipsDialog(view.getContext(), message,"特权说明");
                new XPopup.Builder(view.getContext()).asCustom(tipsDialog).show();
            }
        });
    }

    @Override
    protected void onEvent() {

    }

    private void userConsumeLevel() {
        Map<String, Object> params = new ArrayMap<>();
        mPresenter.addPost2(BaseRequestApi.URL_WEALTH_LEVEL, params, new ICallback<WealthDetailsBean>() {
            @Override
            public void onSuccess(WealthDetailsBean response) {
                ImageLoader.loadNetImage(WealthLevelActivity.this, AccountManger.getInstance().getUserInfo().getAvatar(), mBinding.ivUserAvatar);
                if (ObjectUtils.isNotEmpty(response)) {
                    String image = response.getImage();
                    ImageLoader.loadNetImage(WealthLevelActivity.this, image, mBinding.ivWealthTag);
                    String consumeNum = response.getConsumeNum();
                    String countNum = response.getCountNum();
                    int consumeLevel = response.getConsumeLevel();
                    int nextLevel = response.getNextLevel();
                    int needNum = response.getNeedNum();
                    String levelTag = "财富值：" + consumeNum + "/" + countNum;
                    SpannableStringBuilder spannableStringBuilder = SpannableStringBuilder.valueOf(levelTag);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FF903E")), 4, levelTag.length(), SpannableStringBuilder.SPAN_INCLUSIVE_EXCLUSIVE);
                    mBinding.tvWealthValue.setText(spannableStringBuilder);
                    mBinding.tvLevelLeft.setText(String.format("LV%s", consumeLevel));
                    mBinding.tvLevelRight.setText(String.format("LV%s", nextLevel));
                    mBinding.tvNextLevel.setText(String.format("差%s升下一级", needNum));
                    double div = 100;
                    if (BigDecimalUtils.compare(countNum,"0") ==1) {
                        div = BigDecimalUtils.div(consumeNum, countNum).doubleValue() * 100;
                    }
                    mBinding.progress.setProgress((int) div);
                    mAdapter.setList(response.getEquitieList());
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }
}
