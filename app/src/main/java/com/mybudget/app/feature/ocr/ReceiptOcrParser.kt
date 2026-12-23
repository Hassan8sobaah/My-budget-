package com.mybudget.app.feature.ocr

import com.mybudget.app.data.Laari
import java.math.BigDecimal
import java.text.ParsePosition
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class ReceiptLineCandidate(
    val description: String,
    val quantityMilli: Long,
    val totalLaari: Long,
    val unitPriceLaari: Long? = null,
    val taxable: Boolean? = null
)

data class ParsedReceipt(
    val merchant: String?,
    val dateMillis: Long?,
    val items: List<ReceiptLineCandidate>,
    val subtotalLaari: Long?,
    val taxLaari: Long?,
    val taxRatePercent: String?,
    val totalLaari: Long?,
    val taxUncertain: Boolean,
    val totalsMatch: Boolean?,
    val calculatedTotalLaari: Long?,
    val warnings: List<String>
)

object ReceiptOcrParser {
    private data class AmountMatch(val range: IntRange, val value: Long)

    private val amountToken = Regex("""(?<!\d)(?:MVR\s*)?([0-9][0-9,]*(?:\.[0-9]{1,2})?)(?!\d)""", RegexOption.IGNORE_CASE)
    private val quantityPrefix = Regex("""^\s*([0-9]+(?:[.,][0-9]{1,3})?)\s*[xX×]\s*(.+)$""")
    private val quantitySuffix = Regex("""^(.+?)\s+([0-9]+(?:[.,][0-9]{1,3})?)\s*[xX×]\s*$""")
    private val excludedLine = Regex(
        """(?i)\b(total|subtotal|sub-total|gst|vat|tax|discount|change|cash|balance|tendered|paid|payment|invoice|receipt|tel|phone|cashier|terminal|reference|ref)\b"""
    )
    private val taxLine = Regex("""(?i)\b(gst|vat|tax)\b""")
    private val totalLine = Regex("""(?i)\b(grand\s+total|total\s+(?:due|paid|amount|mvr)|amount\s+(?:due|paid)|net\s+total|total)\b""")
    private val subtotalLine = Regex("""(?i)\b(subtotal|sub-total|items?\s+total)\b""")
    private val ratePattern = Regex("""(?i)([0-9]{1,2}(?:\.[0-9]+)?)\s*%""")
    private val dateTimePatterns = listOf(
        Regex("""\b(\d{4}-[01]\d-[0-3]\d)[ T]+([0-2]?\d:[0-5]\d(?::[0-5]\d)?(?:\s*[AP]M)?)\b""", RegexOption.IGNORE_CASE),
        Regex("""\b([0-3]?\d[./-][01]?\d[./-]\d{4})(?:[ T]+([0-2]?\d:[0-5]\d(?::[0-5]\d)?(?:\s*[AP]M)?))?\b""", RegexOption.IGNORE_CASE)
    )
    private val separateTimePattern = Regex("""\b([0-2]?\d:[0-5]\d(?::[0-5]\d)?(?:\s*[AP]M)?)\b""", RegexOption.IGNORE_CASE)

    fun parse(text: String): ParsedReceipt {
        val lines = text.lineSequence().map(String::trim).filter(String::isNotEmpty).toList()
        val merchant = lines.firstOrNull(::looksLikeMerchant)?.take(120)
        val dateLine = lines.firstNotNullOfOrNull { line ->
            dateTimePatterns.firstNotNullOfOrNull { it.find(line) }?.let { line to it }
        }
        val dateMillis = dateLine?.let { (line, match) ->
            parseDateTime(match.groupValues[1], match.groupValues.getOrNull(2).orEmpty())
                ?: parseDateFromLine(line)
        } ?: parseDateFromLines(lines)

        val explicitSubtotals = lines.filter(subtotalLine::containsMatchIn)
            .mapNotNull(::amountFromLine)
        val subtotal = explicitSubtotals.lastOrNull()
        val taxLines = lines.filter(taxLine::containsMatchIn)
        val taxAmounts = taxLines.mapNotNull(::amountFromLine)
        val tax = if (taxLines.isNotEmpty() && taxAmounts.size == taxLines.size) {
            sumAmounts(taxAmounts)
        } else {
            null
        }
        val rates = taxLines.flatMap { line ->
            ratePattern.findAll(line).mapNotNull { match ->
                match.groupValues[1].toBigDecimalOrNull()
            }.toList()
        }.distinct()
        val rate = rates.singleOrNull()?.stripTrailingZeros()?.toPlainString()
        val printedTotal = lines.asReversed().firstOrNull { totalLine.containsMatchIn(it) && !subtotalLine.containsMatchIn(it) }
            ?.let(::amountFromLine)
        val items = lines.mapNotNull(::parseItem)
        val itemSum = sumAmounts(items.map(ReceiptLineCandidate::totalLaari))
        val calculatedTotal = when {
            subtotal != null && tax != null -> safeAdd(subtotal, tax)
            subtotal != null && taxLines.isEmpty() -> subtotal
            itemSum != null && taxLines.isEmpty() -> itemSum
            else -> null
        }
        val totalsMatch = if (calculatedTotal != null && printedTotal != null) {
            kotlin.math.abs(calculatedTotal - printedTotal) <= 1L
        } else {
            null
        }

        val warnings = buildList {
            if (merchant == null) add("merchant-not-found")
            if (dateMillis == null) add("date-time-not-found")
            else if (dateLine?.second?.groupValues?.getOrNull(2).isNullOrBlank() &&
                lines.none { separateTimePattern.containsMatchIn(it) }
            ) {
                add("time-not-found")
            }
            if (tax == null || rate == null || rates.size > 1) add("tax-needs-review")
            if (items.isEmpty()) add("items-not-found")
            if (items.any { it.unitPriceLaari == null }) add("item-prices-need-review")
            if (printedTotal == null) add("printed-total-not-found")
            if (totalsMatch == false) add("totals-do-not-match")
        }

        return ParsedReceipt(
            merchant = merchant,
            dateMillis = dateMillis,
            items = items,
            subtotalLaari = subtotal,
            taxLaari = tax,
            taxRatePercent = rate,
            totalLaari = printedTotal,
            taxUncertain = tax == null || rate == null || rates.size > 1,
            totalsMatch = totalsMatch,
            calculatedTotalLaari = calculatedTotal,
            warnings = warnings.distinct()
        )
    }

    private fun looksLikeMerchant(line: String): Boolean {
        if (!line.any(Char::isLetter) || excludedLine.containsMatchIn(line)) return false
        if (dateTimePatterns.any { it.containsMatchIn(line) } || separateTimePattern.containsMatchIn(line)) return false
        if (amountsIn(line).isNotEmpty()) return false
        return line.length in 2..120
    }

    private fun amountFromLine(line: String): Long? {
        val matches = amountsIn(line)
        return matches.lastOrNull()?.value
    }

    private fun amountsIn(line: String): List<AmountMatch> =
        amountToken.findAll(line).mapNotNull { match ->
            val after = line.substring(match.range.last + 1)
            if (after.trimStart().startsWith("%") || Regex("""^\s*[xX×]\s*""").containsMatchIn(after)) {
                return@mapNotNull null
            }
            val value = Laari.parseMvr(match.groupValues[1].replace(",", "")) ?: return@mapNotNull null
            AmountMatch(match.range, value)
        }.toList()

    private fun parseItem(line: String): ReceiptLineCandidate? {
        if (excludedLine.containsMatchIn(line) || dateTimePatterns.any { it.containsMatchIn(line) }) return null
        val amounts = amountsIn(line)
        if (amounts.isEmpty()) return null

        val prefix = line.substring(0, amounts.first().range.first).trim().trimEnd('-', ':', '*')
        if (prefix.isBlank()) return null
        val prefixQuantity = quantityPrefix.matchEntire(prefix)
        val suffixQuantity = if (prefixQuantity == null) quantitySuffix.matchEntire(prefix) else null
        val quantityText = prefixQuantity?.groupValues?.get(1) ?: suffixQuantity?.groupValues?.get(2)
        val quantity = quantityText?.let(::parseQuantityMilli) ?: 1000L
        val descriptionRaw = prefixQuantity?.groupValues?.get(2)
            ?: suffixQuantity?.groupValues?.get(1)
            ?: prefix
        val description = descriptionRaw
            .replace(Regex("""(?i)\s*(?:\(EA\)|\*)\s*$"""), "")
            .replace(Regex("""(?i)\s+T\s*$"""), "")
            .trim()
            .trimEnd('-', ':', '*')
        if (description.length < 2 || !description.any(Char::isLetter)) return null

        val lineTotal = amounts.last().value
        val explicitTaxMarker = Regex("""(?i)(?:\(EA\)|\sT\s|\*)\s*$""").containsMatchIn(line)
        val unitPrice = when {
            amounts.size > 1 && quantityText != null -> amounts.first().value
            quantity == 1000L -> lineTotal
            else -> exactUnitPrice(lineTotal, quantity)
        }

        return ReceiptLineCandidate(
            description = description.take(120),
            quantityMilli = quantity,
            totalLaari = lineTotal,
            unitPriceLaari = unitPrice,
            taxable = true.takeIf { explicitTaxMarker }
        )
    }

    private fun parseQuantityMilli(value: String): Long? =
        try {
            val normalized = if (value.contains(',') && !value.contains('.')) value.replace(',', '.') else value
            BigDecimal(normalized).movePointRight(3).longValueExact().takeIf { it > 0 && it <= 1_000_000_000L }
        } catch (_: ArithmeticException) {
            null
        } catch (_: NumberFormatException) {
            null
        }

    private fun exactUnitPrice(totalLaari: Long, quantityMilli: Long): Long? {
        val scaledTotal = try {
            Math.multiplyExact(totalLaari, 1000L)
        } catch (_: ArithmeticException) {
            return null
        }
        return if (scaledTotal % quantityMilli == 0L) scaledTotal / quantityMilli else null
    }

    private fun sumAmounts(values: List<Long>): Long? =
        try {
            values.fold(0L, Math::addExact)
        } catch (_: ArithmeticException) {
            null
        }

    private fun safeAdd(first: Long, second: Long): Long? =
        try {
            Math.addExact(first, second)
        } catch (_: ArithmeticException) {
            null
        }

    private fun parseDateFromLines(lines: List<String>): Long? {
        for (line in lines) {
            val millis = parseDateFromLine(line) ?: continue
            val time = separateTimePattern.find(line)?.groupValues?.get(1)
                ?: lines.asSequence().mapNotNull { separateTimePattern.find(it)?.groupValues?.get(1) }.firstOrNull()
            if (!time.isNullOrBlank()) {
                val datePart = dateTimePatterns.firstNotNullOfOrNull { it.find(line)?.groupValues?.get(1) } ?: continue
                return parseDateTime(datePart, time) ?: millis
            }
            return millis
        }
        return null
    }

    private fun parseDateFromLine(line: String): Long? {
        val datePart = dateTimePatterns.firstNotNullOfOrNull { it.find(line)?.groupValues?.get(1) } ?: return null
        return parseDateTime(datePart, "")
    }

    private fun parseDateTime(date: String, time: String): Long? {
        val normalizedTime = time.trim().replace(Regex("""(?i)(\d)(AM|PM)$"""), "$1 $2")
        val yearFirst = date.substringBefore('-').length == 4
        val separator = when {
            date.contains('.') -> "."
            date.contains('-') -> "-"
            else -> "/"
        }
        val dateFormat = when {
            yearFirst -> "yyyy-MM-dd"
            separator == "." -> "d.M.yyyy"
            separator == "-" -> "d-M-yyyy"
            else -> "d/M/yyyy"
        }
        val timePattern = when {
            normalizedTime.isBlank() -> ""
            normalizedTime.contains("AM", ignoreCase = true) || normalizedTime.contains("PM", ignoreCase = true) ->
                if (normalizedTime.count { it == ':' } == 2) "h:mm:ss a" else "h:mm a"
            normalizedTime.count { it == ':' } == 2 -> "H:mm:ss"
            else -> "H:mm"
        }
        val format = if (timePattern.isBlank()) dateFormat else "$dateFormat $timePattern"
        val value = if (normalizedTime.isBlank()) date else "$date $normalizedTime"
        val parser = SimpleDateFormat(format, Locale.ROOT).apply { isLenient = false }
        val position = ParsePosition(0)
        return parser.parse(value, position)?.time?.takeIf { position.index == value.length }
    }
}
