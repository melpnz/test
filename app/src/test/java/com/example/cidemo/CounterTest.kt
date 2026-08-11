package com.example.cidemo

import org.junit.Assert.assertEquals
import org.junit.Test

class CounterTest {

    @Test
    fun `zero has no count prefix`() {
        assertEquals("Пока ни одного нажатия", describeCount(0))
    }

    @Test
    fun `one uses singular form`() {
        assertEquals("1 нажатие", describeCount(1))
    }

    @Test
    fun `two through four use the few form`() {
        assertEquals("2 нажатия", describeCount(2))
        assertEquals("4 нажатия", describeCount(4))
    }

    @Test
    fun `five and above use the many form`() {
        assertEquals("5 нажатий", describeCount(5))
        assertEquals("42 нажатий", describeCount(42))
    }
}
