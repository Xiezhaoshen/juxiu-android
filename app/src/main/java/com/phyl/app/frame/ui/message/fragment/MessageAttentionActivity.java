package com.phyl.app.frame.ui.message.fragment;

import com.phyl.app.R;
import com.phyl.app.databinding.ActivityMessageAttentionBinding;
import com.phyl.app.frame.intercept.IMessageAttentionView;
import com.phyl.app.frame.ui.message.adapter.MessageAttentionAdapter;
import com.phyl.app.frame.ui.message.bean.MessageAttentionBean;
import com.benben.mvp.BaseMVPActivity;
import com.benben.widget.customrecyclerview.BaseCustomRecyclerView;

import java.util.List;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/11/1
 * Time: 10:30
 * 项目名称：木火通明
 * 类名称：MessageAttentionActivity
 */
public class MessageAttentionActivity extends BaseMVPActivity< ActivityMessageAttentionBinding> implements IMessageAttentionView {
   MessageAttentionAdapter adapter;

    @Override
    protected int onLayoutId() {

        return R.layout.activity_message_attention;
    }

    private void initAdapter() {
        adapter = new MessageAttentionAdapter();
        mBinding.crv.setAdapter(adapter);
        mBinding.crv.setRefreshListener(new BaseCustomRecyclerView.RefreshListener() {
            @Override
            public void refresh(int page) {

            }

            @Override
            public void load(int page) {
            }
        });
    }

    @Override
    protected void onInitView() {
        setCenterTitle("新增关注");
            initAdapter();
    }

    @Override
    protected void onEvent() {
        adapter.setOnItemClickListener((adapter1, view, position) -> {
        });
    }

    @Override
    public void setDataList(List<MessageAttentionBean> records) {
            mBinding.crv.finishRefresh(records);
    }

    @Override
    public void onError() {
        super.onError();
        mBinding.crv.addDataError();
    }
}
