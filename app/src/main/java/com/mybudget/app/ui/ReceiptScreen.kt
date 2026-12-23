package com.mybudget.app.ui

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.ImageProxy
import androidx.camera.view.LifecycleCameraController
import androidx.camera.view.PreviewView
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.room.withTransaction
import com.google.android.gms.tasks.Tasks
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.TextRecognizer
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import com.mybudget.app.data.AppDatabase
import com.mybudget.app.data.FinancialRepository
import com.mybudget.app.data.Laari
import com.mybudget.app.data.ReceiptItemEntity
import com.mybudget.app.data.ReceiptRecordEntity
import com.mybudget.app.data.TransactionKind
import com.mybudget.app.feature.ocr.ParsedReceipt
import com.mybudget.app.feature.ocr.ReceiptOcrParser
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

private data class ReceiptReviewItem(
    val description: String,
    val quantityMilli: Long,
    val lineTotal: String
)

@Composable
fun ReceiptScreen(database: AppDatabase, repository: FinancialRepository) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val scope = rememberCoroutineScope()
    val recognizer = remember { TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS) }
    val cameraController = remember(context) { LifecycleCameraController(context) }
    var cameraVisible by remember { mutableStateOf(false) }
    var cameraDisclosure by remember { mutableStateOf(false) }
    var isProcessing by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }
    var merchant by remember { mutableStateOf("") }
    var dateText by remember { mutableStateOf("") }
    var subtotalText by remember { mutableStateOf("") }
    var taxText by remember { mutableStateOf("") }
    var totalText by remember { mutableStateOf("") }
    var taxReviewed by remember { mutableStateOf(false) }
    var addExpense by remember { mutableStateOf(false) }
    val items = remember { mutableStateListOf<ReceiptReviewItem>() }
    val receipts by remember { database.receiptDao().observe("PERSONAL", null) }
        .collectAsState(initial = emptyList())

    DisposableEffect(recognizer, cameraController, lifecycleOwner) {
        cameraController.bindToLifecycle(lifecycleOwner)
        onDispose {
            cameraController.unbind()
            recognizer.close()
        }
    }

    fun applyParsedReceipt(parsed: ParsedReceipt) {
        merchant = parsed.merchant.orEmpty()
        dateText = parsed.dateMillis?.let {
            SimpleDateFormat("yyyy-MM-dd", Locale.ROOT).format(Date(it))
        }.orEmpty()
        subtotalText = parsed.subtotalLaari?.let(Laari::format).orEmpty()
        taxText = parsed.taxLaari?.let(Laari::format).orEmpty()
        totalText = parsed.totalLaari?.let(Laari::format).orEmpty()
        taxReviewed = !parsed.taxUncertain
        items.clear()
        items.addAll(parsed.items.map {
            ReceiptReviewItem(it.description, it.quantityMilli, Laari.format(it.totalLaari))
        })
    }

    fun showOcrFailure(exception: Exception) {
        error = exception.message ?: "Receipt text could not be recognized."
    }

    val galleryPicker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) {
            isProcessing = true
            scope.launch {
                try {
                    val parsed = withContext(Dispatchers.IO) {
                        val input = InputImage.fromFilePath(context, uri)
                        val recognized = Tasks.await(recognizer.process(input))
                        ReceiptOcrParser.parse(recognized.text)
                    }
                    applyParsedReceipt(parsed)
                    error = null
                } catch (cancelled: CancellationException) {
                    throw cancelled
                } catch (exception: Exception) {
                    showOcrFailure(exception)
                } finally {
                    isProcessing = false
                }
            }
        }
    }
    val cameraPermission = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        cameraVisible = granted
        if (!granted) error = "Camera permission was denied. You can still select a receipt image from the gallery."
    }

    PageBody {
        PageSection("Scan a receipt") {
            Text("Text recognition runs on-device. Review every field before saving; uncertain tax is never inferred.")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = { galleryPicker.launch("image/*") }) { Text("Choose image") }
                Button(onClick = {
                    if (ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
                        cameraVisible = true
                    } else {
                        cameraDisclosure = true
                    }
                }) { Text("Use camera") }
            }
            if (cameraVisible) {
                AndroidView(
                    factory = { viewContext ->
                        PreviewView(viewContext).also { preview ->
                            preview.controller = cameraController
                            cameraController.imageCaptureMode = ImageCapture.CAPTURE_MODE_MINIMIZE_LATENCY
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(260.dp)
                )
                Button(
                    onClick = {
                        isProcessing = true
                        cameraController.takePicture(
                            ContextCompat.getMainExecutor(context),
                            object : ImageCapture.OnImageCapturedCallback() {
                                override fun onCaptureSuccess(image: ImageProxy) {
                                    val mediaImage = image.image
                                    if (mediaImage == null) {
                                        image.close()
                                        isProcessing = false
                                        error = "Camera returned no image. Try again or choose a gallery image."
                                        return
                                    }
                                    val input = InputImage.fromMediaImage(mediaImage, image.imageInfo.rotationDegrees)
                                    recognizer.process(input)
                                        .addOnSuccessListener { result ->
                                            applyParsedReceipt(ReceiptOcrParser.parse(result.text))
                                            error = null
                                        }
                                        .addOnFailureListener { failure ->
                                            error = failure.message ?: "Receipt text could not be recognized."
                                        }
                                        .addOnCompleteListener {
                                            image.close()
                                            isProcessing = false
                                        }
                                }

                                override fun onError(exception: ImageCaptureException) {
                                    isProcessing = false
                                    error = exception.message ?: "Camera capture failed."
                                }
                            }
                        )
                    },
                    enabled = !isProcessing
                ) { Text("Capture and read") }
            }
            if (isProcessing) Text("Reading receipt on this device…")
            error?.let { Text(it, color = androidx.compose.material3.MaterialTheme.colorScheme.error) }
        }

        PageSection("Review and correct") {
            OutlinedTextField(merchant, { merchant = it }, label = { Text("Merchant") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(dateText, { dateText = it }, label = { Text("Date (YYYY-MM-DD, optional)") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(subtotalText, { subtotalText = it }, label = { Text("Subtotal (MVR, optional)") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(taxText, { taxText = it }, label = { Text("GST / tax (MVR, optional)") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(totalText, { totalText = it }, label = { Text("Final total (MVR)") }, modifier = Modifier.fillMaxWidth())
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = taxReviewed, onCheckedChange = { taxReviewed = it })
                Text("I reviewed the receipt tax details")
            }
            Text("Line items")
            items.forEachIndexed { index, item ->
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    OutlinedTextField(
                        item.description,
                        { items[index] = item.copy(description = it) },
                        label = { Text("Item description") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        item.lineTotal,
                        { items[index] = item.copy(lineTotal = it) },
                        label = { Text("Line total (MVR)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
            TextButton(onClick = { items.add(ReceiptReviewItem("", 1000, "")) }) { Text("Add item") }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = addExpense, onCheckedChange = { addExpense = it })
                Text("Also record the reviewed total as an expense")
            }
            Button(
                enabled = merchant.isNotBlank() && totalText.isNotBlank() && !isProcessing,
                onClick = {
                    scope.launch {
                        try {
                            val total = Laari.parseMvr(totalText)
                                ?: throw IllegalArgumentException("Enter a valid final total.")
                            val subtotal = subtotalText.takeIf(String::isNotBlank)?.let {
                                Laari.parseMvr(it) ?: throw IllegalArgumentException("Enter a valid subtotal or leave it blank.")
                            }
                            val tax = taxText.takeIf(String::isNotBlank)?.let {
                                Laari.parseMvr(it) ?: throw IllegalArgumentException("Enter a valid tax amount or leave it blank.")
                            }
                            val date = dateText.takeIf(String::isNotBlank)?.let {
                                val parser = SimpleDateFormat("yyyy-MM-dd", Locale.ROOT).apply { isLenient = false }
                                parser.parse(it)?.time ?: throw IllegalArgumentException("Use YYYY-MM-DD or leave the date blank.")
                            }
                            val receiptId = UUID.randomUUID().toString()
                            database.withTransaction {
                                database.receiptDao().insert(
                                    ReceiptRecordEntity(
                                        receiptId,
                                        merchant.trim(),
                                        date,
                                        total,
                                        tax,
                                        uncertainTax = !taxReviewed || tax == null,
                                        rawText = "",
                                        confirmedByUser = true,
                                        timestamp = System.currentTimeMillis()
                                    )
                                )
                                val confirmedItems = items.filter { it.description.isNotBlank() }.map { item ->
                                    val lineTotal = Laari.parseMvr(item.lineTotal)
                                        ?: throw IllegalArgumentException("Correct each line item amount or remove that item.")
                                    ReceiptItemEntity(
                                        UUID.randomUUID().toString(),
                                        receiptId,
                                        item.description.trim(),
                                        item.quantityMilli,
                                        null,
                                        lineTotal,
                                        userConfirmed = true
                                    )
                                }
                                if (confirmedItems.isNotEmpty()) database.receiptDao().insertItems(confirmedItems)
                                if (addExpense) {
                                    repository.addTransaction(
                                        total,
                                        merchant.trim(),
                                        "Shopping",
                                        "PERSONAL",
                                        source = "RECEIPT",
                                        kind = TransactionKind.EXPENSE,
                                        timestamp = date ?: System.currentTimeMillis()
                                    )
                                }
                            }
                            merchant = ""
                            dateText = ""
                            subtotalText = ""
                            taxText = ""
                            totalText = ""
                            taxReviewed = false
                            items.clear()
                            error = null
                        } catch (cancelled: CancellationException) {
                            throw cancelled
                        } catch (failure: Exception) {
                            error = failure.message ?: "Receipt could not be saved."
                        }
                    }
                }
            ) { Text("Save reviewed receipt") }
        }

        PageSection("Saved receipts") {
            if (receipts.isEmpty()) Text("No receipts saved.")
            receipts.take(20).forEach {
                Text("${it.shopName ?: "Receipt"} · ${it.totalLaari?.let { value -> "MVR ${Laari.format(value)}" } ?: "No total"}")
                Text(if (it.uncertainTax) "Tax needs review" else "Tax reviewed", style = androidx.compose.material3.MaterialTheme.typography.bodySmall)
            }
        }
    }

    if (cameraDisclosure) {
        AlertDialog(
            onDismissRequest = { cameraDisclosure = false },
            title = { Text("Allow receipt camera?") },
            text = { Text("Camera access is used only when you choose to scan a receipt. Gallery selection does not require storage access.") },
            confirmButton = {
                TextButton(onClick = {
                    cameraDisclosure = false
                    cameraPermission.launch(Manifest.permission.CAMERA)
                }) { Text("Continue") }
            },
            dismissButton = { TextButton(onClick = { cameraDisclosure = false }) { Text("Cancel") } }
        )
    }
}
