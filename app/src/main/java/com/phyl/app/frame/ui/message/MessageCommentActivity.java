package com.phyl.app.frame.ui.message;

import com.phyl.app.R;
import com.phyl.app.databinding.ActivityCollectionBinding;
import com.phyl.app.frame.intercept.IMessageCommentView;
import com.phyl.app.frame.ui.message.adapter.MessageCommentAdapter;
import com.phyl.app.frame.ui.message.bean.MessageCommentBaseBean;
import com.phyl.app.frame.ui.message.bean.MessageCommentBean;
import com.benben.mvp.BaseMVPActivity;
import com.benben.widget.customrecyclerview.BaseCustomRecyclerView;

import java.util.List;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/11/13
 * Time: 10:32
 * 项目名称：基础框架
 * 类名称：MessageCommentActivity
 */
public class MessageCommentActivity extends BaseMVPActivity< ActivityCollectionBinding>
        implements IMessageCommentView {
    private MessageCommentAdapter adapter;


    @Override
    protected int onLayoutId() {
        return R.layout.activity_collection;
    }

    @Override
    protected void onInitView() {
        setCenterTitle("收到评论");
        initAdapter();
    }

    private void initAdapter() {
        adapter = new MessageCommentAdapter();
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
    protected void onEvent() {
        adapter.setOnItemChildClickListener((adapter1, view, position) -> {
            MessageCommentBaseBean bean = adapter.getData().get(position);
            switch (view.getId()) {
                case R.id.riv_header:
                    break;
                case R.id.reply:
                case R.id.cover:

                    break;
            }
        });
    }

    @Override
    public void onError() {
        super.onError();
        mBinding.crv.addDataError();
    }

    @Override
    public void setDataList(List<MessageCommentBean> records) {
        mBinding.crv.finishRefresh(records);
    }
}

