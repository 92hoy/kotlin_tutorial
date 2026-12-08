package com.example.kotlintutorial.ui.practice

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class NullSafetyPracticeTest {

    @Test
    fun nonNull_입력에_대한_연산자_결과를_반환한다() {
        val results = evaluateNullSafety("kotlin").toMap()
        assertEquals("6", results["input?.length"])
        assertEquals("6", results["input?.length ?: 0"])
        assertEquals("[kotlin]", results["input?.let { \"[\$it]\" }"])
        assertEquals("6", results["input!!.length"])
    }

    @Test
    fun null_입력에_대한_연산자_결과를_반환한다() {
        val results = evaluateNullSafety(null).toMap()
        assertEquals("null", results["input?.length"])
        assertEquals("0", results["input?.length ?: 0"])
        assertEquals("실행 안 됨", results["input?.let { \"[\$it]\" }"])
        assertTrue(results["input!!.length"]!!.contains("NullPointerException"))
    }
}
