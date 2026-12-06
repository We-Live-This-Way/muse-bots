package com.welivethisway.bots

import android.app.Activity
import android.os.Bundle
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient

/**
 * Nod (Ack) in a WebView. The Maushaus Nod instance is a web app, so the
 * app just shows it here — no Nod API client, no cross-server chat. Sign
 * in once with the Nod login token and the WebView keeps the session.
 */
class NodActivity : Activity() {

    private lateinit var webView: WebView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_nod)
        title = "Nod — Ack"
        webView = findViewById(R.id.webNod)
        val settings: WebSettings = webView.settings
        settings.javaScriptEnabled = true
        settings.domStorageEnabled = true
        settings.databaseEnabled = true
        // Keep links inside the WebView instead of opening the browser.
        webView.webViewClient = WebViewClient()
        if (savedInstanceState == null) {
            webView.loadUrl(NOD_URL)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        webView.saveState(outState)
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)
        webView.restoreState(savedInstanceState)
    }

    override fun onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack()
        } else {
            super.onBackPressed()
        }
    }

    companion object {
        /** The Maushaus Nod instance (Ack). */
        const val NOD_URL = "https://nod.maushouse.com"
    }
}
