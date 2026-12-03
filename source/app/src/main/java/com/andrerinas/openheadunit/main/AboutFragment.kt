package com.andrerinas.openheadunit.main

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
import java.util.Calendar

class AboutFragment : Fragment() {

    companion object {
        /** 主仓库（GitHub）：问题反馈、Issues 与 Release 都指向这里。 */
        private const val REPO_URL = "https://github.com/deku772/QPlay"
        /** 国内镜像（Gitee）：应用内检查更新与 Release 资产走这里。 */
        private const val MIRROR_URL = "https://gitee.com/deku772/MiAuto"
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        return inflater.inflate(R.layout.fragment_about, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val toolbar = view.findViewById<MaterialToolbar>(R.id.toolbar)
        toolbar.setNavigationOnClickListener {
            findNavController().popBackStack()
        }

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
        sb.append("<br/><a href=\"").append(MIRROR_URL).append("\">")
        sb.append(getString(R.string.about_mirror_link)).append("</a>\n")
        // 0.5.0: 致谢与捐助名单（用户要求：参考项目写仓库或名称，捐赠者名字刻在名单上）。
        sb.append("<br/><br/><b>").append(getString(R.string.about_thanks_title)).append("</b><br/>")
        sb.append(getString(R.string.about_thanks_body))
        sb.append("<br/><br/><b>").append(getString(R.string.about_donors_title)).append("</b><br/>")
        sb.append(getString(R.string.about_donors_body).replace("##DONORS##", ""))
        contentText.text = fromHtml(sb.toString())
        contentText.movementMethod = android.text.method.LinkMovementMethod.getInstance()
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
