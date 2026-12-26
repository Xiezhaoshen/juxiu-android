package com.benben.room.pop;

import android.content.Context;

import androidx.databinding.DataBindingUtil;

import com.benben.room.R;
import com.benben.room.adapter.TurntableResultAdapter;
import com.benben.room.bean.LotteryResultBean;
import com.benben.widget.EqualSpacingItemDecoration;
import com.lxj.xpopup.core.CenterPopupView;

import java.util.List;

public class TurntableResultPop extends CenterPopupView {
    private final List<LotteryResultBean> data;
    private com.benben.room.databinding.PopTurntableResultBinding mBinding;

    public TurntableResultPop(Context context, List<LotteryResultBean> data) {
        super(context);
        this.data = data;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_turntable_result;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = DataBindingUtil.bind(getPopupImplView());
        initAdapter(data);
        mBinding.tvSubmit.setOnClickListener(v -> dismiss());
    }

    private void initAdapter(List<LotteryResultBean> data) {
        mBinding.recyclerView.addItemDecoration(new EqualSpacingItemDecoration(3, 29, true));
        TurntableResultAdapter adapter = new TurntableResultAdapter(data);
        mBinding.recyclerView.setAdapter(adapter);
    }
}
