package com.phyl.app.frame.ui.mine.activity;

import android.graphics.Rect;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.bean.BannerItemBean;
import com.benben.dialog.CommonDialog;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.base.utils.AuditVersionHelper;
import com.benben.frame.wallet.activity.RechargeActivity;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.bean.FriendListBean;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.lxj.xpopup.XPopup;
import com.phyl.app.R;
import com.phyl.app.databinding.ActivityDressCenterNewBinding;
import com.phyl.app.frame.bean.DressHomeListBean;
import com.phyl.app.frame.bean.DressHomeMultiBean;
import com.phyl.app.frame.dialog.DressDetailsDialog;
import com.phyl.app.frame.dialog.SearchFriendDialog;
import com.phyl.app.frame.ui.mine.adapter.DressHomeAdapter;
import com.phyl.app.frame.ui.mine.bean.DressListBean;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 新版装扮中心
 */
public class DressHomeActivity extends BaseMVPActivity<ActivityDressCenterNewBinding> implements DressDetailsDialog.OnGiveFriendClickListener, SearchFriendDialog.OnGiveClickListener {

    private DressHomeAdapter mAdapter;
    private DressDetailsDialog dressDetailsDialog;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_dress_center_new;
    }

    @Override
    protected void onResume() {
        super.onResume();
        userExtend();
    }

    @Override
    protected void onInitView() {
        initAdapter();
        getGoodsList();
        // 审核版隐藏充值入口（下游为微信/支付宝）
        AuditVersionHelper.check(isAudit ->
                mBinding.tvRecharge.setVisibility(isAudit ? View.GONE : View.VISIBLE));
    }

    private void initAdapter() {
        mAdapter = new DressHomeAdapter(mBinding.getLifecycleOwner(), goodsListDTO -> {
//            dressDetailsDialog = new DressDetailsDialog(DressHomeActivity.this, goodsListDTO, false, null);
//            dressDetailsDialog.setOnGiveFriendClickListener(DressHomeActivity.this);
//            new XPopup.Builder(mBinding.getRoot().getContext()).moveUpToKeyboard(false).asCustom(dressDetailsDialog).show();
        });
        mBinding.recyclerView.setAdapter(mAdapter);
        mBinding.refreshLayout.setEnableLoadMore(false);
        mBinding.refreshLayout.setOnRefreshListener(refreshLayout -> getGoodsList());
        mBinding.recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() {
            @Override
            public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
                super.getItemOffsets(outRect, view, parent, state);
                if (mBinding.recyclerView.getChildAdapterPosition(view) == mAdapter.getItemCount() - 1) {
                    outRect.bottom = SizeUtils.dp2px(12);
                }
            }
        });
        mBinding.tvRecharge.setOnClickListener(view -> openActivity(RechargeActivity.class));
    }

    @Override
    protected void onEvent() {
        mBinding.bar.setOnRightClick(() -> openActivity(MyDressActivity.class));
    }

    private void getGoodsList() {
        ProRequest.get(this).setUrl(BaseRequestApi.URL_DRESS_HOME).build().getAsync(new ICallback<List<DressHomeListBean>>() {
            @Override
            public void onSuccess(List<DressHomeListBean> response) {
                if (response == null) {
                    response = new ArrayList<>();
                }
                List<DressHomeMultiBean> multiBeans = new ArrayList<>();
                DressHomeMultiBean bannerMultiBean = new DressHomeMultiBean();
                bannerMultiBean.setBannerList(new ArrayList<>());
                bannerMultiBean.setItemType(DressHomeAdapter.TYPE_DRESS_BANNER);
                multiBeans.add(bannerMultiBean);
                DressHomeMultiBean dressHomeMultiBean = new DressHomeMultiBean();
                dressHomeMultiBean.setClassList(response);
                dressHomeMultiBean.setItemType(DressHomeAdapter.TYPE_DRESS_CLASS);
                multiBeans.add(dressHomeMultiBean);
                for (DressHomeListBean dressHomeListBean : response) {
                    DressHomeMultiBean dressHomeMultiBean1 = new DressHomeMultiBean();
                    String type = dressHomeListBean.getType();
                    List<DressListBean> goodsList = dressHomeListBean.getGoodsList();
                    if (goodsList == null) {
                        continue;
                    }
                    dressHomeMultiBean1.setGoods(goodsList);
                    dressHomeMultiBean1.setType(dressHomeListBean.getType());
                    dressHomeMultiBean1.setItemType(DressHomeAdapter.TYPE_DRESS_CONTENT);
                    dressHomeMultiBean1.setTypeImage(dressHomeListBean.getTypeImage());
                    dressHomeMultiBean1.setTypeName(dressHomeListBean.getTypeName());
                    dressHomeMultiBean1.setDressType(dressHomeListBean.getDressType());
                    multiBeans.add(dressHomeMultiBean1);
                }
                mAdapter.setList(multiBeans);
                getBannerData();
                mBinding.refreshLayout.finishRefresh();
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
                mBinding.refreshLayout.finishRefresh();
            }
        });
    }

    @Override
    public void onGiveFriendClick(String goodsId) {
        SearchFriendDialog searchFriendDialog = new SearchFriendDialog(this, goodsId);
        searchFriendDialog.setOnGiveClickListener(this);
        new XPopup.Builder(this).moveUpToKeyboard(false).asCustom(searchFriendDialog).show();
    }

    @Override
    public void onBuyClick(String num, String goodsId, boolean isGive, String othUserIds) {
        if (isGive) {
            giveDress(num, goodsId, othUserIds);
        } else {
            buyDress(num, goodsId);
        }
    }

    private void giveDress(String priceId, String goodsId, String othUserIds) {
        Map<String, Object> params = new HashMap<>();
        params.put("goodsId", goodsId);
        params.put("priceId", priceId);
        params.put("toUserId", othUserIds);
        mPresenter.addGet2(BaseRequestApi.URL_GOODS_BUY_GOODS_GIVE_GIFT, params, new ICallback<Object>() {
            @Override
            public void onSuccess(Object response) {
                if (dressDetailsDialog != null) {
                    dressDetailsDialog.dismiss();
                }

                AppDialogUtils.showOneBTDialog("提示", "赠送成功~", "确认", false, new CommonDialog.OnClickListener() {
                    @Override
                    public void leftOnClick() {

                    }

                    @Override
                    public void rightOnClick() {

                    }
                });
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    private void buyDress(String priceId, String goodsId) {
        Map<String, Object> params = new HashMap<>();
        params.put("goodsId", goodsId);
        params.put("priceId", priceId);
        mPresenter.addGet2(BaseRequestApi.URL_GOODS_BUY_GOODS, params, new ICallback<Object>() {
            @Override
            public void onSuccess(Object response) {
                if (dressDetailsDialog != null) {
                    dressDetailsDialog.dismiss();
                }
                AppDialogUtils.showOneBTDialog("提示", "成功兑换装扮", "确认", false, new CommonDialog.OnClickListener() {
                    @Override
                    public void leftOnClick() {

                    }

                    @Override
                    public void rightOnClick() {

                    }
                });

            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    @Override
    public void onGiveClick(FriendListBean item, String goodeId) {
        if (item == null) {
            return;
        }
        if (dressDetailsDialog != null && dressDetailsDialog.isShow()) {
            dressDetailsDialog.setFriendData(item);
        }
    }

    private void userExtend() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.URL_USER_EXTEND_DETAIL)
                .addParam("toUserId", AccountManger.getInstance().getUserInfo().getUserId())
                .build().getAsync(new ICallback<Map<String, String>>(false) {
                    @Override
                    public void onSuccess(Map<String, String> response) {
                        String integralNum = ObjectUtils.isEmpty(response.get("integralNum")) ? "0" : response.get("integralNum");
                        mBinding.tvGoldCount.setText(integralNum);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    public void getBannerData() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.URL_BANNER_LIST)
                .addParam("place", 5)
                .build().getAsync(new ICallback<List<BannerItemBean>>(false) {
                    @Override
                    public void onSuccess(List<BannerItemBean> list) {
                        if (list == null) {
                            list = new ArrayList<>();
                        }
                        if (!list.isEmpty()) {
                            for (BannerItemBean record : list) {
                                String image = record.getImage();
                                record.setType(0);
                                record.setImage(image);
                            }
                        }
                        mAdapter.setDataByType(DressHomeAdapter.TYPE_DRESS_BANNER, list);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }
}
