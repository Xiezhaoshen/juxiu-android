package com.benben.frame.base.pop

import android.content.Context
import android.content.Intent
import androidx.core.net.toUri
import com.benben.frame.base.R
import com.benben.frame.base.databinding.PopVersionUpdateTipsBinding
import com.lxj.xpopup.core.CenterPopupView

/**
 * 版本更新弹窗
 * @param url 下载链接
 * @param isMute 是否强制升级，强制升级时不显示取消按钮
 * @param content 更新内容
 */
class VersionUpdatePop(
    context: Context,
    val url: String?,
    val isMute: Boolean,
    val content: String?
) : CenterPopupView(context) {
    private val mBinding: PopVersionUpdateTipsBinding by lazy {
        PopVersionUpdateTipsBinding.bind(popupImplView)
    }

    override fun getImplLayoutId(): Int {
        return R.layout.pop_version_update_tips
    }

    override fun onCreate() {
        super.onCreate()
        mBinding.tvCancel.visibility = if (isMute) {
            GONE
        } else {
            VISIBLE
        }
        content?.let {
            mBinding.tvContent.text = it
        }
        initClick()
    }

    private fun initClick() {
        mBinding.tvCancel.setOnClickListener {
            dismiss()
        }
        mBinding.tvUpdateNow.setOnClickListener {
            url?.takeIf {
                it.isUrl()
            }?.let {
                val intent = Intent(Intent.ACTION_VIEW)
                intent.data = url.toUri()
                context.startActivity(intent)
            }
            dismiss()
        }
    }
}

private fun String.isUrl(): Boolean {
    return this.startsWith("http")
}
