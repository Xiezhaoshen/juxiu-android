package com.benben.room.pop;

import android.content.Context;
import android.view.Gravity;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.benben.frame.base.pop.BasePopup;
import com.benben.room.R;
import com.benben.room.adapter.OperateWheatAdapter;
import com.benben.room.bean.OperateWheatBean;
import com.benben.room.databinding.PopMyWheatBinding;
import com.benben.room.presenter.LiveVideoPresenter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.lxj.xpopup.core.BottomPopupView;

import java.util.List;

/**
 * 麦位控制弹窗
 */
public class OperateWheatPop extends BottomPopupView {

    private PopMyWheatBinding mBinding;

    private List<OperateWheatBean> mList;
    private OperateWheatAdapter adapter;

    public OperateWheatPop(Context context, List<OperateWheatBean> list) {
        super(context);
        this.mList = list;

    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_my_wheat;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopMyWheatBinding.bind(getPopupImplView());

        mBinding.rvContent.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new OperateWheatAdapter();
        mBinding.rvContent.setAdapter(adapter);
        adapter.setList(mList);

        adapter.setOnItemClickListener((adapter, view, position) -> {
            if (mListener != null) {
                mListener.onItemClick(mList.get(position));
            }
        });

        mBinding.tvCancel.setOnClickListener(v -> {
            dismiss();
        });
    }


    public OperateWheatListener mListener;

    public void setListener(OperateWheatListener listener) {
        mListener = listener;
    }


    public interface OperateWheatListener {
        void onItemClick(OperateWheatBean bean);
    }
}
