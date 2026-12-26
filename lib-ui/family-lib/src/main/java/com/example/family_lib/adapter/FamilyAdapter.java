package com.example.family_lib.adapter;

import android.app.Activity;
import android.text.TextUtils;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.base.utils.StringUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.example.family_lib.R;
import com.example.family_lib.bean.FamilyBean;
import com.example.family_lib.bean.FamilyInfoBean;

import org.jetbrains.annotations.NotNull;

/**
 * 创建日期   2024/12/31 16:55
 *
 * @author bcai
 * @类说明
 */
public class FamilyAdapter extends CommonQuickAdapter<FamilyBean> implements LoadMoreModule {

    private Activity mContext;
    private int mType = 0;

    public FamilyAdapter(Activity context, int type) {
        super(R.layout.item_family_list);
        this.mContext = context;
        this.mType = type;
        addChildClickViewIds(R.id.tv_submit);
    }

    @Override
    protected void convert(@NotNull BaseViewHolder holder, FamilyBean bean) {
        if (bean == null || StringUtils.isEmpty(bean.getId())) {
            return;
        }

        if (mType == 1) {
            holder.setGone(R.id.tv_rank_num, true);
        } else {
            String rankNum = "" + (getItemPosition(bean) + 4);
            if (rankNum.length() < 2) {
                rankNum = "0" + rankNum;
            }
            holder.setText(R.id.tv_rank_num, rankNum);
            holder.setVisible(R.id.tv_rank_num, true);
        }

        ImageLoader.loadNetImage(mContext, bean.getAvatar(), holder.findView(R.id.iv_header));
        holder.setText(R.id.tv_name, bean.getName());
        holder.setText(R.id.tv_id, "ID：" + bean.getShowId());
        holder.setText(R.id.tv_user_num, bean.getUserNum() + "人");
        holder.setText(R.id.tv_introduce, "公会介绍:" + bean.getIntro());
        holder.setText(R.id.tv_user_name, "公会长：" + bean.getLinkman());

        //我的公会
        if (!StringUtils.isEmpty(AccountManger.getInstance().getUserInfo().getUnionId()) && !"0".equals(AccountManger.getInstance().getUserInfo().getUnionId())) {
            holder.setGone(R.id.tv_submit, true);
            return;
        }

        if (bean.getIsJoin() == 0) {
            holder.setGone(R.id.tv_submit, true);
            return;
        }

        holder.setVisible(R.id.tv_submit, true);

        switch (bean.getUserStatus()) {
            case 0:
                holder.setText(R.id.tv_submit, "申请加入");
                holder.setTextColor(R.id.tv_submit, getContext().getResources().getColor(R.color.color_063A52));
                holder.setBackgroundResource(R.id.tv_submit, R.drawable.shape_main_22radius);
                break;
            case 1:
                holder.setText(R.id.tv_submit, "已申请");
                holder.setTextColor(R.id.tv_submit, getContext().getResources().getColor(R.color.color_FFFFFF_70));
                holder.setBackgroundResource(R.id.tv_submit, R.drawable.shape_363636_14radius);
                break;
            case 2:
                holder.setText(R.id.tv_submit, "已加入");
                holder.setTextColor(R.id.tv_submit, getContext().getResources().getColor(R.color.color_FFFFFF_70));
                holder.setBackgroundResource(R.id.tv_submit, R.drawable.shape_363636_14radius);
                break;
        }
    }
}
