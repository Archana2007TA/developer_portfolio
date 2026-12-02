package com.example.util

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.print.PrintAttributes
import android.print.PrintManager
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import com.example.data.PortfolioRepository

object PortfolioActions {

    fun openUrl(context: Context, url: String) {
        runCatching {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            context.startActivity(intent)
        }.onFailure {
            Toast.makeText(context, "Unable to open link", Toast.LENGTH_SHORT).show()
        }
    }

    fun composeEmail(
        context: Context,
        recipient: String = PortfolioRepository.EMAIL,
        subject: String = "Hello Archana — Portfolio Inquiry",
        body: String = "",
    ) {
        val mailUri = Uri.Builder()
            .scheme("mailto")
            .opaquePart(recipient)
            .build()
        val intent = Intent(Intent.ACTION_SENDTO, mailUri).apply {
            putExtra(Intent.EXTRA_SUBJECT, subject)
            if (body.isNotBlank()) {
                putExtra(Intent.EXTRA_TEXT, body)
            }
        }
        runCatching {
            context.startActivity(Intent.createChooser(intent, "Send Email"))
        }.onFailure {
            copyToClipboard(context, "Email", recipient)
            Toast.makeText(context, "No email app found — copied $recipient", Toast.LENGTH_SHORT).show()
        }
    }

    fun copyToClipboard(context: Context, label: String, text: String) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
        clipboard?.setPrimaryClip(ClipData.newPlainText(label, text))
        Toast.makeText(context, "$label copied to clipboard", Toast.LENGTH_SHORT).show()
    }

    fun printOrExportResume(context: Context) {
        val webView = WebView(context)
        webView.webViewClient = object : WebViewClient() {
            override fun onPageFinished(view: WebView?, url: String?) {
                val printManager = context.getSystemService(Context.PRINT_SERVICE) as? PrintManager
                if (printManager != null && view != null) {
                    val jobName = "Archana_TA_Resume"
                    val adapter = view.createPrintDocumentAdapter(jobName)
                    printManager.print(
                        jobName,
                        adapter,
                        PrintAttributes.Builder()
                            .setMediaSize(PrintAttributes.MediaSize.ISO_A4)
                            .build(),
                    )
                } else {
                    Toast.makeText(context, "Print service unavailable on this device", Toast.LENGTH_SHORT).show()
                }
            }
        }
        webView.loadDataWithBaseURL(
            null,
            PortfolioRepository.buildPrintableResumeHtml(),
            "text/html",
            "UTF-8",
            null,
        )
    }
}
