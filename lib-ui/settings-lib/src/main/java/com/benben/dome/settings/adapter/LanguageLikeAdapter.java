package com.benben.dome.settings.adapter;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.dome.settings.R;
import com.benben.dome.settings.bean.LanguageBean;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/**
 * @Author : Ben
 * @Time : On 2021/10/7 9:45
 * @Description : LanguageLikeAdapter
 */
public class LanguageLikeAdapter extends CommonQuickAdapter<LanguageBean> {
    public int curPos = -1;

    public LanguageLikeAdapter() {
        super(R.layout.item_language_like);
    }

    @Override
    protected void convert(BaseViewHolder baseViewHolder, LanguageBean languageBean) {
        baseViewHolder.setText(R.id.tv_language_name,languageBean.name);
        if (languageBean.isSelect) {
            curPos = getItemPosition(languageBean);
            baseViewHolder.setTextColor(R.id.tv_language_name,R.color.main_color);
            baseViewHolder.setVisible(R.id.iv_language_select,true);
        } else {
            baseViewHolder.setTextColor(R.id.tv_language_name,R.color.black);
            baseViewHolder.setGone(R.id.iv_language_select,true);
        }
    }

    /**
     *
     * @param pos
     */
    public void setSelectLanguage(int pos) {
        if (curPos >= 0) {
            getData().get(curPos).isSelect = false;
        }
        getData().get(pos).isSelect = true;

        curPos = pos;

        notifyDataSetChanged();
    }
}
