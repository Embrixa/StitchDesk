package com.embrixa.stitchdesk

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.ValueCallback
import android.webkit.WebChromeClient.FileChooserParams
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import android.util.Base64
import java.io.ByteArrayOutputStream

class MainActivity : Activity() {
    private lateinit var web: WebView
    private var pending: Pair<String, String>? = null
    private var fileChooserCallback: ValueCallback<Array<Uri>>? = null
    private val site = "https://embrova.github.io/StitchDesk/"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        web = WebView(this)
        web.settings.javaScriptEnabled = true
        web.settings.domStorageEnabled = true
        web.settings.allowFileAccess = false
        web.webViewClient = object : WebViewClient() {
            override fun onPageFinished(view: WebView?, url: String?) {
                super.onPageFinished(view, url)
                web.evaluateJavascript(
                    """window.StitchDeskAndroid = {
                        openFile: function(name, base64) {
                          const ext = (name.split(".").pop() || "").toLowerCase();
                          const target = ext === "emb" ? "emb" : ext === "dst" ? "dst" : null;
                          if (!target) throw new Error("Only .EMB and .DST files are supported");
                          const inputId = target === "emb" ? "file" : "dstFile";
                          const nav = document.querySelector('[data-target="' + target + '"]');
                          if (nav) nav.click();
                          const input = document.getElementById(inputId);
                          if (!input) throw new Error(target.toUpperCase() + " import control not found");
                          const raw = atob(base64), bytes = new Uint8Array(raw.length);
                          for (let i=0;i<raw.length;i++) bytes[i]=raw.charCodeAt(i);
                          const file = new File([bytes], name, {type:"application/octet-stream"});
                          const dt = new DataTransfer(); dt.items.add(file);
                          input.files = dt.files;
                          input.dispatchEvent(new Event("change",{bubbles:true}));
                        }
                    };""", null
                )
                pending?.let { (name, data) -> sendToPage(name, data); pending = null }
            }
        }
        web.webChromeClient = object : WebChromeClient() {
            override fun onShowFileChooser(view: WebView?, callback: ValueCallback<Array<Uri>>?, params: FileChooserParams?): Boolean {
                fileChooserCallback?.onReceiveValue(null)
                fileChooserCallback = callback
                val pick = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                    addCategory(Intent.CATEGORY_OPENABLE)
                    type = "*/*"
                }
                startActivityForResult(pick, 4102)
                return true
            }
        }
        setContentView(web)
        web.loadUrl(site)
        handleIncoming(intent)
    }

    @Deprecated("WebView file chooser compatibility")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 4102) {
            val uri = if (resultCode == RESULT_OK) data?.data else null
            fileChooserCallback?.onReceiveValue(if (uri != null) arrayOf(uri) else null)
            fileChooserCallback = null
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        handleIncoming(intent)
    }

    private fun handleIncoming(intent: Intent?) {
        if (intent == null) return
        val uri = when (intent.action) {
            Intent.ACTION_VIEW -> intent.data
            Intent.ACTION_SEND -> intent.getParcelableExtra(Intent.EXTRA_STREAM)
            else -> null
        } ?: return
        val name = displayName(uri) ?: "design.emb"
        if (!name.endsWith(".emb", true) && !name.endsWith(".dst", true)) {
            Toast.makeText(this, "Please select an .EMB or .DST file", Toast.LENGTH_LONG).show()
            return
        }
        Thread {
            try {
                val bytes = contentResolver.openInputStream(uri)?.use { input ->
                    val out = ByteArrayOutputStream()
                    val buffer = ByteArray(64 * 1024)
                    while (true) {
                        val n = input.read(buffer)
                        if (n < 0) break
                        out.write(buffer, 0, n)
                    }
                    out.toByteArray()
                } ?: throw IllegalStateException("Cannot read selected file")
                if (bytes.size > 100 * 1024 * 1024) throw IllegalStateException("File is larger than 100 MB")
                val encoded = Base64.encodeToString(bytes, Base64.NO_WRAP)
                runOnUiThread {
                    if (web.progress == 100 && web.url?.startsWith(site) == true) sendToPage(name, encoded)
                    else pending = name to encoded
                }
            } catch (e: Exception) {
                runOnUiThread { Toast.makeText(this, e.message ?: "Could not open file", Toast.LENGTH_LONG).show() }
            }
        }.start()
    }

    private fun sendToPage(name: String, base64: String) {
        val safeName = org.json.JSONObject.quote(name)
        val safeData = org.json.JSONObject.quote(base64)
        web.evaluateJavascript("window.StitchDeskAndroid?.openFile($safeName,$safeData)", null)
    }

    private fun displayName(uri: Uri): String? {
        if (uri.scheme == "content") {
            contentResolver.query(uri, arrayOf(android.provider.OpenableColumns.DISPLAY_NAME), null, null, null)?.use {
                if (it.moveToFirst()) return it.getString(0)
            }
        }
        return uri.lastPathSegment
    }
}
