package com.phyl.app.frame.ui.message;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.phyl.app.R;
import com.benben.frame.base.app.BaseRequestApi;
import com.phyl.app.databinding.ActivityMessageBinding;
import com.phyl.app.frame.ui.message.adapter.MessageAdapter;
import com.phyl.app.frame.ui.message.bean.SystemMessageBean;
import com.phyl.app.frame.ui.message.pop.FamilyInvitePop;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.example.family_lib.FamilyRequestApi;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/3/25
 * Time: 16:21
 * 项目名称：base-demo
 * 类名称：系统消息
 */
public class SystemMessageActivity extends BaseMVPActivity<ActivityMessageBinding> implements OnRefreshLoadMoreListener {

    private int page = 1;
    private MessageAdapter mAdapter;
    /** 0=系统消息 6=公会消息 */
    private int msgType = 0;

    /**
     * 打开消息列表。
     * @param type 0=系统消息 6=公会消息
     */
    public static void start(android.content.Context context, int type) {
        android.content.Intent intent = new android.content.Intent(context, SystemMessageActivity.class);
        intent.putExtra("msgType", type);
        context.startActivity(intent);
    }

    private List<SystemMessageBean.Records> dataList = new ArrayList<>();

    @Override
    protected int onLayoutId() {
        return R.layout.activity_message;
    }

    @Override
    protected void onInitView() {
        msgType = getIntent().getIntExtra("msgType", 0);
        mBinding.toolbar.setTitleText(msgType == 6 ? "公会消息" : "系统消息");
        initAdapter();
        getList();
    }

    private void initAdapter() {
        mBinding.srlRefresh.setOnRefreshLoadMoreListener(this);
        mBinding.rvContent.setLayoutManager(new LinearLayoutManager(this));
        mAdapter = new MessageAdapter();
        mBinding.rvContent.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                SystemMessageBean.Records records = mAdapter.getData().get(position);
                int skipType = records.getSkipType();
                if (skipType != 1) {
                    Bundle bundle1 = new Bundle();
                    bundle1.putSerializable("message", records);
                    openActivity(MessageDetailActivity.class, bundle1);
                }
            }
        });

        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                SystemMessageBean.Records records = mAdapter.getData().get(position);
                String title = records.getTitle() == null ? "" : records.getTitle();
                if (view.getId() == R.id.tv_submit) {
                    if (title.contains("邀请")) {
                        // 公会邀请：需要弹窗确认公会信息
                        showInvitePop(records, position);
                    } else {
                        String tip = title.contains("解约") ? "是否同意该解约申请？" : "是否同意该入会申请？";
                        AppDialogUtils.showTwoBTDialog("提示", tip, "取消", "确定",
                                () -> handleUnionMessage(records, 1, position));
                    }
                } else if (view.getId() == R.id.tv_refuse) {
                    //状态（1.同意，2.拒绝）
                    String tip = title.contains("解约") ? "是否拒绝该解约申请？" : "是否拒绝该入会申请？";
                    AppDialogUtils.showTwoBTDialog("提示", tip, "取消", "确定",
                            () -> handleUnionMessage(records, 2, position));
                }
            }
        });
    }

    private void showInvitePop(SystemMessageBean.Records records, int position) {
        FamilyInvitePop pop = new FamilyInvitePop(this, records);
        pop.showPopupWindow();
        pop.setFamilyInvitePopListener(new FamilyInvitePop.FamilyInvitePopListener() {
            @Override
            public void onAgree() {
                //状态（1.同意，2.拒绝）
                handleUnionMessage(records, 1, position);
            }
        });
    }

    @Override
    protected void onEvent() {

    }

    /**
     * 处理公会相关消息。
     * <p>
     * 原来不管什么消息都调 {@code joinUnionInvite}（那是"用户响应公会邀请"的接口，
     * 参数是 unionId，且入口会校验"用户是否已有公会"），
     * 所以对"新的入会申请"点同意会直接报"用户已有公会"。
     * <p>
     * 三类消息对应三个不同接口：
     * <ul>
     *   <li>公会邀请   → joinUnionInvite，参数 unionId</li>
     *   <li>入会申请   → unionHandle，参数 id（申请记录 id）</li>
     *   <li>解约申请   → unionExitHandle，参数 id（解约记录 id）</li>
     * </ul>
     */
    private void handleUnionMessage(SystemMessageBean.Records records, int status, int position) {
        String title = records.getTitle() == null ? "" : records.getTitle();
        Map<String, Object> params = new HashMap<>();
        String url;
        if (title.contains("邀请")) {
            // 公会邀请：由被邀请人处理，接口要的是公会 id
            url = FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_INVITE_MEMBER_HANDLE);
            params.put("unionId", records.getResourceId());
        } else if (title.contains("解约")) {
            // 解约申请：由会长/管理员处理，接口要的是解约记录 id
            url = FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_INFO_EXIT);
            params.put("id", records.getSkipResourceId());
        } else {
            // 入会申请：由会长/管理员处理，接口要的是入会申请记录 id
            url = FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_INFO_APPROVE);
            params.put("id", records.getSkipResourceId());
        }
        params.put("status", status);
        ProRequest.get(mActivity).setUrl(url)
                .addParams(params)
                .build().postAsync(true, new ICallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        mAdapter.getData().get(position).setApplyStatus(status);
                        mAdapter.notifyItemChanged(position);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        ToastUtils.showShort(errorMsg);
                    }
                });
    }

    private void getList() {
        Map<String, Object> params = new HashMap<>();
        params.put("pageNum", page);
        params.put("pageSize", BaseRequestApi.PAGE_SIZE);
        params.put("msgType", msgType);
        mPresenter.addPost2(BaseRequestApi.URL_SYSTEM_MESSAGE, params, new ICallback<SystemMessageBean>() {

            @Override
            public void onSuccess(SystemMessageBean response) {
                mBinding.srlRefresh.finishLoadMore();
                mBinding.srlRefresh.finishRefresh();
                if (page == 1) {
                    dataList.clear();
                }
                List<SystemMessageBean.Records> list = response.getRecords();
                if (list != null) {
                    dataList.addAll(list);
                }

                mAdapter.setList(dataList);
                if (dataList.size() > 0) {
                    mBinding.noData.setVisibility(View.GONE);
                } else {
                    mBinding.noData.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    @Override
    public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
        page = page + 1;
        getList();
    }

    @Override
    public void onRefresh(@NonNull RefreshLayout refreshLayout) {
        page = 1;
        dataList.clear();
        getList();
    }
}
