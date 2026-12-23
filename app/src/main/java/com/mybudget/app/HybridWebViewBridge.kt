package com.mybudget.app

import android.annotation.SuppressLint
import android.net.Uri
import android.util.Log
import android.webkit.WebView
import androidx.webkit.JavaScriptReplyProxy
import androidx.webkit.WebMessageCompat
import androidx.webkit.WebViewCompat
import androidx.webkit.WebViewFeature
import org.json.JSONException
import org.json.JSONObject

@SuppressLint("RequiresFeature")
internal object HybridWebViewBridge {
    private const val OBJECT_NAME = "MyBudgetBridge"
    private const val APP_ASSET_ORIGIN = "https://appassets.androidplatform.net"
    private const val MAX_MESSAGE_LENGTH = 4 * 1024 * 1024
    private const val TAG = "MyBudgetBridge"
    private val requestIdPattern = Regex("""^[A-Za-z0-9_-]{1,80}$""")

    fun install(
        webView: WebView,
        handleNativeRequest: (JSONObject, (JSONObject) -> Unit) -> Unit
    ) {
        if (!WebViewFeature.isFeatureSupported(WebViewFeature.WEB_MESSAGE_LISTENER)) {
            Log.w(TAG, "Web message listener is unavailable; the bridge remains disabled.")
            return
        }

        WebViewCompat.addWebMessageListener(
            webView,
            OBJECT_NAME,
            setOf(APP_ASSET_ORIGIN),
            WebViewCompat.WebMessageListener { _, message, sourceOrigin, isMainFrame, replyProxy ->
                if (isMainFrame && sourceOrigin.isTrustedAppAssetOrigin()) {
                    handleMessage(message, replyProxy, handleNativeRequest)
                }
            }
        )
    }

    private fun handleMessage(
        message: WebMessageCompat,
        replyProxy: JavaScriptReplyProxy,
        handleNativeRequest: (JSONObject, (JSONObject) -> Unit) -> Unit
    ) {
        val data = message.data.orEmpty()
        if (data.length > MAX_MESSAGE_LENGTH) {
            replyProxy.postMessage(errorResponse("message-too-large").toString())
            return
        }

        val request = try {
            JSONObject(data)
        } catch (_: JSONException) {
            replyProxy.postMessage(errorResponse("invalid-message").toString())
            return
        }

        val type = request.optString("type")
        if (type == "hello" && request.length() == 1) {
            replyProxy.postMessage(
                JSONObject()
                    .put("type", "bridge-ready")
                    .put("protocolVersion", 1)
                    .toString()
            )
            return
        }

        if (type !in setOf("receipt-ocr", "receipt-parse", "receipt-check-duplicate", "receipt-save")) {
            replyProxy.postMessage(errorResponse("unsupported-message").toString())
            return
        }

        val requestId = request.optString("requestId")
        if (!requestIdPattern.matches(requestId)) {
            replyProxy.postMessage(errorResponse("invalid-request-id").toString())
            return
        }

        handleNativeRequest(request) { response ->
            val responseWithId = JSONObject(response.toString()).put("requestId", requestId)
            replyProxy.postMessage(responseWithId.toString())
        }
    }

    private fun errorResponse(code: String): JSONObject = JSONObject()
        .put("type", "error")
        .put("code", code)

    private fun Uri.isTrustedAppAssetOrigin(): Boolean =
        scheme == "https" && host == "appassets.androidplatform.net" &&
            (port == -1 || port == 443) && userInfo == null
}
