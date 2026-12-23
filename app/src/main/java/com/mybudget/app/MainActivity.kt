package com.mybudget.app

import android.Manifest
import android.annotation.SuppressLint
import android.app.AlertDialog as AndroidAlertDialog
import android.content.ActivityNotFoundException
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Bundle
import android.util.Base64
import android.util.Log
import android.view.ViewGroup
import android.webkit.CookieManager
import android.webkit.MimeTypeMap
import android.webkit.PermissionRequest
import android.webkit.ValueCallback
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebResourceResponse
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.OnBackPressedCallback
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.core.view.WindowCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.webkit.WebViewAssetLoader
import com.google.android.gms.tasks.Tasks
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.TextRecognizer
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import com.mybudget.app.data.FinancialRepository
import com.mybudget.app.data.ReceiptItemInput
import com.mybudget.app.feature.duplicate.DuplicateSmsReceiver
import com.mybudget.app.feature.ocr.ReceiptOcrParser
import com.mybudget.app.ui.SmsAlertDetails
import com.mybudget.app.ui.theme.MyBudgetTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.io.ByteArrayInputStream
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException
import java.util.Date
import java.util.Locale
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @Inject lateinit var financialRepository: FinancialRepository

    private val alertDetails = mutableStateOf<SmsAlertDetails?>(null)
    private var webView: WebView? = null
    private var pendingFileChooser: ValueCallback<Array<Uri>>? = null
    private var pendingCameraRequest: PermissionRequest? = null
    private var cameraDisclosureDialog: android.app.AlertDialog? = null
    private var receiptTextRecognizer: TextRecognizer? = null

    private val singleFilePicker = registerForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        completeFileChooser(listOfNotNull(uri))
    }

    private val multipleFilePicker = registerForActivityResult(ActivityResultContracts.OpenMultipleDocuments()) { uris ->
        completeFileChooser(uris)
    }

    private val cameraPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
            completeCameraRequest(granted)
        }

    private lateinit var assetLoader: WebViewAssetLoader

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        window.statusBarColor = android.graphics.Color.rgb(246, 250, 255)
        window.navigationBarColor = android.graphics.Color.WHITE
        WindowInsetsControllerCompat(window, window.decorView).apply {
            isAppearanceLightStatusBars = true
            isAppearanceLightNavigationBars = true
        }
        assetLoader = WebViewAssetLoader.Builder()
            .addPathHandler("/assets/", WebViewAssetLoader.AssetsPathHandler(applicationContext))
            .build()
        alertDetails.value = intent.toSmsAlertDetails()
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                val currentWebView = webView
                if (currentWebView?.canGoBack() == true) {
                    currentWebView.goBack()
                } else {
                    finish()
                }
            }
        })
        setContent {
            MyBudgetTheme(darkTheme = isSystemInDarkTheme()) {
                Box(Modifier.fillMaxSize()) {
                    AndroidView(
                        factory = { context -> createWebView(context) },
                        modifier = Modifier.fillMaxSize()
                    )
                    alertDetails.value?.let { alert ->
                        AlertDialog(
                            onDismissRequest = { alertDetails.value = null },
                            title = { Text("Possible Repeat Payment") },
                            text = {
                                androidx.compose.foundation.layout.Column {
                                    Text("MVR ${com.mybudget.app.data.Laari.format(alert.amountLaari)} · ${alert.merchant}")
                                    Text("Previous payment: ${java.text.DateFormat.getDateTimeInstance().format(Date(alert.previousTimestamp))}")
                                    Text("Reason: ${alert.reason}")
                                }
                            },
                            confirmButton = {
                                TextButton(onClick = { alertDetails.value = null }) { Text("Close") }
                            }
                        )
                    }
                }
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        alertDetails.value = intent.toSmsAlertDetails()
    }

    @SuppressLint("SetJavaScriptEnabled")
    private fun createWebView(context: android.content.Context): WebView {
        return WebView(context).apply {
            webView = this
            setBackgroundColor(android.graphics.Color.rgb(246, 250, 255))
            ViewCompat.setOnApplyWindowInsetsListener(this) { view, insets ->
                val safeInsets = insets.getInsets(
                    WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
                )
                val imeInsets = insets.getInsets(WindowInsetsCompat.Type.ime())
                view.setPadding(
                    safeInsets.left,
                    safeInsets.top,
                    safeInsets.right,
                    maxOf(safeInsets.bottom, imeInsets.bottom)
                )
                insets
            }
            settings.apply {
                javaScriptEnabled = true
                domStorageEnabled = true
                allowFileAccess = false
                allowContentAccess = false
                allowFileAccessFromFileURLs = false
                allowUniversalAccessFromFileURLs = false
                mixedContentMode = WebSettings.MIXED_CONTENT_NEVER_ALLOW
                javaScriptCanOpenWindowsAutomatically = false
                setSupportMultipleWindows(false)
                safeBrowsingEnabled = true
            }
            CookieManager.getInstance().setAcceptThirdPartyCookies(this, false)
            webViewClient = object : WebViewClient() {
                override fun shouldInterceptRequest(
                    view: WebView?,
                    request: WebResourceRequest
                ): WebResourceResponse? {
                    return assetLoader.shouldInterceptRequest(request.url) ?: blockedNetworkResponse()
                }

                override fun shouldOverrideUrlLoading(view: WebView?, request: WebResourceRequest): Boolean {
                    if (request.url.isTrustedAppAssetOrigin()) return false
                    if (request.isForMainFrame && request.hasGesture() &&
                        (request.url.scheme == "https" || request.url.scheme == "http")
                    ) {
                        try {
                            startActivity(Intent(Intent.ACTION_VIEW, request.url))
                        } catch (_: ActivityNotFoundException) {
                            Toast.makeText(
                                this@MainActivity,
                                "No browser is available to open this link.",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    }
                    return true
                }

                override fun onPageFinished(view: WebView?, url: String?) {
                    if (view != null && url?.isTrustedAppAssetUrl() == true) {
                        view.evaluateJavascript(FOCUS_SCROLL_SCRIPT, null)
                    }
                }

                override fun onReceivedError(
                    view: WebView?,
                    request: WebResourceRequest,
                    error: android.webkit.WebResourceError
                ) {
                    if (request.isForMainFrame) {
                        Toast.makeText(
                            this@MainActivity,
                            "The MY BUDGET screen could not be loaded.",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
            }
            webChromeClient = object : WebChromeClient() {
                override fun onShowFileChooser(
                    webView: WebView?,
                    filePathCallback: ValueCallback<Array<Uri>>,
                    fileChooserParams: FileChooserParams
                ): Boolean {
                    pendingFileChooser?.onReceiveValue(null)
                    pendingFileChooser = filePathCallback
                    val acceptedTypes = fileChooserParams.acceptedMimeTypes()
                    if (fileChooserParams.mode == FileChooserParams.MODE_OPEN_MULTIPLE) {
                        multipleFilePicker.launch(acceptedTypes)
                    } else {
                        singleFilePicker.launch(acceptedTypes)
                    }
                    return true
                }

                override fun onPermissionRequest(request: PermissionRequest) {
                    runOnUiThread {
                        if (!request.origin.isTrustedAppAssetOrigin() ||
                            !request.resources.contentEquals(arrayOf(PermissionRequest.RESOURCE_VIDEO_CAPTURE)) ||
                            pendingCameraRequest != null
                        ) {
                            request.deny()
                            return@runOnUiThread
                        }

                        pendingCameraRequest = request
                        if (ContextCompat.checkSelfPermission(
                                this@MainActivity,
                                Manifest.permission.CAMERA
                            ) == PackageManager.PERMISSION_GRANTED
                        ) {
                            completeCameraRequest(true)
                        } else {
                            cameraDisclosureDialog = AndroidAlertDialog.Builder(this@MainActivity)
                                .setTitle("Allow receipt camera?")
                                .setMessage("Camera access is used only when you choose to scan a receipt.")
                                .setNegativeButton("Cancel") { _, _ -> completeCameraRequest(false) }
                                .setPositiveButton("Continue") { _, _ ->
                                    cameraDisclosureDialog = null
                                    cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                                }
                                .setOnCancelListener { completeCameraRequest(false) }
                                .show()
                        }
                    }
                }

                override fun onPermissionRequestCanceled(request: PermissionRequest) {
                    if (pendingCameraRequest === request) {
                        pendingCameraRequest = null
                        cameraDisclosureDialog?.setOnCancelListener(null)
                        cameraDisclosureDialog?.dismiss()
                        cameraDisclosureDialog = null
                    }
                }
            }
            HybridWebViewBridge.install(this) { request, respond ->
                handleBridgeRequest(request, respond)
            }
            loadUrl(HOME_URL)
        }
    }

    private fun handleBridgeRequest(request: JSONObject, respond: (JSONObject) -> Unit) {
        if (webView?.url.isNullOrBlank() || webView?.url?.isReceiptScannerUrl() != true) {
            respond(errorResponse("unavailable-screen", "Receipt operations are only available on the receipt screen."))
            return
        }

        when (request.optString("type")) {
            "receipt-ocr" -> handleReceiptOcr(request, respond)
            "receipt-parse" -> handleReceiptParse(request, respond)
            "receipt-check-duplicate" -> handleReceiptDuplicateCheck(request, respond)
            "receipt-save" -> handleReceiptSave(request, respond)
            else -> respond(errorResponse("unsupported-message", "This native operation is not available."))
        }
    }

    private fun handleReceiptOcr(request: JSONObject, respond: (JSONObject) -> Unit) {
        val imageData = request.optString("imageData")
        if (imageData.length > MAX_OCR_DATA_URL_LENGTH) {
            respond(errorResponse("image-too-large", "This image is too large to scan. Choose a smaller image."))
            return
        }
        val recognizer = receiptTextRecognizer
            ?: TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS).also { receiptTextRecognizer = it }
        lifecycleScope.launch {
            try {
                val text = withContext(Dispatchers.IO) {
                    val bitmap = decodeReceiptBitmap(imageData)
                    try {
                        Tasks.await(recognizer.process(InputImage.fromBitmap(bitmap, 0))).text
                    } finally {
                        bitmap.recycle()
                    }
                }
                respond(
                    JSONObject()
                        .put("type", "receipt-ocr-result")
                        .put("recognizedText", text.take(MAX_OCR_TEXT_LENGTH))
                        .put("textTruncated", text.length > MAX_OCR_TEXT_LENGTH)
                )
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (failure: Exception) {
                Log.e(TAG, "On-device receipt OCR failed.", failure)
                respond(errorResponse("ocr-failed", "Receipt text could not be read on this device. Try another image or enter the details manually."))
            }
        }
    }

    private fun handleReceiptParse(request: JSONObject, respond: (JSONObject) -> Unit) {
        try {
            val text = request.getString("recognizedText")
            require(text.length <= MAX_RECEIPT_TEXT_LENGTH) { "Receipt text is too long to process." }
            val parsed = ReceiptOcrParser.parse(text)
            val items = JSONArray()
            parsed.items.forEach { item ->
                items.put(
                    JSONObject()
                        .put("name", item.description)
                        .put("quantityMilli", item.quantityMilli)
                        .put("unitPriceLaari", item.unitPriceLaari ?: JSONObject.NULL)
                        .put("lineTotalLaari", item.totalLaari)
                        .put("taxable", item.taxable ?: JSONObject.NULL)
                )
            }
            val warnings = JSONArray()
            parsed.warnings.forEach(warnings::put)
            val dateTime = parsed.dateMillis?.let {
                java.text.SimpleDateFormat("yyyy-MM-dd'T'HH:mm", Locale.ROOT).format(Date(it))
            }
            respond(
                JSONObject()
                    .put("type", "receipt-parse-result")
                    .put("recognizedText", text)
                    .put("merchant", parsed.merchant ?: JSONObject.NULL)
                    .put("dateTime", dateTime ?: JSONObject.NULL)
                    .put("items", items)
                    .put("subtotalLaari", parsed.subtotalLaari ?: JSONObject.NULL)
                    .put("taxLaari", parsed.taxLaari ?: JSONObject.NULL)
                    .put("taxRatePercent", parsed.taxRatePercent ?: JSONObject.NULL)
                    .put("totalLaari", parsed.totalLaari ?: JSONObject.NULL)
                    .put("taxUncertain", parsed.taxUncertain)
                    .put("calculatedTotalLaari", parsed.calculatedTotalLaari ?: JSONObject.NULL)
                    .put("totalsMatch", parsed.totalsMatch ?: JSONObject.NULL)
                    .put("warnings", warnings)
            )
        } catch (failure: JSONException) {
            respond(errorResponse("invalid-receipt-text", "Receipt text could not be processed."))
        } catch (failure: IllegalArgumentException) {
            respond(errorResponse("invalid-receipt-text", failure.message ?: "Receipt text could not be processed."))
        }
    }

    private fun handleReceiptDuplicateCheck(request: JSONObject, respond: (JSONObject) -> Unit) {
        val check = try {
            val shop = request.requiredString("shop", 120)
            val date = request.requiredString("dateTime", 40)
            val total = request.requiredLong("totalLaari")
            val itemCount = request.requiredLong("itemCount").toInt()
            val mode = request.requiredString("mode", 16).uppercase(Locale.ROOT)
            val familyId = request.optionalString("familyId", 120)
            require(total > 0 && itemCount in 0..100)
            require(mode == "PERSONAL" || mode == "FAMILY")
            require(mode != "FAMILY" || !familyId.isNullOrBlank())
            ReceiptDuplicateCheck(shop, parseReceiptDateTime(date), total, itemCount, mode, familyId)
        } catch (failure: JSONException) {
            respond(errorResponse("invalid-receipt", "Receipt details are incomplete. Check the shop, date and total."))
            return
        } catch (failure: IllegalArgumentException) {
            respond(errorResponse("invalid-receipt", failure.message ?: "Receipt details are invalid."))
            return
        } catch (failure: DateTimeParseException) {
            respond(errorResponse("invalid-date", "Enter a valid receipt date and time."))
            return
        }

        lifecycleScope.launch {
            try {
                val duplicate = withContext(Dispatchers.IO) {
                    financialRepository.hasDuplicateReceipt(
                        check.shopName,
                        check.receiptDateMillis,
                        check.totalLaari,
                        check.itemCount,
                        check.mode,
                        check.familyId
                    )
                }
                respond(JSONObject().put("type", "receipt-duplicate-result").put("duplicate", duplicate))
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (failure: Exception) {
                Log.e(TAG, "Could not check for a matching saved receipt.", failure)
                respond(errorResponse("duplicate-check-failed", "Saved receipts could not be checked. Try again before saving."))
            }
        }
    }

    private fun handleReceiptSave(request: JSONObject, respond: (JSONObject) -> Unit) {
        val receipt = try {
            val shop = request.requiredString("shop", 120)
            val date = request.requiredString("dateTime", 40)
            val category = request.requiredString("category", 80)
            val total = request.requiredLong("totalLaari")
            val tax = request.optionalLong("taxLaari")
            val mode = request.requiredString("mode", 16).uppercase(Locale.ROOT)
            val familyId = request.optionalString("familyId", 120)
            val items = request.getJSONArray("items").toReceiptItemInputs()
            val uncertainTax = request.optBoolean("uncertainTax", true)
            ReceiptSaveRequest(
                shopName = shop,
                receiptDateMillis = parseReceiptDateTime(date),
                totalLaari = total,
                gstLaari = tax,
                uncertainTax = uncertainTax,
                category = category,
                mode = mode,
                familyId = familyId,
                items = items
            )
        } catch (failure: JSONException) {
            respond(errorResponse("invalid-receipt", "Receipt details are incomplete. Review the fields and try again."))
            return
        } catch (failure: IllegalArgumentException) {
            respond(errorResponse("invalid-receipt", failure.message ?: "Receipt details are invalid."))
            return
        } catch (failure: DateTimeParseException) {
            respond(errorResponse("invalid-date", "Enter a valid receipt date and time."))
            return
        }

        lifecycleScope.launch {
            try {
                val receiptId = withContext(Dispatchers.IO) {
                    financialRepository.saveReceipt(
                        shopName = receipt.shopName,
                        receiptDateMillis = receipt.receiptDateMillis,
                        totalLaari = receipt.totalLaari,
                        gstLaari = receipt.gstLaari,
                        uncertainTax = receipt.uncertainTax,
                        category = receipt.category,
                        mode = receipt.mode,
                        familyId = receipt.familyId,
                        items = receipt.items
                    )
                }
                respond(JSONObject().put("type", "receipt-save-result").put("receiptId", receiptId))
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (failure: Exception) {
                Log.e(TAG, "Receipt could not be saved to Room.", failure)
                respond(errorResponse("receipt-save-failed", "Receipt could not be saved locally. Your review is still available; correct any fields and try again."))
            }
        }
    }

    private fun decodeReceiptBitmap(dataUrl: String): Bitmap {
        require(dataUrl.length <= MAX_OCR_DATA_URL_LENGTH) { "Image data exceeds the allowed size." }
        val separator = dataUrl.indexOf(',')
        require(separator > 0) { "Receipt image is invalid." }
        val header = dataUrl.substring(0, separator).lowercase(Locale.ROOT)
        require(header == "data:image/jpeg;base64" || header == "data:image/png;base64") {
            "Only JPEG and PNG receipt images are supported."
        }
        val bytes = Base64.decode(dataUrl.substring(separator + 1), Base64.DEFAULT)
        require(bytes.size <= MAX_OCR_IMAGE_BYTES) { "Receipt image exceeds the allowed size." }

        val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeByteArray(bytes, 0, bytes.size, bounds)
        val width = bounds.outWidth
        val height = bounds.outHeight
        require(width > 0 && height > 0 && width.toLong() * height <= MAX_OCR_SOURCE_PIXELS) {
            "Receipt image dimensions are invalid or too large."
        }
        var sampleSize = 1
        while (maxOf(width / sampleSize, height / sampleSize) > MAX_OCR_DECODED_EDGE) {
            sampleSize *= 2
        }
        val options = BitmapFactory.Options().apply {
            inSampleSize = sampleSize
            inPreferredConfig = Bitmap.Config.ARGB_8888
        }
        return BitmapFactory.decodeByteArray(bytes, 0, bytes.size, options)
            ?: throw IllegalArgumentException("Receipt image could not be decoded.")
    }

    private fun parseReceiptDateTime(value: String): Long =
        LocalDateTime.parse(value, DateTimeFormatter.ISO_LOCAL_DATE_TIME)
            .atZone(ZoneId.systemDefault())
            .toInstant()
            .toEpochMilli()

    private fun completeCameraRequest(granted: Boolean) {
        val request = pendingCameraRequest ?: return
        pendingCameraRequest = null
        cameraDisclosureDialog?.setOnCancelListener(null)
        cameraDisclosureDialog?.dismiss()
        cameraDisclosureDialog = null
        if (granted && request.origin.isTrustedAppAssetOrigin() &&
            request.resources.contentEquals(arrayOf(PermissionRequest.RESOURCE_VIDEO_CAPTURE))
        ) {
            request.grant(arrayOf(PermissionRequest.RESOURCE_VIDEO_CAPTURE))
        } else {
            request.deny()
        }
    }

    private fun completeFileChooser(uris: List<Uri>) {
        pendingFileChooser?.onReceiveValue(uris.toTypedArray())
        pendingFileChooser = null
    }

    private fun WebChromeClient.FileChooserParams.acceptedMimeTypes(): Array<String> {
        val types = acceptTypes.asSequence()
            .flatMap { it.split(',').asSequence() }
            .mapNotNull { acceptedType ->
                val type = acceptedType.trim().lowercase(Locale.ROOT)
                when {
                    MIME_TYPE.matches(type) -> type
                    type.startsWith(".") ->
                        MimeTypeMap.getSingleton().getMimeTypeFromExtension(type.removePrefix("."))
                    else -> null
                }
            }
            .distinct()
            .toList()
        return types.toTypedArray().ifEmpty { arrayOf("*/*") }
    }

    private fun blockedNetworkResponse() = WebResourceResponse(
        "text/plain",
        "UTF-8",
        403,
        "Blocked",
        mapOf("Cache-Control" to "no-store"),
        ByteArrayInputStream(ByteArray(0))
    )

    private fun Intent.toSmsAlertDetails(): SmsAlertDetails? {
        val amount = getLongExtra(DuplicateSmsReceiver.EXTRA_AMOUNT, 0)
        val merchant = getStringExtra(DuplicateSmsReceiver.EXTRA_MERCHANT).orEmpty()
        val previousTimestamp = getLongExtra(DuplicateSmsReceiver.EXTRA_PREVIOUS_TIMESTAMP, 0)
        val reason = getStringExtra(DuplicateSmsReceiver.EXTRA_REASON).orEmpty()
        return if (amount > 0 && merchant.isNotBlank() && previousTimestamp > 0 && reason.isNotBlank()) {
            SmsAlertDetails(amount, merchant, previousTimestamp, reason)
        } else {
            null
        }
    }

    override fun onDestroy() {
        pendingFileChooser?.onReceiveValue(null)
        pendingFileChooser = null
        pendingCameraRequest?.deny()
        pendingCameraRequest = null
        cameraDisclosureDialog?.setOnCancelListener(null)
        cameraDisclosureDialog?.dismiss()
        cameraDisclosureDialog = null
        receiptTextRecognizer?.close()
        receiptTextRecognizer = null
        webView?.apply {
            stopLoading()
            webChromeClient = null
            (parent as? ViewGroup)?.removeView(this)
            destroy()
        }
        webView = null
        super.onDestroy()
    }

    private fun Uri.isTrustedAppAssetOrigin(): Boolean =
        scheme == "https" && host == APP_ASSET_HOST && (port == -1 || port == 443) && userInfo == null

    private fun String.isTrustedAppAssetUrl(): Boolean =
        Uri.parse(this).isTrustedAppAssetOrigin()

    private fun String.isReceiptScannerUrl(): Boolean {
        val uri = Uri.parse(this)
        return uri.isTrustedAppAssetOrigin() && uri.path == RECEIPT_SCANNER_PATH
    }

    private fun JSONObject.requiredString(key: String, maxLength: Int): String {
        val value = getString(key).trim()
        require(value.isNotBlank() && value.length <= maxLength) { "Check the $key field." }
        return value
    }

    private fun JSONObject.optionalString(key: String, maxLength: Int): String? {
        if (!has(key) || isNull(key)) return null
        return getString(key).trim().takeIf { it.isNotBlank() }?.also {
            require(it.length <= maxLength) { "The $key field is too long." }
        }
    }

    private fun JSONObject.requiredLong(key: String): Long {
        val value = get(key) as? Number ?: throw IllegalArgumentException("Check the $key amount.")
        val longValue = value.toLong()
        require(value.toDouble() == longValue.toDouble()) { "The $key amount must use whole laari." }
        return longValue
    }

    private fun JSONObject.optionalLong(key: String): Long? =
        if (!has(key) || isNull(key)) null else requiredLong(key)

    private fun JSONArray.toReceiptItemInputs(): List<ReceiptItemInput> {
        require(length() <= MAX_RECEIPT_ITEMS) { "A receipt can include up to $MAX_RECEIPT_ITEMS items." }
        return (0 until length()).map { index ->
            val item = getJSONObject(index)
            ReceiptItemInput(
                description = item.requiredString("name", 120),
                quantityMilli = item.requiredLong("quantityMilli"),
                unitPriceLaari = item.optionalLong("unitPriceLaari"),
                totalLaari = item.optionalLong("totalLaari"),
                unit = item.optString("unit", "piece").trim().ifBlank { "piece" },
                packageSize = item.optionalString("packageSize", 80)
            )
        }
    }

    private data class ReceiptDuplicateCheck(
        val shopName: String,
        val receiptDateMillis: Long,
        val totalLaari: Long,
        val itemCount: Int,
        val mode: String,
        val familyId: String?
    )

    private data class ReceiptSaveRequest(
        val shopName: String,
        val receiptDateMillis: Long,
        val totalLaari: Long,
        val gstLaari: Long?,
        val uncertainTax: Boolean,
        val category: String,
        val mode: String,
        val familyId: String?,
        val items: List<ReceiptItemInput>
    )

    private fun errorResponse(code: String, message: String): JSONObject = JSONObject()
        .put("type", "error")
        .put("code", code)
        .put("message", message)

    companion object {
        private const val APP_ASSET_HOST = "appassets.androidplatform.net"
        private const val HOME_URL = "https://appassets.androidplatform.net/assets/pages/home_dashboard.html"
        private const val RECEIPT_SCANNER_PATH = "/assets/pages/scan_receipt.html"
        private const val MAX_OCR_IMAGE_BYTES = 2_500_000
        private const val MAX_OCR_DATA_URL_LENGTH = 3_500_000
        private const val MAX_OCR_SOURCE_PIXELS = 60_000_000L
        private const val MAX_OCR_DECODED_EDGE = 2200
        private const val MAX_OCR_TEXT_LENGTH = 20_000
        private const val MAX_RECEIPT_TEXT_LENGTH = 100_000
        private const val MAX_RECEIPT_ITEMS = 100
        private const val TAG = "MyBudgetReceipt"
        private val MIME_TYPE = Regex("""^[a-z0-9.+-]+/(?:[a-z0-9.+-]+|\*)$""")
        private val FOCUS_SCROLL_SCRIPT = """
            (function () {
              if (window.__myBudgetFocusScrollInstalled) return;
              window.__myBudgetFocusScrollInstalled = true;
              var timer = 0;
              function scrollFocusedControl() {
                var target = document.activeElement;
                if (!target || !target.matches('input:not([type="hidden"]), textarea, select, [contenteditable="true"]') || !target.getClientRects().length) return;
                window.requestAnimationFrame(function () {
                  try { target.scrollIntoView({ block: 'nearest', inline: 'nearest', behavior: 'smooth' }); } catch (_) {}
                });
              }
              function scheduleScroll() {
                window.clearTimeout(timer);
                timer = window.setTimeout(scrollFocusedControl, 120);
              }
              document.addEventListener('focusin', scheduleScroll, true);
              if (window.visualViewport) window.visualViewport.addEventListener('resize', scheduleScroll);
            })();
        """.trimIndent()
    }
}
