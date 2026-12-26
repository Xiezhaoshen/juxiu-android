package com.benben.room.pop;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.PagerSnapHelper;

import com.benben.room.R;
import com.benben.room.adapter.RedPackageAdapter;
import com.benben.room.bean.RedPacketListBean;
import com.benben.room.databinding.PopRedPackageListBinding;
import com.benben.room.widget.room.RoomDataManager;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.impl.FullScreenPopupView;

import java.util.List;

/**
 * 红包列表弹窗
 */
public class RoomRedPackagePop extends FullScreenPopupView {

    private PopRedPackageListBinding mBinding;
    private onGetRedPackageListener mListener;
    private RedPackageAdapter mAdapter;

    public RoomRedPackagePop(@NonNull Context context, onGetRedPackageListener listener) {
        super(context);
        this.mListener = listener;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_red_package_list;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopRedPackageListBinding.bind(getPopupImplView());
        mBinding.ivClose.setOnClickListener(v -> dismiss());
        initAdapter();
    }

    private void initAdapter() {
        mAdapter = new RedPackageAdapter();
        mBinding.recyclerView.setAdapter(mAdapter);
        new PagerSnapHelper().attachToRecyclerView(mBinding.recyclerView);
        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            RedPacketListBean item = mAdapter.getItem(position);
            if (item == null) {
                return;
            }
            int isPast = item.getIsPast();
            // 当前用户没抢过：能否开抢用 isFinished()，禁止用 format 字符串判断
            if (isPast == 0) {
                if (item.isFinished()) {
                    if (mListener != null) {
                        mListener.onGetRedPackage(RoomRedPackagePop.this, item);
                    }
                    dismiss();
                } else {
                    ToastUtils.showShort("还没到开抢时间哦");
                }
            } else {
                if (mListener != null) {
                    mListener.onGetRedResultPackage(item);
                }
            }
        });
        List<RedPacketListBean> redPackets = RoomDataManager.getInstance().getRedPackets();
        mAdapter.setList(redPackets);
    }

    @Override
    protected void onDismiss() {
        if (mAdapter != null) {
            mAdapter.release();
            mAdapter = null;
        }
        super.onDismiss();
    }

    public interface onGetRedPackageListener {
        void onGetRedResultPackage(RedPacketListBean bean);

        void onGetRedPackage(BasePopupView roomRedPackagePop, RedPacketListBean bean);
    }
}
