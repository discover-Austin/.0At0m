package com.konvert.app.utils

import java.text.DecimalFormat
import kotlin.math.abs

object NumberFormatter {

    fun format(value: Double): String {
        if (value == 0.0) return "0"

        val absValue = abs(value)
        val pattern = when {
            absValue >= 1_000_000 -> "#,##0.##"
            absValue >= 1000 -> "#,##0.####"
            absValue >= 1 -> "#,##0.######"
            absValue >= 0.01 -> "0.########"
            else -> "0.##########E0"
        }
        return DecimalFormat(pattern).format(value)
    }
}
