package com.mybudget.app.feature.ocr

data class ReceiptOcrResult(
    val shopName: String? = null,
    val receiptDateMillis: Long? = null,
    val itemNames: List<String> = emptyList(),
    val subtotalLaari: Long? = null,
    val gstLaari: Long? = null,
    val finalTotalLaari: Long? = null,
    val uncertainTax: Boolean = true,
    val rawText: String = ""
)

object ReceiptOcrStatus {
    const val IMPLEMENTATION = "On-device ML Kit OCR with editable receipt review and Room persistence."
}
