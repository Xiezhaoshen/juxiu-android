package com.benben.widget

import com.benben.basecommon.imageload.ImageLoader
import com.blankj.utilcode.util.EncryptUtils
import com.blankj.utilcode.util.FileUtils
import com.blankj.utilcode.util.LogUtils
import com.blankj.utilcode.util.PathUtils
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.File
import java.io.FileOutputStream
import java.util.concurrent.ConcurrentHashMap

/**
 * 爵位 {@code peerageImage} 展示分流 + VAP 本地缓存。
 * <p>
 * 判断规则（去 query/hash 后看后缀，忽略大小写）：
 * <ul>
 *   <li>{@code .mp4} / {@code .vap} → VAP 循环动效</li>
 *   <li>{@code .png/.jpg/.jpeg/.webp/.gif/.bmp} 等图片 → 静态图</li>
 *   <li>其它/无后缀 → 按静态图尝试加载（兼容历史无后缀 CDN）</li>
 * </ul>
 * 文件名用 URL MD5；写入先落 .tmp 再 rename，按文件名加锁防并发写坏。
 */
object PeerageVapHelper {

    private const val TAG = "PeerageVapHelper"

    /** 走 VAP 动效的后缀 */
    private val VAP_SUFFIXES = arrayOf(".mp4", ".vap")

    /** 走静态图的后缀 */
    private val IMAGE_SUFFIXES = arrayOf(
        ".png", ".jpg", ".jpeg", ".webp", ".gif", ".bmp"
    )

    private val cacheDir: String by lazy {
        PathUtils.getInternalAppFilesPath() + "/peerage_vap"
    }
    private val okHttpClient: OkHttpClient by lazy { OkHttpClient() }
    private val downloadLocks = ConcurrentHashMap<String, Any>()

    /**
     * 是否应播放 VAP：仅 mp4 / vap。
     */
    @JvmStatic
    fun isVapUrl(url: String?): Boolean {
        val ext = pathExtension(url) ?: return false
        return VAP_SUFFIXES.any { ext == it }
    }

    /**
     * 是否明确为图片静态资源。
     */
    @JvmStatic
    fun isStaticImageUrl(url: String?): Boolean {
        val ext = pathExtension(url) ?: return false
        return IMAGE_SUFFIXES.any { ext == it }
    }

    /**
     * 爵位勋章展示 URL：动效字段优先，否则静态图。
     *
     * @param effects 如 peerageImageEffects / imageEffects
     * @param image   如 peerageImage / image
     */
    @JvmStatic
    fun resolveBadgeUrl(effects: String?, image: String?): String? {
        val effect = effects?.trim().orEmpty()
        if (effect.isNotEmpty()) {
            return effect
        }
        val staticImage = image?.trim().orEmpty()
        return staticImage.ifEmpty { null }
    }

    /**
     * peerageImage 展示模式：true=VAP 动效，false=静态图（含图片后缀与未知后缀）。
     */
    @JvmStatic
    fun shouldPlayVap(peerageImage: String?): Boolean = isVapUrl(peerageImage)

    /** 去掉 ?# 后取小写 path，再取后缀（含点），如 `.mp4` */
    @JvmStatic
    fun pathExtension(url: String?): String? {
        if (url.isNullOrBlank()) {
            return null
        }
        val path = url.trim().substringBefore('?').substringBefore('#').lowercase()
        val slash = path.lastIndexOf('/')
        val name = if (slash >= 0) path.substring(slash + 1) else path
        val dot = name.lastIndexOf('.')
        if (dot < 0 || dot >= name.length - 1) {
            return null
        }
        return name.substring(dot)
    }

    @JvmStatic
    fun resolveUrl(url: String?): String {
        if (url.isNullOrBlank()) {
            return ""
        }
        return ImageLoader.getOSSURL(url) ?: ""
    }

    /**
     * 同步下载（须在 IO 线程调用）。命中缓存则直接返回。
     */
    @JvmStatic
    fun downloadOrCache(rawUrl: String?): File? {
        val url = resolveUrl(rawUrl)
        if (url.isBlank()) {
            return null
        }
        val fileName = cacheFileName(url) ?: return null
        FileUtils.createOrExistsDir(cacheDir)
        val local = File(cacheDir, fileName)
        if (local.exists() && local.length() > 0) {
            return local
        }
        val lock = downloadLocks.getOrPut(fileName) { Any() }
        synchronized(lock) {
            if (local.exists() && local.length() > 0) {
                return local
            }
            return downloadTo(url, local)
        }
    }

    private fun cacheFileName(url: String): String? {
        val md5 = EncryptUtils.encryptMD5ToString(url)
        if (md5.isNullOrBlank()) {
            return null
        }
        return md5.lowercase() + ".mp4"
    }

    private fun downloadTo(url: String, target: File): File? {
        val tmp = File(target.parentFile, target.name + ".tmp")
        if (tmp.exists()) {
            FileUtils.delete(tmp)
        }
        val request = Request.Builder().url(url).build()
        return try {
            okHttpClient.newCall(request).execute().use { response ->
                if (!response.isSuccessful) {
                    LogUtils.e(TAG, "Download failed code=${response.code()}")
                    return null
                }
                val body = response.body() ?: return null
                body.byteStream().use { input ->
                    FileOutputStream(tmp).use { output ->
                        val buffer = ByteArray(4096)
                        while (true) {
                            val read = input.read(buffer)
                            if (read == -1) break
                            output.write(buffer, 0, read)
                        }
                    }
                }
                if (tmp.length() <= 0) {
                    FileUtils.delete(tmp)
                    return null
                }
                if (target.exists()) {
                    FileUtils.delete(target)
                }
                if (!tmp.renameTo(target)) {
                    val copied = FileUtils.copy(tmp, target)
                    FileUtils.delete(tmp)
                    if (!copied || !target.exists()) {
                        return null
                    }
                }
                target
            }
        } catch (e: Exception) {
            LogUtils.e(TAG, "Download failed", e)
            FileUtils.delete(tmp)
            null
        }
    }
}

