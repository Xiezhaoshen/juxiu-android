package com.phyl.app.frame.ui.mine.fragment;

import android.graphics.Rect;
import android.os.Bundle;
import android.util.ArrayMap;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.basecommon.common.BigDecimalUtils;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.dialog.CommonDialog;
import com.benben.dialog.TipsDialog;
import com.phyl.app.R;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.commonRequest.AgreementUtils;
import com.phyl.app.databinding.FragmentMyLevelWealthBinding;
import com.phyl.app.frame.ui.mine.adapter.WealthLevelAdapter;
import com.phyl.app.frame.ui.mine.bean.WealthDetailsBean;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.noHttp.core.ICallback;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.lxj.xpopup.XPopup;

import java.util.Map;

/**
 * 创建日期   2025/3/18 20:11
 *
 * @author bcai
 * @类说明
 */
public class MyLevelWealthFragment extends BaseMVPFragment<FragmentMyLevelWealthBinding> {
    private WealthLevelAdapter mAdapter;

    public static MyLevelWealthFragment newInstance(int type) {
        Bundle args = new Bundle();
        args.putInt("type", type);
        MyLevelWealthFragment fragment = new MyLevelWealthFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_my_level_wealth;
    }

    @Override
    protected void onInitView() {
        initAdapter();
        userConsumeLevel();
        getClearPrivileges();
    }


    @Override
    protected void onEvent() {
        mBinding.ivClose.setOnClickListener(v -> {
            AppDialogUtils.showTwoBTDialog("提示",
                    "确定清除财富值吗", "取消",
                    "确定",
                    new CommonDialog.OnClickListener() {
                        @Override
                        public void leftOnClick() {

                        }

                        @Override
                        public void rightOnClick() {
                            clearNum();
                        }
                    });
        });
        mBinding.llLevelUp.setOnClickListener(v -> {
            AgreementUtils.getConfig(mActivity, "如何获得财富值", 37);
        });
    }

    private void clearNum() {
        Map<String, Object> params = new ArrayMap<>();
        mPresenter.addGet2(BaseRequestApi.URL_WEALTH_LEVEL_CLEAR_WEALTH_LEVEL, params, new ICallback<String>() {
            @Override
            public void onSuccess(String response) {
                ToastUtils.showShort("清除成功");
                mBinding.clWealth.setVisibility(View.GONE);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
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
        mAdapter = new WealthLevelAdapter();
        mBinding.recyclerView.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                WealthDetailsBean.EquitiesListDTO item = mAdapter.getItem(position);
                String message = item.getMessage();
                TipsDialog tipsDialog = new TipsDialog(view.getContext(), message, "特权说明");
                new XPopup.Builder(view.getContext()).asCustom(tipsDialog).show();
            }
        });
    }

    private void getClearPrivileges() {
        Map<String, Object> params = new ArrayMap<>();
        mPresenter.addPost2(BaseRequestApi.URL_WEALTH_LEVEL_CLEAR, params, new ICallback<String>() {
            @Override
            public void onSuccess(String response) {
                if (response.equals("0")) {
                    mBinding.ivClose.setVisibility(View.GONE);
                } else {
                    mBinding.ivClose.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    private void userConsumeLevel() {
        Map<String, Object> params = new ArrayMap<>();
        mPresenter.addGet2(BaseRequestApi.URL_WEALTH_LEVEL, params, new ICallback<WealthDetailsBean>() {
            @Override
            public void onSuccess(WealthDetailsBean response) {
                if (ObjectUtils.isNotEmpty(response)) {
                    mBinding.clWealth.setVisibility(View.VISIBLE);
                    String image = response.getImage();
                    if (ObjectUtils.isNotEmpty(image)) {
                        ImageLoader.loadNetImage(mActivity, image, mBinding.ivUserLevel);
                    }
                    mBinding.tvWealthTag.setText(ObjectUtils.isNotEmpty(response.getName()) ? response.getName() : "暂无等级");


//                    String levelTag = "财富值：" + consumeNum + "/" + countNum;
//                    SpannableStringBuilder spannableStringBuilder = SpannableStringBuilder.valueOf(levelTag);
//                    spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FF903E")), 4, levelTag.length(), SpannableStringBuilder.SPAN_INCLUSIVE_EXCLUSIVE);
                    mBinding.tvWealthValue.setText("当前财富值：" + response.getWealthNum() + "");

                    int consumeLevel = response.getMinMum();
                    int nextLevel = response.getMaxMum();
                    int needNum = response.getGapMaxMum();
                    mBinding.tvLevelLeft.setText(String.format("%s", consumeLevel));
                    mBinding.tvLevelRight.setText(String.format("%s", nextLevel));
                    mBinding.tvNextLevel.setText(String.format("差%s升下一级", needNum));

                    int consumeNum = response.getWealthNum() - response.getMinMum();
                    int countNum = response.getMaxMum() - response.getMinMum();

                    double div = 0;
                    if (countNum != 0) {
                        div = BigDecimalUtils.div(consumeNum, countNum) * 100;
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
