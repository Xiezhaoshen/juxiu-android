package com.example.family_lib.adapter;

import android.app.Activity;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.example.family_lib.R;
import com.example.family_lib.bean.GonghuiShenqingBean;

import org.jetbrains.annotations.NotNull;

/**
 * 创建日期   2024/12/31 17:32
 *
 * @author bcai
 * @类说明
 */
public class FamilyApplyAdapter extends CommonQuickAdapter<GonghuiShenqingBean> {

    private Activity mContext;
    private int      mType = 0;

    public FamilyApplyAdapter(Activity context, int type) {
        super(R.layout.item_family_list);
        this.mContext = context;
        this.mType = type;
        addChildClickViewIds(R.id.tv_submit);
    }

    @Override
    protected void convert(@NotNull BaseViewHolder baseViewHolder, GonghuiShenqingBean bean) {

//        baseViewHolder.setText(R.id.tv_name,s.getUserName()+"");
//        baseViewHolder.setText(R.id.tv_id,s.getGiftNum()+"x");
//        baseViewHolder.setText(R.id.tv_user_name,s.getCoinNum()+"");
//        baseViewHolder.setText(R.id.tvtime,s.getCreateTime()+"");
//        baseViewHolder.setText(R.id.tvZuanshi,s.getDiamondNum()+"");
//
//        ImageLoader.loadNetImage(getContext(), baseViewHolder.getView(R.id.iv_header), s.getAvatar());

    }
}
