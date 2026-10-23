package com.miauto.app.update

import android.content.Context
import android.os.Build
import android.os.StatFs
import com.andrerinas.openheadunit.utils.AppLog
import java.io.File
import java.io.FileOutputStream
import java.io.InputStream
import java.net.HttpURLConnection
import java.net.URL
import java.security.MessageDigest

/**
 * 下载与校验（IO 层）。
 *
 * 设计约束（技术方案 §5.5）：
 *
 *  1. 落盘到 `getExternalFilesDir(null)/updates/` —— **不用 cacheDir**：Shizuku 以 shell uid
 *     执行 `pm install` 时读不到 App 私有目录（Unix 0700 + SELinux）。App 专属外部目录无需任何
 *     存储权限（全 API 级别），且 `provider_paths.xml` 的 external-files-path 已覆盖 FileProvider。
 *  2. 下载前 [StatFs] 预检剩余空间（阈值 32MB：现包约 15MB，留一倍余量），
 *     下载中另有 64MB 硬上限（Content-Length 预检 + 流式硬断）—— 防劫持/故障响应写满分区；
 *  3. 写 `.part` 临时文件，完成后原子 rename —— 防进程被杀留半包被下次误用。
 *  4. 流式写盘同时算 sha256（不搞二次读文件）。
 *  5. sha256 取 raw 文件解析**第一个 64 位 hex token**（兼容 0.1.4 式 `hex *path` 格式）；
 *     不匹配 → 删临时文件、按失败处理 —— **绝不安装校验失败的包**。
 *  6. 断点续传不做（实测服务端忽略 Range）；失败即整包重下，下轮再试。
 */
class UpdateDownloader(private val context: Context) {

    sealed class Result {
        data class Success(val apk: File, val versionName: String) : Result()

        /**
         * @param kind 失败分类（UI 按 kind 映射文案，见 [UpdateFailKind]）；
         *   reason 仅进日志
         */
        data class Failure(
            val reason: String,
            val kind: UpdateFailKind = UpdateFailKind.OTHER
        ) : Result()
    }

    fun download(release: RemoteRelease): Result {
        val fileName = apkFileName(release.apkUrl)
            ?: return Result.Failure("apkUrl 末段不是合法文件名：${release.apkUrl}")
        val base = context.getExternalFilesDir(null)
            ?: return Result.Failure("getExternalFilesDir 返回 null")
        val dir = File(base, DIR_NAME)
        if (!dir.isDirectory && !dir.mkdirs()) {
            return Result.Failure("无法创建目录 ${dir.absolutePath}", UpdateFailKind.FILE_IO)
        }

        if (!FreeSpace.hasRoom(dir, MIN_FREE_BYTES)) {
            return Result.Failure(
                "剩余空间不足（需 ${MIN_FREE_BYTES / 1024 / 1024}MB）",
                UpdateFailKind.SPACE
            )
        }

        val part = File(dir, "$fileName.part")
        val final = File(dir, fileName)
        part.delete()
        final.delete()

        val digest = MessageDigest.getInstance("SHA-256")
        var conn: HttpURLConnection? = null
        try {
            conn = open(release.apkUrl)
            val code = conn.responseCode
            if (code !in 200..299) {
                return Result.Failure("下载 HTTP $code", UpdateFailKind.NETWORK)
            }
            val stream = conn.inputStream ?: return Result.Failure("下载响应无 body", UpdateFailKind.NETWORK)
            // 声明大小预检：-1 表示服务端没给 Content-Length，交给流式硬断
            val declared = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                conn.contentLengthLong
            } else {
                conn.contentLength.toLong()
            }
            if (declared > MAX_APK_BYTES) {
                part.delete()
                return Result.Failure(
                    "下载文件声明大小 $declared 超过 ${MAX_APK_BYTES / 1024 / 1024}MB 上限",
                    UpdateFailKind.SPACE
                )
            }
            var total = 0L
            var oversize = false
            FileOutputStream(part).use { out ->
                val buf = ByteArray(16 * 1024)
                while (true) {
                    val n = stream.read(buf)
                    if (n < 0) break
                    total += n
                    if (total > MAX_APK_BYTES) {
                        oversize = true
                        break
                    }
                    digest.update(buf, 0, n)
                    out.write(buf, 0, n)
                }
                out.flush()
            }
            if (oversize) {
                // 流式硬断：sha256 校验根本轮不到上场，先保住分区
                part.delete()
                return Result.Failure(
                    "下载文件超过 ${MAX_APK_BYTES / 1024 / 1024}MB 上限（已收 $total 字节），已中断",
                    UpdateFailKind.SPACE
                )
            }
            AppLog.i("更新下载：$fileName 落盘 $total 字节，开始校验 sha256")

            // sha256：raw 文件同样跟随 302
            val shaText = HttpSupport.getText(release.sha256Url)
            val expected = Sha256Text.parseHex(shaText)
            if (expected == null) {
                part.delete()
                return Result.Failure(
                    "sha256 校验值缺失或无法解析（${release.sha256Url}）",
                    UpdateFailKind.CHECKSUM
                )
            }
            val actual = Sha256Text.hex(digest.digest())
            if (!Sha256Text.matches(expected, actual)) {
                part.delete()
                AppLog.w("更新下载：sha256 不匹配，已删除半成品（期望 $expected，实得 $actual）")
                return Result.Failure("sha256 不匹配", UpdateFailKind.CHECKSUM)
            }

            if (!part.renameTo(final)) {
                part.delete()
                return Result.Failure("原子 rename 失败", UpdateFailKind.FILE_IO)
            }
            clearOldApks(dir, keep = fileName)
            AppLog.i("更新下载：校验通过（$actual），安装包就绪 ${final.absolutePath}")
            return Result.Success(final, release.versionName)
        } catch (e: Exception) {
            part.delete()
            AppLog.w("更新下载失败：${e.javaClass.simpleName}: ${e.message}")
            return Result.Failure("下载异常：${e.message}")
        } finally {
            conn?.disconnect()
        }
    }

    /** 只保留本次安装包，清掉历史版本（外部目录里的陈旧 APK）。 */
    private fun clearOldApks(dir: File, keep: String) {
        dir.listFiles { f -> f.isFile && f.name.endsWith(".apk") && f.name != keep }?.forEach {
            it.delete()
        }
    }

    private fun open(url: String): HttpURLConnection {
        val conn = URL(url).openConnection() as HttpURLConnection
        conn.connectTimeout = CONNECT_TIMEOUT_MS
        conn.readTimeout = READ_TIMEOUT_MS
        conn.instanceFollowRedirects = true
        conn.setRequestProperty("User-Agent", HttpSupport.USER_AGENT)
        return conn
    }

    private companion object {
        const val DIR_NAME = "updates"
        const val MIN_FREE_BYTES = 32L * 1024 * 1024

        /** 单包大小硬上限：现包约 15MB，留 4 倍余量；超出即中断，防写满分区。 */
        const val MAX_APK_BYTES = 64L * 1024 * 1024
        const val CONNECT_TIMEOUT_MS = 10_000
        const val READ_TIMEOUT_MS = 60_000
    }
}

private val APK_NAME = Regex("""^[0-9A-Za-z._-]+\.apk$""")

/**
 * 从 apkUrl 末段取文件名，拒绝一切非 `[0-9A-Za-z._-]+.apk` 的形态
 * （查询串 / 路径穿越 / 半成品名一律不接）。internal：单测可直连。
 */
internal fun apkFileName(url: String): String? {
    val name = url.substringBefore('?').substringAfterLast('/')
    return name.takeIf { APK_NAME.matches(it) }
}

/** sha256 文本/比对的纯解析 helper（单测覆盖，兼容 0.1.4 式 `hex *path` 格式）。 */
object Sha256Text {

    private val HEX64 = Regex("[0-9a-fA-F]{64}")

    /** 取文本中第一个 64 位 hex token；裸 hex 与 `hex *path` 两种格式都兼容。 */
    fun parseHex(text: String?): String? {
        if (text.isNullOrBlank()) return null
        return HEX64.find(text)?.value?.lowercase()
    }

    fun hex(bytes: ByteArray): String {
        val sb = StringBuilder(bytes.size * 2)
        for (b in bytes) {
            val v = b.toInt() and 0xFF
            sb.append(HEX_CHARS[v ushr 4]).append(HEX_CHARS[v and 0x0F])
        }
        return sb.toString()
    }

    fun matches(expected: String?, actual: String?): Boolean {
        if (expected == null || actual == null) return false
        return expected.equals(actual, ignoreCase = true)
    }

    private val HEX_CHARS = "0123456789abcdef".toCharArray()
}

/** 剩余空间预检（纯壳，逻辑走 StatFs）。 */
internal object FreeSpace {

    fun hasRoom(dir: File, minBytes: Long): Boolean = try {
        val stat = StatFs(dir.absolutePath)
        val free = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR2) {
            stat.availableBytes
        } else {
            @Suppress("DEPRECATION")
            stat.blockSize.toLong() * stat.availableBlocks.toLong()
        }
        free >= minBytes
    } catch (e: Exception) {
        AppLog.w("更新下载：StatFs 预检失败（${e.message}），按空间不足处理")
        false
    }
}
