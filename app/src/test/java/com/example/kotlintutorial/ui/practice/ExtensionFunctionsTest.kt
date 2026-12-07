package com.example.kotlintutorial.ui.practice

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ExtensionFunctionsTest {

    @Test
    fun isEmail_형식을_구분한다() {
        assertTrue("a@b.com".isEmail())
        assertFalse("a@b".isEmail())
        assertFalse("hello".isEmail())
    }

    @Test
    fun maskMiddle_가운데를_가린다() {
        assertEquals("ab****gh", "abcdefgh".maskMiddle())
        assertEquals("***", "abc".maskMiddle())
    }

    @Test
    fun toWon_쉼표를_붙인다() {
        assertEquals("12,000원", 12000.toWon())
    }

    @Test
    fun wordCount_공백을_정리해서_센다() {
        assertEquals(3, "a  b   c".wordCount)
        assertEquals(0, "   ".wordCount)
    }

    @Test
    fun secondOrNull_없으면_null() {
        assertEquals(2, listOf(1, 2, 3).secondOrNull())
        assertNull(listOf(1).secondOrNull())
    }

    @Test
    fun orDash_null과_공백은_대시() {
        assertEquals("-", (null as String?).orDash())
        assertEquals("-", " ".orDash())
        assertEquals("x", "x".orDash())
    }
}
