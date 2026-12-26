package com.benben.basecommon.listener

import android.view.View


/*
 * 作者：yzhg
 * 时间：2022-03-02 08:38
 * 包名：shuini.manager.yiande.com.ui
 * 描述：
 */
interface ItemChildClickListener<T> {

    fun itemOnClicked(v: View?, tag: String, parentPosition: Int,childPosition: Int, t: T?)
}