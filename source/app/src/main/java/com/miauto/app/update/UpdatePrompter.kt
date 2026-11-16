package com.miauto.app.update

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.appcompat.app.AlertDialog
import com.andrerinas.openheadunit.R
import com.google.android.material.dialog.MaterialAlertDialogBuilder

/**
 * 更新提示 UI（技术方案 §5.7 提示通道：设置页红点 + 对话框 + Release 页链接）。
 *
 * 会话中不弹提示、回到应用 UI 再弹 —— 门禁由调用方（SettingsFragment）先行把关。
 * 对话框文案必须说明「安装后需重新打开应用」（静默装与系统界面装都会结束本进程）。
 */
object UpdatePrompter {

    /** Release 页链接（tag = v{versionName}，发版硬约束）。 */
    fun releasePageUrl(versionName: String): String =
        "https://gitee.com/deku772/MiAuto/releases/tag/v$versionName"

    /**
     * 发现新版本对话框：远端 versionName、Release 页链接、「下载并安装」/「稍后」。
     */
    fun showAvailableDialog(
        context: Context,
        release: RemoteRelease,
        onDownload: () -> Unit,
        onLater: () -> Unit
    ) {
        MaterialAlertDialogBuilder(context, R.style.DarkAlertDialog)
            .setTitle(context.getString(R.string.update_dialog_title, release.versionName))
            .setMessage(context.getString(R.string.update_dialog_message, release.versionName))
            .setPositiveButton(R.string.update_download) { _, _ -> onDownload() }
            .setNegativeButton(R.string.update_later) { _, _ -> onLater() }
            .setNeutralButton(R.string.update_release_page) { _, _ ->
                try {
                    context.startActivity(
                        Intent(Intent.ACTION_VIEW, Uri.parse(releasePageUrl(release.versionName)))
                    )
                } catch (_: Exception) {
                    // 无浏览器可用时静默：主流程（下载安装）不受影响
                }
            }
            .setOnCancelListener { onLater() }
            .show()
    }

    /** 进行中（检测/下载/安装）的不可取消进度对话框。 */
    fun showProgress(context: Context, message: String): AlertDialog =
        MaterialAlertDialogBuilder(context, R.style.DarkAlertDialog)
            .setMessage(message)
            .setCancelable(false)
            .show()
}
