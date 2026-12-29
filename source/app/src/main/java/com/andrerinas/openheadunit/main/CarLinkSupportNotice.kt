package com.andrerinas.openheadunit.main

import android.content.Context
import com.andrerinas.openheadunit.R
import com.google.android.material.dialog.MaterialAlertDialogBuilder

/**
 * 切到 CarLink 档时的一次性说明（2026-12-29 用户要求）。
 *
 * <p>无线 CarLink 已验证正常、不再接收 CarLink 报障；减少群内对着老车机反复排查 10003/10008 的无效反馈。
 * 用 SharedPreferences 持久化，安装后只弹一次，不打断正常连接操作。
 */
object CarLinkSupportNotice {

    private const val PREF = "qplay_support_notices"
    private const val KEY_SHOWN = "carlink_no_feedback_shown"

    @JvmStatic
    fun showOnce(context: Context): Boolean {
        val prefs = context.applicationContext.getSharedPreferences(PREF, Context.MODE_PRIVATE)
        if (prefs.getBoolean(KEY_SHOWN, false)) return false
        if (!prefs.edit().putBoolean(KEY_SHOWN, true).commit()) return false
        MaterialAlertDialogBuilder(context, R.style.DarkAlertDialog)
            .setTitle("关于无线 CarLink")
            .setMessage(
                "目前无线 CarLink 已验证正常，无需反馈，也不再接收 CarLink 的报障日志。\n\n" +
                    "如果无法使用，请升级车机系统或更换手机。\n\n" +
                    "目前只接收 CarLife / CarPlay / HiCar 的日志反馈（QQ 群 1135896563，只接受日志，不接受截图）。"
            )
            .setPositiveButton("知道了", null)
            .show()
        return true
    }
}
