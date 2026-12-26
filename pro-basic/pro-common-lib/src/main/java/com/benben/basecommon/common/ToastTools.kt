package com.benben.basecommon.common

import androidx.annotation.StringRes
import com.benben.basecommon.BenBenTools
import com.blankj.utilcode.util.ToastUtils

/**
 * 包名：com.wsdz.tools.common
 * 创建人：yzhg
 * 时间：2021/06/16 17:04
 * 描述：Toast工具类
 */
object ToastTools {

    /**
     * 显示Toast
     * @param resourcesMsg 资源字符串
     *
     */
    fun showToast(@StringRes resourcesMsg: Int?) {
        resourcesMsg?.let {
            ToastUtils.showLong(BenBenTools.getString(it))
        }
    }


    /**
     * @param message 要显示的字符串
     */
    fun showToast(message: String?) {
        if (!message.isNullOrEmpty()) {
            ToastUtils.showLong(message)
        }
    }
}