package com.andrerinas.openheadunit.main

import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.text.Html
import android.text.Spanned
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.andrerinas.openheadunit.R
import com.google.android.material.appbar.MaterialToolbar
import com.qplay.app.update.UpdatePromptController
import java.util.Calendar

class AboutFragment : Fragment() {

    // 0.1.8：检查更新从设置列表移入关于页（设置左栏只剩「关于 DPcar」直达入口）。
    private var updateController: UpdatePromptController? = null

    companion object {
        /** true = 作为设置右栏内嵌页显示（隐藏自带顶栏与背景，不跳独立页面）。 */
        const val ARG_INLINE = "inline"
        /** 主仓库（GitHub）：源码、Issues 与 Release 都指向这里。 */
        private const val REPO_URL = "https://github.com/deku772/QPlay"
        private const val ISSUES_URL = "https://github.com/deku772/QPlay/issues"
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        return inflater.inflate(R.layout.fragment_about, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val inline = arguments?.getBoolean(ARG_INLINE) == true
        val toolbar = view.findViewById<MaterialToolbar>(R.id.toolbar)
        if (inline) {
            toolbar.visibility = View.GONE
            view.setBackgroundResource(android.R.color.transparent)
        } else {
            toolbar.setNavigationOnClickListener {
                findNavController().popBackStack()
            }
        }

        // 检查更新（复用统一的门禁/对话框实现）
        updateController = UpdatePromptController(object : UpdatePromptController.Host {
            override fun contextOrNull(): Context? = if (isAdded && view != null) requireContext() else null
            override fun onUpdateStateChanged() = Unit
            override fun launchIntent(intent: Intent) { startActivity(intent) }
        })
        view.findViewById<View>(R.id.about_check_update)?.setOnClickListener { updateController?.start() }

        val copyrightText = view.findViewById<TextView>(R.id.copyright_text)
        val currentYear = Calendar.getInstance().get(Calendar.YEAR)
        copyrightText.text = getString(R.string.copyright, currentYear)

        // 关于页只保留：应用简介 + 本仓库链接。
        // 上游致谢、许可证全文与更新日志不再堆在这里（0.2.9.6 用户要求精简）。
        val contentText = view.findViewById<TextView>(R.id.about_content_text)
        val sb = StringBuilder()
        sb.append("<h3>QPlay v")
            .append(com.andrerinas.openheadunit.BuildConfig.VERSION_NAME)
            .append("</h3>")
        sb.append(getString(R.string.about_intro))
        sb.append("<br/><br/>")
        sb.append("<a href=\"").append(REPO_URL).append("\">")
        sb.append(getString(R.string.about_repo_link)).append("</a>")
        sb.append("<br/><a href=\"").append(ISSUES_URL).append("\">")
        sb.append("GitHub Issues").append("</a>\n")
        // 捐助名单：一个都不能漏（DPcar 曾删掉此段，移植时恢复）。
        sb.append("<br/><br/><b>").append(getString(R.string.about_donors_title)).append("</b><br/>")
        sb.append(getString(R.string.about_donors_body).replace("##DONORS##", ""))
        sb.append("<br/><br/><b>").append(getString(R.string.about_thanks_title)).append("</b><br/>")
        sb.append(getString(R.string.about_thanks_body))
        sb.append("<br/><br/>").append(getString(R.string.about_license_notice))
        sb.append(" <a href=\"").append(REPO_URL).append("/blob/main/LICENSE\">AGPL-3.0</a>\n")
        contentText.text = fromHtml(sb.toString())
        contentText.movementMethod = android.text.method.LinkMovementMethod.getInstance()
    }

    override fun onDestroyView() {
        updateController?.release()
        updateController = null
        super.onDestroyView()
    }

    private fun fromHtml(html: String): Spanned {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            Html.fromHtml(html, Html.FROM_HTML_MODE_LEGACY)
        } else {
            @Suppress("DEPRECATION")
            Html.fromHtml(html)
        }
    }
}
