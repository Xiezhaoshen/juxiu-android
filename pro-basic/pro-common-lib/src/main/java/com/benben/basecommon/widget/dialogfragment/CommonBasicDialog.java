package com.benben.basecommon.widget.dialogfragment;

import androidx.annotation.LayoutRes;

/*
 * 操作人 :  yzhg
 * 时  间 :  2019/9/21 0021
 * 描  述 :
 */public class CommonBasicDialog extends BaseDialogFragment {

    private ViewConvertListener convertListener;

    public static CommonBasicDialog newInstance() {
        return new CommonBasicDialog();
    }

    /**
     * 操作人 : yzhg
     * 描  述 : 设置Dialog布局
     */
    public CommonBasicDialog setLayoutId(@LayoutRes int layoutId) {
        this.mLayoutResId = layoutId;
        return this;
    }

    @Override
    public int setUpLayoutId() {
        return mLayoutResId;
    }

    @Override
    public void convertView(ViewHolder holder, BaseDialogFragment dialog) {
        if (convertListener != null) {
            convertListener.convertView(holder, dialog);
        }
    }

    public CommonBasicDialog setConvertListener(ViewConvertListener convertListener) {
        this.convertListener = convertListener;
        return this;
    }
}