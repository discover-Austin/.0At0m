package com.konvert.app.utils

import org.junit.Assert.assertEquals
import org.junit.Test

class NumberFormatterTest {

    @Test
    fun `format zero`() {
        assertEquals("0", NumberFormatter.format(0.0))
    }

    @Test
    fun `format large number with commas`() {
        val result = NumberFormatter.format(1000000.0)
        assert(result.contains("1") && result.contains("000"))
    }

    @Test
    fun `format small decimal`() {
        val result = NumberFormatter.format(0.5)
        assertEquals("0.5", result)
    }

    @Test
    fun `format negative number`() {
        val result = NumberFormatter.format(-42.0)
        assert(result.contains("42"))
        assert(result.contains("-"))
    }
}
