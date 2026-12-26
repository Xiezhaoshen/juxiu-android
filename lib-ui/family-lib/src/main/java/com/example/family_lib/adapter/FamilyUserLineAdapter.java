package com.example.family_lib.adapter;

import android.app.Activity;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.utils.StringUtils;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.example.family_lib.R;
import com.example.family_lib.bean.ZhuboListBean;

/**
 * 创建日期   2025/1/8 08:53
 *
 * @author bcai
 * @类说明
 */
public class FamilyUserLineAdapter extends CommonQuickAdapter<ZhuboListBean> {

    private Activity mContext;
    private String   mType;

    public FamilyUserLineAdapter(Activity context, String type) {
        super(R.layout.item_family_user_line);
        this.mContext = context;
        this.mType = type;
        addChildClickViewIds(R.id.iv_header, R.id.tv_submit);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, ZhuboListBean bean) {
        if (bean == null || StringUtils.isEmpty(bean.getId())) {
            return;
        }
        ImageLoader.loadNetImage(mContext, BaseRequestApi.getImageUrl(bean.getAvatar()), R.mipmap.ava_default, holder.findView(R.id.iv_header));
        holder.setText(R.id.tv_name, bean.getNickname() + "");
        holder.setText(R.id.tv_sign, bean.getSignature() + "");

        if ("1".equals(mType)) {
//            // //申请记录 1-未申请 2-已申请 3-已加入
//            if ("1".equals(bean.getApplyStatus())) {
//                holder.setGone(R.id.tv_submit, true);
//                holder.setVisible(R.id.tv_cancel, true);
//                holder.setText(R.id.tv_cancel, "已拒绝");
//            } else if ("2".equals(bean.getApplyStatus())) {
//                holder.setVisible(R.id.tv_submit, true);
//                holder.setVisible(R.id.tv_cancel, true);
//            } else if ("3".equals(bean.getApplyStatus())) {
//                holder.setVisible(R.id.tv_submit, true);
//                holder.setGone(R.id.tv_cancel, true);
//                holder.setText(R.id.tv_submit, "已同意");
//            }
        } else if ("2".equals(mType)) {
            //移除成员
            holder.setVisible(R.id.tv_submit, true);
            holder.setText(R.id.tv_submit, "踢出");
        } else if ("3".equals(mType)) {
            //转让公会
            holder.setVisible(R.id.tv_submit, true);
            holder.setText(R.id.tv_submit, "转让");
        }


    }
}
