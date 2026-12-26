package com.benben.frame.base.utils

import android.os.Handler
import android.os.Looper
import com.benben.frame.base.app.BaseRequestApi
import com.benben.frame.base.bean.ConfigValueBean
import com.benben.network.ProRequest
import com.benben.network.noHttp.core.ICallback
import com.blankj.utilcode.util.ActivityUtils
import com.blankj.utilcode.util.AppUtils
import com.blankj.utilcode.util.ObjectUtils
import java.util.concurrent.CopyOnWriteArrayList

/**
 * 审核版本判定：拉取 `configGroup=version` / `configName=version`，
 * 本地 [AppUtils.getAppVersionName] 与配置值忽略大小写相等即为审核版。
 *
 * 进程内缓存一次**成功**判定结果；并发请求合并为单次网络调用。
 * 配置失败按「非审核」回调（仅确认审核才拦截）。
 *
 * 回调使用 [Callback] SAM + 主线程派发，便于 Java 调用且可安全碰 UI。
 */
object AuditVersionHelper {

    private const val CONFIG_GROUP = "version"
    private const val CONFIG_NAME = "version"

    fun interface Callback {
        fun onResult(isAudit: Boolean)
    }

    private val mainHandler = Handler(Looper.getMainLooper())

    /** 仅成功判定后写入；失败不缓存，便于重试 */
    @Volatile
    private var cachedIsAudit: Boolean? = null

    @Volatile
    private var fetching = false

    private val pending = CopyOnWriteArrayList<Callback>()

    /**
     * @param callback true = 当前包为审核版；始终在主线程回调
     */
    @JvmStatic
    fun check(callback: Callback) {
        cachedIsAudit?.let {
            dispatch(callback, it)
            return
        }
        pending.add(callback)
        if (fetching) return
        fetching = true
        val activity = ActivityUtils.getTopActivity()
        if (activity == null) {
            finishFetchFailed()
            return
        }
        ProRequest.get(activity)
            .setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_CONFIG_VALUE))
            .addParam("configGroup", CONFIG_GROUP)
            .addParam("configName", CONFIG_NAME)
            .build()
            .getAsync(object : ICallback<ConfigValueBean>(false, false) {
                override fun onSuccess(response: ConfigValueBean?) {
                    val configValue = response?.configValue
                    val isAudit = ObjectUtils.isNotEmpty(configValue)
                        && AppUtils.getAppVersionName().equals(configValue, ignoreCase = true)
                    finishFetchSuccess(isAudit)
                }

                override fun onFail(errorCode: String?, errorMsg: String?) {
                    finishFetchFailed()
                }
            })
    }

    /** 清除缓存（一般无需调用；切换账号/调试可用） */
    @JvmStatic
    fun clearCache() {
        cachedIsAudit = null
    }

    private fun finishFetchSuccess(isAudit: Boolean) {
        cachedIsAudit = isAudit
        fetching = false
        dispatchPending(isAudit)
    }

    /** 判定失败：不缓存；回调 false 以便业务按非审核继续 */
    private fun finishFetchFailed() {
        fetching = false
        dispatchPending(false)
    }

    private fun dispatchPending(isAudit: Boolean) {
        val callbacks = ArrayList(pending)
        pending.clear()
        for (cb in callbacks) {
            dispatch(cb, isAudit)
        }
    }

    private fun dispatch(callback: Callback, isAudit: Boolean) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            safeInvoke(callback, isAudit)
        } else {
            mainHandler.post { safeInvoke(callback, isAudit) }
        }
    }

    private fun safeInvoke(callback: Callback, isAudit: Boolean) {
        try {
            callback.onResult(isAudit)
        } catch (_: Exception) {
        }
    }
}
