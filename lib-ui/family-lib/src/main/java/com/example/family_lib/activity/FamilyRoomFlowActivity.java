package com.example.family_lib.activity;

import android.content.Context;
import android.content.Intent;
import android.view.View;

import com.benben.adapter.ListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.example.family_lib.R;
import com.example.family_lib.adapter.FamilyRoomFlowDetailsAdapter;
import com.example.family_lib.bean.FamilyRoomDetailsBean;
import com.example.family_lib.databinding.ActivityFamilyRoomFlowBinding;
import com.lxj.xpopup.XPopup;

import java.util.ArrayList;
import java.util.List;

/**
 * 房间流水详情
 */
public class FamilyRoomFlowActivity extends BaseMVPActivity<ActivityFamilyRoomFlowBinding> {

    private FamilyRoomFlowDetailsAdapter familyRoomFlowDetailsAdapter;
    private int type = 0;
    private int pageNum;
    private String directId;

    public static void start(Context context, String directoryId) {
        Intent starter = new Intent(context, FamilyRoomFlowActivity.class);
        starter.putExtra("directId", directoryId);
        context.startActivity(starter);
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_family_room_flow;
    }

    @Override
    protected void onInitView() {
        directId = getIntent().getStringExtra("directId");
        mBinding.llTime.setOnClickListener(v -> new XPopup.Builder(mActivity)
                .hasShadowBg(false)
                .isDarkTheme(false)
                .atView(mBinding.llTime)
                .asAttachList(new String[]{"全部", "本日", "本周", "上周", "本月", "上月"}
                        , new int[]{}, (position, text) -> {
                            type = position;
                            pageNum = 1;
                            getRoomFlowList();
                        }).show());
        initAdapter();
    }

    private void initAdapter() {
        familyRoomFlowDetailsAdapter = new FamilyRoomFlowDetailsAdapter();
        mBinding.recyclerView.setAdapter(familyRoomFlowDetailsAdapter);
        getRoomFlowList();
    }

    @Override
    protected void onEvent() {

    }

    private void getRoomFlowList() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("directId", directId)
                .addParam("pageNum", pageNum)
                .addParam("pageSize", 10)
                .addParam("type", type)
                .setUrl(BaseRequestApi.URL_UNION_ROOM_BILL_LIST)
                .build()
                .getAsync(new ICallback<ListBean<FamilyRoomDetailsBean>>() {
                    @Override
                    public void onSuccess(ListBean<FamilyRoomDetailsBean> response) {
                        List<FamilyRoomDetailsBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        List<FamilyRoomDetailsBean> data = new ArrayList<>();
                        for (FamilyRoomDetailsBean row : rows) {
                            String createDate = row.getCreateDate();
                            FamilyRoomDetailsBean time = new FamilyRoomDetailsBean();
                            time.setCreateDate(createDate);
                            data.add(time);
                            List<FamilyRoomDetailsBean.BudgetListDTO> budgetList = row.getBudgetList();
                            if (ObjectUtils.isNotEmpty(budgetList)) {
                                for (FamilyRoomDetailsBean.BudgetListDTO budgetListDTO : budgetList) {
                                    FamilyRoomDetailsBean familyRoomDetailsBean = new FamilyRoomDetailsBean();
                                    familyRoomDetailsBean.setBudgetListDTO(budgetListDTO);
                                    data.add(familyRoomDetailsBean);
                                }
                            }
                        }
                        if (pageNum == 1) {
                            mBinding.noData.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                            familyRoomFlowDetailsAdapter.setList(data);
                        } else {
                            familyRoomFlowDetailsAdapter.addData(data);
                        }
                        if (rows.size() >= 10) {
                            mBinding.refreshLayout.setEnableLoadMore(true);
                        } else {
                            mBinding.refreshLayout.finishLoadMoreWithNoMoreData();
                        }
                        mBinding.refreshLayout.finishRefresh();
                        mBinding.refreshLayout.finishLoadMore();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        mBinding.refreshLayout.finishRefresh();
                        mBinding.refreshLayout.finishLoadMore();
                    }
                });
    }
}
