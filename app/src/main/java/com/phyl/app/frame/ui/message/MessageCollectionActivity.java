package com.phyl.app.frame.ui.message;

import com.phyl.app.R;
import com.phyl.app.databinding.ActivityCollectionBinding;
import com.phyl.app.frame.intercept.ICollectionView;
import com.phyl.app.frame.ui.message.adapter.MessageCollectionAdapter;
import com.phyl.app.frame.ui.message.bean.MessageCollectionBaseBean;
import com.phyl.app.frame.ui.message.bean.MessageCollectionBean;
import com.benben.mvp.BaseMVPActivity;
import com.benben.widget.customrecyclerview.BaseCustomRecyclerView;

import java.util.List;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/11/1
 * Time: 09:49
 * 项目名称：木火通明
 * 类名称：收藏点赞消息
 */
public class MessageCollectionActivity extends BaseMVPActivity< ActivityCollectionBinding> implements ICollectionView {
    MessageCollectionAdapter adapter;
    @Override
    protected int onLayoutId() {
        return R.layout.activity_collection;
    }

    @Override
    protected void onInitView() {
        setCenterTitle("收到的赞与收藏");
        initAdapter();
    }

    private void initAdapter() {
        adapter = new MessageCollectionAdapter();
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
        adapter.setOnItemClickListener((adapter1, view, position) -> {

        });

        adapter.setOnItemChildClickListener((adapter1, view, position) -> {
            MessageCollectionBaseBean bean = adapter.getData().get(position);
            switch (view.getId()){
                case R.id.riv_header:
                    break;
                case R.id.cover:
                    break;
            }
        });
    }

    @Override
    public void setDataList(List<MessageCollectionBean> records) {
        mBinding.crv.finishRefresh(records);
    }


    @Override
    public void onError() {
        super.onError();
        mBinding.crv.addDataError();
    }
}
